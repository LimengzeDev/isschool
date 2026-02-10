package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzai implements PendingResult.zza {
    private /* synthetic */ zzs zzflb;
    private /* synthetic */ zzah zzflc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzai(zzah zzahVar, zzs zzsVar) {
        this.zzflc = zzahVar;
        this.zzflb = zzsVar;
    }

    @Override // com.google.android.gms.common.api.PendingResult.zza
    public final void zzq(Status status) {
        Map map;
        map = this.zzflc.zzfkz;
        map.remove(this.zzflb);
    }
}