package com.macroNutrients;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FatsFactory {
    private static FatsFactory instance;

    private FatsFactory() {}

    public static FatsFactory getInstance() {
        if (instance == null) {
            instance = new FatsFactory();
        }
        return instance;
    }

    public Macronutrient createFat(String dietPlan) {
        List<String> fats = new ArrayList<>();
        fats.add("Avocado");
        fats.add("Sour cream");
        fats.add("Tuna");
        fats.add("Peanuts");

        switch (dietPlan.toLowerCase()) {
            case "paleo":
                fats.remove("Sour cream");
                break;
            case "vegan":
                fats.remove("Sour cream");
                fats.remove("Tuna");
                break;
            case "nut allergy":
                fats.remove("Peanuts");
                break;
            default:
                break;
        }

        return new Macronutrient(randomPick(fats));
    }

    private String randomPick(List<String> list) {
        return list.get(new Random().nextInt(list.size()));
    }
}
