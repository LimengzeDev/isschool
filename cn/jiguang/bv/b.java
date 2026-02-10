package cn.jiguang.bv;

import android.os.SystemClock;
import android.text.TextUtils;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.concurrent.Callable;

public class b implements Callable<cn.jiguang.ca.a> {
    private final k a;
    private final p b;
    private final f c;
    private final h d;

    public b(k kVar, p pVar, f fVar, h hVar) {
        this.b = pVar;
        this.a = kVar;
        this.c = fVar;
        this.d = hVar;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a */
    public cn.jiguang.ca.a call() {
        try {
            if (this.c != null) {
                return a(this.c.a(this.a.b()));
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("ConnTask", "run e:" + th);
            return null;
        }
    }

    public cn.jiguang.ca.a a(g gVar) {
        cn.jiguang.ca.a cVar;
        if (this.b.a()) {
            return null;
        }
        h hVar = this.d;
        if (hVar == null || hVar.a) {
            this.b.a(new cn.jiguang.bx.f(-991, null));
            return null;
        } else if (gVar == null) {
            return null;
        } else {
            if (!TextUtils.isEmpty(cn.jiguang.bu.a.n)) {
                gVar.a = cn.jiguang.bu.a.n;
                gVar.c = InetAddress.getByName(cn.jiguang.bu.a.n);
            }
            if (cn.jiguang.bu.a.o > 0) {
                gVar.b = cn.jiguang.bu.a.o;
            }
            cn.jiguang.bq.d.d("ConnTask", "Open connection with ip=" + gVar.c + ", port:" + gVar.b);
            long uptimeMillis = SystemClock.uptimeMillis();
            if (c.d(this.a.a)) {
                cn.jiguang.bq.d.d("ConnTask", "start connect ssl socket");
                cVar = new cn.jiguang.ca.b(8128, 20);
            } else {
                cVar = new cn.jiguang.ca.c(8128, 20);
            }
            String a = cn.jiguang.cf.b.a().a(gVar.a, gVar.b, cVar.g);
            int a2 = cVar.a(gVar.a, gVar.b);
            if (this.b.a()) {
                cn.jiguang.f.i.a(cVar);
                cn.jiguang.cf.b.a().d(a, -991);
                return null;
            } else if (this.d.a) {
                this.b.a(new cn.jiguang.bx.f(-991, null));
                cn.jiguang.f.i.a(cVar);
                cn.jiguang.cf.b.a().d(a, -991);
                return null;
            } else {
                cn.jiguang.cf.b.a().d(a, a2);
                if (a2 == 0) {
                    cn.jiguang.g.b.a(this.a.a, cn.jiguang.g.a.c((gVar.c instanceof Inet4Address) || cn.jiguang.f.g.f(gVar.a)).a((cn.jiguang.g.a<String>) gVar.toString()));
                    cn.jiguang.bq.d.g("ConnTask", "Succeed to open connection - ip:" + gVar.c + ", port:" + gVar.b);
                    this.b.a(cVar);
                    e.a(this.a.a, gVar, 1, 0L);
                    return cVar;
                }
                long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
                this.a.a(2, gVar.a, gVar.b, cn.jiguang.d.b.b(this.a.a), uptimeMillis2, a2);
                cn.jiguang.bq.d.f("ConnTask", "Failed(" + a2 + ") to open connection - ip:" + gVar.c + ", port:" + gVar.b + ", cost:" + uptimeMillis2);
                e.a(this.a.a, gVar, -1, uptimeMillis2);
                cn.jiguang.f.i.a(cVar);
                return null;
            }
        }
    }
}