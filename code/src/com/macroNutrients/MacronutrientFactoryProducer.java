package com.macroNutrients;

public class MacronutrientFactoryProducer {
    private static MacronutrientFactoryProducer instance;

    private MacronutrientFactoryProducer() {}

    public static MacronutrientFactoryProducer getInstance() {
        if (instance == null) {
            instance = new MacronutrientFactoryProducer();
        }
        return instance;
    }

    public MacronutrientAbstractFactory getFactory() {
        return MacronutrientAbstractFactory.getInstance();
    }
}
