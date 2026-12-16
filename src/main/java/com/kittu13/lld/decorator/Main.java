package com.kittu13.lld.decorator;

public class Main {


    public static void main(String[] args) {
        BasePizza pizza = new Cheese( new VegPizza());
        System.out.println(pizza.getCost());

    }
}
