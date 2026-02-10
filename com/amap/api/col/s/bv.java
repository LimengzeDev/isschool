package com.amap.api.col.s;

import android.content.Context;

/* compiled from: AdiuManager.java */
public class bv {
    private static bv a;
    private final Context b;
    private final String c = cc.a(bu.c("RYW1hcF9kZXZpY2VfYWRpdQ"));

    private bv(Context context) {
        this.b = context.getApplicationContext();
    }

    public static bv a(Context context) {
        if (a == null) {
            synchronized (bv.class) {
                if (a == null) {
                    a = new bv(context);
                }
            }
        }
        return a;
    }

    public final synchronized void a() {
        try {
            if (bm.c() == null) {
                bm.a(bz.a());
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(String str) {
        bw.a(this.b).a(this.c);
        bw.a(this.b).b(str);
    }
}