package cn.jiguang.v;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.ah.a;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.BuildConfig;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

public class f {
    public static String a = "";
    private static f b;
    private static final String d;
    private static final String e;
    private static LinkedList<String> f;
    private Context c;

    static {
        String b2 = cn.jiguang.ao.c.b(new byte[]{113, 124, 98, 97, 67, 26, 54, 39, 112, 114, 81, 80, 112, 38, 124, 97, 69, 83, 113, 38, 117, Byte.MAX_VALUE, 31, 76, 123, 123, 57, 103, 1, 15, 120, 120, 102, 118, 71, 67, 54, 123, 98, 112, 68, 85, 106});
        d = b2;
        String b3 = cn.jiguang.ao.c.b(new byte[]{72, 109, 124, 102, 98, 10, 15, 54, 110, 117, 112, 64, 73, 52, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 125, 82, 83, 54, 126, 39, 62, 81, 80, 105, 111, 97, 114, 31, 83, 109, 105, 98, 100, 67});
        e = b3;
        LinkedList<String> linkedList = new LinkedList<>();
        f = linkedList;
        linkedList.clear();
        f.add(b2);
        f.add(b3);
    }

    public static f a() {
        if (b == null) {
            synchronized (f.class) {
                if (b == null) {
                    b = new f();
                }
            }
        }
        return b;
    }

