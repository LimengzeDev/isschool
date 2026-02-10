package cn.jiguang.as;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b extends cn.jiguang.ah.b {
    private static volatile b d;
    private Context b;
    private List<cn.jiguang.common.m.d> c;
    private boolean a = false;
    private final AtomicBoolean e = new AtomicBoolean(true);

    private JSONArray a(List<cn.jiguang.common.m.d> list) {
        JSONArray jSONArray = new JSONArray();
        for (cn.jiguang.common.m.d dVar : list) {
            JSONObject a = dVar.a(128);
            if (a != null) {
                jSONArray.put(a);
            }
        }
        return jSONArray;
    }

    public static b d() {
        if (d == null) {
            synchronized (b.class) {
                if (d == null) {
                    d = new b();
                }
            }
        }
        return d;
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.b = context;
        return "JAppAll";
    }

    public void a(boolean z) {
        this.a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        if (this.e.get()) {
            return true;
        }
        if (this.a) {
            cn.jiguang.w.a.b("JAppAll", "isBusinessEnable isCmd true");
            return true;
        }
        return super.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
        if (this.a || !cn.jiguang.ar.a.a().g(1100)) {
            this.e.set(false);
            cn.jiguang.w.a.b("JAppAll", "doBusiness isCmd :" + this.a);
            List<cn.jiguang.common.m.d> a = cn.jiguang.common.n.d.a(context, true, true, this.a);
            this.c = a;
            if (a == null || a.isEmpty()) {
                cn.jiguang.w.a.f("JAppAll", "collect failed, installedAppList is empty");
                return;
            }
            cn.jiguang.w.a.b("JAppAll", "collect success");
            super.b(context, str);
            String a2 = cn.jiguang.common.n.d.a(this.c);
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            cn.jiguang.w.a.b("JAppAll", "save appList [" + a2 + "]");
            cn.jiguang.ao.e.d(context, "bal.catch");
            cn.jiguang.ao.e.a(context, "bal.catch", a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean b() {
        if (this.a) {
            cn.jiguang.w.a.b("JAppAll", "isActionCommandEnable isCmd true");
            return true;
        }
        return super.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        List<cn.jiguang.common.m.d> list;
        ArrayList<JSONArray> a;
        if (this.a || !cn.jiguang.ar.a.a().g(1100)) {
            int i = 0;
            a(false);
            try {
                list = this.c;
            } catch (JSONException e) {
                cn.jiguang.w.a.f("JAppAll", "package json exception:" + e.getMessage());
            }
            if (list != null && !list.isEmpty()) {
                JSONArray a2 = a(this.c);
                if (a2 != null && a2.length() != 0 && (a = cn.jiguang.common.n.d.a(a2)) != null && !a.isEmpty()) {
                    int i2 = cn.jiguang.common.n.d.c(context) ? 1 : 0;
                    int size = a.size();
                    while (i < size) {
                        JSONObject jSONObject = new JSONObject();
                        i++;
                        jSONObject.put("slice_index", i);
                        jSONObject.put("slice_count", size);
                        jSONObject.put("query_permission", i2);
                        jSONObject.put("data", a.get(i));
                        cn.jiguang.ah.d.a(context, jSONObject, "app_list");
                        cn.jiguang.ah.d.a(context, (Object) jSONObject);
                        super.c(context, str);
                    }
                    this.c = null;
                    return;
                }
                return;
            }
            cn.jiguang.w.a.f("JAppAll", "there are no data to report");
        }
    }

    @Override // cn.jiguang.ah.b
    protected boolean c() {
        if (this.a) {
            cn.jiguang.w.a.b("JAppAll", "isActionUserEnable isCmd true");
            return true;
        }
        return cn.jiguang.ar.a.a().e(1100);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean d(Context context, String str) {
        if (this.a) {
            cn.jiguang.w.a.b("JAppAll", "isReportEnable isCmd true");
            return true;
        }
        return super.d(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean e(Context context, String str) {
        if (this.a) {
            cn.jiguang.w.a.b("JAppAll", "isProtectionTime isCmd true");
            return true;
        }
        return super.e(context, str);
    }
}