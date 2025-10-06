package com.pizzaBuilder;

public class LittleCaesarsBuilder extends PizzaBuilder {
    @Override
    public Pizza build() {
        return new Pizza("Little Caesars", size, toppings);
    }
}
