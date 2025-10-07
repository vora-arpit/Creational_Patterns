package com.pizzaBuilder;

public class PizzaDemo {
    public static void run() {
        System.out.println("\n---------- Pizza Builder Demonstration ----------");

        PizzaDirector director = new PizzaDirector();

        Pizza hutLarge = director.createPizza(new PizzaHutBuilder(), "Large", "Pepperoni", "Mushrooms", "Bacon");
        Pizza hutSmall = director.createPizza(new PizzaHutBuilder(), "Small", "Chicken", "Extra Cheese");

        Pizza caesarsMedium = director.createPizza(new LittleCaesarsBuilder(), "Medium",
                "Pepperoni", "Sausage", "Onions", "Spinach", "Olives", "Pesto", "Bacon", "Mushrooms");
        Pizza caesarsSmall = director.createPizza(new LittleCaesarsBuilder(), "Small",
                "Beef", "Peppers", "Tomato and Basil", "Ham", "Extra Cheese", "Olives");

        Pizza dominosSmall = director.createPizza(new DominosBuilder(), "Small", "Pepperoni");
        Pizza dominosLarge = director.createPizza(new DominosBuilder(), "Large", "Ham", "Pineapple", "Bacon");

        System.out.println("\nNow preparing pizzas...\n");

        hutLarge.eat();
        hutSmall.eat();
        caesarsMedium.eat();
        caesarsSmall.eat();
        dominosSmall.eat();
        dominosLarge.eat();

        System.out.println("\n---------- End of Pizza Builder Demo ----------");
    }
}
