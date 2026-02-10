package com.google.android.gms.internal;

import java.io.UnsupportedEncodingException;

public class zzar extends zzp<String> {
    private final zzv<String> zzcd;

    public zzar(int i, String str, zzv<String> zzvVar, zzu zzuVar) {
        super(i, str, zzuVar);
        this.zzcd = zzvVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzp
    public final zzt<String> zza(zzn zznVar) {
        String str;
        try {
            str = new String(zznVar.data, zzam.zza(zznVar.zzy));
        } catch (UnsupportedEncodingException unused) {
            str = new String(zznVar.data);
        }
        return zzt.zza(str, zzam.zzb(zznVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzp
    public final /* synthetic */ void zza(String str) {
        this.zzcd.zzb(str);
    }
}