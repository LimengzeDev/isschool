package com.alipay.sdk.util;

import android.app.Activity;

/* JADX INFO: Access modifiers changed from: package-private */
public final class o implements Runnable {
    final /* synthetic */ Activity a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Activity activity) {
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.finish();
    }
}