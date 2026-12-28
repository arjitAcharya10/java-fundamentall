package com.database.esewa.service.impl;

import com.database.entity.Payment;
import com.database.entity.PaymentLog;
import com.database.enums.PaymentStatus;
import com.database.esewa.config.EsewaConfig;
import com.database.esewa.dto.EsewaCallBackResponse;
import com.database.esewa.dto.EsewaPaymentResponse;
import com.database.esewa.dto.InitiatePaymentRequest;
import com.database.esewa.service.EsewaService;
import com.database.repository.PaymentLogRepository;
import com.database.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.*;

import static java.awt.AWTEventMulticaster.add;

@Service
@RequiredArgsConstructor
public class EsewaServiceImpl implements EsewaService {

    private static final String SIGNED_FIELDS = "total_amount,transaction_uuid,product_code";

    private final PaymentRepository paymentRepository;
    private final PaymentLogRepository paymentLogRepository;
    private final EsewaConfig esewaConfig;
    private final RestClient.Builder restClientBuilder;
    private final ObjectMapper objectMapper;


    @Override
    @Transactional
    public EsewaPaymentResponse initiatePayment(InitiatePaymentRequest request) {
        validateAmount(request.getAmount());
        Payment payment = paymentRepository.findByCustomerUniqueId(request.getCustomerUniqueId());

        // eSewa accepts alphanumeric characters and hyphens.
        String transactionUuid = "PAY-" + UUID.randomUUID();

        BigDecimal amount = new BigDecimal("1000.00");
        BigDecimal taxAmount = new BigDecimal("13.00");
        BigDecimal serviceCharge = new BigDecimal("10.00");
        BigDecimal deliveryCharge = new BigDecimal("5.00");

        BigDecimal totalAmount = amount
                .add(taxAmount)
                .add(serviceCharge)
                .add(deliveryCharge);

        System.out.println(totalAmount); // 1028.00

        // Save transaction before sending the customer to eSewa.
        PaymentLog log = new PaymentLog();
        log.setPayment(payment);
        log.setAmount(totalAmount);
        log.setPaymentMethod("ESEWA");
        log.setPaymentCase("WALLET_TOPUP");
        log.setTransactionUuid(transactionUuid);
        log.setStatus(PaymentStatus.PENDING);
        log.setCreatedAt(LocalDateTime.now());

        paymentLogRepository.save(log);

        // Generate eSewa signature.
        String message = "total_amount=" + totalAmount.toPlainString()
                        + ",transaction_uuid=" + transactionUuid
                        + ",product_code=" + esewaConfig.getProductCode();

        String signature = EsewaConfig.EsewaSignatureUtil.generateSignature(esewaConfig.getSecretKey(), message);

        // Prepare eSewa form fields.
        Map<String, String> fields = new LinkedHashMap<>();

        fields.put("amount", request.getAmount().toString());
        fields.put("tax_amount", taxAmount.toPlainString());
        fields.put("total_amount", totalAmount.toPlainString());

        fields.put("transaction_uuid", transactionUuid);
        fields.put("product_code", esewaConfig.getProductCode());

        fields.put("product_service_charge", serviceCharge.toPlainString());

        fields.put("product_delivery_charge", deliveryCharge.toPlainString());

        fields.put("success_url", esewaConfig.getSuccessUrl());
        fields.put("failure_url", esewaConfig.getFailureUrl());

        fields.put("signed_field_names", SIGNED_FIELDS);
        fields.put("signature", signature);

        return new EsewaPaymentResponse(esewaConfig.getPaymentUrl(), fields);
    }


    @Override
    @Transactional
    public EsewaCallBackResponse handleSuccess(String data) {
        try {
            JsonNode response = decodeResponse(data);

            // Validate the eSewa response signature.
            verifyResponseSignature(response);

            String transactionUuid =
                    requiredText(response, "transaction_uuid");

            String productCode =
                    requiredText(response, "product_code");

            String responseStatus =
                    requiredText(response, "status");

            BigDecimal responseAmount =
                    parseAmount(requiredText(response, "total_amount"));

            if (!esewaConfig.getProductCode().equals(productCode)) {
                throw new IllegalArgumentException(
                        "Invalid eSewa product code"
                );
            }

            if (!"COMPLETE".equals(responseStatus)) {
                throw new IllegalArgumentException(
                        "eSewa payment is not complete"
                );
            }

            PaymentLog log = paymentLogRepository
                    .findByTransactionUuid(transactionUuid)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Payment transaction not found"
                            ));

