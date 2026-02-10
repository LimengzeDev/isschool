package com.example.is.utils.ui.chat;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.example.is.bean.chat.WatchesChatMessage;
import com.example.is.bean.chat.WatchesChatMessageBodyVoice;
import com.xckj.isptchat.EaseUI;
import java.io.IOException;

public class WatchesChatRowVoicePlayer {
    private static final String TAG = "ConcurrentMediaPlayer";
    private static WatchesChatRowVoicePlayer instance;
    private AudioManager audioManager;
    private MediaPlayer mediaPlayer = new MediaPlayer();
    private MediaPlayer.OnCompletionListener onCompletionListener;
    private String playingId;

    public static WatchesChatRowVoicePlayer getInstance(Context context) {
        if (instance == null) {
            synchronized (WatchesChatRowVoicePlayer.class) {
                if (instance == null) {
                    instance = new WatchesChatRowVoicePlayer(context);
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
        if (watchesChatMessage.getType() != WatchesChatMessage.Type.VOICE) {
            return;
        }
        if (this.mediaPlayer.isPlaying()) {
            stop();
        }
        this.playingId = watchesChatMessage.getId();
        this.onCompletionListener = onCompletionListener;
        try {
            setSpeaker();
            this.mediaPlayer.setDataSource(((WatchesChatMessageBodyVoice) watchesChatMessage.getMsgBody()).getVoiceLocalPath());
            this.mediaPlayer.prepare();
            this.mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.example.is.utils.ui.chat.WatchesChatRowVoicePlayer.1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    WatchesChatRowVoicePlayer.this.stop();
                    WatchesChatRowVoicePlayer.this.playingId = null;
                    WatchesChatRowVoicePlayer.this.onCompletionListener = null;
                }
            });
            this.mediaPlayer.start();
        } catch (IOException e) {
            e.printStackTrace();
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

    private WatchesChatRowVoicePlayer(Context context) {
        this.audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    private void setSpeaker() {
        if (EaseUI.getInstance().getSettingsProvider().isSpeakerOpened()) {
            this.audioManager.setMode(0);
            this.audioManager.setSpeakerphoneOn(true);
            this.mediaPlayer.setAudioStreamType(2);
            return;
        }
        this.audioManager.setSpeakerphoneOn(false);
        this.audioManager.setMode(2);
        this.mediaPlayer.setAudioStreamType(0);
    }
}