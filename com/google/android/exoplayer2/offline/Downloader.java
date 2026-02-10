package com.google.android.exoplayer2.offline;

import java.io.IOException;

public interface Downloader {

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface ProgressListener {
        void onProgress(long contentLength, long bytesDownloaded, float percentDownloaded);
    }

    void cancel();

    void download(ProgressListener progressListener) throws IOException, InterruptedException;

    void remove();
}