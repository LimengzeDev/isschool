package com.google.android.gms.internal;

import android.os.RemoteException;

public final class zzbvi extends zzbvd<String> {
    public zzbvi(int i, String str, String str2) {
        super(0, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.zzbvd
    /* renamed from: zze */
    public final String zza(zzbvl zzbvlVar) {
        try {
            return zzbvlVar.getStringFlagValue(getKey(), zzil(), getSource());
        } catch (RemoteException unused) {
            return zzil();
        }
    }
}