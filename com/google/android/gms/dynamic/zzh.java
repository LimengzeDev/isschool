package com.google.android.gms.dynamic;

final class zzh implements zzi {
    private /* synthetic */ zza zzgox;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzh(zza zzaVar) {
        this.zzgox = zzaVar;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final int getState() {
        return 5;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final void zzb(LifecycleDelegate lifecycleDelegate) {
        LifecycleDelegate lifecycleDelegate2;
        lifecycleDelegate2 = this.zzgox.zzgot;
        lifecycleDelegate2.onResume();
    }
}