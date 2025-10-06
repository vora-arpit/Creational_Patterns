package com.pizzaBuilder;

public class PizzaDirector {

    public Pizza createPizza(PizzaBuilder builder, String size, String... toppings) {
        builder.setSize(size);
        for (String topping : toppings) {
            builder.addTopping(topping);
        }
        return builder.build();
    }
}
