package com.kittu13.concurency;

public class MonitoringThread {

    public synchronized void task1(){
        System.out.println("task1 started");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("task1 finished");
    }

    public void task2(){
        System.out.println("task2 started");
        synchronized (this){
            System.out.println("task2 inside sync");
        }
    }

    public void task3(){
        System.out.println("task3 started");
    }
}
