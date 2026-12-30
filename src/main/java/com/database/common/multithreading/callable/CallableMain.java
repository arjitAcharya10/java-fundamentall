package com.database.common.multithreading.callable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


public class CallableMain {
    public static void main(String[] args) throws Exception {
        ExecutorService executorService = Executors.newFixedThreadPool(1);
        CallableExample callableExample = new CallableExample(); // have return result
        Future<Integer> result = executorService.submit(callableExample); // hold result of a task
        System.out.println(result.get());
    }
}
