package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzbdy;
import com.google.android.gms.internal.zzcps;
import com.google.android.gms.internal.zzcpt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public final class zzad implements zzcd {
    private final Looper zzakf;
    private final zzbp zzfgu;
    private final Lock zzfkd;
    private final com.google.android.gms.common.internal.zzq zzfki;
    private final Map<Api<?>, Boolean> zzfkl;
    private final zzbd zzfkm;
    private final com.google.android.gms.common.zze zzfkn;
    private final Condition zzfko;
    private final boolean zzfkp;
    private final boolean zzfkq;
    private boolean zzfks;
    private Map<zzh<?>, ConnectionResult> zzfkt;
    private Map<zzh<?>, ConnectionResult> zzfku;
    private zzag zzfkv;
    private ConnectionResult zzfkw;
    private final Map<Api.zzc<?>, zzac<?>> zzfkj = new HashMap();
    private final Map<Api.zzc<?>, zzac<?>> zzfkk = new HashMap();
    private final Queue<zzm<?, ?>> zzfkr = new LinkedList();

    public zzad(Context context, Lock lock, Looper looper, com.google.android.gms.common.zze zzeVar, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzq zzqVar, Map<Api<?>, Boolean> map2, Api.zza<? extends zzcps, zzcpt> zzaVar, ArrayList<zzw> arrayList, zzbd zzbdVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        this.zzfkd = lock;
        this.zzakf = looper;
        this.zzfko = lock.newCondition();
        this.zzfkn = zzeVar;
        this.zzfkm = zzbdVar;
        this.zzfkl = map2;
        this.zzfki = zzqVar;
        this.zzfkp = z;
        HashMap hashMap = new HashMap();
        for (Api<?> api : map2.keySet()) {
            hashMap.put(api.zzafe(), api);
        }
        HashMap hashMap2 = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            zzw zzwVar = arrayList.get(i);
            i++;
            zzw zzwVar2 = zzwVar;
            hashMap2.put(zzwVar2.zzfdf, zzwVar2);
        }
        boolean z5 = false;
        boolean z6 = true;
        boolean z7 = false;
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api api2 = (Api) hashMap.get(entry.getKey());
            Api.zze value = entry.getValue();
            if (value.zzaff()) {
                z4 = z6;
                if (this.zzfkl.get(api2).booleanValue()) {
                    z3 = z7;
                    z2 = true;
                } else {
                    z2 = true;
                    z3 = true;
                }
            } else {
                z2 = z5;
                z3 = z7;
                z4 = false;
            }
            zzac<?> zzacVar = new zzac<>(context, api2, looper, value, (zzw) hashMap2.get(api2), zzqVar, zzaVar);
            this.zzfkj.put(entry.getKey(), zzacVar);
            if (value.zzaac()) {
                this.zzfkk.put(entry.getKey(), zzacVar);
            }
            z5 = z2;
            z6 = z4;
            z7 = z3;
        }
        this.zzfkq = (!z5 || z6 || z7) ? false : true;
        this.zzfgu = zzbp.zzaho();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zza(zzac<?> zzacVar, ConnectionResult connectionResult) {
        return !connectionResult.isSuccess() && !connectionResult.hasResolution() && this.zzfkl.get(zzacVar.zzafj()).booleanValue() && zzacVar.zzagn().zzaff() && this.zzfkn.isUserResolvableError(connectionResult.getErrorCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean zza(zzad zzadVar, boolean z) {
        zzadVar.zzfks = false;
        return false;
    }

    private final boolean zzago() {
        this.zzfkd.lock();
        try {
            if (this.zzfks && this.zzfkp) {
                for (Api.zzc<?> zzcVar : this.zzfkk.keySet()) {
                    ConnectionResult zzb = zzb(zzcVar);
                    if (zzb != null) {
                        if (!zzb.isSuccess()) {
                        }
                    }
                }
                this.zzfkd.unlock();
                return true;
            }
            return false;
        } finally {
            this.zzfkd.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzagp() {
        if (this.zzfki == null) {
            this.zzfkm.zzfmn = Collections.emptySet();
            return;
        }
        HashSet hashSet = new HashSet(this.zzfki.zzajs());
        Map<Api<?>, com.google.android.gms.common.internal.zzs> zzaju = this.zzfki.zzaju();
        for (Api<?> api : zzaju.keySet()) {
            ConnectionResult connectionResult = getConnectionResult(api);
            if (connectionResult != null && connectionResult.isSuccess()) {
                hashSet.addAll(zzaju.get(api).zzecl);
            }
        }
        this.zzfkm.zzfmn = hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzagq() {
        while (!this.zzfkr.isEmpty()) {
            zze((zzad) this.zzfkr.remove());
        }
        this.zzfkm.zzj(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConnectionResult zzagr() {
        int i = 0;
        ConnectionResult connectionResult = null;
        ConnectionResult connectionResult2 = null;
        int i2 = 0;
        for (zzac<?> zzacVar : this.zzfkj.values()) {
            Api<?> zzafj = zzacVar.zzafj();
            ConnectionResult connectionResult3 = this.zzfkt.get(zzacVar.zzafk());
            if (!connectionResult3.isSuccess() && (!this.zzfkl.get(zzafj).booleanValue() || connectionResult3.hasResolution() || this.zzfkn.isUserResolvableError(connectionResult3.getErrorCode()))) {
                if (connectionResult3.getErrorCode() == 4 && this.zzfkp) {
                    int priority = zzafj.zzafc().getPriority();
                    if (connectionResult2 == null || i2 > priority) {
                        connectionResult2 = connectionResult3;
                        i2 = priority;
                    }
                } else {
                    int priority2 = zzafj.zzafc().getPriority();
                    if (connectionResult == null || i > priority2) {
                        connectionResult = connectionResult3;
                        i = priority2;
                    }
                }
            }
        }
        return (connectionResult == null || connectionResult2 == null || i <= i2) ? connectionResult : connectionResult2;
    }

    private final ConnectionResult zzb(Api.zzc<?> zzcVar) {
        this.zzfkd.lock();
        try {
            zzac<?> zzacVar = this.zzfkj.get(zzcVar);
            Map<zzh<?>, ConnectionResult> map = this.zzfkt;
            if (map == null || zzacVar == null) {
                this.zzfkd.unlock();
                return null;
            }
            return map.get(zzacVar.zzafk());
        } finally {
            this.zzfkd.unlock();
        }
    }

    private final <T extends zzm<? extends Result, ? extends Api.zzb>> boolean zzg(T t) {
        Api.zzc<?> zzafe = t.zzafe();
        ConnectionResult zzb = zzb(zzafe);
        if (zzb == null || zzb.getErrorCode() != 4) {
            return false;
        }
        t.zzt(new Status(4, null, this.zzfgu.zza(this.zzfkj.get(zzafe).zzafk(), System.identityHashCode(this.zzfkm))));
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final ConnectionResult blockingConnect() {
        connect();
        while (isConnecting()) {
            try {
                this.zzfko.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (isConnected()) {
            return ConnectionResult.zzffe;
        }
        ConnectionResult connectionResult = this.zzfkw;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        connect();
        long nanos = timeUnit.toNanos(j);
        while (isConnecting()) {
            if (nanos <= 0) {
                disconnect();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.zzfko.awaitNanos(nanos);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        if (isConnected()) {
            return ConnectionResult.zzffe;
        }
        ConnectionResult connectionResult = this.zzfkw;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void connect() {
        this.zzfkd.lock();
        try {
            if (!this.zzfks) {
                this.zzfks = true;
                this.zzfkt = null;
                this.zzfku = null;
                this.zzfkv = null;
                this.zzfkw = null;
                this.zzfgu.zzafw();
                this.zzfgu.zza(this.zzfkj.values()).addOnCompleteListener(new zzbdy(this.zzakf), new zzaf(this));
            }
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void disconnect() {
        this.zzfkd.lock();
        try {
            this.zzfks = false;
            this.zzfkt = null;
            this.zzfku = null;
            zzag zzagVar = this.zzfkv;
            if (zzagVar != null) {
                zzagVar.cancel();
                this.zzfkv = null;
            }
            this.zzfkw = null;
            while (!this.zzfkr.isEmpty()) {
                zzm<?, ?> remove = this.zzfkr.remove();
                remove.zza((zzdm) null);
                remove.cancel();
            }
            this.zzfko.signalAll();
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final ConnectionResult getConnectionResult(Api<?> api) {
        return zzb(api.zzafe());
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final boolean isConnected() {
        boolean z;
        this.zzfkd.lock();
        try {
            if (this.zzfkt != null) {
                if (this.zzfkw == null) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final boolean isConnecting() {
        boolean z;
        this.zzfkd.lock();
        try {
            if (this.zzfkt == null) {
                if (this.zzfks) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final boolean zza(zzcv zzcvVar) {
        this.zzfkd.lock();
        try {
            if (!this.zzfks || zzago()) {
                this.zzfkd.unlock();
                return false;
            }
            this.zzfgu.zzafw();
            this.zzfkv = new zzag(this, zzcvVar);
            this.zzfgu.zza(this.zzfkk.values()).addOnCompleteListener(new zzbdy(this.zzakf), this.zzfkv);
            this.zzfkd.unlock();
            return true;
        } catch (Throwable th) {
            this.zzfkd.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void zzafp() {
        this.zzfkd.lock();
        try {
            this.zzfgu.zzafp();
            zzag zzagVar = this.zzfkv;
            if (zzagVar != null) {
                zzagVar.cancel();
                this.zzfkv = null;
            }
            if (this.zzfku == null) {
                this.zzfku = new ArrayMap(this.zzfkk.size());
            }
            ConnectionResult connectionResult = new ConnectionResult(4);
            for (zzac<?> zzacVar : this.zzfkk.values()) {
                this.zzfku.put(zzacVar.zzafk(), connectionResult);
            }
            Map<zzh<?>, ConnectionResult> map = this.zzfkt;
            if (map != null) {
                map.putAll(this.zzfku);
            }
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void zzagi() {
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final <A extends Api.zzb, R extends Result, T extends zzm<R, A>> T zzd(T t) {
        if (this.zzfkp && zzg((zzad) t)) {
            return t;
        }
        if (isConnected()) {
            this.zzfkm.zzfms.zzb(t);
            return (T) this.zzfkj.get(t.zzafe()).zza((zzac<?>) t);
        }
        this.zzfkr.add(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final <A extends Api.zzb, T extends zzm<? extends Result, A>> T zze(T t) {
        Api.zzc<A> zzafe = t.zzafe();
        if (this.zzfkp && zzg((zzad) t)) {
            return t;
        }
        this.zzfkm.zzfms.zzb(t);
        return (T) this.zzfkj.get(zzafe).zzb((zzac<?>) t);
    }
}