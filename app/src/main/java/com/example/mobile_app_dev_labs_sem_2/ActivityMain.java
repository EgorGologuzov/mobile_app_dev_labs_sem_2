package com.example.mobile_app_dev_labs_sem_2;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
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

    private static boolean isStartUp = true;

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
        MaterialButton buttonPlayPause = findViewById(R.id.buttonPlayPause);
        LinearLayout dishCardContainer = findViewById(R.id.dishCardContainer);
        TextView textNoItems = findViewById(R.id.textNoItems);
        TextView textMediaTitle = findViewById(R.id.textMediaTitle);

        DataSource dataSource = new DataSource();
        ManagerOfSettings managerOfSettings = new ManagerOfSettings(this);
        ManagerOfMedia managerOfMedia = new ManagerOfMedia(this);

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

        Consumer<ModelRecipe> playAudioForRecipe = recipe -> {
            if (recipe != null && recipe.videoRes != null) {
                managerOfMedia.loadMedia(recipe.videoRes, recipe.dishName);
            }
        };

        Consumer<ModelRecipe> playVideoForRecipe = recipe -> {
            if (recipe != null && recipe.videoRes != null) {
                Intent intent = new Intent(this, ActivityVideo.class);
                intent.putExtra(ActivityVideo.EXTRA_KEY_VIDEO_RES, recipe.videoRes);
                startActivity(intent);
            }
        };

        Consumer<ModelRecipe> addDishCard = recipe -> {
            View dishCard = LayoutInflater
                    .from(dishCardContainer.getContext())
                    .inflate(R.layout.dish_card, null);

            TextView textDishName = dishCard.findViewById(R.id.textDishName);
            TextView textDishCuisine = dishCard.findViewById(R.id.textDishCuisine);
            TextView textDishType = dishCard.findViewById(R.id.textDishType);
            TextView textIngredients = dishCard.findViewById(R.id.textIngredients);
            TextView textCookingSteps = dishCard.findViewById(R.id.textCookingSteps);
            LinearLayout textTimersHeader = dishCard.findViewById(R.id.textTimersHeader);
            LinearLayout timersContainer = dishCard.findViewById(R.id.timersContainer);
            MaterialButton buttonPlayVideo = dishCard.findViewById(R.id.buttonPlayVideo);
            MaterialButton buttonPlayAudio = dishCard.findViewById(R.id.buttonPlayAudio);

            Consumer<ModelTimer> addTimerCard = timer -> {
                View timerCard = LayoutInflater
                        .from(timersContainer.getContext())
                        .inflate(R.layout.timer_card, null);

                MaterialButton buttonTimerStartPause = timerCard.findViewById(R.id.buttonTimerStartPause);
                MaterialButton buttonTimerReset = timerCard.findViewById(R.id.buttonTimerReset);
                TextView textTimerHeader = timerCard.findViewById(R.id.textTimerHeader);
                TextView textTimerValue = timerCard.findViewById(R.id.textTimerValue);

                class TimerState {
                    public CountDownTimer timer = null;
                    public boolean isPaused = false;
                    public long millis = -1;
                }

                TimerState timerState = new TimerState();

                Consumer<Integer> setTimerValueColor = color -> {
                    if (color != null) {
                        textTimerValue.setTextColor(color);
                        return;
                    }

                    TypedValue typedValue = new TypedValue();
                    getTheme().resolveAttribute(android.R.attr.textColorPrimary, typedValue, true);
                    int defaultColor = typedValue.data;
                    textTimerValue.setTextColor(defaultColor);

                };

                Consumer<Long> setValue = millis -> {
                    long hour = (millis / 3_600_000) % 24;
                    long min = (millis / 60_000) % 60;
                    long sec = (millis / 1000) % 60;
                    textTimerValue.setText(getString(R.string.timer_card_time_value, hour, min, sec));
                    if (millis < 60_000) setTimerValueColor.accept(Color.RED);
                    else setTimerValueColor.accept(null);
                };

                Runnable startTimer = () -> {
                    if (timerState.timer != null) {
                        timerState.timer.cancel();
                        timerState.timer = null;
                    }

                    if (timerState.millis <= 0) {
                        timerState.millis = timer.millis;
                    }

                    timerState.isPaused = false;
                    buttonTimerStartPause.setIconResource(R.drawable.baseline_pause_24);
                    timerState.timer = new CountDownTimer(timerState.millis, 1000) {
                        @Override
                        public void onFinish() {
                            timerState.timer = null;
                            timerState.millis = 0;
                            buttonTimerStartPause.setIconResource(R.drawable.baseline_play_arrow_24);
                            setValue.accept(0L);
                            managerOfMedia.playSoundEffect(timer.finishSound);
                        }
                        @Override
                        public void onTick(long millisUntilFinished) {
                            setValue.accept(millisUntilFinished);
                            timerState.millis = millisUntilFinished;
                        }
                    }.start();
                };

                Runnable pauseTimer = () -> {
                    if (timerState.timer != null) {
                        timerState.timer.cancel();
                        timerState.timer = null;
                        timerState.isPaused = true;
                        buttonTimerStartPause.setIconResource(R.drawable.baseline_play_arrow_24);
                    }
                };

                Consumer<Long> resetTimer = millis -> {
                    if (timerState.timer != null) {
                        timerState.timer.cancel();
                        timerState.timer = null;
                    }

                    timerState.isPaused = false;
                    timerState.millis = millis;
                    buttonTimerStartPause.setIconResource(R.drawable.baseline_play_arrow_24);
                    setValue.accept(millis);
                };

                Runnable startPauseButtonClick = () -> {
                    if (timerState.timer == null || timerState.isPaused) {
                        startTimer.run();
                    } else {
                        pauseTimer.run();
                    }
                };

                Runnable valueTextClick = () -> {
                    showSetTimeDialog(millis -> {
                        if (millis == null) return;
                        resetTimer.accept(millis);
                    });
                };

                textTimerHeader.setText(timer.header);
                textTimerValue.setOnClickListener(v -> valueTextClick.run());
                buttonTimerStartPause.setOnClickListener(v -> startPauseButtonClick.run());
                buttonTimerReset.setOnClickListener(v -> resetTimer.accept(timer.millis));
                setValue.accept(timer.millis);

                timersContainer.addView(timerCard);
            };

            String ingredients = String.join(", ", recipe.ingredients);

            StringBuilder cookingSteps = new StringBuilder();
            for (int i = 0; i < recipe.cookingSteps.length; i++) {
                if (i != 0) cookingSteps.append("\n");
                cookingSteps.append(i + 1).append(". ").append(recipe.cookingSteps[i]);
            }

            int playButtonsVisibility = recipe.videoRes == null ? View.GONE : View.VISIBLE;
            int timersViewsVisibility = recipe.timers == null || recipe.timers.length == 0 ? View.GONE : View.VISIBLE;

            textDishName.setText(recipe.dishName);
            textDishCuisine.setText(recipe.cuisine);
            textDishType.setText(recipe.dishType);
            textIngredients.setText(ingredients);
            textCookingSteps.setText(cookingSteps);

            buttonPlayAudio.setVisibility(playButtonsVisibility);
            buttonPlayAudio.setOnClickListener(v -> playAudioForRecipe.accept(recipe));
            buttonPlayVideo.setVisibility(playButtonsVisibility);
            buttonPlayVideo.setOnClickListener(v -> playVideoForRecipe.accept(recipe));

            textTimersHeader.setVisibility(timersViewsVisibility);
            timersContainer.setVisibility(timersViewsVisibility);

            if (recipe.timers != null) {
                for (ModelTimer timer : recipe.timers) {
                    addTimerCard.accept(timer);
                }
            }

            dishCardContainer.addView(dishCard);
        };

        Runnable refresh = () -> {
            dishCardContainer.removeAllViews();

            List<ModelRecipe> recipes = dataSource.getRecipes(getCurrentLanguageCode.get(), ActivityMain.dishType, ActivityMain.cuisine);

            if (recipes == null || recipes.isEmpty()) {
                dishCardContainer.addView(textNoItems);
                return;
            }

            for (ModelRecipe recipe : recipes) {
                addDishCard.accept(recipe);
            }
        };

        Runnable onButtonDishCuisineClick = () -> {
            List<String> cuisines = dataSource.getCuisines(getCurrentLanguageCode.get());
            String anyOption = getString(R.string.dialog_variant_any_option);
            cuisines.add(0, anyOption);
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
            dishTypes.add(0, anyOption);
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
            languageCodes.add(0, systemOption);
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

        Consumer<ManagerOfMedia> onMediaStateChanged = __ -> {
            int iconRes = managerOfMedia.isPlayingMedia() ? R.drawable.baseline_pause_24 : R.drawable.baseline_play_arrow_24;
            buttonPlayPause.setIconResource(iconRes);
            buttonPlayPause.setEnabled(managerOfMedia.hasMedia());
            String mediaTitle = managerOfMedia.hasMedia() ? managerOfMedia.getMediaTitle() : getString(R.string.activity_main_media_player_title_placeholder);
            textMediaTitle.setText(mediaTitle);
        };

        Runnable onButtonPlayPauseClick = () -> {
            if (managerOfMedia.hasMedia()) {
                if (managerOfMedia.isPlayingMedia()) {
                    managerOfMedia.pauseMedia();
                } else {
                    managerOfMedia.playMedia();
                }
            }
        };

        Runnable onStartUp = () -> {
            managerOfMedia.playSoundEffect(R.raw.sound_startup);
        };

        managerOfMedia.setStateChangedListener(onMediaStateChanged);
        managerOfMedia.loadSoundEffects();

        buttonDishCuisine.setOnClickListener(btn -> onButtonDishCuisineClick.run());
        buttonDishType.setOnClickListener(btn -> onButtonDishTypeClick.run());
        buttonLanguage.setOnClickListener(btn -> onButtonLanguageClick.run());
        buttonPlayPause.setOnClickListener(btn -> onButtonPlayPauseClick.run());

        onMediaStateChanged.accept(managerOfMedia);

        refresh.run();

        if (isStartUp) {
            onStartUp.run();
            isStartUp = false;
        }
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

    private void showSetTimeDialog(Consumer<Long> onSet) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.timer_dialog, null);

        NumberPicker npHours = view.findViewById(R.id.np_hours);
        NumberPicker npMins = view.findViewById(R.id.np_minutes);
        NumberPicker npSecs = view.findViewById(R.id.np_seconds);

        npHours.setMaxValue(23);
        npHours.setMinValue(0);
        npMins.setMaxValue(59);
        npMins.setMinValue(0);
        npSecs.setMaxValue(59);
        npSecs.setMinValue(0);

        builder.setView(view)
                .setTitle(R.string.dialog_title_set_time)
                .setPositiveButton(R.string.dialog_button_ok, (dialog, which) -> {
                    int hours = npHours.getValue();
                    int minutes = npMins.getValue();
                    int seconds = npSecs.getValue();
                    long totalMillis = (hours * 3600L + minutes * 60L + seconds) * 1000;
                    if (onSet != null) {
                        onSet.accept(totalMillis);
                    }
                })
                .setNegativeButton(R.string.dialog_button_cancel, null)
                .show();
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        ManagerOfSettings managerOfSettings = new ManagerOfSettings(newBase);
        super.attachBaseContext(managerOfSettings.createContextBySavedLanguageCode());
    }
}
