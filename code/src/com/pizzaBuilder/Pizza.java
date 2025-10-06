package com.pizzaBuilder;

import java.util.List;

public class Pizza {
    private final String chainName;
    private final String size;
    private final List<String> toppings;

    public Pizza(String chainName, String size, List<String> toppings) {
        this.chainName = chainName;
        this.size = size;
        this.toppings = toppings;
    }

    public void eat() {
        System.out.println("\n" + chainName + " Pizza");
        System.out.println(" Size: " + size);
        System.out.println(" Toppings: " + toppings);
    }
}
