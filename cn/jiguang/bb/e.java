package cn.jiguang.bb;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import cn.jiguang.ax.d;

public class e {
    private static String a = null;
    private static String b = "";
    private static String c = "";
    private static String d = "";
    private static String e = "";
    private static String f = "";
    private static String g = "";
    private static String h = "";

    public static String a(final Context context) {
        try {
            Object b2 = cn.jiguang.ax.d.b(context, (int) PointerIconCompat.TYPE_ZOOM_OUT, 1800000L, 259200000L, new d.a() { // from class: cn.jiguang.bb.e.1
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return e.a;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = e.a = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    String u = cn.jiguang.ag.a.u(context);
                    if (TextUtils.isEmpty(u)) {
                        return "";
                    }
                    String lowerCase = u.toLowerCase();
                    if (lowerCase.contains("huawei")) {
                        return e.b();
                    }
                    if (lowerCase.contains("honor")) {
                        return e.c();
                    }
                    if (lowerCase.contains("xiaomi") || lowerCase.contains("blackshark")) {
                        return e.d();
                    }
                    if (lowerCase.contains("meizu")) {
                        return e.e();
                    }
                    if (lowerCase.contains("oppo") || lowerCase.contains("realme")) {
                        cn.jiguang.w.a.b("JRomVersionHelper", " getMethodValue getOppoVersion  ");
                        return e.f();
                    } else if (lowerCase.contains("vivo")) {
                        return e.g();
                    } else {
                        if (lowerCase.contains("oneplus")) {
                            return e.h();
                        }
                        return null;
                    }
                }
            });
            if (b2 instanceof String) {
                a = (String) b2;
            }
        } catch (Throwable unused) {
        }
        return a;
    }

    static /* synthetic */ String b() {
        return k();
    }

    private static String b(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            cn.jiguang.w.a.e("JRomVersionHelper", "get " + str + " version is:" + str2);
            return str2;
        } catch (Throwable th) {
            cn.jiguang.w.a.h("JRomVersionHelper", " get " + str + "wrong error:" + th.getMessage());
            return "";
        }
    }

    static /* synthetic */ String c() {
        return i();
    }

    static /* synthetic */ String d() {
        return o();
    }

    static /* synthetic */ String e() {
        return n();
    }

    static /* synthetic */ String f() {
        return m();
    }

    static /* synthetic */ String g() {
        return l();
    }

    static /* synthetic */ String h() {
        return p();
    }

    private static String i() {
        if (TextUtils.isEmpty(h)) {
            String b2 = b("ro.build.display.id");
            h = b2;
            return b2;
        }
        return h;
    }

    private static boolean j() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "harmony".equalsIgnoreCase((String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
        } catch (Throwable th) {
            cn.jiguang.w.a.b("JRomVersionHelper", "isHarmonyOS throwable=" + th);
            return false;
        }
    }

    private static String k() {
        String str;
        if (TextUtils.isEmpty(b)) {
            if (j()) {
                b = b("hw_sc.build.platform.version");
            }
            if (TextUtils.isEmpty(b)) {
                str = b("ro.build.version.emui");
            } else {
                str = "harmony_os_" + b;
            }
            b = str;
            return b;
        }
        return b;
    }

    private static String l() {
        if (TextUtils.isEmpty(d)) {
            String b2 = b("ro.vivo.os.build.display.id");
            d = b2;
            return b2;
        }
        return d;
    }

    private static String m() {
        if (TextUtils.isEmpty(c)) {
            String b2 = b("ro.build.version.oplusrom");
            c = b2;
            if (TextUtils.isEmpty(b2)) {
                c = b("ro.build.version.opporom");
            }
            return c;
        }
        return c;
    }

    private static String n() {
        if (TextUtils.isEmpty(g)) {
            String b2 = b("ro.build.display.id");
            g = b2;
            return b2;
        }
        return g;
    }

    private static String o() {
        if (TextUtils.isEmpty(f)) {
            String b2 = b("ro.miui.ui.version.name");
            f = b2;
            return b2;
        }
        return f;
    }

    private static String p() {
        if (TextUtils.isEmpty(e)) {
            String b2 = b("ro.rom.version");
            e = b2;
            return b2;
        }
        return e;
    }
}