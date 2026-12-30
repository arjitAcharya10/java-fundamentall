package com.database.common.multithreading.thread;

public class ThreadMain {
    public static void main(String[] args) throws InterruptedException {
        ThreadExample t1 = new ThreadExample();
//        TransactionReportThread t2 = new TransactionReportThread();
//        TransactionReportThread t3 = new TransactionReportThread();
       System.out.println(t1.getState()); //NEW STATE CREATE BUT NOT EXCUTE
          t1.start();
        System.out.println(t1.getName() + "state: " + t1.getState());// start after RUNNING STATE
//        t2.start(); //create a new thread
//        t3.start();//parallel processing
        Thread.sleep(1000);
        System.out.println(t1.getState()); //WAITING STATE
        t1.join(); //main thread execution one thread complete the process
        System.out.println(t1.getState()); // t1 complete then TERMINATE STATE
        t1.start(); // after terimanted IllegalThreadStateException
    }
}
