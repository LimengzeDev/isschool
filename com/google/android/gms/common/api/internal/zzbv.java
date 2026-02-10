package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzbv implements zzcy, com.google.android.gms.common.internal.zzj {
    private final zzh<?> zzfgr;
    private final Api.zze zzfkg;
    final /* synthetic */ zzbp zzfnt;
    private com.google.android.gms.common.internal.zzam zzfls = null;
    private Set<Scope> zzecl = null;
    private boolean zzfoe = false;

    public zzbv(zzbp zzbpVar, Api.zze zzeVar, zzh<?> zzhVar) {
        this.zzfnt = zzbpVar;
        this.zzfkg = zzeVar;
        this.zzfgr = zzhVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean zza(zzbv zzbvVar, boolean z) {
        zzbvVar.zzfoe = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaid() {
        com.google.android.gms.common.internal.zzam zzamVar;
        if (!this.zzfoe || (zzamVar = this.zzfls) == null) {
            return;
        }
        this.zzfkg.zza(zzamVar, this.zzecl);
    }

    @Override // com.google.android.gms.common.api.internal.zzcy
    public final void zzb(com.google.android.gms.common.internal.zzam zzamVar, Set<Scope> set) {
        if (zzamVar == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            zzh(new ConnectionResult(4));
            return;
        }
        this.zzfls = zzamVar;
        this.zzecl = set;
        zzaid();
    }

    @Override // com.google.android.gms.common.internal.zzj
    public final void zzf(ConnectionResult connectionResult) {
        Handler handler;
        handler = this.zzfnt.mHandler;
        handler.post(new zzbw(this, connectionResult));
    }

    @Override // com.google.android.gms.common.api.internal.zzcy
    public final void zzh(ConnectionResult connectionResult) {
        Map map;
        map = this.zzfnt.zzfkj;
        ((zzbr) map.get(this.zzfgr)).zzh(connectionResult);
    }
}