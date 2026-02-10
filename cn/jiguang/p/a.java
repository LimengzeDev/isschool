package cn.jiguang.p;

import android.content.Context;
import android.os.Build;
import cn.jiguang.ah.d;
import org.json.JSONObject;

public class a {
    private static String a;
    private static String b;
    private static String c;

    private static Class<?> a(Context context, String str) {
        if (str == null || str.trim().length() == 0) {
            throw new ClassNotFoundException("class is empty");
        }
        boolean z = context != null;
        if (z && Build.VERSION.SDK_INT >= 29) {
            try {
                return context.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException e) {
                cn.jiguang.w.a.f("IdProvider", "loadClass error, " + e.getMessage());
            }
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            cn.jiguang.w.a.f("IdProvider", String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), e2.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", e2);
        }
    }

    public static String a(Context context) {
        try {
            if (b == null) {
                c = "";
                a = "";
                b = "";
                Class<?> a2 = a(context, d.f("KIHhQylffktk79IAY9r8iabG5YlYSM/WswW6fWtc2r2WbTdKR65l5atPPp2u96wd"));
                Object invoke = a2.getMethod(d.f("Oi3ZFT8+schQHSyFZbsdUg=="), Context.class).invoke(a2.newInstance(), context);
                if (invoke instanceof String) {
                    b = (String) invoke;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("joad", b);
            return jSONObject.toString();
        } catch (Throwable th) {
            cn.jiguang.w.a.g("IdProvider", "getIds failed:" + th.getMessage());
            return "";
        }
    }
}