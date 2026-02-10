package com.example.is.utils.chat;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.example.is.bean.chat.WatchesChatMessage;
import com.example.is.bean.chat.WatchesChatMessageBodyVoice;
import java.io.IOException;

public class WatchesChatVoicePlayer {
    private static final String TAG = "ConcurrentMediaPlayer";
    private static WatchesChatVoicePlayer instance;
    private AudioManager audioManager;
    private MediaPlayer mediaPlayer = new MediaPlayer();
    private MediaPlayer.OnCompletionListener onCompletionListener;
    private String playingId;

    public static WatchesChatVoicePlayer getInstance(Context context) {
        if (instance == null) {
            synchronized (WatchesChatVoicePlayer.class) {
                if (instance == null) {
                    instance = new WatchesChatVoicePlayer(context);
                }
            }
        }
        return instance;
    }

    public MediaPlayer getPlayer() {
        return this.mediaPlayer;
    }

    public boolean isPlaying() {
        return this.mediaPlayer.isPlaying();
    }

    public String getCurrentPlayingId() {
        return this.playingId;
    }

    public void play(WatchesChatMessage watchesChatMessage, MediaPlayer.OnCompletionListener onCompletionListener) {
        if (watchesChatMessage.getMsgBody() instanceof WatchesChatMessageBodyVoice) {
            if (this.mediaPlayer.isPlaying()) {
                stop();
            }
            this.playingId = watchesChatMessage.getId();
            this.onCompletionListener = onCompletionListener;
            try {
                this.mediaPlayer.setDataSource(((WatchesChatMessageBodyVoice) watchesChatMessage.getMsgBody()).getVoiceLocalPath());
                this.mediaPlayer.prepare();
                this.mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.example.is.utils.chat.WatchesChatVoicePlayer.1
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public void onCompletion(MediaPlayer mediaPlayer) {
                        WatchesChatVoicePlayer.this.stop();
                        WatchesChatVoicePlayer.this.playingId = null;
                        WatchesChatVoicePlayer.this.onCompletionListener = null;
                    }
                });
                this.mediaPlayer.start();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void stop() {
        this.mediaPlayer.stop();
        this.mediaPlayer.reset();
        MediaPlayer.OnCompletionListener onCompletionListener = this.onCompletionListener;
        if (onCompletionListener != null) {
            onCompletionListener.onCompletion(this.mediaPlayer);
        }
    }

    private WatchesChatVoicePlayer(Context context) {
        this.audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }
}