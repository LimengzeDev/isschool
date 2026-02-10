package cn.jiguang.bv;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public class j {
    private k b;
    private h c;
    private o f;
    private LinkedHashSet<g> a = new LinkedHashSet<>();
    private p d = new p(5, 2000, null, "ssn");
    private f e = new f();

    public j(k kVar) {
        this.b = kVar;
    }

    private void a(LinkedHashSet<g> linkedHashSet) {
        linkedHashSet.removeAll(this.a);
        if (linkedHashSet.isEmpty()) {
            return;
        }
        LinkedHashSet<g> a = e.a(this.b.a, linkedHashSet, 0L);
        cn.jiguang.bq.d.c("SisConn", "connect: last good sis info" + a);
        Iterator<g> it = a.iterator();
        while (it.hasNext() && !a(it.next())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(LinkedHashSet<g> linkedHashSet, long j) {
        InetAddress[] b;
        this.e.a();
        this.d.b();
        linkedHashSet.removeAll(this.a);
        LinkedHashSet<g> a = e.a(this.b.a, linkedHashSet, System.currentTimeMillis());
        cn.jiguang.bq.d.c("SisConn", "connect: new sis info=" + a);
        if (a.isEmpty()) {
            return;
        }
        Iterator<g> it = a.iterator();
        while (it.hasNext()) {
            g next = it.next();
            if (SystemClock.uptimeMillis() >= j || a(next)) {
                return;
            }
            while (it.hasNext()) {
            }
        }
        cn.jiguang.bq.d.c("SisConn", "after connect use new sis, wait connect Result");
        long uptimeMillis = j - SystemClock.uptimeMillis();
        if (uptimeMillis > 0 && this.d.a(uptimeMillis) == null && this.f == null) {
            HashSet hashSet = new HashSet();
            Iterator<g> it2 = a.iterator();
            while (it2.hasNext()) {
                g next2 = it2.next();
                if (this.a.contains(next2)) {
                    hashSet.add(next2.a);
                }
            }
            int b2 = this.b.b();
            g a2 = g.a((String) cn.jiguang.g.b.a(this.b.a, cn.jiguang.g.a.b(b2 == 1 || b2 == 0)));
            if (a2 == null || (b = cn.jiguang.by.b.a().b(this.b.a, a2.a, 3000L, false)) == null || b.length <= 0) {
                return;
            }
            a2.c = b[0];
            long uptimeMillis2 = j - SystemClock.uptimeMillis();
            if (uptimeMillis2 < 10) {
                return;
            }
            this.f = new o(this.b, a2, hashSet);
            cn.jiguang.bq.d.c("SisConn", "second sis, addr=" + a2 + ", failIps=" + hashSet);
            FutureTask futureTask = new FutureTask(this.f);
            try {
                JCoreManager.onEvent(null, null, 11, "ASYNC", null, futureTask);
                l lVar = (l) futureTask.get(uptimeMillis2, TimeUnit.MILLISECONDS);
                LinkedHashSet<g> linkedHashSet2 = lVar != null ? c.d(this.b.a) ? lVar.b : lVar.a : null;
                if (linkedHashSet2 == null || linkedHashSet2.isEmpty()) {
                    return;
                }
                this.b.a(lVar.g);
                a(linkedHashSet2, j);
            } catch (Throwable th) {
                cn.jiguang.bq.d.i("SisConn", "second sis e:" + th);
            }
        }
    }

    private boolean a() {
        return (a(this.b.a, cn.jiguang.f.h.c(this.b.a)) || cn.jiguang.f.i.a(((Long) cn.jiguang.g.b.a(this.b.a, cn.jiguang.g.a.Z())).longValue(), 180000L)) ? false : true;
    }

    private static boolean a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String str2 = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.R());
        cn.jiguang.bq.d.c("SisConn", "newType=" + str + " last=" + str2);
        return !str.equalsIgnoreCase(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ae, code lost:
        r11.a.add(r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(g gVar) {
        InetAddress[] b;
        cn.jiguang.bx.f fVar;
        if (!this.c.a) {
            if (this.d.a()) {
                return true;
            }
            if (gVar != null && gVar.a() && !this.a.contains(gVar) && (b = cn.jiguang.by.b.a().b(this.b.a, gVar.a, 3000L, this.b.a())) != null && b.length != 0) {
                Iterator<InetAddress> it = cn.jiguang.f.i.a(this.b.a, cn.jiguang.f.i.a((Collection) Arrays.asList(b))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InetAddress next = it.next();
                    if (!this.c.a) {
                        if (!this.d.a()) {
                            g gVar2 = new g(next, gVar.b);
                            if (!this.a.contains(gVar2) && this.e.a(gVar2)) {
                                this.a.add(gVar2);
                                p pVar = this.d;
                                pVar.a((Callable<?>) new b(this.b, pVar, this.e, this.c));
                                break;
                            }
                        } else {
                            return true;
                        }
                    } else {
                        fVar = new cn.jiguang.bx.f(-991, null);
                        break;
                    }
                }
            }
            return false;
        }
        fVar = new cn.jiguang.bx.f(-991, null);
        this.d.a(fVar);
        return true;
    }

    private void b() {
        boolean e = cn.jiguang.cn.a.e(this.b.a);
        g a = g.a((String) cn.jiguang.g.b.a(this.b.a, cn.jiguang.g.a.c(!e)));
        StringBuilder sb = new StringBuilder();
        sb.append("connect: use last good");
        sb.append(e ? "v6" : "v4");
        sb.append(" address=");
        sb.append(a);
        cn.jiguang.bq.d.c("SisConn", sb.toString());
        if (a(a)) {
            return;
        }
        g a2 = g.a((String) cn.jiguang.g.b.a(this.b.a, cn.jiguang.g.a.c(e)));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("connect: use last good");
        sb2.append(e ? "v4" : "v6");
        sb2.append(" address=");
        sb2.append(a2);
        cn.jiguang.bq.d.c("SisConn", sb2.toString());
        if (a(a2)) {
            return;
        }
        LinkedHashSet<g> c = c();
        if (c != null) {
            c.removeAll(this.a);
        }
        LinkedList a3 = cn.jiguang.f.i.a(c);
        cn.jiguang.bq.d.c("SisConn", "connect: use defaultConn=" + a3);
        Iterator it = a3.iterator();
        while (it.hasNext()) {
            if (a((g) it.next())) {
                return;
            }
        }
        LinkedHashSet<g> a4 = cn.jiguang.bw.l.a().a(cn.jiguang.bu.a.b(this.b.a), 10000L);
        a3.clear();
        if (a4 != null) {
            a4.removeAll(this.a);
            a3 = cn.jiguang.f.i.a(a4);
        }
        cn.jiguang.bq.d.c("SisConn", "connect: use srv address" + a3);
        Iterator it2 = a3.iterator();
        while (it2.hasNext() && !a((g) it2.next())) {
        }
    }

    private LinkedHashSet<g> c() {
        InetAddress[] b;
        LinkedList a;
        try {
            String a2 = cn.jiguang.bu.a.a(this.b.a);
            cn.jiguang.bq.d.c("SisConn", "load Default Conn, from host=" + a2);
            if (!TextUtils.isEmpty(a2) && (b = cn.jiguang.by.b.a().b(this.b.a, a2, 3000L, this.b.a())) != null && b.length != 0 && (a = cn.jiguang.f.i.a((Collection) Arrays.asList(b))) != null && !a.isEmpty()) {
                String hostAddress = ((InetAddress) a.get(0)).getHostAddress();
                LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
                linkedHashSet.add(new g(hostAddress, 7000));
                linkedHashSet.add(new g(hostAddress, 7002));
                linkedHashSet.add(new g(hostAddress, 7003));
                linkedHashSet.add(new g(hostAddress, 7004));
                linkedHashSet.add(new g(hostAddress, 7005));
                linkedHashSet.add(new g(hostAddress, 7006));
                linkedHashSet.add(new g(hostAddress, 7007));
                linkedHashSet.add(new g(hostAddress, 7008));
                linkedHashSet.add(new g(hostAddress, 7009));
                return linkedHashSet;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public cn.jiguang.ca.a a(h hVar) {
        this.c = hVar;
        cn.jiguang.bq.d.e("SisConn", "start sisAndConnect...");
        this.e = new f();
        long uptimeMillis = SystemClock.uptimeMillis() + 12000;
        boolean d = c.d(this.b.a);
        LinkedHashSet<g> c = g.c((String) cn.jiguang.g.b.a(this.b.a, d ? cn.jiguang.g.a.X() : cn.jiguang.g.a.W()));
        boolean z = (c == null || c.isEmpty()) ? false : true;
        boolean a = a();
        if (z && a) {
            a(c);
        }
        l a2 = this.b.a(12000L);
        LinkedHashSet<g> linkedHashSet = a2 != null ? d ? a2.b : a2.a : null;
        if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
            this.b.a(a2.g);
            a(linkedHashSet, uptimeMillis);
        } else if (z && !a) {
            a(c);
        }
        b();
        cn.jiguang.bq.d.c("SisConn", "wait final result...");
        Object a3 = this.d.a(JConstants.MIN);
        this.d.a(false);
        if (a3 instanceof cn.jiguang.ca.a) {
            StringBuilder sb = new StringBuilder();
            sb.append("connect succeed connResult hostName=");
            cn.jiguang.ca.a aVar = (cn.jiguang.ca.a) a3;
            sb.append(aVar.h);
            sb.append(" port=");
            sb.append(aVar.i);
            cn.jiguang.bq.d.e("SisConn", sb.toString());
            return aVar;
        } else if (a3 instanceof Exception) {
            cn.jiguang.bq.d.e("SisConn", "all sis and connect failed, e:" + a3);
            throw ((Exception) a3);
        } else {
            cn.jiguang.bq.d.k("SisConn", "all sis and connect failed:" + a3);
            throw new cn.jiguang.bx.f(1, null);
        }
    }
}