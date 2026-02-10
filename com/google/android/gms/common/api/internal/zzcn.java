package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public final class zzcn {
    private final Set<zzcj<?>> zzeuj = Collections.newSetFromMap(new WeakHashMap());

    public static <L> zzcl<L> zza(L l, String str) {
        com.google.android.gms.common.internal.zzbp.zzb(l, "Listener must not be null");
        com.google.android.gms.common.internal.zzbp.zzb(str, "Listener type must not be null");
        com.google.android.gms.common.internal.zzbp.zzh(str, "Listener type must not be empty");
        return new zzcl<>(l, str);
    }

    public static <L> zzcj<L> zzb(L l, Looper looper, String str) {
        com.google.android.gms.common.internal.zzbp.zzb(l, "Listener must not be null");
        com.google.android.gms.common.internal.zzbp.zzb(looper, "Looper must not be null");
        com.google.android.gms.common.internal.zzbp.zzb(str, "Listener type must not be null");
        return new zzcj<>(looper, l, str);
    }

    public final void release() {
        for (zzcj<?> zzcjVar : this.zzeuj) {
            zzcjVar.clear();
        }
        this.zzeuj.clear();
    }

    public final <L> zzcj<L> zza(L l, Looper looper, String str) {
        zzcj<L> zzb = zzb(l, looper, str);
        this.zzeuj.add(zzb);
        return zzb;
    }
}