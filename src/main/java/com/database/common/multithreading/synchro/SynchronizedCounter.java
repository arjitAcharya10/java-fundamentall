package com.database.common.multithreading.synchro;

public class SynchronizedCounter {

    int count = 0;

    synchronized void increment() { // synchorized ensures only one thread execute at a multithread environment lock
        count++;
    }
}
