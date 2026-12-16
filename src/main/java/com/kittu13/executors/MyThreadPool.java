package com.kittu13.executors;

import java.util.concurrent.*;

public class MyThreadPool {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2,4,10, TimeUnit.MINUTES ,
                new ArrayBlockingQueue<>(3), Executors.defaultThreadFactory(), new ThreadPoolExecutor.DiscardOldestPolicy());

//        for (int i =0;i<6;i++){
//            executor.submit(() -> {
//                try {
//                    Thread.sleep(4000);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//                System.out.println("current thread is " + Thread.currentThread().getName());
//            });
//
//        }
       Future<?> f =  executor.submit(() -> "done process");
       System.out.println(f.isDone());
       executor.shutdown();
    }

}
