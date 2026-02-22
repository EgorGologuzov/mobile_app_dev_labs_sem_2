package com.example.mobile_app_dev_labs_sem_2;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.button.MaterialButton;

public class ButtonBase extends MaterialButton {

    ManagerOfMedia managerOfMedia;

    public ButtonBase(@NonNull Context context) {
        super(context);
        init();
    }

    public ButtonBase(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public ButtonBase(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        managerOfMedia = new ManagerOfMedia(getContext());
        managerOfMedia.loadSoundEffects();
    }

    @Override
    public void setOnClickListener(@Nullable OnClickListener l) {
        super.setOnClickListener(v -> {
            managerOfMedia.playSoundEffect(R.raw.sound_click);
            if (l != null) {
                l.onClick(v);
            }
        });
    }
}
