package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
public interface EbmlReader {
    void init(EbmlProcessor processor);

    boolean read(ExtractorInput input) throws IOException;

    void reset();
}