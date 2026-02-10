package com.google.android.exoplayer2.source;

public interface SequenceableLoader {

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface Callback<T extends SequenceableLoader> {
        void onContinueLoadingRequested(T source);
    }

    boolean continueLoading(long positionUs);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long positionUs);
}