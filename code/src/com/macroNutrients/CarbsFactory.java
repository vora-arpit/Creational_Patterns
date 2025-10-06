package com.macroNutrients;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CarbsFactory {
    private static CarbsFactory instance;

    private CarbsFactory() {}

    public static CarbsFactory getInstance() {
        if (instance == null) {
            instance = new CarbsFactory();
        }
        return instance;
    }

    public Macronutrient createCarb(String dietPlan) {
        List<String> carbs = new ArrayList<>();
        carbs.add("Cheese");
        carbs.add("Bread");
        carbs.add("Lentils");
        carbs.add("Pistachio");

        switch (dietPlan.toLowerCase()) {
            case "paleo":
                carbs.remove("Cheese");
                carbs.remove("Bread");
                carbs.remove("Lentils");
                break;
            case "vegan":
                carbs.remove("Cheese");
                break;
            case "nut allergy":
                carbs.remove("Pistachio");
                break;
            default:
                break;
        }

        return new Macronutrient(randomPick(carbs));
    }

    private String randomPick(List<String> list) {
        return list.get(new Random().nextInt(list.size()));
    }
}
