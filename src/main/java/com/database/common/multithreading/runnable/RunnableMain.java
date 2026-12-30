package com.database.common.multithreading.runnable;

public class RunnableMain {
    public static void main(String[] args) throws InterruptedException {
        RunnableExample task = new RunnableExample();
        Thread t1 = new Thread(task, "Thread1");
        System.out.println(t1.getState()); // NEW STATE: Created but not executed
        t1.start(); // Starts a new thread
        System.out.println(t1.getName() + " state: " + t1.getState()); // Usually RUNNABLE
        Thread.sleep(1000);
        System.out.println(t1.getName() + " state: " + t1.getState()); // TIMED_WAITING: Thread is sleeping
        t1.join(); // Main thread waits until t1 completes
        System.out.println(t1.getName() + " state: " + t1.getState()); // TERMINATED: Thread execution completed
    }
}
