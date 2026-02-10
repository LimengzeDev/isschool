package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* compiled from: OfflineLocManager.java */
public class di {
    static int a = 1000;
    static boolean b = false;
    static int c = 20;
    static int d = 0;
    private static WeakReference<df> e = null;
    private static int f = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OfflineLocManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a extends ec {
        private int a = 2;
        private Context b;
        private dh c;

        a(Context context) {
            this.b = context;
        }

        @Override // com.amap.api.col.s.ec
        public final void a() {
            int i = this.a;
            if (i == 1) {
                try {
                    synchronized (di.class) {
                        String l = Long.toString(System.currentTimeMillis());
                        df a = dl.a(di.e);
                        dl.a(this.b, a, ch.i, di.a, 2097152, "6");
                        if (a.e == null) {
                            a.e = new cp(new cr(new cs(new cr())));
                        }
                        dg.a(l, this.c.a(), a);
                    }
                } catch (Throwable th) {
                    cj.c(th, "ofm", "aple");
                }
            } else if (i == 2) {
                try {
                    df a2 = dl.a(di.e);
                    dl.a(this.b, a2, ch.i, di.a, 2097152, "6");
                    a2.h = 14400000;
                    if (a2.g == null) {
                        a2.g = new dp(new Cdo(this.b, new dt(), new cp(new cr(new cs())), new String(cd.a(10)), bi.f(this.b), bm.r(this.b), bm.k(this.b), bm.h(this.b), bm.a(), Build.MANUFACTURER, Build.DEVICE, bm.t(this.b), bi.c(this.b), Build.MODEL, bi.d(this.b), bi.b(this.b), bm.g(this.b), bm.a(this.b), String.valueOf(Build.VERSION.SDK_INT)));
                    }
                    if (TextUtils.isEmpty(a2.i)) {
                        a2.i = "fKey";
                    }
                    a2.f = new dx(this.b, a2.h, a2.i, new dv(this.b, di.b, di.f * 1024, di.c * 1024, "offLocKey", di.d * 1024));
                    dg.a(a2);
                } catch (Throwable th2) {
                    cj.c(th2, "ofm", "uold");
                }
            }
        }
    }

    public static void a(Context context) {
        eb.a().b(new a(context));
    }
}