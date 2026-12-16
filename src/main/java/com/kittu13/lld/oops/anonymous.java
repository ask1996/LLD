package com.kittu13.lld.oops;

public class anonymous {
    Polygon p1 = () -> System.out.println("its ananomyos object");
}

interface Polygon{
    public void draw();
}