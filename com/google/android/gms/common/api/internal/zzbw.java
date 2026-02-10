package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import java.util.Collections;
import java.util.Map;

final class zzbw implements Runnable {
    private /* synthetic */ ConnectionResult zzfod;
    private /* synthetic */ zzbv zzfof;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbw(zzbv zzbvVar, ConnectionResult connectionResult) {
        this.zzfof = zzbvVar;
        this.zzfod = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        zzh zzhVar;
        Api.zze zzeVar;
        Api.zze zzeVar2;
        if (!this.zzfod.isSuccess()) {
            map = this.zzfof.zzfnt.zzfkj;
            zzhVar = this.zzfof.zzfgr;
            ((zzbr) map.get(zzhVar)).onConnectionFailed(this.zzfod);
            return;
        }
        zzbv.zza(this.zzfof, true);
        zzeVar = this.zzfof.zzfkg;
        if (zzeVar.zzaac()) {
            this.zzfof.zzaid();
            return;
        }
        zzeVar2 = this.zzfof.zzfkg;
        zzeVar2.zza(null, Collections.emptySet());
    }
}