package cn.jiguang.ac;

import android.content.Context;
import cn.jiguang.af.g;
import org.json.JSONArray;

public class d extends cn.jiguang.ah.b {
    private static volatile d b;
    private Context a;
    private cn.jiguang.ad.a c;

    public static d d() {
        if (b == null) {
            synchronized (d.class) {
                if (b == null) {
                    b = new d();
                }
            }
        }
        return b;
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        g.a = true;
        return "JWakeReport";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
        this.c = cn.jiguang.af.b.b(context);
        super.b(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        if (this.c.w) {
            JSONArray b2 = cn.jiguang.af.c.b(context);
            if (b2 == null || b2.length() == 0) {
                cn.jiguang.w.a.b("JWakeReport", "no report wakeData");
            } else {
                cn.jiguang.w.a.b("JWakeReport", "report wakeData:" + b2);
                cn.jiguang.ah.d.a(context, b2);
                cn.jiguang.af.c.c(context);
                super.c(context, str);
            }
        } else {
            cn.jiguang.w.a.f("JWakeReport", "server set do not report wake data.");
        }
        if (!this.c.x) {
            cn.jiguang.w.a.f("JWakeReport", "server set do not report waked data.");
            return;
        }
        JSONArray a = g.a(context);
        if (a == null || a.length() == 0) {
            cn.jiguang.w.a.b("JWakeReport", "no report wakedData");
            return;
        }
        cn.jiguang.w.a.b("JWakeReport", "report wakedData:" + a);
        cn.jiguang.ah.d.a(context, a);
        g.b(context);
        super.c(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean d(Context context, String str) {
        return cn.jiguang.ah.c.d(context, str);
    }
}