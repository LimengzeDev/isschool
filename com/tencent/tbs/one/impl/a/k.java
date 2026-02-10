package com.tencent.tbs.one.impl.a;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.concurrent.Callable;

public final class k {
    private final File a;
    private final FileOutputStream b;
    private final FileLock c;

    private k(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.a = file;
        this.b = fileOutputStream;
        this.c = fileLock;
    }

    public static k a(File file) {
        Object th;
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                FileLock tryLock = fileOutputStream.getChannel().tryLock();
                if (tryLock != null) {
                    g.a("Created lock file: %s", file.getAbsolutePath());
                    return new k(file, fileOutputStream, tryLock);
                }
            } catch (Throwable th2) {
                th = th2;
                g.c("Failed to try to acquire lock %s", file.getAbsolutePath(), th);
                d.a(fileOutputStream);
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        d.a(fileOutputStream);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T a(Callable<T> callable, File file, long j) {
        for (int i = 0; i < j / 200; i++) {
            try {
                T call = callable.call();
                if (call != null) {
                    if (i > 0) {
                        g.a("Finished waiting on lock file: %s", file.getAbsolutePath());
                    }
                    return call;
                }
                if (i == 0) {
                    g.a("Waiting on lock file: %s", file.getAbsolutePath());
                }
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException unused) {
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        throw new RuntimeException("Timed out waiting for lock file: " + file.getAbsolutePath());
    }

    public final void a() {
        try {
            g.a("Deleting lock file: %s", this.a.getAbsolutePath());
            this.c.release();
            this.b.close();
            if (this.a.delete()) {
                return;
            }
            throw new IOException("Failed to delete lock file: " + this.a.getAbsolutePath());
        } catch (IOException e) {
            g.c("Failed to release process lock file %s", this.a.getAbsolutePath(), e);
        }
    }
}