package com.kittu13.lld.observer_dp;

public class Main {
    public static void main(String[] args) {

        Mychannel channel = new Mychannel("BB");
        Subscriber sub1 = new Subscriber(channel, "kittu");
        Subscriber sub2 = new Subscriber(channel, "chandu");
        Subscriber sub3 = new Subscriber(channel, "reddy");
        channel.addSubsriber(sub1);
        channel.addSubsriber(sub2);
        channel.addSubsriber(sub3);
        channel.addVideo();

    }
}
