package com.google.android.gms.internal;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

public final class zzean {
    private static final AtomicReference<zzean> zzlgm = new AtomicReference<>();

    private zzean(Context context) {
    }

    public static zzean zzbyu() {
        return zzlgm.get();
    }

    public static Set<String> zzbyv() {
        return Collections.emptySet();
    }

    public static void zze(FirebaseApp firebaseApp) {
    }

    public static zzean zzep(Context context) {
        AtomicReference<zzean> atomicReference = zzlgm;
        atomicReference.compareAndSet(null, new zzean(context));
        return atomicReference.get();
    }

    public static FirebaseOptions zzql(String str) {
        return null;
    }
}