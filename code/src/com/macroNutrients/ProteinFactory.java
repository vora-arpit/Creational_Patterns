package com.macroNutrients;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ProteinFactory {
    private static ProteinFactory instance;

    private ProteinFactory() {}

    public static ProteinFactory getInstance() {
        if (instance == null) {
            instance = new ProteinFactory();
        }
        return instance;
    }

    public Macronutrient createProtein(String dietPlan) {
        List<String> proteins = new ArrayList<>();
        proteins.add("Fish");
        proteins.add("Chicken");
        proteins.add("Beef");
        proteins.add("Tofu");

        switch (dietPlan.toLowerCase()) {
            case "paleo":
                proteins.remove("Tofu");
                break;
            case "vegan":
                proteins.remove("Fish");
                proteins.remove("Chicken");
                proteins.remove("Beef");
                break;
            default:
                break;
        }

        return new Macronutrient(randomPick(proteins));
    }

    private String randomPick(List<String> list) {
        return list.get(new Random().nextInt(list.size()));
    }
}
