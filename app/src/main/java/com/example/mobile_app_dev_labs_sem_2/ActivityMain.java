package com.example.mobile_app_dev_labs_sem_2;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ActivityMain extends AppCompatActivity {

    private static String languageCode = null;
    private static String dishType = null;
    private static String cuisine = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();
    }

    private void init() {
        MaterialButton buttonDishCuisine = findViewById(R.id.buttonDishCuisine);
        MaterialButton buttonDishType = findViewById(R.id.buttonDishType);
        MaterialButton buttonLanguage = findViewById(R.id.buttonLanguage);
        LinearLayout dishCardContainer = findViewById(R.id.dishCardContainer);
        TextView textNoItems = findViewById(R.id.textNoItems);

        DataSource dataSource = new DataSource();
        ManagerOfSettings managerOfSettings = new ManagerOfSettings(this);

        ActivityMain.languageCode = managerOfSettings.getSavedLanguageCode();

        Supplier<String> getCurrentLanguageCode = () -> {
            return ActivityMain.languageCode == null ? managerOfSettings.getCurrentLanguageCode() : ActivityMain.languageCode;
        };

        Runnable resetActivity = () -> {
            ActivityMain.languageCode = managerOfSettings.getSavedLanguageCode();
            ActivityMain.cuisine = null;
            ActivityMain.dishType = null;
            ActivityMain.this.recreate();
        };

        Runnable refresh = () -> {
            dishCardContainer.removeAllViews();

            List<ModelRecipe> recipes = dataSource.getRecipes(getCurrentLanguageCode.get(), ActivityMain.dishType, ActivityMain.cuisine);

            if (recipes == null || recipes.isEmpty()) {
                dishCardContainer.addView(textNoItems);
                return;
            }

            for (ModelRecipe recipe : recipes) {
                View dishCard = LayoutInflater
                        .from(dishCardContainer.getContext())
                        .inflate(R.layout.dish_card, null);

                TextView textDishName = dishCard.findViewById(R.id.textDishName);
                TextView textDishCuisine = dishCard.findViewById(R.id.textDishCuisine);
                TextView textDishType = dishCard.findViewById(R.id.textDishType);
                TextView textIngredients = dishCard.findViewById(R.id.textIngredients);
                TextView textCookingSteps = dishCard.findViewById(R.id.textCookingSteps);

                String ingredients = String.join(", ", recipe.ingredients);

                StringBuilder cookingSteps = new StringBuilder();
                for (int i = 0; i < recipe.cookingSteps.length; i++) {
                    if (i != 0) cookingSteps.append("\n");
                    cookingSteps.append(i + 1).append(". ").append(recipe.cookingSteps[i]);
                }

                textDishName.setText(recipe.dishName);
                textDishCuisine.setText(recipe.cuisine);
                textDishType.setText(recipe.dishType);
                textIngredients.setText(ingredients);
                textCookingSteps.setText(cookingSteps);

                dishCardContainer.addView(dishCard);
            }
        };

        Runnable onButtonDishCuisineClick = () -> {
            List<String> cuisines = dataSource.getCuisines(getCurrentLanguageCode.get());
            String anyOption = getString(R.string.dialog_variant_any_option);
            cuisines.addFirst(anyOption);
            showChooseOneDialog(
                    R.string.dialog_title_cuisine,
                    cuisines.toArray(new String[0]),
                    ActivityMain.cuisine == null ? 0 : cuisines.indexOf(ActivityMain.cuisine),
                    selectedIndex -> {
                        String selectedOption = cuisines.get(selectedIndex);
                        ActivityMain.cuisine = Objects.equals(selectedOption, anyOption) ? null : selectedOption;
                        refresh.run();
                    }
            );
        };

        Runnable onButtonDishTypeClick = () -> {
            List<String> dishTypes = dataSource.getDishTypes(getCurrentLanguageCode.get());
            String anyOption = getString(R.string.dialog_variant_any_option);
            dishTypes.addFirst(anyOption);
            showChooseOneDialog(
                    R.string.dialog_title_dish_type,
                    dishTypes.toArray(new String[0]),
                    ActivityMain.dishType == null ? 0 : dishTypes.indexOf(ActivityMain.dishType),
                    selectedIndex -> {
                        String selectedOption = dishTypes.get(selectedIndex);
                        ActivityMain.dishType = Objects.equals(selectedOption, anyOption) ? null : selectedOption;
                        refresh.run();
                    }
            );
        };

        Runnable onButtonLanguageClick = () -> {
            List<String> languageCodes = dataSource.getLanguageCodes();
            String systemOption = getString(R.string.dialog_variant_as_in_system);
            languageCodes.addFirst(systemOption);
            showChooseOneDialog(
                    R.string.dialog_title_language,
                    languageCodes.toArray(new String[0]),
                    ActivityMain.languageCode == null ? 0 : languageCodes.indexOf(ActivityMain.languageCode),
                    selectedIndex -> {
                        String selectedOption = languageCodes.get(selectedIndex);
                        ActivityMain.languageCode = Objects.equals(selectedOption, systemOption) ? null : selectedOption;
                        managerOfSettings.setSavedLanguageCode(ActivityMain.languageCode);
                        resetActivity.run();
                    }
            );
        };

        buttonDishCuisine.setOnClickListener(btn -> onButtonDishCuisineClick.run());
        buttonDishType.setOnClickListener(btn -> onButtonDishTypeClick.run());
        buttonLanguage.setOnClickListener(btn -> onButtonLanguageClick.run());

        refresh.run();
    }

    private void showChooseOneDialog(@StringRes int title, String[] variants, int selectedIndex, Consumer<Integer> onChosen) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title)
                .setSingleChoiceItems(variants, selectedIndex, (dialog, which) -> {
                    dialog.dismiss();
                    if (onChosen != null) {
                        onChosen.accept(which);
                    }
                })
                .create()
                .show();
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        ManagerOfSettings managerOfSettings = new ManagerOfSettings(newBase);
        super.attachBaseContext(managerOfSettings.createContextBySavedLanguageCode());
    }
}
