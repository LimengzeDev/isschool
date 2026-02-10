package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzbe implements com.google.android.gms.common.internal.zzae {
    private /* synthetic */ zzbd zzfmu;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbe(zzbd zzbdVar) {
        this.zzfmu = zzbdVar;
    }

    @Override // com.google.android.gms.common.internal.zzae
    public final boolean isConnected() {
        return this.zzfmu.isConnected();
    }

    @Override // com.google.android.gms.common.internal.zzae
    public final Bundle zzaeh() {
        return null;
    }
}