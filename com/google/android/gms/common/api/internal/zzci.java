package com.google.android.gms.common.api.internal;

import android.os.Bundle;

final class zzci implements Runnable {
    private /* synthetic */ String zzao;
    private /* synthetic */ LifecycleCallback zzfor;
    private /* synthetic */ zzch zzfos;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzci(zzch zzchVar, LifecycleCallback lifecycleCallback, String str) {
        this.zzfos = zzchVar;
        this.zzfor = lifecycleCallback;
        this.zzao = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        i = this.zzfos.zzbyy;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.zzfor;
            bundle = this.zzfos.zzfoq;
            if (bundle != null) {
                bundle3 = this.zzfos.zzfoq;
                bundle2 = bundle3.getBundle(this.zzao);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.onCreate(bundle2);
        }
        i2 = this.zzfos.zzbyy;
        if (i2 >= 2) {
            this.zzfor.onStart();
        }
        i3 = this.zzfos.zzbyy;
        if (i3 >= 3) {
            this.zzfor.onResume();
        }
        i4 = this.zzfos.zzbyy;
        if (i4 >= 4) {
            this.zzfor.onStop();
        }
        i5 = this.zzfos.zzbyy;
        if (i5 >= 5) {
            this.zzfor.onDestroy();
        }
    }
}