package com.google.android.gms.internal;

import android.os.RemoteException;

public final class zzbvh extends zzbvd<Long> {
    public zzbvh(int i, String str, Long l) {
        super(0, str, l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.zzbvd
    /* renamed from: zzd */
    public final Long zza(zzbvl zzbvlVar) {
        try {
            return Long.valueOf(zzbvlVar.getLongFlagValue(getKey(), zzil().longValue(), getSource()));
        } catch (RemoteException unused) {
            return zzil();
        }
    }
}