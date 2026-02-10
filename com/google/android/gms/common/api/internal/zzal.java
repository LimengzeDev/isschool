package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.data.DataHolder;

public abstract class zzal<L> implements zzcm<L> {
    private final DataHolder zzfle;

    protected zzal(DataHolder dataHolder) {
        this.zzfle = dataHolder;
    }

    protected abstract void zza(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.common.api.internal.zzcm
    public final void zzagx() {
        DataHolder dataHolder = this.zzfle;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcm
    public final void zzq(L l) {
        zza(l, this.zzfle);
    }
}