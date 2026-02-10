package cn.jiguang.cf;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ci.c;
import cn.jiguang.ci.f;
import cn.jiguang.ci.g;
import cn.jiguang.ci.h;
import cn.jiguang.ci.i;
import cn.jiguang.cm.d;
import cn.jiguang.internal.JConstants;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import com.alipay.sdk.packet.e;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private static volatile b d;
    private ConcurrentHashMap<String, cn.jiguang.cg.a> a;
    private Context c;
    private AtomicBoolean b = new AtomicBoolean(false);
    private String e = "netmt.catch.";

    private b() {
    }

    public static b a() {
        if (d == null) {
            synchronized (b.class) {
                if (d == null) {
                    d = new b();
                }
            }
        }
        return d;
    }

    private void a(final cn.jiguang.cg.a aVar) {
        d.a("FUTURE_TASK", new cn.jiguang.cm.b() { // from class: cn.jiguang.cf.b.1
            @Override // cn.jiguang.cm.b
            public void a() {
                JSONArray jSONArray;
                try {
                    synchronized (b.class) {
                        JSONObject b = aVar.b();
                        cn.jiguang.bq.d.c("NetMoniterManager", "save moniter data:" + b);
                        JSONObject c = b.this.c();
                        if (c != null && c.has("data")) {
                            jSONArray = c.optJSONArray("data");
                            jSONArray.put(b);
                            c.put("data", jSONArray);
                            b.this.a(c);
                        }
                        c = new JSONObject();
                        c.put(e.p, "sdk_moniter");
                        jSONArray = new JSONArray();
                        jSONArray.put(b);
                        c.put("data", jSONArray);
                        b.this.a(c);
                    }
                } catch (Throwable th) {
                    cn.jiguang.bq.d.i("NetMoniterManager", "save data error:" + th.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(JSONObject jSONObject) {
        try {
            Object onEvent = JCoreManager.onEvent(this.c, JConstants.SDK_TYPE, 41, null, null, this.e, jSONObject);
            if (onEvent instanceof Boolean) {
                return ((Boolean) onEvent).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("NetMoniterManager", "writeJson throwable:" + th.getMessage());
            return false;
        }
    }

    private void b() {
        d.a("FUTURE_TASK", new cn.jiguang.cm.b() { // from class: cn.jiguang.cf.b.2
            @Override // cn.jiguang.cm.b
            public void a() {
                try {
                    synchronized (b.class) {
                        JSONObject c = b.this.c();
                        if (c != null && c.has("data")) {
                            cn.jiguang.bq.d.c("NetMoniterManager", "start report moniter data");
                            JCoreManager.onEvent(b.this.c, JConstants.SDK_TYPE, 39, null, null, cn.jiguang.d.a.a(b.this.c, c, "sdk_moniter"));
                            if (!b.this.a((JSONObject) null)) {
                                b.this.c.deleteFile(b.this.e);
                            }
                        }
                    }
                } catch (Throwable th) {
                    cn.jiguang.bq.d.i("NetMoniterManager", "save data error:" + th.getMessage());
                }
            }
        });
    }

    private boolean b(Context context) {
        a(context);
        return this.b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject c() {
        try {
            Object onEvent = JCoreManager.onEvent(this.c, JConstants.SDK_TYPE, 42, null, null, this.e);
            if (onEvent instanceof JSONObject) {
                return (JSONObject) onEvent;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("NetMoniterManager", "readJson throwable:" + th.getMessage());
            return null;
        }
    }

    public String a(Context context, HttpRequest httpRequest, boolean z) {
        String str = "";
        try {
            if (b(context)) {
                i iVar = new i(this.c);
                iVar.a(httpRequest, z);
                str = iVar.c();
                this.a.put(str, iVar);
                return str;
            }
            return "";
        } catch (Throwable th) {
            cn.jiguang.bq.d.c("NetMoniterManager", "httpStart wrong:" + th.getMessage());
            return str;
        }
    }

    public String a(String str) {
        String str2 = "";
        if (this.b.get()) {
            try {
                cn.jiguang.ci.a aVar = new cn.jiguang.ci.a(this.c);
                aVar.a(str);
                str2 = aVar.c();
                this.a.put(str2, aVar);
                return str2;
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "dnsStart wrong:" + th.getMessage());
                return str2;
            }
        }
        return "";
    }

    public String a(String str, int i, int i2) {
        String str2 = "";
        if (this.b.get()) {
            try {
                cn.jiguang.ci.d dVar = new cn.jiguang.ci.d(this.c);
                dVar.a(str, i, i2 + "");
                str2 = dVar.c();
                this.a.put(str2, dVar);
                return str2;
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpConnStart wrong:" + th.getMessage());
                return str2;
            }
        }
        return "";
    }

    public String a(String str, int i, int i2, int i3) {
        if (this.b.get()) {
            try {
                cn.jiguang.ci.e eVar = new cn.jiguang.ci.e(this.c);
                eVar.a(str, i, i2 + "", i3);
                a(eVar);
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpDisconnect wrong:" + th.getMessage());
            }
        }
        return "";
    }

    public void a(Context context) {
        if (this.c == null) {
            synchronized (b.class) {
                this.c = context.getApplicationContext();
                this.b.set(((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.am())).booleanValue());
                this.e += cn.jiguang.f.a.a(this.c).replace(this.c.getPackageName(), "");
                cn.jiguang.bq.d.c("NetMoniterManager", "init state :" + this.b.get());
                if (this.b.get()) {
                    this.a = new ConcurrentHashMap<>();
                    b();
                } else {
                    this.c.deleteFile(this.e);
                }
            }
        }
    }

    public void a(Context context, String str, HttpResponse httpResponse) {
        cn.jiguang.cg.a remove;
        try {
            if (!b(context) || TextUtils.isEmpty(str) || (remove = this.a.remove(str)) == null || !(remove instanceof i)) {
                return;
            }
            ((i) remove).a(httpResponse);
            a(remove);
        } catch (Throwable th) {
            cn.jiguang.bq.d.c("NetMoniterManager", "httpEnd wrong:" + th.getMessage());
        }
    }

    public void a(Context context, boolean z) {
        a(context);
        synchronized (b.class) {
            if (this.b.get() != z) {
                this.b.set(z);
                cn.jiguang.g.b.a(this.c, cn.jiguang.g.a.am().a((cn.jiguang.g.a<Boolean>) Boolean.valueOf(z)));
                cn.jiguang.bq.d.c("NetMoniterManager", "change state :" + this.b.get());
                if (this.b.get()) {
                    this.a = new ConcurrentHashMap<>();
                } else {
                    this.a = null;
                }
            }
        }
    }

    public void a(String str, int i) {
        cn.jiguang.cg.a remove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (remove = this.a.remove(str)) == null || !(remove instanceof cn.jiguang.ci.a)) {
                    return;
                }
                ((cn.jiguang.ci.a) remove).a(i);
                a(remove);
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "dnsEnd wrong:" + th.getMessage());
            }
        }
    }

    public String b(String str, int i) {
        String str2 = "";
        if (this.b.get()) {
            try {
                c cVar = new c(this.c);
                cVar.a(str, i);
                str2 = cVar.c();
                this.a.put(str2, cVar);
                return str2;
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "sisStart wrong:" + th.getMessage());
                return str2;
            }
        }
        return "";
    }

    public String b(String str, int i, int i2) {
        String str2 = "";
        if (this.b.get()) {
            try {
                g gVar = new g(this.c);
                gVar.a(str, i, i2 + "");
                str2 = gVar.c();
                this.a.put(str2, gVar);
                return str2;
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpRegisterStart wrong:" + th.getMessage());
                return str2;
            }
        }
        return "";
    }

    public String c(String str, int i, int i2) {
        String str2 = "";
        if (this.b.get()) {
            try {
                f fVar = new f(this.c);
                fVar.a(str, i, i2 + "");
                str2 = fVar.c();
                this.a.put(str2, fVar);
                return str2;
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpLoginStart wrong:" + th.getMessage());
                return str2;
            }
        }
        return "";
    }

    public void c(String str, int i) {
        cn.jiguang.cg.a remove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (remove = this.a.remove(str)) == null || !(remove instanceof c)) {
                    return;
                }
                ((c) remove).a(i);
                a(remove);
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "sisEnd wrong:" + th.getMessage());
            }
        }
    }

    public String d(String str, int i, int i2) {
        String str2 = "";
        if (this.b.get()) {
            try {
                h hVar = new h(this.c);
                hVar.a(str, i, i2 + "");
                str2 = hVar.c();
                this.a.put(str2, hVar);
                return str2;
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpReportStart wrong:" + th.getMessage());
                return str2;
            }
        }
        return "";
    }

    public void d(String str, int i) {
        cn.jiguang.cg.a remove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (remove = this.a.remove(str)) == null || !(remove instanceof cn.jiguang.ci.d)) {
                    return;
                }
                ((cn.jiguang.ci.d) remove).a(i);
                a(remove);
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpConnEnd wrong:" + th.getMessage());
            }
        }
    }

    public void e(String str, int i) {
        cn.jiguang.cg.a remove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (remove = this.a.remove(str)) == null || !(remove instanceof g)) {
                    return;
                }
                ((g) remove).a(i);
                a(remove);
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpRegisterEnd wrong:" + th.getMessage());
            }
        }
    }

    public void f(String str, int i) {
        cn.jiguang.cg.a remove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (remove = this.a.remove(str)) == null || !(remove instanceof f)) {
                    return;
                }
                ((f) remove).a(i);
                a(remove);
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpLoginEnd wrong:" + th.getMessage());
            }
        }
    }

    public void g(String str, int i) {
        cn.jiguang.cg.a remove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (remove = this.a.remove(str)) == null || !(remove instanceof h)) {
                    return;
                }
                ((h) remove).a(i);
                a(remove);
            } catch (Throwable th) {
                cn.jiguang.bq.d.c("NetMoniterManager", "tcpReportEnd wrong:" + th.getMessage());
            }
        }
    }
}