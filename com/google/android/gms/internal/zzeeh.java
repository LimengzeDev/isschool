package com.google.android.gms.internal;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzeeh {
    private final byte[] buffer;
    private final zzeeo zznbi;

    private zzeeh(int i) {
        byte[] bArr = new byte[i];
        this.buffer = bArr;
        this.zznbi = zzeeo.zzau(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzeeh(int i, zzeed zzeedVar) {
        this(i);
    }

    public final zzeec zzcbw() {
        this.zznbi.zzccm();
        return new zzeej(this.buffer);
    }

    public final zzeeo zzcbx() {
        return this.zznbi;
    }
}