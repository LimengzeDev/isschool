package cn.jiguang.bj;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.io.FileInputStream;
import java.lang.reflect.Method;

public class g {
    private static String a;
    private static String b;
    private static String c;

    private static ComponentInfo a(Context context, String str, Class<?> cls) {
        int i;
        int i2;
        PackageInfo a2;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            cn.jiguang.bi.b.e("JDyAndroidUtils", "Action - hasComponent, invalide param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            i2 = Service.class.isAssignableFrom(cls) ? 4 : BroadcastReceiver.class.isAssignableFrom(cls) ? 2 : Activity.class.isAssignableFrom(cls) ? 1 : ContentProvider.class.isAssignableFrom(cls) ? 8 : 0;
            a2 = f.a(context, str, Integer.valueOf(i2));
        } catch (Throwable th) {
            cn.jiguang.bi.b.f("JDyAndroidUtils", "hasComponent error:" + th);
        }
        if (a2 == null) {
            return null;
        }
        ComponentInfo[] componentInfoArr = i2 != 1 ? i2 != 2 ? i2 != 4 ? i2 != 8 ? null : a2.providers : a2.services : a2.receivers : a2.activities;
        if (componentInfoArr == null) {
            return null;
        }
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (cls.isAssignableFrom(Class.forName(componentInfo.name))) {
                return componentInfo;
            }
        }
        return null;
    }

    public static String a() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.bi.b.g("ReflectUtils", "getCurrentProcessNameByActivityThread: " + th.getMessage());
            return null;
        }
    }

    public static String a(Context context) {
        String a2;
        if (TextUtils.isEmpty(a)) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    String processName = Application.getProcessName();
                    a = processName;
                    if (!TextUtils.isEmpty(processName)) {
                        return a;
                    }
                }
                a2 = a();
                a = a2;
            } catch (Throwable th) {
                cn.jiguang.bi.b.f("JDyAndroidUtils", "#unexcepted - getCurProcessName failed:" + th.getMessage());
            }
            if (TextUtils.isEmpty(a2)) {
                a = b();
                return a;
            }
            return a;
        }
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
        if (r4.checkPermission(r6, r5.activityInfo.packageName) != 0) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(Context context, Intent intent, String str) {
        try {
            boolean z = false;
            ResolveInfo resolveService = context.getPackageManager().resolveService(intent, 0);
            PackageManager packageManager = context.getPackageManager();
            if (resolveService.serviceInfo != null) {
                String str2 = resolveService.serviceInfo.name;
                if (TextUtils.isEmpty(str2)) {
                    return "";
                }
                if (!TextUtils.isEmpty(str)) {
                }
                z = true;
                return z ? str2 : "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String a(Context context, String str) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), str), 128).processName;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String b() {
        FileInputStream fileInputStream;
        byte[] bArr;
        int i;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream("/proc/self/cmdline");
                try {
                    bArr = new byte[256];
                    i = 0;
                    while (true) {
                        int read = fileInputStream.read();
                        if (read <= 0 || i >= 256) {
                            break;
                        }
                        bArr[i] = (byte) read;
                        i++;
                    }
                } catch (Throwable unused) {
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                        return "";
                    }
                    return "";
                }
            } catch (Throwable unused2) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        if (i <= 0) {
            fileInputStream.close();
            return "";
        }
        String str = new String(bArr, 0, i, "UTF-8");
        try {
            fileInputStream.close();
        } catch (Throwable unused4) {
        }
        return str;
    }

    public static boolean b(Context context) {
        if (context != null) {
            String a2 = a(context);
            if (TextUtils.isEmpty(a2)) {
                return false;
            }
            return a2.equals(c(context));
        }
        return false;
    }

    public static String c(Context context) {
        StringBuilder sb;
        String str;
        String str2 = c;
        if (str2 != null) {
            return str2;
        }
        String d = d(context);
        if (TextUtils.isEmpty(d)) {
            c = context.getPackageName();
            sb = new StringBuilder();
            str = "user serviceProcess is curProcessName:";
        } else {
            c = a(context, d);
            sb = new StringBuilder();
            str = "user serviceProcess is:";
        }
        sb.append(str);
        sb.append(c);
        cn.jiguang.bi.b.b("JDyAndroidUtils", sb.toString());
        return c;
    }

    private static String d(Context context) {
        ComponentInfo a2;
        String str;
        Class<?> cls = null;
        try {
            str = b;
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("JDyAndroidUtils", "getUserServiceClass failed:" + th);
        }
        if (str != null) {
            return str;
        }
        cls = Class.forName("cn.jpush.android.service.JCommonService");
        Intent intent = new Intent();
        intent.setAction(JConstants.USER_SERVICE_ACTION);
        intent.setPackage(context.getPackageName());
        String a3 = a(context, intent, "");
        if (!TextUtils.isEmpty(a3) && cls.isAssignableFrom(Class.forName(a3))) {
            b = a3;
            cn.jiguang.bi.b.d("JDyAndroidUtils", "found userServiceClass :" + b + " by getCommonServiceNames");
        }
        if (TextUtils.isEmpty(b) && (a2 = a(context, context.getPackageName(), cls)) != null) {
            b = a2.name;
            cn.jiguang.bi.b.d("JDyAndroidUtils", "found userServiceClass :" + b + " by getComponentInfo");
        }
        if (TextUtils.isEmpty(b)) {
            b = "";
        }
        return b;
    }
}