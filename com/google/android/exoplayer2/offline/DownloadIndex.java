package com.google.android.exoplayer2.offline;

import java.io.IOException;

public interface DownloadIndex {
    Download getDownload(String id) throws IOException;

    DownloadCursor getDownloads(int... states) throws IOException;
}