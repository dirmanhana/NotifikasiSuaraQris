package com.soundbox.qris;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import java.util.LinkedList;
import java.util.Locale;

final class Speaker implements TextToSpeech.OnInitListener {
    private static Speaker inst;

    private final Context ctx;
    private final TextToSpeech tts;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final LinkedList<String> queue = new LinkedList<>();
    private boolean ready;
    private boolean busy;
    private int gen;

    static synchronized Speaker get(Context c) {
        if (inst == null) inst = new Speaker(c.getApplicationContext());
        return inst;
    }

    private Speaker(Context c) {
        ctx = c;
        tts = new TextToSpeech(c, this);
    }

    @Override
    public void onInit(int status) {
        if (status != TextToSpeech.SUCCESS) return;
        int r = tts.setLanguage(new Locale("id", "ID"));
        if (r == TextToSpeech.LANG_MISSING_DATA || r == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts.setLanguage(Locale.getDefault());
        }
        tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            @Override public void onStart(String id) { }
            @Override public void onDone(String id) { if ("akhir".equals(id)) selesai(); }
            @Override public void onError(String id) { if ("akhir".equals(id)) selesai(); }
        });
        ready = true;
        main.post(new Runnable() { public void run() { berikutnya(); } });
    }

    void say(final String text) {
        main.post(new Runnable() {
            public void run() {
                queue.add(text);
                berikutnya();
            }
        });
    }

    // Dipanggil di main thread
    private void berikutnya() {
        if (!ready || busy || queue.isEmpty()) return;
        busy = true;
        final int g = ++gen;
        final String text = queue.poll();
        // Pengaman: kalau ada yang macet, lepaskan antrean setelah 25 detik
        main.postDelayed(new Runnable() { public void run() { if (busy && g == gen) selesai(); } }, 25000);
        nada(new Runnable() { public void run() { ucapkan(text); } });
    }

    private void nada(final Runnable sesudah) {
        try {
            MediaPlayer mp = MediaPlayer.create(ctx, R.raw.nada_masuk);
            if (mp == null) { sesudah.run(); return; }
            mp.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build());
            mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                public void onCompletion(MediaPlayer m) { m.release(); sesudah.run(); }
            });
            mp.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                public boolean onError(MediaPlayer m, int w, int e) { m.release(); sesudah.run(); return true; }
            });
            mp.start();
        } catch (Exception e) {
            sesudah.run();
        }
    }

    private void ucapkan(String text) {
        Bundle b = new Bundle();
        b.putInt(TextToSpeech.Engine.KEY_PARAM_STREAM, AudioManager.STREAM_MUSIC);
        tts.speak(text, TextToSpeech.QUEUE_ADD, b, "awal");
        tts.playSilentUtterance(600, TextToSpeech.QUEUE_ADD, "jeda");
        tts.speak(text, TextToSpeech.QUEUE_ADD, b, "akhir");
    }

    private void selesai() {
        main.post(new Runnable() {
            public void run() {
                busy = false;
                berikutnya();
            }
        });
    }
}
