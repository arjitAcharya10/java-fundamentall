package com.database.common.multithreading.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.*;

public class ExecutorMain {
    public static void main(String[] args) throws Exception {
        ExecutorService executorService = Executors.newFixedThreadPool(3); // manage the pool of service
        for (int i = 1; i <= 10; i++) {
            executorService.execute(() -> {
                System.out.println(" Thread 1 : " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        Future<Integer> invoice1 = executorService.submit(() -> { // which can hold the result of task
            System.out.println("Thread 2: " + Thread.currentThread().getName());
            return 40000;
        });

        Future<Integer> invoice2 = executorService.submit(() -> {
            System.out.println("Thread 2: " + Thread.currentThread().getName());
            return 40000;
        });

        Future<Integer> invoice3 = executorService.submit(() -> {
            System.out.println("Thread 2: " + Thread.currentThread().getName());
            return 40000;
        });


        System.out.println(invoice1.get()+invoice2.get()+invoice3.get()); //get() blocks the calling thread until the result is available.
        System.out.println(invoice1.isDone());
        executorService.shutdown();
    }
}
