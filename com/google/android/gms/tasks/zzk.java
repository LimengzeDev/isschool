package com.google.android.gms.tasks;

/* JADX INFO: Access modifiers changed from: package-private */
public interface zzk<TResult> {
    void cancel();

    void onComplete(Task<TResult> task);
}