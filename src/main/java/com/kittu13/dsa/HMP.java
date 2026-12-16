package com.kittu13.dsa;

import java.util.*;

public class HMP {
    public static void main(String[] args) {
        Map<Integer, String> mp = new HashMap<>();
        mp.put(9,"qwe");
        mp.put(1,"asd");
        mp.put(11,"pks");
        mp.put(4,"maa");
        mp.put(5,"dasa");
        Set<Map.Entry<Integer, String>> es = mp.entrySet();
        for(Map.Entry<Integer, String> s: es){
            s.getKey();
        }
        mp.entrySet().stream().sorted((e1,e2) -> e2.getKey() - e1.getKey()).map(e -> e.getKey()).
                forEach(System.out::println);
        mp.entrySet().stream().sorted(Map.Entry.comparingByValue()).map(e -> e.getValue()).
                forEach(System.out::println);


    }
}
