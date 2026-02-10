package com.tencent.tbs.logger.file.clean;

import java.io.File;

public class b implements a {
    private long a;

    public b(long j) {
        this.a = j;
    }

    @Override // com.tencent.tbs.logger.file.clean.a
    public boolean a(File file) {
        return file != null && System.currentTimeMillis() - file.lastModified() > this.a;
    }
}