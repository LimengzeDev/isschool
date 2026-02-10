package com.google.android.gms.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzdis {
    private final ConcurrentHashMap<zzdit, List<Throwable>> zzlfv = new ConcurrentHashMap<>(16, 0.75f, 10);
    private final ReferenceQueue<Throwable> zzlfw = new ReferenceQueue<>();

    public final List<Throwable> zza(Throwable th, boolean z) {
        while (true) {
            Reference<? extends Throwable> poll = this.zzlfw.poll();
            if (poll == null) {
                return this.zzlfv.get(new zzdit(th, null));
            }
            this.zzlfv.remove(poll);
        }
    }
}