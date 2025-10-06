package com.macroNutrients;

public class Meal {
    private final Macronutrient carb;
    private final Macronutrient protein;
    private final Macronutrient fat;

    public Meal(Macronutrient carb, Macronutrient protein, Macronutrient fat) {
        this.carb = carb;
        this.protein = protein;
        this.fat = fat;
    }

    public void showMeal(String customerName, String dietPlan) {
        System.out.println("\n🍽️ Customer: " + customerName + " (" + dietPlan + ")");
        System.out.println("   Carbs: " + carb.getName());
        System.out.println("   Protein: " + protein.getName());
        System.out.println("   Fats: " + fat.getName());
    }
}
