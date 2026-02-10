package com.google.android.gms.common.api.internal;

import com.google.android.gms.internal.zzcpx;
import com.google.android.gms.internal.zzcqf;
import java.lang.ref.WeakReference;

final class zzay extends zzcpx {
    private final WeakReference<zzar> zzflx;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzay(zzar zzarVar) {
        this.zzflx = new WeakReference<>(zzarVar);
    }

    @Override // com.google.android.gms.internal.zzcpx, com.google.android.gms.internal.zzcpy
    public final void zzb(zzcqf zzcqfVar) {
        zzbl zzblVar;
        zzar zzarVar = this.zzflx.get();
        if (zzarVar == null) {
            return;
        }
        zzblVar = zzarVar.zzflg;
        zzblVar.zza(new zzaz(this, zzarVar, zzarVar, zzcqfVar));
    }
}