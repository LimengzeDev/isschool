package com.google.android.gms.dynamic;

import android.os.Bundle;

final class zzd implements zzi {
    private /* synthetic */ Bundle zzaxb;
    private /* synthetic */ zza zzgox;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(zza zzaVar, Bundle bundle) {
        this.zzgox = zzaVar;
        this.zzaxb = bundle;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final int getState() {
        return 1;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final void zzb(LifecycleDelegate lifecycleDelegate) {
        LifecycleDelegate lifecycleDelegate2;
        lifecycleDelegate2 = this.zzgox.zzgot;
        lifecycleDelegate2.onCreate(this.zzaxb);
    }
}