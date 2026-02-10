package com.google.android.gms.common.api.internal;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzbh implements ResultCallback<Status> {
    private /* synthetic */ GoogleApiClient zzemr;
    private /* synthetic */ zzbd zzfmu;
    private /* synthetic */ zzda zzfmw;
    private /* synthetic */ boolean zzfmx;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbh(zzbd zzbdVar, zzda zzdaVar, boolean z, GoogleApiClient googleApiClient) {
        this.zzfmu = zzbdVar;
        this.zzfmw = zzdaVar;
        this.zzfmx = z;
        this.zzemr = googleApiClient;
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public final /* synthetic */ void onResult(Status status) {
        Context context;
        Status status2 = status;
        context = this.zzfmu.mContext;
        com.google.android.gms.auth.api.signin.internal.zzy.zzbl(context).zzaau();
        if (status2.isSuccess() && this.zzfmu.isConnected()) {
            this.zzfmu.reconnect();
        }
        this.zzfmw.setResult(status2);
        if (this.zzfmx) {
            this.zzemr.disconnect();
        }
    }
}