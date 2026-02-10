package com.google.android.gms.common.api.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Set;

public final class zzj {
    private int zzfip;
    private final TaskCompletionSource<Void> zzfio = new TaskCompletionSource<>();
    private boolean zzfiq = false;
    private final ArrayMap<zzh<?>, ConnectionResult> zzfgi = new ArrayMap<>();

    public zzj(Iterable<? extends GoogleApi<?>> iterable) {
        for (GoogleApi<?> googleApi : iterable) {
            this.zzfgi.put(googleApi.zzafk(), (Object) null);
        }
        this.zzfip = this.zzfgi.keySet().size();
    }

    public final Task<Void> getTask() {
        return this.zzfio.getTask();
    }

    public final void zza(zzh<?> zzhVar, ConnectionResult connectionResult) {
        this.zzfgi.put(zzhVar, connectionResult);
        this.zzfip--;
        if (!connectionResult.isSuccess()) {
            this.zzfiq = true;
        }
        if (this.zzfip == 0) {
            if (!this.zzfiq) {
                this.zzfio.setResult(null);
                return;
            }
            this.zzfio.setException(new AvailabilityException(this.zzfgi));
        }
    }

    public final Set<zzh<?>> zzafx() {
        return this.zzfgi.keySet();
    }

    public final void zzafy() {
        this.zzfio.setResult(null);
    }
}