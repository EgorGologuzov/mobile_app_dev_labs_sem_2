package com.example.mobile_app_dev_labs_sem_2;

public class ModelRecipe {
    public String languageCode;
    public String dishName;
    public String dishType;
    public String cuisine;
    public String[] ingredients;
    public String[] cookingSteps;
    public Integer videoRes;

    public ModelRecipe(
            String languageCode,
            String dishName,
            String dishType,
            String cuisine,
            String[] ingredients,
            String[] cookingSteps,
            Integer videoRes
    ) {
        this.languageCode = languageCode;
        this.dishName = dishName;
        this.dishType = dishType;
        this.cuisine = cuisine;
        this.ingredients = ingredients;
        this.cookingSteps = cookingSteps;
        this.videoRes = videoRes;
    }
}
