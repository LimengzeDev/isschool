package com.google.android.gms.tasks;

final class zzf implements Runnable {
    private /* synthetic */ Task zzkfw;
    private /* synthetic */ zze zzkga;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzf(zze zzeVar, Task task) {
        this.zzkga = zzeVar;
        this.zzkfw = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnCompleteListener onCompleteListener;
        OnCompleteListener onCompleteListener2;
        obj = this.zzkga.mLock;
        synchronized (obj) {
            onCompleteListener = this.zzkga.zzkfz;
            if (onCompleteListener != null) {
                onCompleteListener2 = this.zzkga.zzkfz;
                onCompleteListener2.onComplete(this.zzkfw);
            }
        }
    }
}