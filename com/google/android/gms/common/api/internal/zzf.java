package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zzf extends zzb<Boolean> {
    private zzcl<?> zzfig;

    public zzf(zzcl<?> zzclVar, TaskCompletionSource<Boolean> taskCompletionSource) {
        super(4, taskCompletionSource);
        this.zzfig = zzclVar;
    }

    @Override // com.google.android.gms.common.api.internal.zzb, com.google.android.gms.common.api.internal.zza
    public final /* bridge */ /* synthetic */ void zza(zzah zzahVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.zzb
    public final void zzb(zzbr<?> zzbrVar) throws RemoteException {
        zzcs remove = zzbrVar.zzahw().remove(this.zzfig);
        if (remove == null) {
            this.zzdzb.trySetResult(false);
            return;
        }
        remove.zzfid.zzc(zzbrVar.zzagn(), this.zzdzb);
        remove.zzfic.zzaim();
    }

    @Override // com.google.android.gms.common.api.internal.zzb, com.google.android.gms.common.api.internal.zza
    public final /* bridge */ /* synthetic */ void zzr(Status status) {
        super.zzr(status);
    }
}