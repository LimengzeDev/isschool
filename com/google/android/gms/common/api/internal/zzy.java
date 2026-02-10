package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzcps;
import com.google.android.gms.internal.zzcpt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

public final class zzy implements zzcd {
    private final Context mContext;
    private final Looper zzakf;
    private final zzbd zzfjt;
    private final zzbl zzfju;
    private final zzbl zzfjv;
    private final Map<Api.zzc<?>, zzbl> zzfjw;
    private final Api.zze zzfjy;
    private Bundle zzfjz;
    private final Lock zzfkd;
    private final Set<zzcv> zzfjx = Collections.newSetFromMap(new WeakHashMap());
    private ConnectionResult zzfka = null;
    private ConnectionResult zzfkb = null;
    private boolean zzfkc = false;
    private int zzfke = 0;

    private zzy(Context context, zzbd zzbdVar, Lock lock, Looper looper, com.google.android.gms.common.zze zzeVar, Map<Api.zzc<?>, Api.zze> map, Map<Api.zzc<?>, Api.zze> map2, com.google.android.gms.common.internal.zzq zzqVar, Api.zza<? extends zzcps, zzcpt> zzaVar, Api.zze zzeVar2, ArrayList<zzw> arrayList, ArrayList<zzw> arrayList2, Map<Api<?>, Boolean> map3, Map<Api<?>, Boolean> map4) {
        this.mContext = context;
        this.zzfjt = zzbdVar;
        this.zzfkd = lock;
        this.zzakf = looper;
        this.zzfjy = zzeVar2;
        this.zzfju = new zzbl(context, zzbdVar, lock, looper, zzeVar, map2, null, map4, null, arrayList2, new zzaa(this, null));
        this.zzfjv = new zzbl(context, zzbdVar, lock, looper, zzeVar, map, zzqVar, map3, zzaVar, arrayList, new zzab(this, null));
        ArrayMap arrayMap = new ArrayMap();
        for (Api.zzc<?> zzcVar : map2.keySet()) {
            arrayMap.put(zzcVar, this.zzfju);
        }
        for (Api.zzc<?> zzcVar2 : map.keySet()) {
            arrayMap.put(zzcVar2, this.zzfjv);
        }
        this.zzfjw = Collections.unmodifiableMap(arrayMap);
    }

