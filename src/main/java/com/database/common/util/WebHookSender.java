package com.database.common.util;

import com.database.entity.PaymentProvider;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class WebHookSender {
    public void sendWebhook(PaymentProvider provider) {
        WebClient.create()
                .post()
                .uri("http://localhost:8082/webhook/payment-provider-updated")
                .bodyValue(provider)
                .retrieve()
                .bodyToMono(String.class)
                .subscribe(success -> System.out.println("Webhook delivered"),
                        error -> System.out.println("Webhook failed: " + error.getMessage()));
    }
}
