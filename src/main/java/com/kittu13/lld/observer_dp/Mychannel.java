package com.kittu13.lld.observer_dp;

import java.util.ArrayList;
import java.util.List;

public class Mychannel {
    List<Subscriber> subsList = new ArrayList<>();
    String name;

    Mychannel(String name){
        this.name = name;
    }

    public void addSubsriber(Subscriber s){
        subsList.add(s);
    }

    public void removeSubscriber(){}


    public void notifySub(){
        for(Subscriber sub: subsList){
            sub.getNotified();
        }
    }

    public void addVideo(){
        notifySub();
    }
}