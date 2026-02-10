package com.google.android.gms.common;

import java.lang.ref.WeakReference;

abstract class zzi extends zzg {
    private static final WeakReference<byte[]> zzffq = new WeakReference<>(null);
    private WeakReference<byte[]> zzffp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzi(byte[] bArr) {
        super(bArr);
        this.zzffp = zzffq;
    }

    @Override // com.google.android.gms.common.zzg
    final byte[] getBytes() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.zzffp.get();
            if (bArr == null) {
                bArr = zzafb();
                this.zzffp = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }

    protected abstract byte[] zzafb();
}