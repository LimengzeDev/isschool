package cn.jiguang.bx;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;

public class g {
    private static volatile g a;
    private static final Object b = new Object();
    private Context c;
    private cn.jiguang.cb.a d = new cn.jiguang.cb.a() { // from class: cn.jiguang.bx.g.1
        @Override // cn.jiguang.cb.a
        public void a(Message message) {
            cn.jiguang.bq.d.c("PeriodWorker", "time is up, next period=" + (h.a().g() * 1000));
            g gVar = g.this;
            gVar.c(gVar.c);
        }
    };
    private long e;

    private g() {
    }

    public static g a() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new g();
                }
            }
        }
        return a;
    }

    private void b(Context context) {
        this.e = SystemClock.elapsedRealtime();
        if (((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.M())).booleanValue()) {
            a.a(context);
        } else {
            a.b(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context) {
        cn.jiguang.bq.d.c("PeriodWorker", "periodTask...");
        b(context);
        cn.jiguang.a.a.a(context, false, 0L);
        b.a().a(context, 19, 0, "periodTask");
        e.a(context, "periodtask", null);
        cn.jiguang.bm.e.c(context);
    }

    public void a(Context context) {
        this.c = context;
        cn.jiguang.cb.b.a().a(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_CASCADE_LIGHT, h.a().f() * 1000, this.d);
    }

    public void a(Context context, boolean z) {
        cn.jiguang.bq.d.f("PeriodWorker", "PeriodWorker resume");
        if (this.e > 0 && SystemClock.elapsedRealtime() > this.e + ((h.a().f() + 5) * 1000)) {
            cn.jiguang.bq.d.f("PeriodWorker", "schedule time is expired, execute now");
            a(context);
            c(context);
        } else if (!z) {
            cn.jiguang.bq.d.c("PeriodWorker", "need not change period task");
        } else {
            a(context);
            b(context);
        }
    }

    public void b() {
        this.e = SystemClock.elapsedRealtime();
        a.a(this.c);
        cn.jiguang.cb.b.a().a(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_CASCADE_LIGHT, h.a().f() * 1000, this.d);
    }
}