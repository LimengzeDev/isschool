package cn.jiguang.bj;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.Map;

public class f {
    private static Boolean a;
    private static LinkedList<String> b;

    public static long a(Context context) {
        Object a2 = a(context, null, 20, null, null, new Object[0]);
        if (a2 instanceof Long) {
            return ((Long) a2).longValue();
        }
        return 0L;
    }

    public static PackageInfo a(Context context, Object... objArr) {
        Object a2 = a(context, null, 98, null, null, objArr);
        if (a2 instanceof PackageInfo) {
            return (PackageInfo) a2;
        }
        return null;
    }

    public static Object a(Context context, String str, int i, String str2, Bundle bundle, Object... objArr) {
        try {
            return Class.forName("cn.jiguang.api.JCoreManager").getDeclaredMethod("onEvent", Context.class, String.class, Integer.TYPE, String.class, Bundle.class, Object[].class).invoke(null, context, str, Integer.valueOf(i), str2, bundle, objArr);
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("JCoreBridge", "error occured when invokeOnEvent." + th.getMessage());
            return null;
        }
    }

    public static Map<Integer, Bundle> a() {
        try {
            Class<?> cls = Class.forName("cn.jiguang.internal.ActionManager");
            Object invoke = cls.getDeclaredMethod("loadPInfo", new Class[0]).invoke(cls.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (invoke instanceof Map) {
                return (Map) invoke;
            }
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("JCoreBridge", "error occured when getUid." + th.getMessage());
        }
        return null;
    }

    public static int b() {
        try {
            Field declaredField = Class.forName("cn.jiguang.internal.JConstants").getDeclaredField("SDK_VERSION_INT");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return 0;
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("JCoreBridge", "error occured when getJCoreSDKVersion." + th.getMessage());
            return 0;
        }
    }

    public static boolean b(Context context) {
        Object a2 = a(context, null, 121, null, null, new Object[0]);
        if (a2 instanceof Boolean) {
            return ((Boolean) a2).booleanValue();
        }
        return false;
    }

    public static String c() {
        try {
            Field declaredField = Class.forName("cn.jiguang.internal.JConstants").getDeclaredField("APP_KEY");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            return obj instanceof String ? (String) obj : "";
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("JCoreBridge", "error occured when getJCoreSDKVersion." + th.getMessage());
            return "";
        }
    }

    public static String c(Context context) {
        Object a2 = a(context, null, 6, null, null, new Object[0]);
        if (a2 instanceof String) {
            return (String) a2;
        }
        return null;
    }

    public static boolean d() {
        try {
            Boolean bool = a;
            if (bool != null) {
                return bool.booleanValue();
            }
            Field field = Class.forName("cn.jiguang.internal.JConstants").getField("INTERNAL_USE");
            field.setAccessible(true);
            Object obj = field.get(null);
            if (obj instanceof Boolean) {
                a = Boolean.valueOf(((Boolean) obj).booleanValue());
            }
            return a.booleanValue();
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("JCoreBridge", "error occured when isInternalUse." + th.getMessage());
            return false;
        }
    }

    public static LinkedList<String> e() {
        try {
            LinkedList<String> linkedList = b;
            if (linkedList == null || linkedList.size() <= 0) {
                Field declaredField = Class.forName("cn.jiguang.internal.JConstants").getDeclaredField("TUU");
                declaredField.setAccessible(true);
                LinkedList<String> linkedList2 = (LinkedList) declaredField.get(null);
                b = linkedList2;
                return linkedList2;
            }
            return b;
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("JCoreBridge", "error occured when isDebugModel." + th.getMessage());
            return null;
        }
    }
}