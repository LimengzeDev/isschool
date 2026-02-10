package com.tencent.tbs.one.impl.e;

import android.os.Process;
import java.io.File;

public final class a extends Thread {
    private final File a;

    public a(File file) {
        this.a = file;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        com.tencent.tbs.one.impl.a.g.a("Running cleanup thread", new Object[0]);
        com.tencent.tbs.one.impl.a.d.a(com.tencent.tbs.one.impl.common.f.a(this.a, Process.myPid()), false);
        File[] listFiles = com.tencent.tbs.one.impl.common.f.a(this.a).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                f.d(file);
            }
        }
    }
}