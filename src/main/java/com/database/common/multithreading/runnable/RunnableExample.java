package com.database.common.multithreading.runnable;

public class RunnableExample implements Runnable {

    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " started");
            Thread.sleep(3000);
            System.out.println(Thread.currentThread().getName() + " ");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Transaction report generation interrupted");
        }
    }
}

