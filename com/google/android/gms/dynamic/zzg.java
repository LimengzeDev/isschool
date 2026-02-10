package com.google.android.gms.dynamic;

final class zzg implements zzi {
    private /* synthetic */ zza zzgox;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzg(zza zzaVar) {
        this.zzgox = zzaVar;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final int getState() {
        return 4;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final void zzb(LifecycleDelegate lifecycleDelegate) {
        LifecycleDelegate lifecycleDelegate2;
        lifecycleDelegate2 = this.zzgox.zzgot;
        lifecycleDelegate2.onStart();
    }
}