package com.example.mobile_app_dev_labs_sem_2;

public class ModelRecipe {
    public final String languageCode;
    public final String dishName;
    public final String dishType;
    public final String cuisine;
    public final String[] ingredients;
    public final String[] cookingSteps;
    public final Integer videoRes;
    public final ModelTimer[] timers;

    public ModelRecipe(
            String languageCode,
            String dishName,
            String dishType,
            String cuisine,
            String[] ingredients,
            String[] cookingSteps,
            Integer videoRes,
            ModelTimer[] timers
    ) {
        this.languageCode = languageCode;
        this.dishName = dishName;
        this.dishType = dishType;
        this.cuisine = cuisine;
        this.ingredients = ingredients;
        this.cookingSteps = cookingSteps;
        this.videoRes = videoRes;
        this.timers = timers;
    }
}
