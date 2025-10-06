package com.macroNutrients;

public class MacronutrientAbstractFactory {
    private static MacronutrientAbstractFactory instance;

    private MacronutrientAbstractFactory() {}

    public static MacronutrientAbstractFactory getInstance() {
        if (instance == null) {
            instance = new MacronutrientAbstractFactory();
        }
        return instance;
    }

    public Macronutrient createCarb(String dietPlan) {
        return CarbsFactory.getInstance().createCarb(dietPlan);
    }

    public Macronutrient createProtein(String dietPlan) {
        return ProteinFactory.getInstance().createProtein(dietPlan);
    }

    public Macronutrient createFat(String dietPlan) {
        return FatsFactory.getInstance().createFat(dietPlan);
    }
}
