package com.tencent.tbs.reader;

import java.io.InputStream;

public interface ITbsReaderStream {
    int write(InputStream inputStream);
}