package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;

public abstract class zzo extends LifecycleCallback implements DialogInterface.OnCancelListener {
    protected volatile boolean mStarted;
    protected final GoogleApiAvailability zzfhk;
    protected final AtomicReference<zzp> zzfiv;
    private final Handler zzfiw;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzo(zzcg zzcgVar) {
        this(zzcgVar, GoogleApiAvailability.getInstance());
    }

    private zzo(zzcg zzcgVar, GoogleApiAvailability googleApiAvailability) {
        super(zzcgVar);
        this.zzfiv = new AtomicReference<>(null);
        this.zzfiw = new Handler(Looper.getMainLooper());
        this.zzfhk = googleApiAvailability;
    }

    private static int zza(zzp zzpVar) {
        if (zzpVar == null) {
            return -1;
        }
        return zzpVar.zzagc();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onActivityResult(int i, int i2, Intent intent) {
        zzp zzpVar = this.zzfiv.get();
        if (i != 1) {
            if (i == 2) {
                int isGooglePlayServicesAvailable = this.zzfhk.isGooglePlayServicesAvailable(getActivity());
                r1 = isGooglePlayServicesAvailable == 0;
                if (zzpVar == null) {
                    return;
                }
                if (zzpVar.zzagd().getErrorCode() == 18 && isGooglePlayServicesAvailable == 18) {
                    return;
                }
            }
            r1 = false;
        } else if (i2 != -1) {
            if (i2 == 0) {
                zzp zzpVar2 = new zzp(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null), zza(zzpVar));
                this.zzfiv.set(zzpVar2);
                zzpVar = zzpVar2;
            }
            r1 = false;
        }
        if (r1) {
            zzagb();
        } else if (zzpVar != null) {
            zza(zzpVar.zzagd(), zzpVar.zzagc());
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        zza(new ConnectionResult(13, null), zza(this.zzfiv.get()));
        zzagb();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.zzfiv.set(bundle.getBoolean("resolving_error", false) ? new zzp(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        zzp zzpVar = this.zzfiv.get();
        if (zzpVar != null) {
            bundle.putBoolean("resolving_error", true);
            bundle.putInt("failed_client_id", zzpVar.zzagc());
            bundle.putInt("failed_status", zzpVar.zzagd().getErrorCode());
            bundle.putParcelable("failed_resolution", zzpVar.zzagd().getResolution());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStart() {
        super.onStart();
        this.mStarted = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStop() {
        super.onStop();
        this.mStarted = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void zza(ConnectionResult connectionResult, int i);

    protected abstract void zzafw();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzagb() {
        this.zzfiv.set(null);
        zzafw();
    }

    public final void zzb(ConnectionResult connectionResult, int i) {
        zzp zzpVar = new zzp(connectionResult, i);
        if (this.zzfiv.compareAndSet(null, zzpVar)) {
            this.zzfiw.post(new zzq(this, zzpVar));
        }
    }
}