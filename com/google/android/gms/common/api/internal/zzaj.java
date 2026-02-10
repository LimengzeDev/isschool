package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: Add missing generic type declarations: [TResult] */
public final class zzaj<TResult> implements OnCompleteListener<TResult> {
    private /* synthetic */ TaskCompletionSource zzeji;
    private /* synthetic */ zzah zzflc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaj(zzah zzahVar, TaskCompletionSource taskCompletionSource) {
        this.zzflc = zzahVar;
        this.zzeji = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<TResult> task) {
        Map map;
        map = this.zzflc.zzfla;
        map.remove(this.zzeji);
    }
}