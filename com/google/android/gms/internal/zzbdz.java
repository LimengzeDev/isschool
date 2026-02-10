package com.google.android.gms.internal;

import com.google.android.gms.common.internal.zzbp;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class zzbdz implements ThreadFactory {
    private final int mPriority;
    private final String zzfzm;
    private final AtomicInteger zzfzn;
    private final ThreadFactory zzfzo;

    public zzbdz(String str) {
        this(str, 0);
    }

    private zzbdz(String str, int i) {
        this.zzfzn = new AtomicInteger();
        this.zzfzo = Executors.defaultThreadFactory();
        this.zzfzm = (String) zzbp.zzb(str, "Name must not be null");
        this.mPriority = 0;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.zzfzo.newThread(new zzbea(runnable, 0));
        String str = this.zzfzm;
        int andIncrement = this.zzfzn.getAndIncrement();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13);
        sb.append(str);
        sb.append("[");
        sb.append(andIncrement);
        sb.append("]");
        newThread.setName(sb.toString());
        return newThread;
    }
}