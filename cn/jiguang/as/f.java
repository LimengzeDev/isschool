package cn.jiguang.as;

import android.content.Context;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class f extends cn.jiguang.ah.b {
    private static volatile f d;
    private Context a;
    private List<cn.jiguang.common.m.d> b;
    private List<cn.jiguang.common.m.f> c;
    private final AtomicBoolean e = new AtomicBoolean(true);

    public static f d() {
        if (d == null) {
            synchronized (f.class) {
                if (d == null) {
                    d = new f();
                }
            }
        }
        return d;
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JAppRunning";
    }

    @Override // cn.jiguang.ah.b
    protected void a(String str, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("content");
        try {
            long j = optJSONObject.getLong("interval");
            if (j == -1) {
                cn.jiguang.ah.c.a(this.a, "JAppRunning", false);
            } else {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i == 0) {
                    cn.jiguang.ah.c.a(this.a, "JAppRunning", true);
                } else {
                    int optInt = optJSONObject.optInt("app_type", 0);
                    int optInt2 = optJSONObject.optInt("process_type", 0);
                    cn.jiguang.ah.c.a(this.a, "JAppRunning", true);
                    cn.jiguang.ah.c.a(this.a, optInt);
                    cn.jiguang.ah.c.b(this.a, optInt2);
                    if (i > 0) {
                        cn.jiguang.ah.c.b(this.a, "JAppRunning", j);
                    }
                }
            }
        } catch (JSONException e) {
            cn.jiguang.w.a.f("JAppRunning", "parse interval exception:" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        if (this.e.get()) {
            return true;
        }
        return super.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
        if (cn.jiguang.ar.a.a().g(1102)) {
            return;
        }
        this.e.set(false);
        int d2 = cn.jiguang.ah.c.d(context);
        int e = cn.jiguang.ah.c.e(context);
        if (d2 > 0) {
            this.b = cn.jiguang.common.n.d.b(context);
        } else {
            cn.jiguang.w.a.f("JAppRunning", "can't collect runningApp because reportRunningAppType:" + d2);
        }
        if (e > 0) {
            this.c = cn.jiguang.common.n.e.a(context, e);
        } else {
            cn.jiguang.w.a.f("JAppRunning", "can't collect runningProcess because reportRunningProcessType:" + e);
        }
        List<cn.jiguang.common.m.d> list = this.b;
        if (list != null && !list.isEmpty()) {
            cn.jiguang.w.a.b("JAppRunning", "collect runningAppList success");
        }
        List<cn.jiguang.common.m.f> list2 = this.c;
        if (list2 != null && !list2.isEmpty()) {
            cn.jiguang.w.a.b("JAppRunning", "collect runningProcessList success");
        }
        super.b(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean b() {
        return cn.jiguang.ah.c.k(this.a, "JAppRunning");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // cn.jiguang.ah.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        boolean z;
        if (cn.jiguang.ar.a.a().g(1102)) {
            return;
        }
        List<cn.jiguang.common.m.d> list = this.b;
        JSONObject jSONObject2 = null;
        if (list == null || list.isEmpty()) {
            cn.jiguang.w.a.f("JAppRunning", "there are no running app to report");
            jSONArray = null;
        } else {
            jSONArray = new JSONArray();
            for (cn.jiguang.common.m.d dVar : this.b) {
                JSONObject b = dVar.b(128);
                if (b != null) {
                    jSONArray.put(b);
                }
            }
        }
        List<cn.jiguang.common.m.f> list2 = this.c;
        if (list2 == null || list2.isEmpty()) {
            cn.jiguang.w.a.f("JAppRunning", "there are no running process to report");
            jSONArray2 = null;
        } else {
            jSONArray2 = new JSONArray();
            for (cn.jiguang.common.m.f fVar : this.c) {
                JSONObject a = fVar.a(128);
                if (a != null) {
                    jSONArray2.put(a);
                }
            }
        }
        this.b = null;
        this.c = null;
        boolean z2 = false;
        try {
            jSONObject = new JSONObject();
            z = true;
            if (jSONArray != null) {
                try {
                    if (jSONArray.length() > 0) {
                        jSONObject.put(PushConstants.EXTRA_APPLICATION_PENDING_INTENT, jSONArray);
                        z2 = true;
                    }
                } catch (JSONException e) {
                    e = e;
                    jSONObject2 = jSONObject;
                    cn.jiguang.w.a.f("JAppRunning", "package json exception:" + e.getMessage());
                    jSONObject = jSONObject2;
                    z = z2;
                    if (z) {
                    }
                }
            }
        } catch (JSONException e2) {
            e = e2;
        }
        if (jSONArray2 != null && jSONArray2.length() > 0) {
            jSONObject.put("process", jSONArray2);
            if (z) {
                cn.jiguang.ah.d.a(context, jSONObject, "app_running");
                cn.jiguang.ah.d.a(context, (Object) jSONObject);
                super.c(context, str);
                return;
            }
            return;
        }
        z = z2;
        if (z) {
        }
    }

    @Override // cn.jiguang.ah.b
    protected boolean c() {
        cn.jiguang.w.a.b("JAppRunning", "for googlePlay:false");
        return cn.jiguang.ar.a.a().e(1102);
    }
}