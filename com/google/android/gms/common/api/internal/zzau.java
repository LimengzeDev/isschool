package com.google.android.gms.common.api.internal;

import android.content.Context;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.zzcps;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzau extends zzbb {
    final /* synthetic */ zzar zzflw;
    private final Map<Api.zze, zzat> zzfly;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzau(zzar zzarVar, Map<Api.zze, zzat> map) {
        super(zzarVar, null);
        this.zzflw = zzarVar;
        this.zzfly = map;
    }

    @Override // com.google.android.gms.common.api.internal.zzbb
    public final void zzagz() {
        boolean z;
        boolean z2;
        zzbl zzblVar;
        zzcps zzcpsVar;
        zzbl zzblVar2;
        com.google.android.gms.common.zze zzeVar;
        Context context;
        boolean z3;
        Iterator<Api.zze> it = this.zzfly.keySet().iterator();
        boolean z4 = true;
        int i = 0;
        boolean z5 = false;
        boolean z6 = true;
        while (true) {
            if (!it.hasNext()) {
                z4 = z5;
                z = false;
                break;
            }
            Api.zze next = it.next();
            if (next.zzaff()) {
                z3 = this.zzfly.get(next).zzfjr;
                if (!z3) {
                    z = true;
                    break;
                }
                z5 = true;
            } else {
                z6 = false;
            }
        }
        if (z4) {
            zzeVar = this.zzflw.zzfkn;
            context = this.zzflw.mContext;
            i = zzeVar.isGooglePlayServicesAvailable(context);
        }
        if (i != 0 && (z || z6)) {
            ConnectionResult connectionResult = new ConnectionResult(i, null);
            zzblVar2 = this.zzflw.zzflg;
            zzblVar2.zza(new zzav(this, this.zzflw, connectionResult));
            return;
        }
        z2 = this.zzflw.zzflq;
        if (z2) {
            zzcpsVar = this.zzflw.zzflo;
            zzcpsVar.connect();
        }
        for (Api.zze zzeVar2 : this.zzfly.keySet()) {
            zzat zzatVar = this.zzfly.get(zzeVar2);
            if (!zzeVar2.zzaff() || i == 0) {
                zzeVar2.zza(zzatVar);
            } else {
                zzblVar = this.zzflw.zzflg;
                zzblVar.zza(new zzaw(this, this.zzflw, zzatVar));
            }
        }
    }
}