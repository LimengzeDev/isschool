package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzbcr;
import com.google.android.gms.internal.zzcps;
import com.google.android.gms.internal.zzcpt;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;

public final class zzbd extends GoogleApiClient implements zzce {
    private final Context mContext;
    private final Looper zzakf;
    private final int zzfhi;
    private final GoogleApiAvailability zzfhk;
    private Api.zza<? extends zzcps, zzcpt> zzfhl;
    private boolean zzfho;
    private final Lock zzfkd;
    private com.google.android.gms.common.internal.zzq zzfki;
    private Map<Api<?>, Boolean> zzfkl;
    private final com.google.android.gms.common.internal.zzad zzfmf;
    private volatile boolean zzfmh;
    private final zzbi zzfmk;
    private zzby zzfml;
    final Map<Api.zzc<?>, Api.zze> zzfmm;
    private final ArrayList<zzw> zzfmp;
    private Integer zzfmq;
    final zzdj zzfms;
    private final com.google.android.gms.common.internal.zzae zzfmt;
    private zzcd zzfmg = null;
    final Queue<zzm<?, ?>> zzfkr = new LinkedList();
    private long zzfmi = 120000;
    private long zzfmj = 5000;
    Set<Scope> zzfmn = new HashSet();
    private final zzcn zzfmo = new zzcn();
    Set<zzdg> zzfmr = null;

