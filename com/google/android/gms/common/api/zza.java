package com.google.android.gms.common.api;

import com.google.android.gms.common.api.PendingResult;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zza implements PendingResult.zza {
    private /* synthetic */ Batch zzfgn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zza(Batch batch) {
        this.zzfgn = batch;
    }

    @Override // com.google.android.gms.common.api.PendingResult.zza
    public final void zzq(Status status) {
        Object obj;
        int i;
        boolean z;
        boolean z2;
        PendingResult[] pendingResultArr;
        obj = this.zzfgn.mLock;
        synchronized (obj) {
            if (this.zzfgn.isCanceled()) {
                return;
            }
            if (status.isCanceled()) {
                Batch.zza(this.zzfgn, true);
            } else if (!status.isSuccess()) {
                Batch.zzb(this.zzfgn, true);
            }
            Batch.zzb(this.zzfgn);
            i = this.zzfgn.zzfgj;
            if (i == 0) {
                z = this.zzfgn.zzfgl;
                if (z) {
                    super/*com.google.android.gms.common.api.internal.zzs*/.cancel();
                } else {
                    z2 = this.zzfgn.zzfgk;
                    Status status2 = z2 ? new Status(13) : Status.zzfhu;
                    Batch batch = this.zzfgn;
                    pendingResultArr = batch.zzfgm;
                    batch.setResult(new BatchResult(status2, pendingResultArr));
                }
            }
        }
    }
}