package com.google.android.gms.common.api.internal;

import android.os.Bundle;

final class zzdc implements Runnable {
    private /* synthetic */ String zzao;
    private /* synthetic */ LifecycleCallback zzfor;
    private /* synthetic */ zzdb zzfpf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdc(zzdb zzdbVar, LifecycleCallback lifecycleCallback, String str) {
        this.zzfpf = zzdbVar;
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
        i = this.zzfpf.zzbyy;
        if (i > 0) {
            LifecycleCallback lifecycleCallback = this.zzfor;
            bundle = this.zzfpf.zzfoq;
            if (bundle != null) {
                bundle3 = this.zzfpf.zzfoq;
                bundle2 = bundle3.getBundle(this.zzao);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.onCreate(bundle2);
        }
        i2 = this.zzfpf.zzbyy;
        if (i2 >= 2) {
            this.zzfor.onStart();
        }
        i3 = this.zzfpf.zzbyy;
        if (i3 >= 3) {
            this.zzfor.onResume();
        }
        i4 = this.zzfpf.zzbyy;
        if (i4 >= 4) {
            this.zzfor.onStop();
        }
        i5 = this.zzfpf.zzbyy;
        if (i5 >= 5) {
            this.zzfor.onDestroy();
        }
    }
}