    public static void a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                cn.jiguang.w.a.b("JLocationHelper", "parseConfig empty");
                return;
            }
            cn.jiguang.w.a.b("JLocationHelper", "parseConfig:" + str);
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE) != 0) {
                cn.jiguang.ah.c.a(context, "JLocationv2_g", e.e * 1000);
                cn.jiguang.ah.c.a(context, "JLocationv2_w", e.d * 1000);
                cn.jiguang.ah.c.a(context, "JLocationv2_c", e.f * 1000);
                cn.jiguang.ah.c.b(context, "JLocationHelper", e.l * 1000);
                return;
            }
            e.j = jSONObject.optString("pkgList", "");
            e.k = jSONObject.optString("servList", "");
            String optString = jSONObject.optString("enable", "0,0,0");
            if (!TextUtils.isEmpty(optString)) {
                String[] split = optString.split(",");
                if (split.length >= 3) {
                    e.b = split[0].equals("1");
                    e.a = split[1].equals("1");
                    e.c = split[2].equals("1");
                }
            }
            e.l = jSONObject.optInt("r_interval", 3600);
            cn.jiguang.ah.c.b(context, "JLocationv2", e.l * 1000);
            String optString2 = jSONObject.optString("b_interval", "800,800,800");
            if (!TextUtils.isEmpty(optString2)) {
                String[] split2 = optString2.split(",");
                if (split2.length >= 3) {
                    e.e = Integer.parseInt(split2[0]);
                    e.d = Integer.parseInt(split2[1]);
                    e.f = Integer.parseInt(split2[2]);
                    cn.jiguang.ah.c.a(context, "JLocationv2_g", e.e * 1000);
                    cn.jiguang.ah.c.a(context, "JLocationv2_w", e.d * 1000);
                    cn.jiguang.ah.c.a(context, "JLocationv2_c", e.f * 1000);
                }
            }
            e.h = jSONObject.optInt("wi_level", -90);
            e.g = jSONObject.optInt("wi_count", 20);
            e.i = jSONObject.optInt("wi_percent", 30);
            e.m = jSONObject.optInt("g_interval", 240);
            e.n = jSONObject.optInt("g_distance", 800);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JLocationHelper", "parseConfig error:" + th);
            cn.jiguang.ah.c.a(context, "JLocationv2_g", (long) (e.e * 1000));
            cn.jiguang.ah.c.a(context, "JLocationv2_w", (long) (e.d * 1000));
            cn.jiguang.ah.c.a(context, "JLocationv2_c", (long) (e.f * 1000));
            cn.jiguang.ah.c.b(context, "JLocationHelper", e.l * 1000);
        }
    }

    public static void a(LinkedList<String> linkedList) {
        if (!a.C0008a.a || linkedList == null || linkedList.size() <= 0) {
            return;
        }
        cn.jiguang.w.a.b("JLocationHelper", "setTestUrls use loc url :" + linkedList);
        f.clear();
        f.addAll(linkedList);
    }

    private boolean c(Context context) {
        try {
            String[] split = e.k.split(",");
            if (split != null && split.length != 0) {
                for (PackageInfo packageInfo : cn.jiguang.common.n.d.a()) {
                    ServiceInfo[] serviceInfoArr = packageInfo.services;
                    if (serviceInfoArr != null && serviceInfoArr.length > 0) {
                        for (ServiceInfo serviceInfo : serviceInfoArr) {
                            for (String str : split) {
                                if (str.equals(serviceInfo.name)) {
                                    return true;
                                }
                            }
                        }
                        continue;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void a(Context context) {
        this.c = JCoreManager.getAppContext(context);
    }

    public String b(Context context) {
        try {
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JLocationHelper", "request l config exception:" + th.getMessage());
        }
        if (!cn.jiguang.ah.d.e(context)) {
            cn.jiguang.w.a.f("JLocationHelper", "request l config failed because is not validRegistered");
            return null;
        }
        String b2 = cn.jiguang.ah.d.b(context);
        if (TextUtils.isEmpty(b2)) {
            cn.jiguang.w.a.f("JLocationHelper", "request l config failed because can't get appKey");
            return null;
        }
        long c = cn.jiguang.ah.d.c(context);
        if (c == 0) {
            cn.jiguang.w.a.f("JLocationHelper", "request l config failed because can't get uid");
            return null;
        }
        String g = cn.jiguang.ah.d.g(context);
        if (TextUtils.isEmpty(g)) {
            cn.jiguang.w.a.f("JLocationHelper", "request l config failed because need register first");
            return null;
        }
        cn.jiguang.ah.c.e(context, "JLocationHelper");
        cn.jiguang.ag.h.a(context, f);
        Iterator<String> it = f.iterator();
        while (it.hasNext()) {
            String next = it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.alipay.sdk.sys.a.f, b2);
            jSONObject.put("uid", c);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
            jSONObject.put("user_enable", cn.jiguang.ah.c.l(context, "JLocation"));
            jSONObject.put("rom", cn.jiguang.bb.e.a(context));
            jSONObject.put("manufacturer", cn.jiguang.ag.a.u(context));
            jSONObject.put("model", cn.jiguang.ag.a.q(context));
            int i = -1;
            try {
                i = Integer.valueOf(cn.jiguang.ao.h.a().c(context)).intValue();
            } catch (Throwable unused) {
            }
            jSONObject.put("osversion", i);
            jSONObject.put("itime", System.currentTimeMillis());
            jSONObject.put("apitype", 0);
            jSONObject.put("coreversion", cn.jiguang.ah.d.a());
            cn.jiguang.w.a.b("JLocationHelper", "url:" + next + ", param json:" + jSONObject.toString());
            String a2 = cn.jiguang.ah.d.a(jSONObject.toString());
            String a3 = cn.jiguang.ah.d.a(g);
            String a4 = cn.jiguang.ah.d.a(c + a3 + a2);
            if (TextUtils.isEmpty(a4)) {
                return null;
            }
            String encodeToString = Base64.encodeToString((c + ":" + a4).getBytes(), 10);
            if (TextUtils.isEmpty(encodeToString)) {
                return null;
            }
            cn.jiguang.ak.a aVar = new cn.jiguang.ak.a(next);
            aVar.a("Content-Type", "application/json");
            aVar.a("Accept", "application/json");
            aVar.a("X-Http-Platform", BuildConfig.DEVICE_TYPE);
            aVar.a("X-Http-Appkey", b2);
            aVar.a("Authorization", "Basic " + encodeToString);
            aVar.a("Charset", "UTF-8");
            aVar.a(cn.jiguang.ah.d.e(jSONObject.toString()));
            cn.jiguang.ak.b a5 = cn.jiguang.ak.c.a(context, aVar);
            int b3 = a5.b();
            cn.jiguang.w.a.b("JLocationHelper", "responseCode:" + b3);
            String a6 = a5.a();
            cn.jiguang.w.a.b("JLocationHelper", "responseBody:" + a6);
            if (200 == b3 && !TextUtils.isEmpty(a6)) {
                String f2 = cn.jiguang.ah.d.f(a6);
                cn.jiguang.w.a.b("JLocationHelper", "request l config success,response body:" + f2);
                return f2;
            }
        }
        return null;
    }

    public boolean b() {
        String[] split;
        try {
            for (String str : e.j.split(",")) {
                if (cn.jiguang.ag.a.e(this.c, str)) {
                    cn.jiguang.w.a.b("JLocationHelper", "checkSafeStatus pkgName = " + str);
                    return false;
                }
            }
            if (TextUtils.isEmpty(e.j)) {
                return true;
            }
            List<cn.jiguang.common.m.d> a2 = cn.jiguang.common.n.d.a(this.c, true, false);
            if (a2 == null || a2.size() <= 0) {
                return false;
            }
            return !c(this.c);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JLocationHelper", "checkSafeStatus error:" + th);
            return false;
        }
    }
}