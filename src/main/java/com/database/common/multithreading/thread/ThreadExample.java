package com.database.common.multithreading.thread;

public class ThreadExample extends Thread {

    @Override
    public  void run() {
        try {
            Thread.sleep(3000); //stops 3 seconds
//            System.out.println(reportName+ "Transaction report generated successfully");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); //running thread lai stop garna use hunxa ,shutdown,cancelled
            System.out.println("Transaction report generation interrupted");
        }
    }
}
