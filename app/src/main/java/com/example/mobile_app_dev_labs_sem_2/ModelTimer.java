package com.example.mobile_app_dev_labs_sem_2;

import androidx.annotation.RawRes;

public class ModelTimer {
    public final String header;
    public final long millis;
    @RawRes
    public final int finishSound;

    public ModelTimer(
            String header,
            long millis,
            @RawRes int finishSound
    ) {
        this.header = header;
        this.millis = millis;
        this.finishSound = finishSound;
    }
}
