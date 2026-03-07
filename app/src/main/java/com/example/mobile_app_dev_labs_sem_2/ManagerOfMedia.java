package com.example.mobile_app_dev_labs_sem_2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.RawRes;

import java.io.IOException;
import java.util.HashMap;
import java.util.function.Consumer;

public class ManagerOfMedia {

    private static final String LOG_TAG = "ManagerOfMedia";

    private static final int SOUND_POOL_MAX_STREAMS = 3;
    private static final int DEFAULT_LOADING_PRIORITY = 1;
    private static final int[] PRELOADS_SOUND_EFFECTS = new int[] {
            R.raw.sound_startup,
            R.raw.sound_click,
            R.raw.timer_1,
            R.raw.timer_2,
            R.raw.timer_3
    };

    private static MediaPlayer mediaPlayer;
    private static boolean hasMedia = false;
    private static String mediaTitle;
    private static Consumer<ManagerOfMedia> stateChangedListener;

    private static SoundPool soundPool;
    private static HashMap<Integer, Integer> loadedSoundEffects;

    private final Context context;

    public ManagerOfMedia(Context context) {
        this.context = context;
    }

    public void setStateChangedListener(Consumer<ManagerOfMedia> l) {
        stateChangedListener = l;
    }

    public boolean isPlayingMedia() {
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public boolean hasMedia() {
        return hasMedia;
    }

    public String getMediaTitle() {
        return mediaTitle;
    }

    public void playMedia() {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
            acceptStateChangedListener();
        }
    }

    public void pauseMedia() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            acceptStateChangedListener();
        }
    }

    public void stopMedia() {
        if (hasMedia()) {
            mediaPlayer.release();
            mediaPlayer = null;
            ManagerOfMedia.mediaTitle = null;
            ManagerOfMedia.hasMedia = false;
            acceptStateChangedListener();
        }
    }

    public void loadMedia(@RawRes int videoRes, String videoTitle) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }

        mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnPreparedListener(__ -> playMedia());
        mediaPlayer.setOnCompletionListener(__ -> stopMedia());

        ManagerOfMedia.mediaTitle = videoTitle;
        ManagerOfMedia.hasMedia = true;

        try {
            AssetFileDescriptor descriptor = context.getResources().openRawResourceFd(videoRes);
            mediaPlayer.setDataSource(descriptor.getFileDescriptor(), descriptor.getStartOffset(), descriptor.getLength());
            descriptor.close();
            mediaPlayer.prepareAsync();
        } catch (IOException e) {
            Toast.makeText(context, R.string.toast_video_playback_error, Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }

        acceptStateChangedListener();
    }

    public void playSoundEffect(@RawRes int resId) {
        if (loadedSoundEffects.containsKey(resId)) {
            int effectId = loadedSoundEffects.get(resId);

            float leftVolume = 1f;
            float rightVolume = 1f;
            int priority = 0;
            int loop = 0; // no repeat
            float rate = 1f;

            soundPool.play(effectId, leftVolume, rightVolume, priority, loop, rate);
        }
    }

    public void clearSoundEffects() {
        if (soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
    }

    public void loadSoundEffects() {
        if (soundPool != null) {
            return;
        }

        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        soundPool = new SoundPool.Builder()
                .setMaxStreams(SOUND_POOL_MAX_STREAMS)
                .setAudioAttributes(audioAttributes)
                .build();

        loadedSoundEffects = new HashMap<>();

        for (int resId : PRELOADS_SOUND_EFFECTS) {
            int effectId = soundPool.load(context, resId, DEFAULT_LOADING_PRIORITY);
            loadedSoundEffects.put(resId, effectId);
        }
    }

    private void acceptStateChangedListener() {
        if (ManagerOfMedia.stateChangedListener != null) {
            ManagerOfMedia.stateChangedListener.accept(this);
        }
    }
}
