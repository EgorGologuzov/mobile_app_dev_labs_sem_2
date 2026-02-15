package com.example.mobile_app_dev_labs_sem_2;

public class ModelRecipe {
    public String languageCode;
    public String dishName;
    public String dishType;
    public String cuisine;
    public String[] ingredients;
    public String[] cookingSteps;

    public ModelRecipe(
            String languageCode,
            String dishName,
            String dishType,
            String cuisine,
            String[] ingredients,
            String[] cookingSteps
    ) {
        this.languageCode = languageCode;
        this.dishName = dishName;
        this.dishType = dishType;
        this.cuisine = cuisine;
        this.ingredients = ingredients;
        this.cookingSteps = cookingSteps;
    }
}