    public zzbd(Context context, Lock lock, Looper looper, com.google.android.gms.common.internal.zzq zzqVar, GoogleApiAvailability googleApiAvailability, Api.zza<? extends zzcps, zzcpt> zzaVar, Map<Api<?>, Boolean> map, List<GoogleApiClient.ConnectionCallbacks> list, List<GoogleApiClient.OnConnectionFailedListener> list2, Map<Api.zzc<?>, Api.zze> map2, int i, int i2, ArrayList<zzw> arrayList, boolean z) {
        this.zzfmq = null;
        zzbe zzbeVar = new zzbe(this);
        this.zzfmt = zzbeVar;
        this.mContext = context;
        this.zzfkd = lock;
        this.zzfho = false;
        this.zzfmf = new com.google.android.gms.common.internal.zzad(looper, zzbeVar);
        this.zzakf = looper;
        this.zzfmk = new zzbi(this, looper);
        this.zzfhk = googleApiAvailability;
        this.zzfhi = i;
        if (i >= 0) {
            this.zzfmq = Integer.valueOf(i2);
        }
        this.zzfkl = map;
        this.zzfmm = map2;
        this.zzfmp = arrayList;
        this.zzfms = new zzdj(map2);
        for (GoogleApiClient.ConnectionCallbacks connectionCallbacks : list) {
            this.zzfmf.registerConnectionCallbacks(connectionCallbacks);
        }
        for (GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener : list2) {
            this.zzfmf.registerConnectionFailedListener(onConnectionFailedListener);
        }
        this.zzfki = zzqVar;
        this.zzfhl = zzaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resume() {
        this.zzfkd.lock();
        try {
            if (this.zzfmh) {
                zzahg();
            }
        } finally {
            this.zzfkd.unlock();
        }
    }

    public static int zza(Iterable<Api.zze> iterable, boolean z) {
        boolean z2 = false;
        boolean z3 = false;
        for (Api.zze zzeVar : iterable) {
            if (zzeVar.zzaac()) {
                z2 = true;
            }
            if (zzeVar.zzaal()) {
                z3 = true;
            }
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(GoogleApiClient googleApiClient, zzda zzdaVar, boolean z) {
        zzbcr.zzfwg.zzd(googleApiClient).setResultCallback(new zzbh(this, zzdaVar, z, googleApiClient));
    }

    private final void zzahg() {
        this.zzfmf.zzakg();
        this.zzfmg.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzahh() {
        this.zzfkd.lock();
        try {
            if (zzahi()) {
                zzahg();
            }
        } finally {
            this.zzfkd.unlock();
        }
    }

    private final void zzbt(int i) {
        Integer num = this.zzfmq;
        if (num == null) {
            this.zzfmq = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            String zzbu = zzbu(i);
            String zzbu2 = zzbu(this.zzfmq.intValue());
            StringBuilder sb = new StringBuilder(String.valueOf(zzbu).length() + 51 + String.valueOf(zzbu2).length());
            sb.append("Cannot use sign-in mode: ");
            sb.append(zzbu);
            sb.append(". Mode was already set to ");
            sb.append(zzbu2);
            throw new IllegalStateException(sb.toString());
        }
        if (this.zzfmg != null) {
            return;
        }
        boolean z = false;
        boolean z2 = false;
        for (Api.zze zzeVar : this.zzfmm.values()) {
            if (zzeVar.zzaac()) {
                z = true;
            }
            if (zzeVar.zzaal()) {
                z2 = true;
            }
        }
        int intValue = this.zzfmq.intValue();
        if (intValue != 1) {
            if (intValue == 2 && z) {
                if (this.zzfho) {
                    this.zzfmg = new zzad(this.mContext, this.zzfkd, this.zzakf, this.zzfhk, this.zzfmm, this.zzfki, this.zzfkl, this.zzfhl, this.zzfmp, this, true);
                    return;
                } else {
                    this.zzfmg = zzy.zza(this.mContext, this, this.zzfkd, this.zzakf, this.zzfhk, this.zzfmm, this.zzfki, this.zzfkl, this.zzfhl, this.zzfmp);
                    return;
                }
            }
        } else if (!z) {
            throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
        } else {
            if (z2) {
                throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
        }
        if (!this.zzfho || z2) {
            this.zzfmg = new zzbl(this.mContext, this, this.zzfkd, this.zzakf, this.zzfhk, this.zzfmm, this.zzfki, this.zzfkl, this.zzfhl, this.zzfmp, this);
        } else {
            this.zzfmg = new zzad(this.mContext, this.zzfkd, this.zzakf, this.zzfhk, this.zzfmm, this.zzfki, this.zzfkl, this.zzfhl, this.zzfmp, this, false);
        }
    }

    private static String zzbu(int i) {
        return i != 1 ? i != 2 ? i != 3 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final ConnectionResult blockingConnect() {
        boolean z = true;
        com.google.android.gms.common.internal.zzbp.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.zzfkd.lock();
        try {
            if (this.zzfhi >= 0) {
                if (this.zzfmq == null) {
                    z = false;
                }
                com.google.android.gms.common.internal.zzbp.zza(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.zzfmq;
                if (num == null) {
                    this.zzfmq = Integer.valueOf(zza(this.zzfmm.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            zzbt(this.zzfmq.intValue());
            this.zzfmf.zzakg();
            return this.zzfmg.blockingConnect();
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        com.google.android.gms.common.internal.zzbp.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        com.google.android.gms.common.internal.zzbp.zzb(timeUnit, "TimeUnit must not be null");
        this.zzfkd.lock();
        try {
            Integer num = this.zzfmq;
            if (num == null) {
                this.zzfmq = Integer.valueOf(zza(this.zzfmm.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            zzbt(this.zzfmq.intValue());
            this.zzfmf.zzakg();
            return this.zzfmg.blockingConnect(j, timeUnit);
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final PendingResult<Status> clearDefaultAccountAndReconnect() {
        com.google.android.gms.common.internal.zzbp.zza(isConnected(), "GoogleApiClient is not connected yet.");
        com.google.android.gms.common.internal.zzbp.zza(this.zzfmq.intValue() != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        zzda zzdaVar = new zzda(this);
        if (this.zzfmm.containsKey(zzbcr.zzdwo)) {
            zza(this, zzdaVar, false);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            GoogleApiClient build = new GoogleApiClient.Builder(this.mContext).addApi(zzbcr.API).addConnectionCallbacks(new zzbf(this, atomicReference, zzdaVar)).addOnConnectionFailedListener(new zzbg(this, zzdaVar)).setHandler(this.zzfmk).build();
            atomicReference.set(build);
            build.connect();
        }
        return zzdaVar;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect() {
        this.zzfkd.lock();
        try {
            if (this.zzfhi >= 0) {
                com.google.android.gms.common.internal.zzbp.zza(this.zzfmq != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.zzfmq;
                if (num == null) {
                    this.zzfmq = Integer.valueOf(zza(this.zzfmm.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            connect(this.zzfmq.intValue());
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect(int i) {
        this.zzfkd.lock();
        boolean z = true;
        if (i != 3 && i != 1 && i != 2) {
            z = false;
        }
        try {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Illegal sign-in mode: ");
            sb.append(i);
            com.google.android.gms.common.internal.zzbp.zzb(z, sb.toString());
            zzbt(i);
            zzahg();
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void disconnect() {
        this.zzfkd.lock();
        try {
            this.zzfms.release();
            zzcd zzcdVar = this.zzfmg;
            if (zzcdVar != null) {
                zzcdVar.disconnect();
            }
            this.zzfmo.release();
            for (zzm<?, ?> zzmVar : this.zzfkr) {
                zzmVar.zza((zzdm) null);
                zzmVar.cancel();
            }
            this.zzfkr.clear();
            if (this.zzfmg != null) {
                zzahi();
                this.zzfmf.zzakf();
            }
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.mContext);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.zzfmh);
        printWriter.append(" mWorkQueue.size()=").print(this.zzfkr.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.zzfms.zzfpr.size());
        zzcd zzcdVar = this.zzfmg;
        if (zzcdVar != null) {
            zzcdVar.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final ConnectionResult getConnectionResult(Api<?> api) {
        ConnectionResult connectionResult;
        this.zzfkd.lock();
        try {
            if (!isConnected() && !this.zzfmh) {
                throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            }
            if (this.zzfmm.containsKey(api.zzafe())) {
                ConnectionResult connectionResult2 = this.zzfmg.getConnectionResult(api);
                if (connectionResult2 == null) {
                    if (this.zzfmh) {
                        connectionResult = ConnectionResult.zzffe;
                    } else {
                        Log.w("GoogleApiClientImpl", zzahk());
                        Log.wtf("GoogleApiClientImpl", String.valueOf(api.getName()).concat(" requested in getConnectionResult is not connected but is not present in the failed  connections map"), new Exception());
                        connectionResult = new ConnectionResult(8, null);
                    }
                    return connectionResult;
                }
                return connectionResult2;
            }
            throw new IllegalArgumentException(String.valueOf(api.getName()).concat(" was never registered with GoogleApiClient"));
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final Looper getLooper() {
        return this.zzakf;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean hasConnectedApi(Api<?> api) {
        Api.zze zzeVar;
        return isConnected() && (zzeVar = this.zzfmm.get(api.zzafe())) != null && zzeVar.isConnected();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnected() {
        zzcd zzcdVar = this.zzfmg;
        return zzcdVar != null && zzcdVar.isConnected();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnecting() {
        zzcd zzcdVar = this.zzfmg;
        return zzcdVar != null && zzcdVar.isConnecting();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        return this.zzfmf.isConnectionCallbacksRegistered(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        return this.zzfmf.isConnectionFailedListenerRegistered(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void reconnect() {
        disconnect();
        connect();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzfmf.registerConnectionCallbacks(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzfmf.registerConnectionFailedListener(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void stopAutoManage(FragmentActivity fragmentActivity) {
        zzcf zzcfVar = new zzcf(fragmentActivity);
        if (this.zzfhi < 0) {
            throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
        }
        zzi.zza(zzcfVar).zzbp(this.zzfhi);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzfmf.unregisterConnectionCallbacks(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzfmf.unregisterConnectionFailedListener(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <C extends Api.zze> C zza(Api.zzc<C> zzcVar) {
        C c = (C) this.zzfmm.get(zzcVar);
        com.google.android.gms.common.internal.zzbp.zzb(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void zza(zzdg zzdgVar) {
        this.zzfkd.lock();
        try {
            if (this.zzfmr == null) {
                this.zzfmr = new HashSet();
            }
            this.zzfmr.add(zzdgVar);
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean zza(Api<?> api) {
        return this.zzfmm.containsKey(api.zzafe());
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean zza(zzcv zzcvVar) {
        zzcd zzcdVar = this.zzfmg;
        return zzcdVar != null && zzcdVar.zza(zzcvVar);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void zzafp() {
        zzcd zzcdVar = this.zzfmg;
        if (zzcdVar != null) {
            zzcdVar.zzafp();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzahi() {
        if (this.zzfmh) {
            this.zzfmh = false;
            this.zzfmk.removeMessages(2);
            this.zzfmk.removeMessages(1);
            zzby zzbyVar = this.zzfml;
            if (zzbyVar != null) {
                zzbyVar.unregister();
                this.zzfml = null;
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzahj() {
        this.zzfkd.lock();
        try {
            Set<zzdg> set = this.zzfmr;
            if (set != null) {
                return !set.isEmpty();
            }
            this.zzfkd.unlock();
            return false;
        } finally {
            this.zzfkd.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzahk() {
        StringWriter stringWriter = new StringWriter();
        dump("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void zzb(zzdg zzdgVar) {
        String str;
        Exception exc;
        this.zzfkd.lock();
        try {
            Set<zzdg> set = this.zzfmr;
            if (set == null) {
                str = "Attempted to remove pending transform when no transforms are registered.";
                exc = new Exception();
            } else if (set.remove(zzdgVar)) {
                if (!zzahj()) {
                    this.zzfmg.zzagi();
                }
            } else {
                str = "Failed to remove pending transform - this may lead to memory leaks!";
                exc = new Exception();
            }
            Log.wtf("GoogleApiClientImpl", str, exc);
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzc(ConnectionResult connectionResult) {
        if (!com.google.android.gms.common.zze.zze(this.mContext, connectionResult.getErrorCode())) {
            zzahi();
        }
        if (this.zzfmh) {
            return;
        }
        this.zzfmf.zzk(connectionResult);
        this.zzfmf.zzakf();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <A extends Api.zzb, R extends Result, T extends zzm<R, A>> T zzd(T t) {
        com.google.android.gms.common.internal.zzbp.zzb(t.zzafe() != null, "This task can not be enqueued (it's probably a Batch or malformed)");
        boolean containsKey = this.zzfmm.containsKey(t.zzafe());
        String name = t.zzafj() != null ? t.zzafj().getName() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(name);
        sb.append(" required for this call.");
        com.google.android.gms.common.internal.zzbp.zzb(containsKey, sb.toString());
        this.zzfkd.lock();
        try {
            zzcd zzcdVar = this.zzfmg;
            if (zzcdVar == null) {
                this.zzfkr.add(t);
            } else {
                t = (T) zzcdVar.zzd(t);
            }
            return t;
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <A extends Api.zzb, T extends zzm<? extends Result, A>> T zze(T t) {
        com.google.android.gms.common.internal.zzbp.zzb(t.zzafe() != null, "This task can not be executed (it's probably a Batch or malformed)");
        boolean containsKey = this.zzfmm.containsKey(t.zzafe());
        String name = t.zzafj() != null ? t.zzafj().getName() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(name);
        sb.append(" required for this call.");
        com.google.android.gms.common.internal.zzbp.zzb(containsKey, sb.toString());
        this.zzfkd.lock();
        try {
            if (this.zzfmg != null) {
                if (this.zzfmh) {
                    this.zzfkr.add(t);
                    while (!this.zzfkr.isEmpty()) {
                        zzm<?, ?> remove = this.zzfkr.remove();
                        this.zzfms.zzb(remove);
                        remove.zzt(Status.zzfhw);
                    }
                } else {
                    t = (T) this.zzfmg.zze(t);
                }
                return t;
            }
            throw new IllegalStateException("GoogleApiClient is not connected yet.");
        } finally {
            this.zzfkd.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzf(int i, boolean z) {
        if (i == 1 && !z && !this.zzfmh) {
            this.zzfmh = true;
            if (this.zzfml == null) {
                this.zzfml = GoogleApiAvailability.zza(this.mContext.getApplicationContext(), new zzbj(this));
            }
            zzbi zzbiVar = this.zzfmk;
            zzbiVar.sendMessageDelayed(zzbiVar.obtainMessage(1), this.zzfmi);
            zzbi zzbiVar2 = this.zzfmk;
            zzbiVar2.sendMessageDelayed(zzbiVar2.obtainMessage(2), this.zzfmj);
        }
        this.zzfms.zzair();
        this.zzfmf.zzce(i);
        this.zzfmf.zzakf();
        if (i == 2) {
            zzahg();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzj(Bundle bundle) {
        while (!this.zzfkr.isEmpty()) {
            zze(this.zzfkr.remove());
        }
        this.zzfmf.zzk(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <L> zzcj<L> zzp(L l) {
        this.zzfkd.lock();
        try {
            return this.zzfmo.zza(l, this.zzakf, "NO_TYPE");
        } finally {
            this.zzfkd.unlock();
        }
    }
}