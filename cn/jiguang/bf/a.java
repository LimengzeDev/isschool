package cn.jiguang.bf;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.bj.e;
import cn.jiguang.bj.f;
import cn.jiguang.bj.j;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class a {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    private static Map<Integer, Bundle> e = new ConcurrentHashMap();

    static {
        a();
        a = cn.jiguang.bh.a.b(new byte[]{67, 119, 38, 102, 63, 90, 73, 126, 125, 119, Byte.MAX_VALUE, 87, 14, 83, 75, 121, 99, 85, 104, 124, 100, 102, 116, 66});
        b = cn.jiguang.bh.a.b(new byte[]{117, Byte.MAX_VALUE, 30, 74, 112, 111, 99, 112, 94, 71, 55, 97, 120, 101, 85, 82, 119, 105, 122, 63, 122, 99, 118, 122, 115, 88, 94, 84, 124, 122, 120, 112, 92, 104, 124, 100, 102, 116, 66});
        c = cn.jiguang.bh.a.b(new byte[]{122, 102, 56, 123, 89, 71, 108, 105, 120, 118, 30, 73, 119, 124, 115, 99, 94, 65, 117, 38, 92, 82, 95, 82, 124, 64, 115, 125, 64, 69, 107, 73, 117, 101, 89, 79, 119});
        d = cn.jiguang.bh.a.b(new byte[]{83, 78, 55, 120, 56, 123, 89, 71, 108, 105, 120, 118, 30, 106, 90, 103, 100, 116, 115, 76, 120, 123, 101, 93, 95, 65, 125, 109, 100});
    }

    public static File a(Context context, int i) {
        try {
            return a(context, b(context, i), true);
        } catch (Throwable th) {
            cn.jiguang.bi.b.e("PH", "getIIf error:" + th.getMessage());
            return null;
        }
    }

    public static File a(Context context, cn.jiguang.bg.c cVar, boolean z) {
        File a2;
        if (cVar == null) {
            return null;
        }
        try {
            a2 = b.a(context, cVar.s, cVar.m, cVar.o);
            cn.jiguang.bi.b.b("PH", "pF:" + a2);
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("PH", "gIF error:" + th.getMessage());
        }
        if (b.a(a2, cVar, z)) {
            return a2;
        }
        return null;
    }

    public static String a(int i, int i2) {
        String str;
        if (i2 == 0) {
            str = "ic";
        } else if (i2 == 1) {
            str = "if";
        } else if (i2 == 2) {
            str = "iff";
        } else if (i2 == 3) {
            str = "dc";
        } else if (i2 != 4) {
            cn.jiguang.bi.b.e("PH", "unkown type:" + i2);
            return "";
        } else {
            str = JThirdPlatFormInterface.KEY_CODE;
        }
        return e.containsKey(Integer.valueOf(i)) ? e.get(Integer.valueOf(i)).getString(str) : "";
    }

    private static void a() {
        try {
            cn.jiguang.bi.b.b("PH", "[loadPinfo]");
            e.putAll(f.a());
            Bundle bundle = new Bundle();
            bundle.putInt("pid", 1);
            bundle.putString(JThirdPlatFormInterface.KEY_CODE, f.b() + "");
            bundle.putString("ic", j.a("Y24ucC5qaWd1YW5nLkpDb3JlSGVscGVy"));
            Class<?> cls = Class.forName(j.a("Y24uamlndWFuZy5pbnRlcm5hbC5KQ29yZUludGVybmFsSGVscGVy"));
            bundle.putString("if", cls.getCanonicalName());
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Field field = declaredFields[i];
                Class<?> type = field.getType();
                if (type.getCanonicalName().equals(j.a("Y24uamlndWFuZy5pbnRlcm5hbC5KQ29yZUhlbHBlckFjdGlvbg"))) {
                    cn.jiguang.bi.b.b("PH", "find filed name:" + field.getName());
                    bundle.putString("iff", field.getName());
                    break;
                }
                i++;
            }
            bundle.putString("dc", j.a("Y24ucC5qaWd1YW5nLkpDb3JlQ2xhc3NMb2FkZXI"));
            e.put(1, bundle);
            cn.jiguang.bi.b.b("PH", "[loadPinfo] end:" + e);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, int i, String str, boolean z) {
        e.a(context, i, "use", str, z);
    }

    public static void a(Context context, cn.jiguang.bg.c cVar) {
        try {
            cn.jiguang.bi.b.b("PH", "clearPlugin...");
            e.a(context, cVar.m, "use", "", false);
            File a2 = b.a(context, cVar.s, cVar.m, cVar.o);
            if (a2.exists()) {
                a2.delete();
            }
        } catch (Throwable unused) {
        }
    }

    public static cn.jiguang.bg.c b(Context context, int i) {
        return cn.jiguang.bg.c.a(e.a(context, i, "use"));
    }
}