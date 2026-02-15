package com.example.mobile_app_dev_labs_sem_2;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.preference.PreferenceManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Locale;

public class ManagerOfSettings {

    private final Context context;

    public ManagerOfSettings(Context context) {
        this.context = context;
    }

    private String readString(String key) {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        return preferences.getString(key, null);
    }

    private void writeString(String key, String value) {
        SharedPreferences.Editor editor = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editor.putString(key, value);
        editor.apply();
    }

    private static final String LANGUAGE_CODE = "language_code";

    @NonNull
    public String getCurrentLanguageCode() {
        return Resources.getSystem().getConfiguration().getLocales().get(0).getLanguage();
    }

    @Nullable
    public String getSavedLanguageCode() {
        return readString(LANGUAGE_CODE);
    }

    public void setSavedLanguageCode(@Nullable String languageCode) {
        writeString(LANGUAGE_CODE, languageCode);
    }

    public Context createContextBySavedLanguageCode() {
        String languageCode = getSavedLanguageCode();
        languageCode = languageCode == null ? getCurrentLanguageCode() : languageCode;
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        Configuration config = context.getResources().getConfiguration();
        config.setLocale(locale);
        return context.createConfigurationContext(config);
    }
}
