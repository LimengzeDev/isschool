package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.zzs;
import java.util.ArrayList;
import java.util.List;

public final class Batch extends zzs<BatchResult> {
    private final Object mLock;
    private int zzfgj;
    private boolean zzfgk;
    private boolean zzfgl;
    private final PendingResult<?>[] zzfgm;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class Builder {
        private GoogleApiClient zzepa;
        private List<PendingResult<?>> zzfgo = new ArrayList();

        public Builder(GoogleApiClient googleApiClient) {
            this.zzepa = googleApiClient;
        }

        public final <R extends Result> BatchResultToken<R> add(PendingResult<R> pendingResult) {
            BatchResultToken<R> batchResultToken = new BatchResultToken<>(this.zzfgo.size());
            this.zzfgo.add(pendingResult);
            return batchResultToken;
        }

        public final Batch build() {
            return new Batch(this.zzfgo, this.zzepa, null);
        }
    }

    private Batch(List<PendingResult<?>> list, GoogleApiClient googleApiClient) {
        super(googleApiClient);
        this.mLock = new Object();
        int size = list.size();
        this.zzfgj = size;
        PendingResult<?>[] pendingResultArr = new PendingResult[size];
        this.zzfgm = pendingResultArr;
        if (list.isEmpty()) {
            setResult(new BatchResult(Status.zzfhu, pendingResultArr));
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            PendingResult<?> pendingResult = list.get(i);
            this.zzfgm[i] = pendingResult;
            pendingResult.zza(new zza(this));
        }
    }

    /* synthetic */ Batch(List list, GoogleApiClient googleApiClient, zza zzaVar) {
        this(list, googleApiClient);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean zza(Batch batch, boolean z) {
        batch.zzfgl = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int zzb(Batch batch) {
        int i = batch.zzfgj;
        batch.zzfgj = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean zzb(Batch batch, boolean z) {
        batch.zzfgk = true;
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zzs, com.google.android.gms.common.api.PendingResult
    public final void cancel() {
        super.cancel();
        for (PendingResult<?> pendingResult : this.zzfgm) {
            pendingResult.cancel();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzs
    /* renamed from: createFailedResult */
    public final BatchResult zzb(Status status) {
        return new BatchResult(status, this.zzfgm);
    }
}