    public static zzy zza(Context context, zzbd zzbdVar, Lock lock, Looper looper, com.google.android.gms.common.zze zzeVar, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzq zzqVar, Map<Api<?>, Boolean> map2, Api.zza<? extends zzcps, zzcpt> zzaVar, ArrayList<zzw> arrayList) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        Api.zze zzeVar2 = null;
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api.zze value = entry.getValue();
            if (value.zzaal()) {
                zzeVar2 = value;
            }
            boolean zzaac = value.zzaac();
            Api.zzc<?> key = entry.getKey();
            if (zzaac) {
                arrayMap.put(key, value);
            } else {
                arrayMap2.put(key, value);
            }
        }
        com.google.android.gms.common.internal.zzbp.zza(!arrayMap.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        for (Api<?> api : map2.keySet()) {
            Api.zzc<?> zzafe = api.zzafe();
            if (arrayMap.containsKey(zzafe)) {
                arrayMap3.put(api, map2.get(api));
            } else if (!arrayMap2.containsKey(zzafe)) {
                throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
            } else {
                arrayMap4.put(api, map2.get(api));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            zzw zzwVar = arrayList.get(i);
            i++;
            zzw zzwVar2 = zzwVar;
            if (arrayMap3.containsKey(zzwVar2.zzfdf)) {
                arrayList2.add(zzwVar2);
            } else if (!arrayMap4.containsKey(zzwVar2.zzfdf)) {
                throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            } else {
                arrayList3.add(zzwVar2);
            }
        }
        return new zzy(context, zzbdVar, lock, looper, zzeVar, arrayMap, arrayMap2, zzqVar, zzaVar, zzeVar2, arrayList2, arrayList3, arrayMap3, arrayMap4);
    }

    public static /* synthetic */ Lock zza(zzy zzyVar) {
        return zzyVar.zzfkd;
    }

    private final void zza(ConnectionResult connectionResult) {
        int i = this.zzfke;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.zzfke = 0;
            }
            this.zzfjt.zzc(connectionResult);
        }
        zzagk();
        this.zzfke = 0;
    }

    public final void zzagj() {
        if (!zzb(this.zzfka)) {
            if (this.zzfka != null && zzb(this.zzfkb)) {
                this.zzfjv.disconnect();
                zza(this.zzfka);
                return;
            }
            ConnectionResult connectionResult = this.zzfka;
            if (connectionResult == null || this.zzfkb == null) {
                return;
            }
            if (this.zzfjv.zzfne < this.zzfju.zzfne) {
                connectionResult = this.zzfkb;
            }
            zza(connectionResult);
        } else if (!zzb(this.zzfkb) && !zzagl()) {
            ConnectionResult connectionResult2 = this.zzfkb;
            if (connectionResult2 != null) {
                if (this.zzfke == 1) {
                    zzagk();
                    return;
                }
                zza(connectionResult2);
                this.zzfju.disconnect();
            }
        } else {
            int i = this.zzfke;
            if (i != 1) {
                if (i != 2) {
                    Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                    this.zzfke = 0;
                }
                this.zzfjt.zzj(this.zzfjz);
            }
            zzagk();
            this.zzfke = 0;
        }
    }

    private final void zzagk() {
        for (zzcv zzcvVar : this.zzfjx) {
            zzcvVar.zzaak();
        }
        this.zzfjx.clear();
    }

    private final boolean zzagl() {
        ConnectionResult connectionResult = this.zzfkb;
        return connectionResult != null && connectionResult.getErrorCode() == 4;
    }

    private final PendingIntent zzagm() {
        if (this.zzfjy == null) {
            return null;
        }
        return PendingIntent.getActivity(this.mContext, System.identityHashCode(this.zzfjt), this.zzfjy.zzaam(), 134217728);
    }

    public static /* synthetic */ void zzb(zzy zzyVar) {
        zzyVar.zzagj();
    }

    private static boolean zzb(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.isSuccess();
    }

    public final void zze(int i, boolean z) {
        this.zzfjt.zzf(i, z);
        this.zzfkb = null;
        this.zzfka = null;
    }

    private final boolean zzf(zzm<? extends Result, ? extends Api.zzb> zzmVar) {
        Api.zzc<? extends Api.zzb> zzafe = zzmVar.zzafe();
        com.google.android.gms.common.internal.zzbp.zzb(this.zzfjw.containsKey(zzafe), "GoogleApiClient is not configured to use the API required for this call.");
        return this.zzfjw.get(zzafe).equals(this.zzfjv);
    }

    public final void zzi(Bundle bundle) {
        Bundle bundle2 = this.zzfjz;
        if (bundle2 == null) {
            this.zzfjz = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final ConnectionResult blockingConnect() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void connect() {
        this.zzfke = 2;
        this.zzfkc = false;
        this.zzfkb = null;
        this.zzfka = null;
        this.zzfju.connect();
        this.zzfjv.connect();
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void disconnect() {
        this.zzfkb = null;
        this.zzfka = null;
        this.zzfke = 0;
        this.zzfju.disconnect();
        this.zzfjv.disconnect();
        zzagk();
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.zzfjv.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.zzfju.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final ConnectionResult getConnectionResult(Api<?> api) {
        return this.zzfjw.get(api.zzafe()).equals(this.zzfjv) ? zzagl() ? new ConnectionResult(4, zzagm()) : this.zzfjv.getConnectionResult(api) : this.zzfju.getConnectionResult(api);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x001e, code lost:
        if (r2.zzfke == 1) goto L12;
     */
    @Override // com.google.android.gms.common.api.internal.zzcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isConnected() {
        this.zzfkd.lock();
        try {
            boolean z = true;
            if (this.zzfju.isConnected()) {
                if (!this.zzfjv.isConnected() && !zzagl()) {
                }
                return z;
            }
            z = false;
            return z;
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final boolean isConnecting() {
        this.zzfkd.lock();
        try {
            return this.zzfke == 2;
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final boolean zza(zzcv zzcvVar) {
        this.zzfkd.lock();
        try {
            if ((!isConnecting() && !isConnected()) || this.zzfjv.isConnected()) {
                this.zzfkd.unlock();
                return false;
            }
            this.zzfjx.add(zzcvVar);
            if (this.zzfke == 0) {
                this.zzfke = 1;
            }
            this.zzfkb = null;
            this.zzfjv.connect();
            return true;
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void zzafp() {
        this.zzfkd.lock();
        try {
            boolean isConnecting = isConnecting();
            this.zzfjv.disconnect();
            this.zzfkb = new ConnectionResult(4);
            if (isConnecting) {
                new Handler(this.zzakf).post(new zzz(this));
            } else {
                zzagk();
            }
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final void zzagi() {
        this.zzfju.zzagi();
        this.zzfjv.zzagi();
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final <A extends Api.zzb, R extends Result, T extends zzm<R, A>> T zzd(T t) {
        if (zzf((zzm<? extends Result, ? extends Api.zzb>) t)) {
            if (zzagl()) {
                t.zzt(new Status(4, null, zzagm()));
                return t;
            }
            return (T) this.zzfjv.zzd(t);
        }
        return (T) this.zzfju.zzd(t);
    }

    @Override // com.google.android.gms.common.api.internal.zzcd
    public final <A extends Api.zzb, T extends zzm<? extends Result, A>> T zze(T t) {
        if (zzf((zzm<? extends Result, ? extends Api.zzb>) t)) {
            if (zzagl()) {
                t.zzt(new Status(4, null, zzagm()));
                return t;
            }
            return (T) this.zzfjv.zze(t);
        }
        return (T) this.zzfju.zze(t);
    }
}