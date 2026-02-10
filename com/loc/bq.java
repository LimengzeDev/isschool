package com.loc;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* compiled from: OfflineLocManager.java */
public class bq {
    static int a = 1000;
    static boolean b = false;
    static int c = 20;
    static int d = 0;
    private static WeakReference<bn> e = null;
    private static int f = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OfflineLocManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class a extends ck {
        private int a;
        private Context b;
        private bp c;

        a(Context context, int i) {
            this.b = context;
            this.a = i;
        }

        a(Context context, bp bpVar) {
            this(context, 1);
            this.c = bpVar;
        }

        @Override // com.loc.ck
        public final void a() {
            int i = this.a;
            if (i == 1) {
                try {
                    synchronized (bq.class) {
                        String l = Long.toString(System.currentTimeMillis());
                        bn a = bt.a(bq.e);
                        bt.a(this.b, a, al.i, bq.a, 2097152, "6");
                        if (a.e == null) {
                            a.e = new ay(new ba(new bb(new ba())));
                        }
                        bo.a(l, this.c.a(), a);
                    }
                } catch (Throwable th) {
                    an.b(th, "ofm", "aple");
                }
            } else if (i == 2) {
                try {
                    bn a2 = bt.a(bq.e);
                    bt.a(this.b, a2, al.i, bq.a, 2097152, "6");
                    a2.h = 14400000;
                    if (a2.g == null) {
                        a2.g = new bx(new bw(this.b, new cb(), new ay(new ba(new bb())), new String(ag.a(10)), l.f(this.b), o.v(this.b), o.k(this.b), o.h(this.b), o.a(), Build.MANUFACTURER, Build.DEVICE, o.y(this.b), l.c(this.b), Build.MODEL, l.d(this.b), l.b(this.b), o.g(this.b), o.a(this.b), String.valueOf(Build.VERSION.SDK_INT)));
                    }
                    if (TextUtils.isEmpty(a2.i)) {
                        a2.i = "fKey";
                    }
                    a2.f = new cf(this.b, a2.h, a2.i, new cd(this.b, bq.b, bq.f * 1024, bq.c * 1024, "offLocKey", bq.d * 1024));
                    bo.a(a2);
                } catch (Throwable th2) {
                    an.b(th2, "ofm", "uold");
                }
            }
        }
    }

    public static synchronized void a(int i, boolean z, int i2, int i3) {
        synchronized (bq.class) {
            a = i;
            b = z;
            i2 = (i2 < 10 || i2 > 100) ? 20 : 20;
            c = i2;
            if (i2 / 5 > f) {
                f = i2 / 5;
            }
            d = i3;
        }
    }

    public static void a(Context context) {
        cj.a().b(new a(context, 2));
    }

    public static synchronized void a(bp bpVar, Context context) {
        synchronized (bq.class) {
            cj.a().b(new a(context, bpVar));
        }
    }
}