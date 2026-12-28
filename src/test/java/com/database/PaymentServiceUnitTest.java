package com.database;

import com.database.entity.PaymentProvider;
import com.database.repository.PaymentProviderRepository;
import com.database.service.PaymentService;
import com.database.service.impl.PaymentServiceHelperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceUnitTest {

    @Mock
    private PaymentProviderRepository paymentProviderRepository;

    @Mock
    private PaymentService khaltiService;

    @Mock
    private PaymentService laxmiSunriseService;

    @Mock
    private PaymentService esewaService;

    @InjectMocks
    private PaymentServiceHelperImpl paymentServiceHelper;

    @BeforeEach
    void setUp() {
        Map<String, PaymentService> services = new HashMap<>();
        services.put("KHALTI", khaltiService);
        services.put("LAXMI_SUNRISE", laxmiSunriseService);
        services.put("ESEWA", esewaService);
        paymentServiceHelper = new PaymentServiceHelperImpl(paymentProviderRepository, services);
    }


    private PaymentProvider createProvider(String code) {
        PaymentProvider provider = new PaymentProvider();
        provider.setProviderCode(code);
        provider.setEnabled(true);
        return provider;
    }

    // Test 1: Amount below 1000 should select Khalti
    @Test
    void shouldSelectKhaltiWhenAmountIsBelow1000() {
        PaymentProvider provider = createProvider("KHALTI");
        when(paymentProviderRepository
                .findByProviderCodeAndEnabledTrue("KHALTI"))
                .thenReturn(Optional.of(provider));
        PaymentService result = paymentServiceHelper
                .getPaymentService(null, new BigDecimal("500"));
        assertNotNull(result);
        verify(paymentProviderRepository).findByProviderCodeAndEnabledTrue("KHALTI");
    }
}

