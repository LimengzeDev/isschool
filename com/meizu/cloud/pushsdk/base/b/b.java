package com.meizu.cloud.pushsdk.base.b;

import android.os.Handler;
import android.os.Looper;

public class b {
    private Looper a;
    private Handler b;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public enum a {
        MAIN,
        IO,
        EVENT,
        COMPUTATION
    }

    public b(Looper looper) {
        this.a = looper;
        this.b = new Handler(this.a);
    }

    public long a() {
        return this.a.getThread().getId();
    }

    public void a(Runnable runnable) {
        this.b.post(runnable);
    }

    public Handler b() {
        return this.b;
    }
}