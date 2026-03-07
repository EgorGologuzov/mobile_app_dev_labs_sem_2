package com.example.mobile_app_dev_labs_sem_2;

import androidx.annotation.Nullable;
import androidx.transition.Visibility;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DataSource {

    List<ModelRecipe> recipes = Arrays.asList(
            new ModelRecipe(
                    "ru",
                    "Борщ",
                    "обед",
                    "русская",
                    new String[]{"свекла", "капуста", "картофель", "морковь", "лук", "мясо", "томатная паста", "сметана"},
                    new String[]{
                            "Сварить мясной бульон",
                            "Нарезать и обжарить овощи",
                            "Добавить овощи в бульон",
                            "Варить 30 минут",
                            "Добавить специи и зелень",
                            "Подавать со сметаной"
                    },
                    R.raw.borscht_ru,
                    new ModelTimer[] {
                            new ModelTimer("Сварить мясной бульон", 3_600_000, R.raw.timer_1),
                            new ModelTimer("Варить 30 минут", 1_800_000, R.raw.timer_2)
                    }
            ),
            new ModelRecipe(
                    "ru",
                    "Омлет",
                    "завтрак",
                    "французская",
                    new String[]{"яйца", "молоко", "соль", "перец", "сливочное масло"},
                    new String[]{
                            "Взбить яйца с молоком",
                            "Посолить и поперчить",
                            "Разогреть сковороду с маслом",
                            "Вылить смесь на сковороду",
                            "Жарить до готовности",
                            "Подавать горячим"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "ru",
                    "Паста Карбонара",
                    "обед",
                    "итальянская",
                    new String[]{"спагетти", "яйца", "бекон", "пармезан", "сливки", "чеснок", "перец"},
                    new String[]{
                            "Сварить спагетти до состояния аль денте",
                            "Обжарить бекон с чесноком",
                            "Смешать яйца с тертым сыром",
                            "Соединить горячие спагетти с беконом",
                            "Добавить яичную смесь и быстро перемешать",
                            "Подавать с перцем и сыром"
                    },
                    null,
                    new ModelTimer[] {
                            new ModelTimer("Сварить спагетти до состояния аль денте", 600_000, R.raw.timer_3)
                    }
            ),
            new ModelRecipe(
                    "ru",
                    "Греческий салат",
                    "ужин",
                    "греческая",
                    new String[]{"помидоры", "огурцы", "перец", "лук", "маслины", "сыр фета", "оливковое масло", "орегано"},
                    new String[]{
                            "Нарезать овощи крупными кусками",
                            "Добавить маслины",
                            "Выложить сверху сыр фета",
                            "Полить оливковым маслом",
                            "Посыпать орегано",
                            "Подавать без перемешивания"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "ru",
                    "Блины",
                    "завтрак",
                    "русская",
                    new String[]{"мука", "молоко", "яйца", "сахар", "соль", "масло растительное"},
                    new String[]{
                            "Смешать яйца с сахаром и солью",
                            "Добавить молоко и муку",
                            "Влить растительное масло",
                            "Разогреть сковороду",
                            "Выпекать тонкие блинчики",
                            "Подавать со сметаной или вареньем"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "ru",
                    "Рыба по-французски",
                    "ужин",
                    "французская",
                    new String[]{"филе рыбы", "лук", "сыр", "майонез", "лимон", "соль", "перец"},
                    new String[]{
                            "Нарезать рыбу порционными кусками",
                            "Выложить на противень",
                            "Посолить и поперчить",
                            "Сбрызнуть лимонным соком",
                            "Посыпать луком и сыром",
                            "Запекать 25 минут при 180°C"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "en",
                    "Borscht",
                    "lunch",
                    "russian",
                    new String[]{"beetroot", "cabbage", "potatoes", "carrots", "onion", "meat", "tomato paste", "sour cream"},
                    new String[]{
                            "Cook meat broth",
                            "Chop and sauté vegetables",
                            "Add vegetables to broth",
                            "Cook for 30 minutes",
                            "Add spices and herbs",
                            "Serve with sour cream"
                    },
                    R.raw.borscht_en,
                    new ModelTimer[] {
                            new ModelTimer("Cook meat broth", 3_600_000, R.raw.timer_1),
                            new ModelTimer("Cook for 30 minutes", 1_800_000, R.raw.timer_2)
                    }
            ),
            new ModelRecipe(
                    "en",
                    "Omelette",
                    "breakfast",
                    "french",
                    new String[]{"eggs", "milk", "salt", "pepper", "butter"},
                    new String[]{
                            "Beat eggs with milk",
                            "Add salt and pepper",
                            "Heat pan with butter",
                            "Pour mixture into pan",
                            "Cook until done",
                            "Serve hot"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "en",
                    "Pasta Carbonara",
                    "lunch",
                    "italian",
                    new String[]{"spaghetti", "eggs", "bacon", "parmesan", "cream", "garlic", "pepper"},
                    new String[]{
                            "Cook spaghetti al dente",
                            "Fry bacon with garlic",
                            "Mix eggs with grated cheese",
                            "Combine hot spaghetti with bacon",
                            "Add egg mixture and mix quickly",
                            "Serve with pepper and cheese"
                    },
                    null,
                    new ModelTimer[] {
                            new ModelTimer("Cook spaghetti al dente", 600_000, R.raw.timer_3)
                    }
            ),
            new ModelRecipe(
                    "en",
                    "Greek Salad",
                    "dinner",
                    "greek",
                    new String[]{"tomatoes", "cucumbers", "pepper", "onion", "olives", "feta cheese", "olive oil", "oregano"},
                    new String[]{
                            "Cut vegetables into large pieces",
                            "Add olives",
                            "Top with feta cheese",
                            "Drizzle with olive oil",
                            "Sprinkle with oregano",
                            "Serve without mixing"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "en",
                    "Pancakes",
                    "breakfast",
                    "russian",
                    new String[]{"flour", "milk", "eggs", "sugar", "salt", "vegetable oil"},
                    new String[]{
                            "Mix eggs with sugar and salt",
                            "Add milk and flour",
                            "Pour in vegetable oil",
                            "Heat the pan",
                            "Bake thin pancakes",
                            "Serve with sour cream or jam"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "en",
                    "Fish French Style",
                    "dinner",
                    "french",
                    new String[]{"fish fillet", "onion", "cheese", "mayonnaise", "lemon", "salt", "pepper"},
                    new String[]{
                            "Cut fish into portions",
                            "Place on baking sheet",
                            "Season with salt and pepper",
                            "Sprinkle with lemon juice",
                            "Top with onion and cheese",
                            "Bake for 25 minutes at 180°C"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "fr",
                    "Bortsch",
                    "dîner",
                    "russe",
                    new String[]{"betterave", "chou", "pommes de terre", "carottes", "oignon", "viande", "concentré de tomate", "crème aigre"},
                    new String[]{
                            "Préparer le bouillon de viande",
                            "Couper et faire sauter les légumes",
                            "Ajouter les légumes au bouillon",
                            "Cuire 30 minutes",
                            "Ajouter les épices et herbes",
                            "Servir avec de la crème aigre"
                    },
                    R.raw.borscht_fr,
                    new ModelTimer[] {
                            new ModelTimer("Préparer le bouillon de viande", 3_600_000, R.raw.timer_1),
                            new ModelTimer("Cuire 30 minutes", 1_800_000,R.raw.timer_2)
                    }
            ),
            new ModelRecipe(
                    "fr",
                    "Omelette",
                    "déjeuner",
                    "française",
                    new String[]{"œufs", "lait", "sel", "poivre", "beurre"},
                    new String[]{
                            "Battre les œufs avec le lait",
                            "Saler et poivrer",
                            "Chauffer la poêle avec du beurre",
                            "Verser le mélange dans la poêle",
                            "Cuire jusqu'à ce qu'elle soit prête",
                            "Servir chaud"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "fr",
                    "Pâtes Carbonara",
                    "dîner",
                    "italienne",
                    new String[]{"spaghetti", "œufs", "lardons", "parmesan", "crème", "ail", "poivre"},
                    new String[]{
                            "Cuire les spaghetti al dente",
                            "Faire revenir les lardons avec l'ail",
                            "Mélanger les œufs avec le fromage râpé",
                            "Combiner les pâtes chaudes avec les lardons",
                            "Ajouter le mélange d'œufs et mélanger rapidement",
                            "Servir avec du poivre et du fromage"
                    },
                    null,
                    new ModelTimer[] {
                            new ModelTimer("Cuire les spaghetti al dente", 600_000, R.raw.timer_3)
                    }
            ),
            new ModelRecipe(
                    "fr",
                    "Salade Grecque",
                    "dîner",
                    "grecque",
                    new String[]{"tomates", "concombres", "poivron", "oignon", "olives", "feta", "huile d'olive", "origan"},
                    new String[]{
                            "Couper les légumes en gros morceaux",
                            "Ajouter les olives",
                            "Disposer le fromage feta dessus",
                            "Arroser d'huile d'olive",
                            "Saupoudrer d'origan",
                            "Servir sans mélanger"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "fr",
                    "Crêpes",
                    "déjeuner",
                    "russe",
                    new String[]{"farine", "lait", "œufs", "sucre", "sel", "huile végétale"},
                    new String[]{
                            "Mélanger les œufs avec le sucre et le sel",
                            "Ajouter le lait et la farine",
                            "Verser l'huile végétale",
                            "Chauffer la poêle",
                            "Cuire les crêpes fines",
                            "Servir avec de la crème aigre ou de la confiture"
                    },
                    null,
                    null
            ),
            new ModelRecipe(
                    "fr",
                    "Poisson à la Française",
                    "dîner",
                    "française",
                    new String[]{"filet de poisson", "oignon", "fromage", "mayonnaise", "citron", "sel", "poivre"},
                    new String[]{
                            "Couper le poisson en portions",
                            "Disposer sur une plaque",
                            "Saler et poivrer",
                            "Arroser de jus de citron",
                            "Garnir d'oignon et de fromage",
                            "Cuire 25 minutes à 180°C"
                    },
                    null,
                    null
            )
    );

    public List<ModelRecipe> getRecipes(String languageCode, @Nullable String dishType, @Nullable String cuisine) {
        Stream<ModelRecipe> result = recipes.stream()
                .filter(r -> Objects.equals(r.languageCode, languageCode));

        if (dishType != null) {
            result = result.filter(r -> Objects.equals(r.dishType, dishType));
        }

        if (cuisine != null) {
            result = result.filter(r -> Objects.equals(r.cuisine, cuisine));
        }

        return result.collect(Collectors.toList());
    }

    public List<String> getDishTypes(String languageCode) {
        return recipes.stream()
                .filter(r -> Objects.equals(r.languageCode, languageCode))
                .map(r -> r.dishType)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getCuisines(String languageCode) {
        return recipes.stream()
                .filter(r -> Objects.equals(r.languageCode, languageCode))
                .map(r -> r.cuisine)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getLanguageCodes() {
        return recipes.stream()
                .map(r -> r.languageCode)
                .distinct()
                .collect(Collectors.toList());
    }
}
