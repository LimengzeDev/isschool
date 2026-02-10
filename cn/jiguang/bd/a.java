package cn.jiguang.bd;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import cn.jiguang.ah.d;
import cn.jiguang.ax.d;
import cn.jiguang.ax.e;
import cn.jiguang.i.b;
import cn.jiguang.k.c;
import com.amap.api.services.core.AMapException;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private static JSONObject a;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static String h;
    private static String i;
    private static String j;
    private static String k;

    /* renamed from: cn.jiguang.bd.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static class CallableC0013a implements Callable<JSONObject> {
        private Context a;

        public CallableC0013a(Context context) {
            this.a = context;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public JSONObject call() {
            JSONObject jSONObject = new JSONObject();
            try {
                String u = cn.jiguang.ag.a.u(this.a);
                if (!TextUtils.isEmpty(u)) {
                    cn.jiguang.w.a.b("IdHelper", "start getAllIds by local");
                    String c = a.c(this.a, u);
                    if (!TextUtils.isEmpty(c)) {
                        jSONObject = new JSONObject(c);
                    }
                }
                String b = a.b(this.a);
                if (!TextUtils.isEmpty(b)) {
                    jSONObject.put("jgad", b);
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public static JSONObject a(final Context context) {
        try {
        } catch (Throwable th) {
            cn.jiguang.w.a.f("IdHelper", "[getAllIds] failed：" + th.getMessage());
        }
        if (cn.jiguang.ar.a.a().e(1008) && cn.jiguang.ar.a.a().e(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR)) {
            Object a2 = e.a(context, (int) AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR, new e.a() { // from class: cn.jiguang.bd.a.1
                @Override // cn.jiguang.ax.e.b
                public Object a() {
                    if (a.a == null || a.a.toString().equals("{}")) {
                        return null;
                    }
                    return a.a;
                }

                @Override // cn.jiguang.ax.e.b
                public void a(Object obj) {
                    if (obj instanceof JSONObject) {
                        JSONObject unused = a.a = (JSONObject) obj;
                    }
                }

                @Override // cn.jiguang.ax.e.b
                public Object b() {
                    try {
                        FutureTask futureTask = new FutureTask(new CallableC0013a(context));
                        d.b(futureTask);
                        JSONObject jSONObject = (JSONObject) futureTask.get(2L, TimeUnit.SECONDS);
                        cn.jiguang.w.a.b("IdHelper", "[getAllIds] allIds：" + jSONObject);
                        if (jSONObject.toString().equals("{}")) {
                            return null;
                        }
                        return jSONObject;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            });
            if (a2 instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) a2;
                a = jSONObject;
                return jSONObject;
            }
            return null;
        }
        return null;
    }

    public static String b(final Context context) {
        try {
            Object a2 = cn.jiguang.ax.d.a(context, 3334, 1800000L, 259200000L, false, (d.b) new d.a() { // from class: cn.jiguang.bd.a.3
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.c;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.c = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.d(context);
                }
            });
            if (a2 instanceof String) {
                c = (String) a2;
            }
        } catch (Throwable th) {
            c = "";
            cn.jiguang.w.a.f("IdHelper", "getGoogleAdid failed:" + th.getMessage());
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(final Context context, final String str) {
        try {
            Object a2 = cn.jiguang.ax.d.a(context, 3334, 1800000L, 259200000L, false, (d.b) new d.a() { // from class: cn.jiguang.bd.a.2
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.b;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.b = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.d(context, str);
                }
            });
            if (a2 instanceof String) {
                b = (String) a2;
            }
        } catch (Throwable unused) {
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(Context context) {
        String f2;
        if (d()) {
            cn.jiguang.w.a.f("IdHelper", "not get id in main thread");
            return "";
        }
        try {
            f2 = cn.jiguang.ah.d.f("+Fc+/S0DV5xukan0E/9N4RvXQpEI8h8+6y3k9NAvwjLhqIYeN+juscczCl6Sq6PxwLAq9CdDlLtmxsbD83akRg==");
        } catch (Throwable th) {
            cn.jiguang.w.a.f("IdHelper", "google getAdvertisingIdInfo Exception: " + th.toString());
        }
        if (TextUtils.isEmpty(f2)) {
            return "";
        }
        Intent intent = new Intent(f2);
        String f3 = cn.jiguang.ah.d.f("+Fc+/S0DV5xukan0E/9N4VArQdi8pEVBp8UquAC8VbE=");
        if (TextUtils.isEmpty(f3)) {
            return "";
        }
        intent.setPackage(f3);
        b bVar = new b();
        if (!context.bindService(intent, bVar, 1)) {
            cn.jiguang.w.a.f("IdHelper", "google service bind failed");
            return "";
        } else if (bVar.a) {
            cn.jiguang.w.a.f("IdHelper", "google service repeat bind");
            context.unbindService(bVar);
            return "";
        } else {
            String a2 = new cn.jiguang.i.a(bVar.b.take()).a();
            cn.jiguang.w.a.b("IdHelper", "google ad id:" + a2);
            context.unbindService(bVar);
            return a2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(Context context, String str) {
        try {
        } catch (Throwable th) {
            cn.jiguang.w.a.f("IdHelper", "getIdsByLocal failed:" + th.getMessage());
        }
        if (d()) {
            cn.jiguang.w.a.f("IdHelper", "not get id in main thread");
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        String f2 = cn.jiguang.ah.d.f("KACzk43fXSu6fNDY3NHiRg==");
        String f3 = cn.jiguang.ah.d.f("1uhzqUdzasJ2ZR3KEL+MzQ==");
        if ((!TextUtils.isEmpty(f2) && str.toLowerCase().equals(f2)) || (!TextUtils.isEmpty(f3) && str.toLowerCase().equals(f3))) {
            String e2 = e(context);
            if (TextUtils.isEmpty(e2)) {
                return "";
            }
            jSONObject.put("joad", e2);
            return jSONObject.toString();
        }
        String f4 = cn.jiguang.ah.d.f("abElWL6JFOA3DmtpsVXe5g==");
        String f5 = cn.jiguang.ah.d.f("qqDQS9ZdTx8AkhCp5nUUmQ==");
        if ((TextUtils.isEmpty(f4) || !str.toLowerCase().equals(f4)) && (TextUtils.isEmpty(f5) || !str.toLowerCase().equals(f5))) {
            String f6 = cn.jiguang.ah.d.f("ZCUqO8ru60AnJTvdxNftwg==");
            if (TextUtils.isEmpty(f6) || !str.toLowerCase().equals(f6)) {
                String f7 = cn.jiguang.ah.d.f("Sqo/G40afBQEk/ThxiHCDA==");
                if (!TextUtils.isEmpty(f7) && str.toLowerCase().equals(f7)) {
                    String j2 = j(context);
                    if (TextUtils.isEmpty(j2)) {
                        return "";
                    }
                    jSONObject.put("joad", j2);
                    return jSONObject.toString();
                }
                String f8 = cn.jiguang.ah.d.f("Fl44OKc45ZSCqG4pxdgAdA==");
                if (!TextUtils.isEmpty(f8) && str.toLowerCase().equals(f8)) {
                    String h2 = h(context);
                    if (TextUtils.isEmpty(h2)) {
                        return "";
                    }
                    jSONObject.put("joad", h2);
                    return jSONObject.toString();
                }
                String f9 = cn.jiguang.ah.d.f("v4ibuvMAw0xxYGyCW947bw==");
                String f10 = cn.jiguang.ah.d.f("lJTl9z+ZycJlu+D6qavE9g==");
                if ((TextUtils.isEmpty(f9) || !str.toLowerCase().equals(f9)) && (TextUtils.isEmpty(f10) || !str.toLowerCase().equals(f10))) {
                    String f11 = cn.jiguang.ah.d.f("7UUoz3VX0wN8BuYNQ77o2g==");
                    if (TextUtils.isEmpty(f11) || !str.toLowerCase().equals(f11)) {
                        String f12 = cn.jiguang.ah.d.f("NftKgs8fjwuVYJ3VslncvA==");
                        String f13 = cn.jiguang.ah.d.f("Wq1559o9+HHChTmry59Bkg==");
                        if ((!TextUtils.isEmpty(f12) && str.toLowerCase().equals(f12)) || (!TextUtils.isEmpty(f13) && str.toLowerCase().equals(f13))) {
                            String f14 = f(context);
                            if (TextUtils.isEmpty(f14)) {
                                return "";
                            }
                            jSONObject.put("joad", f14);
                            return jSONObject.toString();
                        }
                        String f15 = cn.jiguang.ah.d.f("fmTCWm9ViPlyzM8H0bOrgw==");
                        if (!TextUtils.isEmpty(f15) && str.toLowerCase().equals(f15)) {
                            String l = l(context);
                            if (TextUtils.isEmpty(l)) {
                                return "";
                            }
                            jSONObject.put("joad", l);
                            return jSONObject.toString();
                        }
                        String f16 = cn.jiguang.ah.d.f("bbyVCf9F4jMXWPUAeT3frw==");
                        if (!TextUtils.isEmpty(f16) && str.toLowerCase().equals(f16)) {
                            String n = n(context);
                            if (TextUtils.isEmpty(n)) {
                                return "";
                            }
                            jSONObject.put("joad", n);
                            return jSONObject.toString();
                        }
                        String f17 = cn.jiguang.ah.d.f("0kbg5dLQpyr1z+M/7Qkp7A==");
                        if ((!TextUtils.isEmpty(f17) && str.toLowerCase().equals(f17)) || cn.jiguang.q.a.a()) {
                            String o = o(context);
                            if (TextUtils.isEmpty(o)) {
                                return "";
                            }
                            jSONObject.put("joad", o);
                            return jSONObject.toString();
                        }
                        String f18 = cn.jiguang.ah.d.f("7kOXkVyi2CnACIIN3msOQg==");
                        if ((TextUtils.isEmpty(f18) || !str.toLowerCase().equals(f18)) && !cn.jiguang.q.a.b()) {
                            cn.jiguang.w.a.f("IdHelper", "not supported this device: " + str);
                            return "";
                        }
                        String p = p(context);
                        if (TextUtils.isEmpty(p)) {
                            return "";
                        }
                        jSONObject.put("joad", p);
                        return jSONObject.toString();
                    }
                    return g(context);
                }
                return i(context);
            }
            return k(context);
        }
        return m(context);
    }

    private static boolean d() {
        try {
            return Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
        } catch (Throwable th) {
            cn.jiguang.w.a.f("IdHelper", "[isMainThread] failed:" + th.getMessage());
            return true;
        }
    }

    private static String e(Context context) {
        String str;
        if (context == null) {
            return "";
        }
        try {
            str = d;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("IdHelper", "hw getAdvertisingIdInfo Exception: " + th.toString());
        }
        if (str != null) {
            return str;
        }
        String f2 = cn.jiguang.ah.d.f("CV+BUnOM9r9hBWkUu5oSnA==");
        if (TextUtils.isEmpty(f2)) {
            return "";
        }
        d = "";
        String f3 = cn.jiguang.ah.d.f("axDZqud6H+CDQBXA/yBXOiEPy9gW6px8eLENPXdBlBHSZeanEgWxhi72s58AM6wZ");
        if (TextUtils.isEmpty(f3)) {
            return "";
        }
        Intent intent = new Intent(f3);
        intent.setPackage(f2);
        cn.jiguang.j.b bVar = new cn.jiguang.j.b();
        boolean bindService = context.bindService(intent, bVar, 1);
        if (!bindService) {
            cn.jiguang.w.a.f("IdHelper", "hw service bind failed");
            return "";
        }
        String a2 = new cn.jiguang.j.a(bVar.a.take()).a();
        cn.jiguang.w.a.b("IdHelper", "hw ids-o:" + a2);
        d = a2;
        if (bindService) {
            context.unbindService(bVar);
        }
        return a2;
    }

    private static String f(Context context) {
        String str;
        try {
            str = e;
        } catch (Exception e2) {
            cn.jiguang.w.a.f("IdHelper", "zui getAdvertisingIdInfo Exception: " + e2.toString());
        }
        if (str != null) {
            return str;
        }
        String f2 = cn.jiguang.ah.d.f("Mpy0fkBSw1N+kug2cBPj2YJ2JkldBoT0Hj8EbMwXMGU=");
        if (TextUtils.isEmpty(f2)) {
            return "";
        }
        e = "";
        String f3 = cn.jiguang.ah.d.f("Mpy0fkBSw1N+kug2cBPj2dTFEwqSue3aUHyxqBhF0BWQuC1TiTYwRmpXbBFYowSK");
        if (TextUtils.isEmpty(f3)) {
            return "";
        }
        Intent intent = new Intent(f3);
        intent.setPackage(f2);
        cn.jiguang.r.b bVar = new cn.jiguang.r.b();
        boolean bindService = context.bindService(intent, bVar, 1);
        if (!bindService) {
            cn.jiguang.w.a.f("IdHelper", "zui service bind failed");
            return "";
        }
        String a2 = new cn.jiguang.r.a(bVar.a.take()).a();
        cn.jiguang.w.a.b("IdHelper", "zui ids-oa:" + a2);
        e = a2;
        if (bindService) {
            context.unbindService(bVar);
        }
        return a2;
    }

    private static String g(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String a2 = new cn.jiguang.l.b(context).a();
            if (!TextUtils.isEmpty(a2)) {
                jSONObject.put("joad", a2);
            }
        } catch (JSONException e2) {
            cn.jiguang.w.a.f("IdHelper", "getNubiaIds err: " + e2.getMessage());
        }
        return jSONObject.toString();
    }

    private static String h(Context context) {
        String str;
        try {
            str = f;
        } catch (Exception e2) {
            cn.jiguang.w.a.f("IdHelper", "sumsung getAdvertisingIdInfo Exception: " + e2.toString());
        }
        if (str != null) {
            return str;
        }
        String f2 = cn.jiguang.ah.d.f("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVtSyGK74B1pfv+DoniV/u8H");
        if (TextUtils.isEmpty(f2)) {
            return "";
        }
        f = "";
        String f3 = cn.jiguang.ah.d.f("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVsaSg3goTgfCOA0dOFWjVLPc7dVv4XHGL0Dk7MQTYMVQw==");
        if (TextUtils.isEmpty(f3)) {
            return "";
        }
        Intent intent = new Intent();
        intent.setClassName(f2, f3);
        cn.jiguang.n.b bVar = new cn.jiguang.n.b();
        boolean bindService = context.bindService(intent, bVar, 1);
        if (!bindService) {
            cn.jiguang.w.a.f("IdHelper", "sumsung service bind failed");
            return "";
        }
        String a2 = new cn.jiguang.n.a(bVar.a.take()).a(context);
        cn.jiguang.w.a.b("IdHelper", "sumsuang ids-oa:" + a2);
        f = a2;
        if (bindService) {
            context.unbindService(bVar);
        }
        return a2;
    }

    private static String i(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String a2 = new c(context).a();
            if (!TextUtils.isEmpty(a2)) {
                jSONObject.put("joad", a2);
            }
        } catch (JSONException e2) {
            cn.jiguang.w.a.f("IdHelper", "getVivoIds err: " + e2.getMessage());
        }
        return jSONObject.toString();
    }

    private static String j(Context context) {
        String str;
        try {
            str = g;
        } catch (Exception e2) {
            cn.jiguang.w.a.f("IdHelper", "oppo getAdvertisingIdInfo Exception: " + e2.toString());
        }
        if (str != null) {
            return str;
        }
        String f2 = cn.jiguang.ah.d.f("qFFOesfckPwVmbfqzGl5oG9IMWwJa4PjDfKEUokUsrU=");
        if (TextUtils.isEmpty(f2)) {
            return "";
        }
        g = "";
        String f3 = cn.jiguang.ah.d.f("qFFOesfckPwVmbfqzGl5oOMkBF5tSSPHMYAiT/owwSwoCrUg5HXoJRYDJrCupV3K");
        if (TextUtils.isEmpty(f3)) {
            return "";
        }
        Intent intent = new Intent(f3);
        intent.setPackage(f2);
        String f4 = cn.jiguang.ah.d.f("/3gurUKcGzqF8/YMsL45D9RvCsSd5y5lQDTuvU2S5vtG2aMIkkluUNr+NKF2loi0");
        if (TextUtils.isEmpty(f4)) {
            return "";
        }
        intent.setAction(f4);
        cn.jiguang.m.b bVar = new cn.jiguang.m.b();
        boolean bindService = context.bindService(intent, bVar, 1);
        if (!bindService) {
            cn.jiguang.w.a.f("IdHelper", "oppo service bind failed");
            return "";
        }
        String a2 = new cn.jiguang.m.a(bVar.a.take()).a(context);
        cn.jiguang.w.a.b("IdHelper", "oppo ids-oa: " + a2);
        g = a2;
        if (bindService) {
            context.unbindService(bVar);
        }
        return a2;
    }

    private static String k(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            cn.jiguang.o.c cVar = new cn.jiguang.o.c(context);
            cVar.a("");
            String a2 = cVar.a();
            if (!TextUtils.isEmpty(a2)) {
                jSONObject.put("joad", a2);
            }
        } catch (JSONException e2) {
            cn.jiguang.w.a.f("IdHelper", "getVivoIds err: " + e2.getMessage());
        }
        return jSONObject.toString();
    }

    private static String l(Context context) {
        String str;
        if (context == null) {
            return "";
        }
        try {
            str = h;
        } catch (Exception e2) {
            cn.jiguang.w.a.f("IdHelper", "asus getAdvertisingIdInfo Exception: " + e2.toString());
        }
        if (str != null) {
            return str;
        }
        h = "";
        String f2 = cn.jiguang.ah.d.f("AVy8x+cBVze9OKJHZKioHyNDBGqtEllVM4dvG69zMJc=");
        if (TextUtils.isEmpty(f2)) {
            return "";
        }
        Intent intent = new Intent(f2);
        String f3 = cn.jiguang.ah.d.f("8lAhWp7NB89J3VIJU4lIGQtLf0YkfPcfFvWDnnGUuiQ=");
        if (TextUtils.isEmpty(f3)) {
            return "";
        }
        String f4 = cn.jiguang.ah.d.f("8lAhWp7NB89J3VIJU4lIGQnPwmB8zgbENyN+gUA8dpRI7pO4GGAXufB+HCPmLRg7bL9N6o9V3Rxxk98J3lyy6g==");
        if (TextUtils.isEmpty(f4)) {
            return "";
        }
        ComponentName componentName = new ComponentName(f3, f4);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        cn.jiguang.w.a.e("IdHelper", "start to bind did service.");
        cn.jiguang.be.b bVar = new cn.jiguang.be.b();
        boolean bindService = context.bindService(intent2, bVar, 1);
        if (bindService) {
            String a2 = new cn.jiguang.be.a(bVar.a.take()).a();
            cn.jiguang.w.a.b("IdHelper", "asus ids-oa; " + a2);
            h = a2;
            if (bindService) {
                cn.jiguang.w.a.e("IdHelper", "start to unbind did service");
                context.unbindService(bVar);
            }
            return a2;
        }
        return "";
    }

    private static String m(Context context) {
        return cn.jiguang.p.a.a(context);
    }

    private static String n(Context context) {
        if (i == null) {
            String a2 = new cn.jiguang.q.b(context).a();
            i = a2;
            i = TextUtils.isEmpty(a2) ? "" : i;
        }
        return i;
    }

    private static String o(Context context) {
        if (j == null) {
            String a2 = new cn.jiguang.q.b(context).a();
            j = a2;
            j = TextUtils.isEmpty(a2) ? "" : j;
        }
        return j;
    }

    private static String p(Context context) {
        if (k == null) {
            String a2 = new cn.jiguang.q.b(context).a();
            k = a2;
            k = TextUtils.isEmpty(a2) ? "" : k;
        }
        return k;
    }
}