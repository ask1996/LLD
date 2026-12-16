package com.kittu13.concurency;


class SharedObject{
    private int count;
    public void increment(){ count++;}
    public int getCount(){ return count;}
}
public class Atomic {
    public static void main(String[] args) throws InterruptedException {
        SharedObject s = new SharedObject();

        new Thread(()->{
            for (int i = 0; i < 200000; i++) {
                s.increment();
            }
            System.out.println("t1 completed");
        }).start();

        new Thread(()->{
            for (int j = 0; j < 2000000; j++) {
                s.increment();
            }
            System.out.println("t2 completed");
        }).start();
        Thread.sleep(10);
        System.out.println(s.getCount());
    }
}
