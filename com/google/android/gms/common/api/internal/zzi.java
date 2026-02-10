package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.hyphenate.util.HanziToPinyin;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class zzi extends zzo {
    private final SparseArray<zza> zzfij;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class zza implements GoogleApiClient.OnConnectionFailedListener {
        public final int zzfik;
        public final GoogleApiClient zzfil;
        public final GoogleApiClient.OnConnectionFailedListener zzfim;

        public zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            this.zzfik = i;
            this.zzfil = googleApiClient;
            this.zzfim = onConnectionFailedListener;
            googleApiClient.registerConnectionFailedListener(this);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public final void onConnectionFailed(ConnectionResult connectionResult) {
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("beginFailureResolution for ");
            sb.append(valueOf);
            Log.d("AutoManageHelper", sb.toString());
            zzi.this.zzb(connectionResult, this.zzfik);
        }
    }

    private zzi(zzcg zzcgVar) {
        super(zzcgVar);
        this.zzfij = new SparseArray<>();
        this.zzfon.zza("AutoManageHelper", this);
    }

    public static zzi zza(zzcf zzcfVar) {
        zzcg zzb = zzb(zzcfVar);
        zzi zziVar = (zzi) zzb.zza("AutoManageHelper", zzi.class);
        return zziVar != null ? zziVar : new zzi(zzb);
    }

    private final zza zzbq(int i) {
        if (this.zzfij.size() <= i) {
            return null;
        }
        SparseArray<zza> sparseArray = this.zzfij;
        return sparseArray.get(sparseArray.keyAt(i));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.zzfij.size(); i++) {
            zza zzbq = zzbq(i);
            if (zzbq != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(zzbq.zzfik);
                printWriter.println(":");
                zzbq.zzfil.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzo, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        super.onStart();
        boolean z = this.mStarted;
        String valueOf = String.valueOf(this.zzfij);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
        sb.append("onStart ");
        sb.append(z);
        sb.append(HanziToPinyin.Token.SEPARATOR);
        sb.append(valueOf);
        Log.d("AutoManageHelper", sb.toString());
        if (this.zzfiv.get() == null) {
            for (int i = 0; i < this.zzfij.size(); i++) {
                zza zzbq = zzbq(i);
                if (zzbq != null) {
                    zzbq.zzfil.connect();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzo, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        super.onStop();
        for (int i = 0; i < this.zzfij.size(); i++) {
            zza zzbq = zzbq(i);
            if (zzbq != null) {
                zzbq.zzfil.disconnect();
            }
        }
    }

    public final void zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        com.google.android.gms.common.internal.zzbp.zzb(googleApiClient, "GoogleApiClient instance cannot be null");
        boolean z = this.zzfij.indexOfKey(i) < 0;
        StringBuilder sb = new StringBuilder(54);
        sb.append("Already managing a GoogleApiClient with id ");
        sb.append(i);
        com.google.android.gms.common.internal.zzbp.zza(z, sb.toString());
        zzp zzpVar = this.zzfiv.get();
        boolean z2 = this.mStarted;
        String valueOf = String.valueOf(zzpVar);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 49);
        sb2.append("starting AutoManage for client ");
        sb2.append(i);
        sb2.append(HanziToPinyin.Token.SEPARATOR);
        sb2.append(z2);
        sb2.append(HanziToPinyin.Token.SEPARATOR);
        sb2.append(valueOf);
        Log.d("AutoManageHelper", sb2.toString());
        this.zzfij.put(i, new zza(i, googleApiClient, onConnectionFailedListener));
        if (this.mStarted && zzpVar == null) {
            String valueOf2 = String.valueOf(googleApiClient);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 11);
            sb3.append("connecting ");
            sb3.append(valueOf2);
            Log.d("AutoManageHelper", sb3.toString());
            googleApiClient.connect();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.zzo
    public final void zza(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        zza zzaVar = this.zzfij.get(i);
        if (zzaVar != null) {
            zzbp(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = zzaVar.zzfim;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzo
    protected final void zzafw() {
        for (int i = 0; i < this.zzfij.size(); i++) {
            zza zzbq = zzbq(i);
            if (zzbq != null) {
                zzbq.zzfil.connect();
            }
        }
    }

    public final void zzbp(int i) {
        zza zzaVar = this.zzfij.get(i);
        this.zzfij.remove(i);
        if (zzaVar != null) {
            zzaVar.zzfil.unregisterConnectionFailedListener(zzaVar);
            zzaVar.zzfil.disconnect();
        }
    }
}