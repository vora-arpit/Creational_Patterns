package com.pizzaBuilder;

public class PizzaHutBuilder extends PizzaBuilder {
    @Override
    public Pizza build() {
        return new Pizza("Pizza Hut", size, toppings);
    }
}
