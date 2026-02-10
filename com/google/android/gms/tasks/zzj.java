package com.google.android.gms.tasks;

final class zzj implements Runnable {
    private /* synthetic */ Task zzkfw;
    private /* synthetic */ zzi zzkge;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzj(zzi zziVar, Task task) {
        this.zzkge = zziVar;
        this.zzkfw = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnSuccessListener onSuccessListener;
        OnSuccessListener onSuccessListener2;
        obj = this.zzkge.mLock;
        synchronized (obj) {
            onSuccessListener = this.zzkge.zzkgd;
            if (onSuccessListener != null) {
                onSuccessListener2 = this.zzkge.zzkgd;
                onSuccessListener2.onSuccess(this.zzkfw.getResult());
            }
        }
    }
}