package com.google.android.gms.internal;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzdeu extends ContentObserver {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdeu(Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        AtomicBoolean atomicBoolean;
        atomicBoolean = zzdet.zzkxx;
        atomicBoolean.set(true);
    }
}