package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zza<TResult, TContinuationResult> implements zzk<TResult> {
    private final Executor zzjqr;
    private final Continuation<TResult, TContinuationResult> zzkfu;
    private final zzn<TContinuationResult> zzkfv;

    public zza(Executor executor, Continuation<TResult, TContinuationResult> continuation, zzn<TContinuationResult> zznVar) {
        this.zzjqr = executor;
        this.zzkfu = continuation;
        this.zzkfv = zznVar;
    }

    @Override // com.google.android.gms.tasks.zzk
    public final void cancel() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.zzk
    public final void onComplete(Task<TResult> task) {
        this.zzjqr.execute(new zzb(this, task));
    }
}