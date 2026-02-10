package cn.jiguang.af;

import android.content.Context;
import android.os.Message;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;

public class f {
    private static volatile f a;
    private cn.jiguang.ad.a b;
    private cn.jiguang.ae.a c;
    private cn.jiguang.ae.b d;
    private long e = System.currentTimeMillis();

    private synchronized cn.jiguang.ae.a a(Context context) {
        cn.jiguang.ae.b bVar = this.d;
        if (bVar == null || bVar.getState() == Thread.State.TERMINATED) {
            this.d = new cn.jiguang.ae.b("jg_wk_thread");
        }
        if (this.d.getState() == Thread.State.NEW) {
            this.d.start();
            this.c = null;
        }
        if (this.c == null) {
            this.c = new cn.jiguang.ae.a(context, this.d.getLooper());
        }
        return this.c;
    }

    public static f a() {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    private void a(Context context, cn.jiguang.ad.c cVar) {
        long max = Math.max(0L, (cVar.k * 1000) - Math.max(0L, System.currentTimeMillis() - this.e));
        Message obtain = Message.obtain();
        obtain.what = 1000;
        obtain.obj = cVar;
        a(context).sendMessageDelayed(obtain, max);
        cn.jiguang.w.a.b("JWakeTaskHelper", "add delay w task, delayTime: " + max + ", tPkg: " + cVar.a);
    }

    private void b(Context context, cn.jiguang.ad.c cVar) {
        cn.jiguang.w.a.b("JWakeTaskHelper", "the delay w task time up, start to process it, tPkg: " + cVar.a);
        List<cn.jiguang.ad.b> a2 = cn.jiguang.ac.a.a(context, (List<cn.jiguang.ad.c>) new ArrayList<cn.jiguang.ad.c>(cVar) { // from class: cn.jiguang.af.f.1
            final /* synthetic */ cn.jiguang.ad.c a;

            {
                this.a = cVar;
                add(cVar);
            }
        });
        if (a2 == null || a2.isEmpty()) {
            return;
        }
        c.a(context, this.b, a2);
    }

    public void a(Context context, int i, Object obj) {
        if (i == 1000 && (obj instanceof cn.jiguang.ad.c)) {
            b(context, (cn.jiguang.ad.c) obj);
        }
    }

    public void a(Context context, cn.jiguang.ad.a aVar, List<cn.jiguang.ad.c> list) {
        this.b = aVar;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (cn.jiguang.ad.c cVar : list) {
                if (a(cVar.k * 1000)) {
                    arrayList.add(cVar);
                    a(context, cVar);
                }
            }
            if (!arrayList.isEmpty()) {
                list.removeAll(arrayList);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("start w task, wakeTarget size: ");
        sb.append(list != null ? list.size() : 0);
        sb.append(", dWakeTarget size: ");
        sb.append(arrayList.size());
        cn.jiguang.w.a.b("JWakeTaskHelper", sb.toString());
        c.a(context, this.b, cn.jiguang.ac.a.a(context, list));
    }

    public void a(Context context, boolean z) {
        if (z) {
            this.e = System.currentTimeMillis();
        }
    }

    public boolean a(int i) {
        return cn.jiguang.ah.d.e() && i > 0 && System.currentTimeMillis() - this.e < ((long) i);
    }
}