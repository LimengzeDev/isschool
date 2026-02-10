package com.google.android.exoplayer2.ui;

public interface TimeBar {

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface OnScrubListener {
        void onScrubMove(TimeBar timeBar, long position);

        void onScrubStart(TimeBar timeBar, long position);

        void onScrubStop(TimeBar timeBar, long position, boolean canceled);
    }

    void addListener(OnScrubListener listener);

    long getPreferredUpdateDelay();

    void removeListener(OnScrubListener listener);

    void setAdGroupTimesMs(long[] adGroupTimesMs, boolean[] playedAdGroups, int adGroupCount);

    void setBufferedPosition(long bufferedPosition);

    void setDuration(long duration);

    void setEnabled(boolean enabled);

    void setKeyCountIncrement(int count);

    void setKeyTimeIncrement(long time);

    void setPosition(long position);
}