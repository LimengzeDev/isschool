package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzi<TResult> implements zzk<TResult> {
    private final Object mLock = new Object();
    private final Executor zzjqr;
    private OnSuccessListener<? super TResult> zzkgd;

    public zzi(Executor executor, OnSuccessListener<? super TResult> onSuccessListener) {
        this.zzjqr = executor;
        this.zzkgd = onSuccessListener;
    }

    @Override // com.google.android.gms.tasks.zzk
    public final void cancel() {
        synchronized (this.mLock) {
            this.zzkgd = null;
        }
    }

    @Override // com.google.android.gms.tasks.zzk
    public final void onComplete(Task<TResult> task) {
        if (task.isSuccessful()) {
            synchronized (this.mLock) {
                if (this.zzkgd == null) {
                    return;
                }
                this.zzjqr.execute(new zzj(this, task));
            }
        }
    }
}