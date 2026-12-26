package com.me.launcher;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class MusicListener extends BroadcastReceiver {
    public interface Listener {
        void onTrackChanged(String title, String artist, String source, boolean playing);
    }

    private static Listener activeListener;

    public static void setListener(Listener listener) {
        activeListener = listener;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || activeListener == null) return;
        String title = intent.getStringExtra("title");
        String artist = intent.getStringExtra("artist");
        String source = intent.getStringExtra("source");
        boolean playing = intent.getBooleanExtra("playing", true);
        activeListener.onTrackChanged(
                title != null ? title : "Song title",
                artist != null ? artist : "Artist",
                source != null ? source : "MusicListener",
                playing
        );
    }
}
