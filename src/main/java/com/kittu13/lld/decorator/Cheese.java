package com.kittu13.lld.decorator;

public class Cheese implements PizzaDecorator{

    BasePizza pizza;

    Cheese(BasePizza pizza){
        this.pizza = pizza;
    }
    public int getCost(){
     return 20 + pizza.getCost();
    }
}
