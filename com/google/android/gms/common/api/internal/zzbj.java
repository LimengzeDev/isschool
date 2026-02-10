package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzbj extends zzbz {
    private WeakReference<zzbd> zzfmy;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbj(zzbd zzbdVar) {
        this.zzfmy = new WeakReference<>(zzbdVar);
    }

    @Override // com.google.android.gms.common.api.internal.zzbz
    public final void zzage() {
        zzbd zzbdVar = this.zzfmy.get();
        if (zzbdVar == null) {
            return;
        }
        zzbdVar.resume();
    }
}