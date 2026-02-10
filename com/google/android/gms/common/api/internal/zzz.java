package com.google.android.gms.common.api.internal;

final class zzz implements Runnable {
    private /* synthetic */ zzy zzfkf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzz(zzy zzyVar) {
        this.zzfkf = zzyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzy.zza(this.zzfkf).lock();
        try {
            zzy.zzb(this.zzfkf);
        } finally {
            zzy.zza(this.zzfkf).unlock();
        }
    }
}