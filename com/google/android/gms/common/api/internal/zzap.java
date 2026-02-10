package com.google.android.gms.common.api.internal;

final class zzap extends zzbm {
    private /* synthetic */ zzao zzfli;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzap(zzao zzaoVar, zzbk zzbkVar) {
        super(zzbkVar);
        this.zzfli = zzaoVar;
    }

    @Override // com.google.android.gms.common.api.internal.zzbm
    public final void zzagz() {
        this.zzfli.onConnectionSuspended(1);
    }
}