package com.pizzaBuilder;

public class DominosBuilder extends PizzaBuilder {
    @Override
    public Pizza build() {
        return new Pizza("Dominos", size, toppings);
    }
}
