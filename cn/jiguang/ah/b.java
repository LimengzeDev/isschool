package cn.jiguang.ah;

import android.content.Context;
import android.os.Bundle;
import org.json.JSONObject;

public abstract class b {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a extends e {
        private Context b;
        private String c;
        private Bundle e;

        a(Context context, String str, Bundle bundle) {
            this.b = context;
            this.c = str;
            this.e = bundle;
            this.d = str + "#BundleAction";
        }

        @Override // cn.jiguang.ah.e
        public void a() {
            try {
                b.this.a(this.b, this.c, this.e);
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JCommon", "BundleAction failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: cn.jiguang.ah.b$b  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class C0009b extends e {
        private Context b;
        private String c;

        C0009b(Context context, String str) {
            this.b = context;
            this.c = str;
            this.d = str + "#CommonAction";
        }

        @Override // cn.jiguang.ah.e
        public void a() {
            try {
                b.this.f(this.b, this.c);
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JCommon", "tag=" + this.c + " dealAction failed:" + th.getMessage());
            }
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class c extends e {
        private Context b;
        private String c;
        private JSONObject e;

        c(Context context, String str, JSONObject jSONObject) {
            this.b = context;
            this.c = str;
            this.e = jSONObject;
            this.d = str + "#JsonAction";
        }

        @Override // cn.jiguang.ah.e
        public void a() {
            try {
                b.this.a(this.b, this.c, this.e);
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JCommon", "JsonAction-deal failed:" + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, Bundle bundle) {
        a(str, bundle);
        boolean a_ = a_();
        cn.jiguang.w.a.b("JCommon", str + " isActionBundleEnable:" + a_);
        if (a_) {
            b(context, str);
            c(context, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, JSONObject jSONObject) {
        a(str, jSONObject);
        if (jSONObject.optInt("cmd") != 45) {
            boolean b = b();
            cn.jiguang.w.a.b("JCommon", str + " isActionCommandEnable:" + b);
            if (b) {
                b(context, str);
                c(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Context context, String str) {
        boolean a2 = a(context, str);
        cn.jiguang.w.a.b("JCommon", str + " isBusinessEnable:" + a2);
        if (a2) {
            cn.jiguang.ar.a.a().a(str);
            b(context, str);
        }
        boolean d = d(context, str);
        cn.jiguang.w.a.b("JCommon", str + " isReportEnable:" + d);
        if (d) {
            c(context, str);
        }
    }

    private boolean g(Context context, String str) {
        boolean c2 = c();
        boolean b = b();
        boolean b2 = b(context);
        boolean e = e(context, str);
        boolean z = c2 && b && b2 && e;
        cn.jiguang.w.a.b("JCommon", str + " isActionEnable:" + z + ",actionUserEnable:" + c2 + ",actionCommandEnable:" + b + ",actionUidEnable:" + b2 + ",actionProtectionEnable:" + e);
        return z;
    }

    protected abstract String a(Context context);

    public void a(Context context, Bundle bundle) {
        String a2 = a(context);
        cn.jiguang.w.a.b("JCommon", "executeBundleAction: [" + a2 + "] from bundle");
        boolean c2 = c();
        cn.jiguang.w.a.b("JCommon", a2 + " isActionUserEnable:" + c2);
        if (c2) {
            d.a(new a(context, a2, bundle));
        }
    }

    public void a(Context context, JSONObject jSONObject) {
        String a2 = a(context);
        cn.jiguang.w.a.b("JCommon", "executeJsonAction: [" + a2 + "] from cmd");
        boolean c2 = c();
        cn.jiguang.w.a.b("JCommon", a2 + " isActionUserEnable:" + c2);
        if (c2) {
            d.a(new c(context, a2, jSONObject));
        }
    }

    protected void a(String str, Bundle bundle) {
        if (bundle != null) {
            cn.jiguang.w.a.b("JCommon", str + " parseJson:" + bundle.toString());
        }
    }

    protected void a(String str, JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(Context context, String str) {
        return cn.jiguang.ah.c.a(context, str);
    }

    protected boolean a_() {
        return true;
    }

    public void b(Context context, int i) {
        String a2 = a(context);
        cn.jiguang.w.a.b("JCommon", "executeActionSingle: [" + a2 + "] from heartBeat, will delay " + i + "ms execute");
        boolean g = g(context, a2);
        boolean a3 = a(context, a2);
        boolean d = d(context, a2);
        cn.jiguang.w.a.b("JCommon", a2 + " isActionEnable:" + g + ", isBusinessEnable:" + a3 + ", reportEnable:" + d);
        if (g) {
            if (a3 || d) {
                if (i > 0) {
                    d.a(new C0009b(context, a2), i);
                } else {
                    d.a(new C0009b(context, a2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(Context context, String str) {
        cn.jiguang.ah.c.e(context, str);
    }

    public void b(Context context, JSONObject jSONObject) {
        String a2 = a(context);
        cn.jiguang.w.a.b("JCommon", "executeCommandActionSingle: [" + a2 + "] from cmd");
        boolean c2 = c();
        cn.jiguang.w.a.b("JCommon", a2 + " isActionUserEnable:" + c2);
        if (c2) {
            d.a(new c(context, a2, jSONObject));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean b() {
        return true;
    }

    protected boolean b(Context context) {
        return d.c(context) > 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(Context context, String str) {
        cn.jiguang.ah.c.h(context, str);
    }

    protected boolean c() {
        return true;
    }

    public Object d(Context context) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean d(Context context, String str) {
        return cn.jiguang.ah.c.c(context, str);
    }

    public void e(Context context) {
        try {
            String a2 = a(context);
            cn.jiguang.w.a.b("JCommon", "executeAction: [" + a2 + "] from heartBeat");
            boolean g = g(context, a2);
            boolean a3 = a(context, a2);
            boolean d = d(context, a2);
            cn.jiguang.w.a.b("JCommon", a2 + " - isActionEnable:" + g + ", isBusinessEnable:" + a3 + ", reportEnable:" + d);
            if (g) {
                if (a3 || d) {
                    d.a(new C0009b(context, a2));
                }
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.b("JCommon", "executeAction failed, error:" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean e(Context context, String str) {
        if (Math.abs((d.i(context) * 1000) - d.f(context)) < cn.jiguang.ar.a.a().c(str)) {
            cn.jiguang.w.a.b("JCommon", "isProtectionTime is false");
            return false;
        }
        cn.jiguang.w.a.b("JCommon", "isProtectionTime is true");
        return true;
    }

    public void f(Context context) {
        String a2 = a(context);
        cn.jiguang.w.a.b("JCommon", "executeCommandAction: [" + a2 + "] from cmd");
        boolean g = g(context, a2);
        cn.jiguang.w.a.b("JCommon", a2 + " - isActionEnable:" + g);
        if (g) {
            d.a(new C0009b(context, a2));
        }
    }
}