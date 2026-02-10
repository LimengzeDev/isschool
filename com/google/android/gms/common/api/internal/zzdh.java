package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultTransform;
import java.lang.ref.WeakReference;

final class zzdh implements Runnable {
    private /* synthetic */ Result zzfpn;
    private /* synthetic */ zzdg zzfpo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdh(zzdg zzdgVar, Result result) {
        this.zzfpo = zzdgVar;
        this.zzfpn = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        zzdi zzdiVar;
        zzdi zzdiVar2;
        WeakReference weakReference2;
        ResultTransform resultTransform;
        zzdi zzdiVar3;
        zzdi zzdiVar4;
        WeakReference weakReference3;
        try {
            try {
                zzs.zzfjd.set(true);
                resultTransform = this.zzfpo.zzfpg;
                PendingResult onSuccess = resultTransform.onSuccess(this.zzfpn);
                zzdiVar3 = this.zzfpo.zzfpl;
                zzdiVar4 = this.zzfpo.zzfpl;
                zzdiVar3.sendMessage(zzdiVar4.obtainMessage(0, onSuccess));
                zzs.zzfjd.set(false);
                zzdg zzdgVar = this.zzfpo;
                zzdg.zzd(this.zzfpn);
                weakReference3 = this.zzfpo.zzfjg;
                GoogleApiClient googleApiClient = (GoogleApiClient) weakReference3.get();
                if (googleApiClient != null) {
                    googleApiClient.zzb(this.zzfpo);
                }
            } catch (RuntimeException e) {
                zzdiVar = this.zzfpo.zzfpl;
                zzdiVar2 = this.zzfpo.zzfpl;
                zzdiVar.sendMessage(zzdiVar2.obtainMessage(1, e));
                zzs.zzfjd.set(false);
                zzdg zzdgVar2 = this.zzfpo;
                zzdg.zzd(this.zzfpn);
                weakReference2 = this.zzfpo.zzfjg;
                GoogleApiClient googleApiClient2 = (GoogleApiClient) weakReference2.get();
                if (googleApiClient2 != null) {
                    googleApiClient2.zzb(this.zzfpo);
                }
            }
        } catch (Throwable th) {
            zzs.zzfjd.set(false);
            zzdg zzdgVar3 = this.zzfpo;
            zzdg.zzd(this.zzfpn);
            weakReference = this.zzfpo.zzfjg;
            GoogleApiClient googleApiClient3 = (GoogleApiClient) weakReference.get();
            if (googleApiClient3 != null) {
                googleApiClient3.zzb(this.zzfpo);
            }
            throw th;
        }
    }
}