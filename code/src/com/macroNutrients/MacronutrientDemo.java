package com.macroNutrients;

public class MacronutrientDemo {
    public static void run() {
        System.out.println("\n===== MACRONUTRIENT MEAL GENERATOR =====");

        MacronutrientFactoryProducer producer = MacronutrientFactoryProducer.getInstance();
        MacronutrientAbstractFactory factory = producer.getFactory();

        Customer[] customers = {
                new Customer("Alice", "No Restriction"),
                new Customer("Bob", "Paleo"),
                new Customer("Charlie", "Vegan"),
                new Customer("Diana", "Nut Allergy"),
                new Customer("Ethan", "No Restriction"),
                new Customer("Fiona", "Paleo")
        };

        for (Customer customer : customers) {
            Meal meal = new Meal(
                    factory.createCarb(customer.getDietPlan()),
                    factory.createProtein(customer.getDietPlan()),
                    factory.createFat(customer.getDietPlan())
            );
            meal.showMeal(customer.getName(), customer.getDietPlan());
        }
    }
}
