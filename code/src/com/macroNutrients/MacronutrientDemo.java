package com.macroNutrients;

public class MacronutrientDemo {
    public static void run() {
        System.out.println("\n===== MACRONUTRIENT MEAL GENERATOR =====");

        MacronutrientFactoryProducer producer = MacronutrientFactoryProducer.getInstance();
        MacronutrientAbstractFactory factory = producer.getFactory();

        Customer[] customers = {
                new Customer("Arpit", "No Restriction"),
                new Customer("Prit", "Paleo"),
                new Customer("Devansh", "Vegan"),
                new Customer("Helin", "Nut Allergy"),
                new Customer("Vansh", "No Restriction"),
                new Customer("Nima", "Paleo")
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
