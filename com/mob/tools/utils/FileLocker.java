package com.mob.tools.utils;

import com.mob.commons.v;
import com.mob.tools.proguard.PublicMemberKeeper;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

public class FileLocker implements PublicMemberKeeper {
    private FileOutputStream a;
    private FileLock b;
    private FileChannel c;

    public synchronized void setLockFile(String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            this.a = fileOutputStream;
            this.c = fileOutputStream.getChannel();
        } catch (Throwable unused) {
            v.a(this.c, this.a);
        }
    }

    public synchronized boolean lock(boolean z) {
        return lock(z, z ? 1000L : 500L, 16L);
    }

    public synchronized boolean lock(boolean z, long j, long j2) {
        if (this.a == null) {
            return false;
        }
        return a(z);
    }

    private boolean a(boolean z) throws Throwable {
        if (z) {
            this.b = this.c.lock();
        } else {
            this.b = this.c.tryLock();
        }
        return this.b != null;
    }

    public synchronized void lock(Runnable runnable, boolean z) {
        if (lock(z) && runnable != null) {
            runnable.run();
        }
    }

    public synchronized void unlock() {
        FileLock fileLock = this.b;
        if (fileLock == null) {
            return;
        }
        try {
            fileLock.release();
        } catch (Throwable unused) {
        }
        this.b = null;
    }

    public synchronized void release() {
        if (this.a == null) {
            return;
        }
        unlock();
        v.a(this.c, this.a);
        this.c = null;
        this.a = null;
    }
}