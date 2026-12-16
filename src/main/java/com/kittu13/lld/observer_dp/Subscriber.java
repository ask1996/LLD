package com.kittu13.lld.observer_dp;

public class Subscriber {
    Mychannel channel;
    String name;

    Subscriber(Mychannel channel, String name){
        this.channel = channel;
        this.name = name;
    }

    public void getNotified(){
        System.out.println("notified " + this.name + " from " + channel.name);
    }
}
