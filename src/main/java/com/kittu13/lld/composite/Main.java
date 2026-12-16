package com.kittu13.lld.composite;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<FIleSystem> fl = new ArrayList<>();
        fl.add(new FIleType("pp"));
        fl.add(new Directory(List.of(new  FIleType("bb1")), "movies"));
        FIleSystem sys = new Directory(fl, "K");
        sys.ls();
    }
}
