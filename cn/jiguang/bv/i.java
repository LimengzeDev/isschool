package cn.jiguang.bv;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;

public class i implements Callable<l> {
    private LinkedHashSet<g> a = new LinkedHashSet<>();
    private k b;

    public i(k kVar) {
        this.b = kVar;
    }

    private LinkedHashSet<g> a(Context context) {
        LinkedHashSet<g> c = g.c((String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.ab()));
        return (c == null || c.isEmpty()) ? g.a(cn.jiguang.bu.a.b()) : c;
    }

    private void a(p pVar, f fVar) {
        LinkedHashSet<g> a = g.a(cn.jiguang.bu.a.a());
        a.removeAll(this.a);
        boolean e = cn.jiguang.cn.a.e(this.b.a);
        List<g> a2 = cn.jiguang.f.i.a(a);
        if (e) {
            a2 = cn.jiguang.f.i.a((List<g>) a2);
        }
        for (g gVar : a2) {
            if (a(gVar, pVar, fVar)) {
                return;
            }
        }
        g a3 = g.a((String) cn.jiguang.g.b.a(this.b.a, cn.jiguang.g.a.b(!e)));
        StringBuilder sb = new StringBuilder();
        sb.append("main sis: last good sis ");
        sb.append(e ? "v6" : "v4");
        sb.append(" address=");
        sb.append(a3);
        cn.jiguang.bq.d.c("Sis", sb.toString());
        if (a(a3, pVar, fVar)) {
            return;
        }
        g a4 = g.a((String) cn.jiguang.g.b.a(this.b.a, cn.jiguang.g.a.b(e)));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("main sis: last good sis ");
        sb2.append(e ? "v4" : "v6");
        sb2.append(" address=");
        sb2.append(a4);
        cn.jiguang.bq.d.c("Sis", sb2.toString());
        a(a4, pVar, fVar);
    }

    private boolean a(g gVar, p pVar, f fVar) {
        InetAddress[] b;
        if (pVar.a()) {
            return true;
        }
        if (gVar != null && gVar.a() && !this.a.contains(gVar) && (b = cn.jiguang.by.b.a().b(this.b.a, gVar.a, 3000L, this.b.a())) != null && b.length != 0) {
            Iterator<InetAddress> it = cn.jiguang.f.i.a(this.b.a, cn.jiguang.f.i.a((Collection) Arrays.asList(b))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InetAddress next = it.next();
                if (!pVar.a()) {
                    g gVar2 = new g(next, gVar.b);
                    if (!this.a.contains(gVar2) && fVar.a(gVar2)) {
                        this.a.add(gVar2);
                        pVar.a((Callable<?>) new o(this.b, pVar, fVar));
                        break;
                    }
                } else {
                    return true;
                }
            }
            this.a.add(gVar);
        }
        return false;
    }

    private void b(p pVar, f fVar) {
        LinkedHashSet<g> a = a(this.b.a);
        a.removeAll(this.a);
        LinkedList<g> a2 = cn.jiguang.f.i.a(a);
        cn.jiguang.bq.d.c("Sis", "main sis: default sis" + a2);
        for (g gVar : a2) {
            if (a(gVar, pVar, fVar)) {
                return;
            }
        }
        LinkedHashSet<g> a3 = cn.jiguang.bw.l.a().a(cn.jiguang.bu.a.c(), 10000L);
        a2.clear();
        if (a3 != null) {
            a3.removeAll(this.a);
            a2 = cn.jiguang.f.i.a(a3);
        }
        cn.jiguang.bq.d.c("Sis", "main sis: sis srv" + a2);
        Iterator it = a2.iterator();
        while (it.hasNext() && !a((g) it.next(), pVar, fVar)) {
        }
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a */
    public l call() {
        f fVar = new f();
        p pVar = new p(5, 2000, null, "ss");
        a(pVar, fVar);
        cn.jiguang.bq.d.c("Sis", "main sis: after host and last good, wait Result");
        Object a = pVar.a(JConstants.MIN);
        if (a instanceof l) {
            return (l) a;
        }
        b(pVar, fVar);
        cn.jiguang.bq.d.c("Sis", "main sis: after default and srv, wait Result");
        Object a2 = pVar.a(JConstants.MIN);
        pVar.a(false);
        if (a2 instanceof l) {
            return (l) a2;
        }
        return null;
    }
}