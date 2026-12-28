package com.database.esewa.config;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Configuration
@ConfigurationProperties(prefix = "payment.esewa")
@Getter
@Setter
public class EsewaConfig {
    private String productCode;
    private String secretKey;
    private String paymentUrl;
    private String statusUrl;
    private String successUrl;
    private String failureUrl;

    public static class EsewaSignatureUtil {
        public static String generateSignature(String secret, String message) {
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                SecretKeySpec secretKey = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),
                        "HmacSHA256");
                mac.init(secretKey);
                byte[] hash = mac.doFinal(message.getBytes(StandardCharsets.UTF_8));
                return Base64.getEncoder().encodeToString(hash);
            } catch (Exception e) {
                throw new IllegalStateException("Unable to generate eSewa signature", e);
            }
        }
    }

    @Service
    @RequiredArgsConstructor
    public static class EsewaVerificationService {

        private final RestClient.Builder restClientBuilder;
        private final EsewaConfig config;

        public String verifyPayment(String transactionUuid, BigDecimal totalAmount) {
            RestClient restClient = restClientBuilder.build();
            return restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .scheme("https")
                            .host("rc.esewa.com.np")
                            .path("/api/epay/transaction/status/")
                            .queryParam("product_code", config.getProductCode())
                            .queryParam("total_amount", totalAmount.toPlainString())
                            .queryParam("transaction_uuid", transactionUuid)
                            .build())
                    .retrieve()
                    .body(String.class);
        }
    }
}
