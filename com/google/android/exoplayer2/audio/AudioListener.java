package com.google.android.exoplayer2.audio;

@Deprecated
public interface AudioListener {

    /* renamed from: com.google.android.exoplayer2.audio.AudioListener$-CC  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onAudioAttributesChanged(AudioListener _this, AudioAttributes audioAttributes) {
        }

        public static void $default$onAudioSessionIdChanged(AudioListener _this, int audioSessionId) {
        }

        public static void $default$onSkipSilenceEnabledChanged(AudioListener _this, boolean skipSilenceEnabled) {
        }

        public static void $default$onVolumeChanged(AudioListener _this, float volume) {
        }
    }

    void onAudioAttributesChanged(AudioAttributes audioAttributes);

    void onAudioSessionIdChanged(int audioSessionId);

    void onSkipSilenceEnabledChanged(boolean skipSilenceEnabled);

    void onVolumeChanged(float volume);
}