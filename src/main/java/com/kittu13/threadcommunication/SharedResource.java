package com.kittu13.threadcommunication;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

    private Queue<Integer> buffer;
    private Integer bufferSize;

    SharedResource(int size){
        this.bufferSize = size;
        this.buffer = new LinkedList<>();
    }

    public synchronized void produce(Integer item){
        while(bufferSize == buffer.size()){
            try {
                wait();
                System.out.println("producer waiting");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        buffer.add(item);
        System.out.println("added item " + item);
        notify();
    }

    public synchronized int consume(){
        while(buffer.isEmpty()){
            try {
                wait();
                System.out.println("consumer waiting");
            } catch (InterruptedException e) {
                    throw new RuntimeException(e);
            }
        }
        int item = buffer.poll();
        System.out.println("consumed item " + item);
        notify();
        return item;
    }
}
