package com.database.common.multithreading.completableFuture;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureMain {
        public static void main(String[] args) {
            CompletableFuture<String> customer = CompletableFuture.supplyAsync(() -> {
                        System.out.println("Saving customer...");
                        return "Arjit";
                    });
            customer.thenAccept(name -> {
                System.out.println("Customer registered: " + name);
                System.out.println("Sending welcome email to " + name);
            });
            System.out.println("Main thread continues...");
        }
}

