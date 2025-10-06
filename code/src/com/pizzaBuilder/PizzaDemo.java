package com.pizzaBuilder;

public class PizzaDemo {
    public static void run() {
        System.out.println("\n===== PIZZA BUILDER DEMO =====");
        PizzaDirector director = new PizzaDirector();

        // Pizza Hut
        Pizza hutLarge = director.createPizza(new PizzaHutBuilder(), "Large", "Pepperoni", "Mushrooms", "Bacon");
        Pizza hutSmall = director.createPizza(new PizzaHutBuilder(), "Small", "Chicken", "Extra Cheese");

        // Little Caesars
        Pizza caesarsMedium = director.createPizza(new LittleCaesarsBuilder(), "Medium",
                "Pepperoni", "Sausage", "Onions", "Spinach", "Olives", "Pesto", "Bacon", "Mushrooms");
        Pizza caesarsSmall = director.createPizza(new LittleCaesarsBuilder(), "Small",
                "Beef", "Peppers", "Tomato and Basil", "Ham", "Extra Cheese", "Olives");

        // Dominos
        Pizza dominosSmall = director.createPizza(new DominosBuilder(), "Small", "Pepperoni");
        Pizza dominosLarge = director.createPizza(new DominosBuilder(), "Large", "Ham", "Pineapple", "Bacon");

        // Eat all pizzas
        hutLarge.eat();
        hutSmall.eat();
        caesarsMedium.eat();
        caesarsSmall.eat();
        dominosSmall.eat();
        dominosLarge.eat();
    }
}
