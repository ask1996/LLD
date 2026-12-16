package com.kittu13.concurency;

import java.util.concurrent.CompletableFuture;

public class Cmain {
    public static void main(String[] args) {
//        MonitoringThread obj = new MonitoringThread();
//        Thread t1 = new Thread(() -> obj.task1());
//        Thread t2 = new Thread(() -> obj.task2());
//        Thread t3 = new Thread(() -> obj.task3());
//        t1.start();
//        t2.start();
//        t3.start();
        CompletableFuture.runAsync(()->{
        });
    }

    public static void heapSort(){

    }
}
