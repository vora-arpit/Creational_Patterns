package com.pizzaBuilder;

import java.util.ArrayList;
import java.util.List;

public abstract class PizzaBuilder {
    protected String size;
    protected List<String> toppings = new ArrayList<>();

    public PizzaBuilder setSize(String size) {
        this.size = size;
        return this;
    }

    public PizzaBuilder addTopping(String topping) {
        toppings.add(topping);
        return this;
    }

    public abstract Pizza build();
}
