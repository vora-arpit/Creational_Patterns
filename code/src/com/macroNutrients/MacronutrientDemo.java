package com.macroNutrients;

public class MacronutrientDemo {

    public static void run() {
        System.out.println("\n-------------------- Macronutrient Meal Generator --------------------");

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

        System.out.println("\nCreating meals based on customer diet plans...\n");

        for (Customer customer : customers) {
            Meal meal = new Meal(
                    factory.createCarb(customer.getDietPlan()),
                    factory.createProtein(customer.getDietPlan()),
                    factory.createFat(customer.getDietPlan())
            );

            System.out.println("Customer Name: " + customer.getName());
            System.out.println("Diet Plan: " + customer.getDietPlan());
            System.out.println("Generated Meal:");
            meal.showMeal(customer.getName(), customer.getDietPlan());
            System.out.println("------------------------------------------------------------");
        }

        System.out.println("\nMeal generation finished for all customers.");
    }
}