            // Verify callback amount against the amount stored by us.
            if (responseAmount.compareTo(log.getAmount()) != 0) {
                throw new IllegalArgumentException(
                        "Payment amount mismatch"
                );
            }

            if (!"ESEWA".equals(log.getPaymentMethod())
                    || !"WALLET_TOPUP".equals(log.getPaymentCase())) {
                throw new IllegalArgumentException(
                        "Invalid payment transaction"
                );
            }

            // Independently verify the transaction with eSewa.
            JsonNode statusResponse = checkTransactionStatus(
                    transactionUuid,
                    log.getAmount()
            );

            validateStatusResponse(
                    statusResponse,
                    transactionUuid,
                    log.getAmount()
            );

            String gatewayReference =
                    statusResponse.path("ref_id").asText();

            // Lock wallet row and credit it exactly once.
            if (log.getStatus() == PaymentStatus.SUCCESS) {
                return new EsewaCallBackResponse(
                        transactionUuid,
                        "SUCCESS",
                        "Payment already processed"
                );
            }

            if (log.getStatus() != PaymentStatus.PENDING) {
                throw new IllegalStateException(
                        "Payment is not in PENDING state"
                );
            }

            Payment wallet = paymentRepository
                    .findByIdForUpdate(log.getPayment().getId())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Payment account not found"
                            ));

            // Re-check after acquiring the wallet lock.
            if (log.getStatus() == PaymentStatus.SUCCESS) {
                return new EsewaCallBackResponse(
                        transactionUuid,
                        "SUCCESS",
                        "Payment already processed"
                );
            }

            wallet.setBalance(
                    wallet.getBalance().add(log.getAmount())
            );

            log.setGatewayReference(gatewayReference);
            log.setStatus(PaymentStatus.SUCCESS);
            log.setUpdatedAt(LocalDateTime.now());

            paymentRepository.save(wallet);
            paymentLogRepository.save(log);

            return new EsewaCallBackResponse(
                    transactionUuid,
                    "SUCCESS",
                    "Wallet credited successfully"
            );

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Unable to process eSewa payment callback", e
            );
        }
    }

    // --------------------------------------------------
    // 3. HANDLE FAILURE CALLBACK
    // --------------------------------------------------

    @Override
    @Transactional
    public EsewaCallBackResponse handleFailure(String data) {

        // A failure redirect alone is not authoritative.
        // Check the transaction status before changing its state.

        JsonNode response = decodeResponse(data);

        String transactionUuid =
                requiredText(response, "transaction_uuid");

        PaymentLog log = paymentLogRepository
                .findByTransactionUuid(transactionUuid)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Payment transaction not found"
                        ));

        if (log.getStatus() == PaymentStatus.SUCCESS) {
            return new EsewaCallBackResponse(
                    transactionUuid,
                    "SUCCESS",
                    "Payment was already completed"
            );
        }

        JsonNode statusResponse = checkTransactionStatus(
                transactionUuid,
                log.getAmount()
        );

        String gatewayStatus =
                statusResponse.path("status").asText();

        if ("COMPLETE".equals(gatewayStatus)) {
            // Do not mark as failed: a verified COMPLETE transaction
            // must go through the success processing path.
            return handleSuccess(data);
        }

        if ("CANCELED".equals(gatewayStatus)) {
            log.setStatus(PaymentStatus.FAILED);
            log.setUpdatedAt(LocalDateTime.now());
            paymentLogRepository.save(log);
        }

        return new EsewaCallBackResponse(
                transactionUuid,
                gatewayStatus,
                "Payment status checked with eSewa"
        );
    }

    // --------------------------------------------------
    // 4. CALL ESEWA TRANSACTION STATUS API
    // --------------------------------------------------

    private JsonNode checkTransactionStatus(
            String transactionUuid,
            BigDecimal amount
    ) {

        String response = restClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(esewaConfig.getStatusUrl())
                        .queryParam(
                                "product_code",
                                esewaConfig.getProductCode()
                        )
                        .queryParam(
                                "total_amount",
                                amount.toPlainString()
                        )
                        .queryParam(
                                "transaction_uuid",
                                transactionUuid
                        )
                        .build())
                .retrieve()
                .body(String.class);

        try {
            return objectMapper.readTree(response);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Invalid response from eSewa status API", e
            );
        }
    }

    // --------------------------------------------------
    // 5. VALIDATE STATUS API RESPONSE
    // --------------------------------------------------

    private void validateStatusResponse(
            JsonNode response,
            String transactionUuid,
            BigDecimal expectedAmount
    ) {

        if (!"COMPLETE".equals(
                response.path("status").asText())) {
            throw new IllegalStateException(
                    "eSewa has not confirmed payment completion"
            );
        }

        if (!transactionUuid.equals(
                response.path("transaction_uuid").asText())) {
            throw new IllegalArgumentException(
                    "Transaction UUID mismatch"
            );
        }

        if (!esewaConfig.getProductCode().equals(
                response.path("product_code").asText())) {
            throw new IllegalArgumentException(
                    "Product code mismatch"
            );
        }

        BigDecimal gatewayAmount = parseAmount(
                response.path("total_amount").asText()
        );

        if (gatewayAmount.compareTo(expectedAmount) != 0) {
            throw new IllegalArgumentException(
                    "Gateway amount mismatch"
            );
        }

        if (response.path("ref_id").asText().isBlank()) {
            throw new IllegalArgumentException(
                    "Missing eSewa gateway reference"
            );
        }
    }

    // --------------------------------------------------
    // 6. VERIFY CALLBACK SIGNATURE
    // --------------------------------------------------

    private void verifyResponseSignature(JsonNode response) {

        String signedFields =
                requiredText(response, "signed_field_names");

        String[] fieldNames = signedFields.split(",");

        Set<String> requiredFields = Set.of(
                "status",
                "total_amount",
                "transaction_uuid",
                "product_code"
        );

        Set<String> suppliedFields =
                new HashSet<>(Arrays.asList(fieldNames));

        if (!suppliedFields.containsAll(requiredFields)) {
            throw new IllegalArgumentException(
                    "Response signature does not cover required fields"
            );
        }

        StringBuilder message = new StringBuilder();

        for (String field : fieldNames) {

            String value = requiredText(response, field);

            if (message.length() > 0) {
                message.append(",");
            }

            message.append(field)
                    .append("=")
                    .append(value);
        }

        String expectedSignature =
                EsewaConfig.EsewaSignatureUtil.generateSignature(
                        esewaConfig.getSecretKey(),
                        message.toString()
                );

        String actualSignature =
                requiredText(response, "signature");

        boolean valid = MessageDigest.isEqual(
                expectedSignature.getBytes(StandardCharsets.UTF_8),
                actualSignature.getBytes(StandardCharsets.UTF_8)
        );

        if (!valid) {
            throw new IllegalArgumentException(
                    "Invalid eSewa response signature"
            );
        }
    }

    // --------------------------------------------------
    // 7. DECODE ESEWA RESPONSE
    // --------------------------------------------------

    private JsonNode decodeResponse(String data) {

        try {
            if (data == null || data.isBlank()) {
                throw new IllegalArgumentException(
                        "Missing eSewa response data"
                );
            }

            byte[] decoded = Base64.getDecoder().decode(data);

            return objectMapper.readTree(decoded);

        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Invalid eSewa response data", e
            );
        }
    }

    // --------------------------------------------------
    // 8. COMMON VALIDATION
    // --------------------------------------------------

    private String requiredText(JsonNode node, String field) {

        JsonNode value = node.get(field);

        if (value == null || value.isNull()
                || value.asText().isBlank()) {
            throw new IllegalArgumentException(
                    "Missing response field: " + field
            );
        }

        return value.asText();
    }

    private BigDecimal parseAmount(String amount) {
        return new BigDecimal(amount.replace(",", "").trim());
    }

    private void validateAmount(BigDecimal amount) {

        if (amount == null
                || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero"
            );
        }

        if (amount.scale() > 2) {
            throw new IllegalArgumentException(
                    "Payment amount supports maximum two decimal places"
            );
        }
    }
}
