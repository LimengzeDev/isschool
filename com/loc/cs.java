package com.loc;

import android.os.SystemClock;
import com.loc.cr;
import java.util.List;

/* compiled from: FpsCollector.java */
public final class cs {
    private static volatile cs g;
    private static Object h = new Object();
    private long c;
    private dx d;
    private dx f = new dx();
    private cr a = new cr();
    private ct b = new ct();
    private co e = new co();

    /* compiled from: FpsCollector.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class a {
        public dx a;
        public List<dy> b;
        public long c;
        public long d;
        public boolean e;
        public long f;
        public byte g;
        public String h;
        public List<dr> i;
        public boolean j;
    }

    private cs() {
    }

    public static cs a() {
        if (g == null) {
            synchronized (h) {
                if (g == null) {
                    g = new cs();
                }
            }
        }
        return g;
    }

    public final cu a(a aVar) {
        cu cuVar = null;
        if (aVar == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.d == null || aVar.a.a(this.d) >= 10.0d) {
            cr.a a2 = this.a.a(aVar.a, aVar.j, aVar.g, aVar.h, aVar.i);
            List<dy> a3 = this.b.a(aVar.a, aVar.b, aVar.e, aVar.d, currentTimeMillis);
            if (a2 != null || a3 != null) {
                dp.a(this.f, aVar.a, aVar.f, currentTimeMillis);
                cuVar = new cu(0, this.e.a(this.f, a2, aVar.c, a3));
            }
            this.d = aVar.a;
            this.c = elapsedRealtime;
        }
        return cuVar;
    }
}