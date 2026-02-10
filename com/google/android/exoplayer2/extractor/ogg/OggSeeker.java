package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
public interface OggSeeker {
    SeekMap createSeekMap();

    long read(ExtractorInput input) throws IOException;

    void startSeek(long targetGranule);
}