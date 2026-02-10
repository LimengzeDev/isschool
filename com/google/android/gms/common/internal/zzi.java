package com.google.android.gms.common.internal;

import android.util.Log;
import java.util.ArrayList;

public abstract class zzi<TListener> {
    private TListener mListener;
    private /* synthetic */ zzd zzftk;
    private boolean zzftl = false;

    public zzi(zzd zzdVar, TListener tlistener) {
        this.zzftk = zzdVar;
        this.mListener = tlistener;
    }

    public final void removeListener() {
        synchronized (this) {
            this.mListener = null;
        }
    }

    public final void unregister() {
        ArrayList arrayList;
        ArrayList arrayList2;
        removeListener();
        arrayList = this.zzftk.zzfsy;
        synchronized (arrayList) {
            arrayList2 = this.zzftk.zzfsy;
            arrayList2.remove(this);
        }
    }

    public final void zzajp() {
        TListener tlistener;
        synchronized (this) {
            tlistener = this.mListener;
            if (this.zzftl) {
                String valueOf = String.valueOf(this);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                sb.append("Callback proxy ");
                sb.append(valueOf);
                sb.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb.toString());
            }
        }
        if (tlistener != null) {
            try {
                zzs(tlistener);
            } catch (RuntimeException e) {
                throw e;
            }
        }
        synchronized (this) {
            this.zzftl = true;
        }
        unregister();
    }

    protected abstract void zzs(TListener tlistener);
}