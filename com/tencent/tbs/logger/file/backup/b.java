package com.tencent.tbs.logger.file.backup;

import java.io.File;

public class b implements a {
    private long a;

    public b(long j) {
        this.a = j;
    }

    @Override // com.tencent.tbs.logger.file.backup.a
    public boolean a(File file) {
        return file != null && file.length() > this.a;
    }
}