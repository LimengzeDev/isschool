package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public interface DataReader {
    int read(byte[] buffer, int offset, int length) throws IOException;
}