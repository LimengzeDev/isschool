package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzcps;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public final class zzbr<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zzx {
    private final zzh<O> zzfgr;
    private final Api.zze zzfkg;
    private boolean zzfmh;
    private /* synthetic */ zzbp zzfnt;
    private final Api.zzb zzfnv;
    private final zzah zzfnw;
    private final int zzfnz;
    private final zzcw zzfoa;
    private final Queue<zza> zzfnu = new LinkedList();
    private final Set<zzj> zzfnx = new HashSet();
    private final Map<zzcl<?>, zzcs> zzfny = new HashMap();
    private ConnectionResult zzfob = null;

    public zzbr(zzbp zzbpVar, GoogleApi<O> googleApi) {
        Handler handler;
        Context context;
        Handler handler2;
        this.zzfnt = zzbpVar;
        handler = zzbpVar.mHandler;
        Api.zze zza = googleApi.zza(handler.getLooper(), this);
        this.zzfkg = zza;
        if (zza instanceof com.google.android.gms.common.internal.zzby) {
            this.zzfnv = com.google.android.gms.common.internal.zzby.zzakp();
        } else {
            this.zzfnv = zza;
        }
        this.zzfgr = googleApi.zzafk();
        this.zzfnw = new zzah();
        this.zzfnz = googleApi.getInstanceId();
        if (!zza.zzaac()) {
            this.zzfoa = null;
            return;
        }
        context = zzbpVar.mContext;
        handler2 = zzbpVar.mHandler;
        this.zzfoa = googleApi.zza(context, handler2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzahu() {
        zzahx();
        zzi(ConnectionResult.zzffe);
        zzahz();
        for (zzcs zzcsVar : this.zzfny.values()) {
            try {
                zzcsVar.zzfic.zzb(this.zzfnv, new TaskCompletionSource<>());
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                this.zzfkg.disconnect();
            } catch (RemoteException unused2) {
            }
        }
        while (this.zzfkg.isConnected() && !this.zzfnu.isEmpty()) {
            zzb(this.zzfnu.remove());
        }
        zzaia();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzahv() {
        Handler handler;
        Handler handler2;
        long j;
        Handler handler3;
        Handler handler4;
        long j2;
        zzahx();
        this.zzfmh = true;
        this.zzfnw.zzagu();
        handler = this.zzfnt.mHandler;
        handler2 = this.zzfnt.mHandler;
        Message obtain = Message.obtain(handler2, 9, this.zzfgr);
        j = this.zzfnt.zzfmj;
        handler.sendMessageDelayed(obtain, j);
        handler3 = this.zzfnt.mHandler;
        handler4 = this.zzfnt.mHandler;
        Message obtain2 = Message.obtain(handler4, 11, this.zzfgr);
        j2 = this.zzfnt.zzfmi;
        handler3.sendMessageDelayed(obtain2, j2);
        this.zzfnt.zzfnn = -1;
    }

    private final void zzahz() {
        Handler handler;
        Handler handler2;
        if (this.zzfmh) {
            handler = this.zzfnt.mHandler;
            handler.removeMessages(11, this.zzfgr);
            handler2 = this.zzfnt.mHandler;
            handler2.removeMessages(9, this.zzfgr);
            this.zzfmh = false;
        }
    }

    private final void zzaia() {
        Handler handler;
        Handler handler2;
        Handler handler3;
        long j;
        handler = this.zzfnt.mHandler;
        handler.removeMessages(12, this.zzfgr);
        handler2 = this.zzfnt.mHandler;
        handler3 = this.zzfnt.mHandler;
        Message obtainMessage = handler3.obtainMessage(12, this.zzfgr);
        j = this.zzfnt.zzfnl;
        handler2.sendMessageDelayed(obtainMessage, j);
    }

    private final void zzb(zza zzaVar) {
        zzaVar.zza(this.zzfnw, zzaac());
        try {
            zzaVar.zza((zzbr<?>) this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.zzfkg.disconnect();
        }
    }

    private final void zzi(ConnectionResult connectionResult) {
        for (zzj zzjVar : this.zzfnx) {
            zzjVar.zza(this.zzfgr, connectionResult);
        }
        this.zzfnx.clear();
    }

    public final void connect() {
        Handler handler;
        int i;
        GoogleApiAvailability googleApiAvailability;
        Context context;
        int i2;
        int i3;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        if (this.zzfkg.isConnected() || this.zzfkg.isConnecting()) {
            return;
        }
        if (this.zzfkg.zzaff()) {
            i = this.zzfnt.zzfnn;
            if (i != 0) {
                zzbp zzbpVar = this.zzfnt;
                googleApiAvailability = zzbpVar.zzfhk;
                context = this.zzfnt.mContext;
                zzbpVar.zzfnn = googleApiAvailability.isGooglePlayServicesAvailable(context);
                i2 = this.zzfnt.zzfnn;
                if (i2 != 0) {
                    i3 = this.zzfnt.zzfnn;
                    onConnectionFailed(new ConnectionResult(i3, null));
                    return;
                }
            }
        }
        zzbv zzbvVar = new zzbv(this.zzfnt, this.zzfkg, this.zzfgr);
        if (this.zzfkg.zzaac()) {
            this.zzfoa.zza(zzbvVar);
        }
        this.zzfkg.zza(zzbvVar);
    }

    public final int getInstanceId() {
        return this.zzfnz;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean isConnected() {
        return this.zzfkg.isConnected();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        Handler handler;
        Handler handler2;
        Looper myLooper = Looper.myLooper();
        handler = this.zzfnt.mHandler;
        if (myLooper == handler.getLooper()) {
            zzahu();
            return;
        }
        handler2 = this.zzfnt.mHandler;
        handler2.post(new zzbs(this));
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        Handler handler;
        Object obj;
        zzak zzakVar;
        Handler handler2;
        Handler handler3;
        long j;
        Set set;
        zzak zzakVar2;
        Status status;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        zzcw zzcwVar = this.zzfoa;
        if (zzcwVar != null) {
            zzcwVar.zzain();
        }
        zzahx();
        this.zzfnt.zzfnn = -1;
        zzi(connectionResult);
        if (connectionResult.getErrorCode() == 4) {
            status = zzbp.zzfnk;
            zzv(status);
        } else if (this.zzfnu.isEmpty()) {
            this.zzfob = connectionResult;
        } else {
            obj = zzbp.zzaqc;
            synchronized (obj) {
                zzakVar = this.zzfnt.zzfnq;
                if (zzakVar != null) {
                    set = this.zzfnt.zzfnr;
                    if (set.contains(this.zzfgr)) {
                        zzakVar2 = this.zzfnt.zzfnq;
                        zzakVar2.zzb(connectionResult, this.zzfnz);
                        return;
                    }
                }
                if (this.zzfnt.zzc(connectionResult, this.zzfnz)) {
                    return;
                }
                if (connectionResult.getErrorCode() == 18) {
                    this.zzfmh = true;
                }
                if (this.zzfmh) {
                    handler2 = this.zzfnt.mHandler;
                    handler3 = this.zzfnt.mHandler;
                    Message obtain = Message.obtain(handler3, 9, this.zzfgr);
                    j = this.zzfnt.zzfmj;
                    handler2.sendMessageDelayed(obtain, j);
                    return;
                }
                String zzafv = this.zzfgr.zzafv();
                StringBuilder sb = new StringBuilder(String.valueOf(zzafv).length() + 38);
                sb.append("API: ");
                sb.append(zzafv);
                sb.append(" is not available on this device.");
                zzv(new Status(17, sb.toString()));
            }
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        Handler handler;
        Handler handler2;
        Looper myLooper = Looper.myLooper();
        handler = this.zzfnt.mHandler;
        if (myLooper == handler.getLooper()) {
            zzahv();
            return;
        }
        handler2 = this.zzfnt.mHandler;
        handler2.post(new zzbt(this));
    }

    public final void resume() {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        if (this.zzfmh) {
            connect();
        }
    }

    public final void signOut() {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        zzv(zzbp.zzfnj);
        this.zzfnw.zzagt();
        for (zzcl<?> zzclVar : this.zzfny.keySet()) {
            zza(new zzf(zzclVar, new TaskCompletionSource()));
        }
        zzi(new ConnectionResult(4));
        this.zzfkg.disconnect();
    }

    @Override // com.google.android.gms.common.api.internal.zzx
    public final void zza(ConnectionResult connectionResult, Api<?> api, boolean z) {
        Handler handler;
        Handler handler2;
        Looper myLooper = Looper.myLooper();
        handler = this.zzfnt.mHandler;
        if (myLooper == handler.getLooper()) {
            onConnectionFailed(connectionResult);
            return;
        }
        handler2 = this.zzfnt.mHandler;
        handler2.post(new zzbu(this, connectionResult));
    }

    public final void zza(zza zzaVar) {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        if (this.zzfkg.isConnected()) {
            zzb(zzaVar);
            zzaia();
            return;
        }
        this.zzfnu.add(zzaVar);
        ConnectionResult connectionResult = this.zzfob;
        if (connectionResult == null || !connectionResult.hasResolution()) {
            connect();
        } else {
            onConnectionFailed(this.zzfob);
        }
    }

    public final void zza(zzj zzjVar) {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        this.zzfnx.add(zzjVar);
    }

    public final boolean zzaac() {
        return this.zzfkg.zzaac();
    }

    public final Api.zze zzagn() {
        return this.zzfkg;
    }

    public final void zzahh() {
        Handler handler;
        GoogleApiAvailability googleApiAvailability;
        Context context;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        if (this.zzfmh) {
            zzahz();
            googleApiAvailability = this.zzfnt.zzfhk;
            context = this.zzfnt.mContext;
            zzv(googleApiAvailability.isGooglePlayServicesAvailable(context) == 18 ? new Status(8, "Connection timed out while waiting for Google Play services update to complete.") : new Status(8, "API failed to connect while resuming due to an unknown error."));
            this.zzfkg.disconnect();
        }
    }

    public final Map<zzcl<?>, zzcs> zzahw() {
        return this.zzfny;
    }

    public final void zzahx() {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        this.zzfob = null;
    }

    public final ConnectionResult zzahy() {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        return this.zzfob;
    }

    public final void zzaib() {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        if (this.zzfkg.isConnected() && this.zzfny.size() == 0) {
            if (this.zzfnw.zzags()) {
                zzaia();
            } else {
                this.zzfkg.disconnect();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzcps zzaic() {
        zzcw zzcwVar = this.zzfoa;
        if (zzcwVar == null) {
            return null;
        }
        return zzcwVar.zzaic();
    }

    public final void zzh(ConnectionResult connectionResult) {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        this.zzfkg.disconnect();
        onConnectionFailed(connectionResult);
    }

    public final void zzv(Status status) {
        Handler handler;
        handler = this.zzfnt.mHandler;
        com.google.android.gms.common.internal.zzbp.zza(handler);
        for (zza zzaVar : this.zzfnu) {
            zzaVar.zzr(status);
        }
        this.zzfnu.clear();
    }
}