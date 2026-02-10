package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public final class zzdj {
    public static final Status zzfpp = new Status(8, "The connection to Google Play services was lost");
    private static final zzs<?>[] zzfpq = new zzs[0];
    private final Map<Api.zzc<?>, Api.zze> zzfmm;
    final Set<zzs<?>> zzfpr = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private final zzdm zzfps = new zzdk(this);

    public zzdj(Map<Api.zzc<?>, Api.zze> map) {
        this.zzfmm = map;
    }

    public final void release() {
        int i;
        zzs[] zzsVarArr = (zzs[]) this.zzfpr.toArray(zzfpq);
        int length = zzsVarArr.length;
        while (i < length) {
            zzs zzsVar = zzsVarArr[i];
            com.google.android.gms.common.api.zze zzeVar = null;
            zzsVar.zza((zzdm) null);
            if (zzsVar.zzafs() == null) {
                i = zzsVar.zzagf() ? 0 : i + 1;
            } else {
                zzsVar.setResultCallback(null);
                IBinder zzafg = this.zzfmm.get(((zzm) zzsVar).zzafe()).zzafg();
                if (zzsVar.isReady()) {
                    zzsVar.zza(new zzdl(zzsVar, null, zzafg, null));
                } else {
                    if (zzafg == null || !zzafg.isBinderAlive()) {
                        zzsVar.zza((zzdm) null);
                    } else {
                        zzdl zzdlVar = new zzdl(zzsVar, null, zzafg, null);
                        zzsVar.zza(zzdlVar);
                        try {
                            zzafg.linkToDeath(zzdlVar, 0);
                        } catch (RemoteException unused) {
                        }
                    }
                    zzsVar.cancel();
                    zzeVar.remove(zzsVar.zzafs().intValue());
                }
            }
            this.zzfpr.remove(zzsVar);
        }
    }

    public final void zzair() {
        for (zzs zzsVar : (zzs[]) this.zzfpr.toArray(zzfpq)) {
            zzsVar.zzu(zzfpp);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(zzs<? extends Result> zzsVar) {
        this.zzfpr.add(zzsVar);
        zzsVar.zza(this.zzfps);
    }
}