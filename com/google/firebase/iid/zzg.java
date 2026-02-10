package com.google.firebase.iid;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzg implements Runnable {
    private /* synthetic */ zzd zzmlb;
    private /* synthetic */ zzf zzmlc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzg(zzf zzfVar, zzd zzdVar) {
        this.zzmlc = zzfVar;
        this.zzmlb = zzdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzb zzbVar;
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "bg processing of the intent starting now");
        }
        zzbVar = this.zzmlc.zzmla;
        zzbVar.handleIntent(this.zzmlb.intent);
        this.zzmlb.finish();
    }
}