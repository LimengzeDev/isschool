package com.google.android.gms.tasks;

final class zzh implements Runnable {
    private /* synthetic */ Task zzkfw;
    private /* synthetic */ zzg zzkgc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzh(zzg zzgVar, Task task) {
        this.zzkgc = zzgVar;
        this.zzkfw = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnFailureListener onFailureListener;
        OnFailureListener onFailureListener2;
        obj = this.zzkgc.mLock;
        synchronized (obj) {
            onFailureListener = this.zzkgc.zzkgb;
            if (onFailureListener != null) {
                onFailureListener2 = this.zzkgc.zzkgb;
                onFailureListener2.onFailure(this.zzkfw.getException());
            }
        }
    }
}