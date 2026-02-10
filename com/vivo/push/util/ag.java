package com.vivo.push.util;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Utility.java */
public final class ag {
    private static String[] b;
    private static String[] a = {"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};
    private static String[] c = {"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};
    private static String[] d = {"com.vivo.push.sdk.RegistrationReceiver"};
    private static String[] e = new String[0];
    private static Map<String, Bundle> f = new ConcurrentHashMap();

    public static long a(Context context) {
        String a2 = z.a(context);
        if (TextUtils.isEmpty(a2)) {
            t.a("Utility", "systemPushPkgName is null");
            return -1L;
        }
        return a(context, a2);
    }

    public static long a(Context context, String str) {
        Object a2 = a(context, str, "com.vivo.push.sdk_version");
        if (a2 == null) {
            a2 = a(context, str, "sdk_version");
        }
        if (a2 != null) {
            try {
                return Long.parseLong(a2.toString());
            } catch (Exception e2) {
                e2.printStackTrace();
                t.a("Utility", "getSdkVersionCode error ", e2);
                return -1L;
            }
        }
        t.a("Utility", "getSdkVersionCode sdk version is null");
        return -1L;
    }

    public static String b(Context context, String str) {
        Object a2 = a(context, str, "verification_status");
        return a2 != null ? a2.toString() : "";
    }

    public static Object a(Context context, String str, String str2) {
        Bundle bundle;
        if (context == null || str2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Map<String, Bundle> map = f;
            Object obj = (map == null || map.size() <= 0 || (bundle = f.get(str)) == null) ? null : bundle.get(str2);
            if (obj != null) {
                return obj;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
                r0 = applicationInfo != null ? applicationInfo.metaData : null;
                Object obj2 = r0 != null ? r0.get(str2) : obj;
                try {
                    if (f.size() <= 300) {
                        f.put(str, r0);
                        return obj2;
                    }
                    return obj2;
                } catch (Exception e2) {
                    r0 = obj2;
                    e = e2;
                    t.a("Utility", "getMetaValue::".concat(String.valueOf(e)));
                    return r0;
                }
            } catch (Exception e3) {
                e = e3;
                r0 = obj;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public static Object a(String str, String str2) throws Exception {
        Class<?> cls = Class.forName(str);
        return cls.getField(str2).get(cls);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
        r8 = r8 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Context context) throws VivoPushException {
        String obj;
        int i;
        t.d("Utility", "check PushService AndroidManifest declearation !");
        String a2 = z.a(context);
        boolean d2 = z.d(context, context.getPackageName());
        boolean c2 = z.c(context, context.getPackageName());
        if (!c2 && !d2) {
            throw new VivoPushException("AndroidManifest.xml中receiver配置项错误，详见接入文档");
        }
        if (c2) {
            c = new String[]{"com.vivo.push.sdk.service.CommandClientService"};
        } else {
            c = new String[]{"com.vivo.push.sdk.service.CommandService"};
        }
        d = new String[0];
        a = new String[0];
        if (d2) {
            b = new String[]{"android.permission.INTERNET", "android.permission.WRITE_SETTINGS"};
        } else {
            b = new String[]{"android.permission.INTERNET"};
        }
        if (d2) {
            long a3 = a(context, context.getPackageName());
            long j = context.getPackageName().equals(a2) ? 1354L : 354L;
            if (a3 == -1) {
                throw new VivoPushException("AndroidManifest.xml中未配置sdk_version");
            }
            if (a3 != j) {
                throw new VivoPushException("AndroidManifest.xml中sdk_version配置项错误，请配置当前sdk_version版本为:".concat(String.valueOf(j)));
            }
        }
        String[] strArr = b;
        if (strArr == null || strArr.length <= 0) {
            t.c("Utility", "checkPermissions sPermissions is empty");
        } else {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    throw new VivoPushException("localPackageManager is null");
                }
                String[] strArr2 = packageManager.getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
                if (strArr2 == null) {
                    throw new VivoPushException("Permissions is null!");
                }
                int length = strArr.length;
                int i2 = 0;
                while (i2 < length) {
                    String str = strArr[i2];
                    int length2 = strArr2.length;
                    while (i < length2) {
                        i = str.equals(strArr2[i]) ? 0 : i + 1;
                    }
                    throw new VivoPushException("permission : " + str + "  check fail : " + Arrays.toString(strArr2));
                }
            } catch (Exception e2) {
                throw new VivoPushException(e2.getMessage());
            }
        }
        f(context, a2);
        d(context, a2);
        e(context, a2);
        try {
            if (a(context, context.getPackageName(), "local_iv") != null) {
                String packageName = context.getPackageName();
                Object a4 = a(context, packageName, "com.vivo.push.api_key");
                String str2 = "";
                if (a4 != null) {
                    obj = a4.toString();
                } else {
                    Object a5 = a(context, packageName, "api_key");
                    obj = a5 != null ? a5.toString() : "";
                }
                if (TextUtils.isEmpty(obj)) {
                    throw new VivoPushException("com.vivo.push.api_key is null");
                }
                String packageName2 = context.getPackageName();
                Object a6 = a(context, packageName2, "com.vivo.push.app_id");
                if (a6 != null) {
                    str2 = a6.toString();
                } else {
                    Object a7 = a(context, packageName2, Constants.APP_ID);
                    if (a7 != null) {
                        str2 = a7.toString();
                    }
                }
                if (TextUtils.isEmpty(str2)) {
                    throw new VivoPushException("com.vivo.push.app_id is null");
                }
                if (d2 && a(context, context.getPackageName()) == -1) {
                    throw new VivoPushException("sdkversion is null");
                }
                return;
            }
            throw new VivoPushException("AndroidManifest.xml中未配置".concat("local_iv"));
        } catch (Exception e3) {
            throw new VivoPushException("getMetaValue error " + e3.getMessage());
        }
    }

    private static void d(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ServiceInfo[] serviceInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4).services;
            if (serviceInfoArr == null) {
                throw new VivoPushException("serviceInfos is null");
            }
            for (String str2 : c) {
                a(str2, serviceInfoArr, str);
            }
        } catch (Exception e2) {
            throw new VivoPushException("error " + e2.getMessage());
        }
    }

    private static void e(Context context, String str) throws VivoPushException {
        if (e.length <= 0) {
            return;
        }
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities;
            if (activityInfoArr == null) {
                throw new VivoPushException("activityInfos is null");
            }
            for (String str2 : e) {
                a(str2, activityInfoArr, str);
            }
        } catch (Exception e2) {
            throw new VivoPushException("error " + e2.getMessage());
        }
    }

    private static void a(String str, ComponentInfo[] componentInfoArr, String str2) throws VivoPushException {
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (str.equals(componentInfo.name)) {
                if (!componentInfo.enabled) {
                    throw new VivoPushException(componentInfo.name + " module Push-SDK need is illegitmacy !");
                }
                a(componentInfo, str2);
                return;
            }
        }
        throw new VivoPushException(str + " module Push-SDK need is not exist");
    }

    private static void a(ComponentInfo componentInfo, String str) throws VivoPushException {
        if (componentInfo.applicationInfo.packageName.equals(str)) {
            return;
        }
        for (String str2 : a) {
            if (str2.equals(componentInfo.name) && !componentInfo.processName.contains(":pushservice")) {
                throw new VivoPushException("module : " + componentInfo.name + " process :" + componentInfo.processName + "  check process fail");
            }
        }
    }

    private static void f(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 2).receivers;
            if (activityInfoArr == null) {
                throw new VivoPushException("receivers is null");
            }
            for (String str2 : d) {
                a(str2, activityInfoArr, str);
            }
        } catch (Exception e2) {
            throw new VivoPushException(e2.getMessage());
        }
    }

    public static String b(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a1, code lost:
        if (android.os.Build.VERSION.SDK_INT >= 24) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a3, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b9, code lost:
        if (android.os.Build.VERSION.SDK_INT >= 24) goto L47;
     */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00be: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:61:0x00be */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2 A[Catch: Exception -> 0x00bc, TRY_ENTER, TryCatch #1 {Exception -> 0x00bc, blocks: (B:42:0x009a, B:44:0x009f, B:46:0x00a3, B:54:0x00b2, B:56:0x00b7), top: B:75:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b7 A[Catch: Exception -> 0x00bc, TRY_LEAVE, TryCatch #1 {Exception -> 0x00bc, blocks: (B:42:0x009a, B:44:0x009f, B:46:0x00a3, B:54:0x00b2, B:56:0x00b7), top: B:75:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PublicKey c(Context context) {
        Cursor cursor;
        ContentProviderClient contentProviderClient;
        Cursor cursor2;
        Cursor cursor3 = null;
        try {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 24) {
                        contentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(com.vivo.push.x.a);
                        if (contentProviderClient != null) {
                            try {
                                t.a("Utility", "client is null");
                                cursor2 = contentProviderClient.query(com.vivo.push.x.a, null, null, null, null);
                            } catch (Exception e2) {
                                e = e2;
                                cursor2 = null;
                                e.printStackTrace();
                                if (cursor2 != null) {
                                }
                                if (contentProviderClient != null) {
                                }
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                if (cursor3 != null) {
                                    try {
                                        cursor3.close();
                                    } catch (Exception unused) {
                                        throw th;
                                    }
                                }
                                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                                    contentProviderClient.close();
                                }
                                throw th;
                            }
                        } else {
                            cursor2 = null;
                        }
                    } else {
                        contentProviderClient = null;
                        cursor2 = null;
                    }
                    if (cursor2 == null) {
                        try {
                            cursor2 = context.getContentResolver().query(com.vivo.push.x.a, null, null, null, null);
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            if (contentProviderClient != null) {
                            }
                            return null;
                        }
                    }
                } catch (Exception unused2) {
                }
            } catch (Exception e4) {
                e = e4;
                contentProviderClient = null;
                cursor2 = null;
            } catch (Throwable th2) {
                th = th2;
                contentProviderClient = null;
            }
            if (cursor2 == null) {
                if (cursor2 != null) {
                    try {
                        cursor2.close();
                    } catch (Exception unused3) {
                    }
                }
                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                }
                return null;
            }
            while (cursor2.moveToNext()) {
                if ("pushkey".equals(cursor2.getString(cursor2.getColumnIndex("name")))) {
                    String string = cursor2.getString(cursor2.getColumnIndex("value"));
                    t.d("Utility", "result key : ".concat(String.valueOf(string)));
                    PublicKey a2 = aa.a(string);
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        contentProviderClient.close();
                    }
                    return a2;
                }
            }
            if (cursor2 != null) {
                cursor2.close();
            }
            if (contentProviderClient != null) {
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor3 = cursor;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.ContentProviderClient, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(Context context) {
        Throwable th;
        ContentProviderClient contentProviderClient;
        Cursor cursor = 0;
        cursor = 0;
        try {
            try {
                try {
                } catch (Exception e2) {
                    t.a("Utility", "close", e2);
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        cursor.close();
                    } catch (Exception e3) {
                        t.a("Utility", "close", e3);
                        throw th;
                    }
                }
                if (0 != 0 && Build.VERSION.SDK_INT >= 24) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            contentProviderClient = null;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
            }
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
        if (context == null) {
            t.a("Utility", "context is null");
            return false;
        }
        String packageName = context.getPackageName();
        int i = context.getPackageManager().getPackageInfo(packageName, 0).versionCode;
        if (Build.VERSION.SDK_INT >= 24) {
            contentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(com.vivo.push.x.b);
            if (contentProviderClient != null) {
                try {
                    t.a("Utility", "client is null");
                    cursor = contentProviderClient.query(com.vivo.push.x.b, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"354", packageName, String.valueOf(i)}, null);
                } catch (Exception e5) {
                    e = e5;
                    t.a("Utility", "isSupport", e);
                    if (0 != 0) {
                        cursor.close();
                    }
                    if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        contentProviderClient.close();
                    }
                    return false;
                }
            }
        } else {
            contentProviderClient = null;
        }
        if (cursor == 0) {
            cursor = context.getContentResolver().query(com.vivo.push.x.b, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"354", packageName, String.valueOf(i)}, null);
        }
        if (cursor == 0) {
            t.a("Utility", "cursor is null");
            if (cursor != 0) {
                try {
                    cursor.close();
                } catch (Exception e6) {
                    t.a("Utility", "close", e6);
                }
            }
            if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            }
            return false;
        } else if (!cursor.moveToFirst() || (cursor.getInt(cursor.getColumnIndex("permission")) & 1) == 0) {
            if (cursor != 0) {
                cursor.close();
            }
            if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            }
            return false;
        } else {
            if (cursor != 0) {
                try {
                    cursor.close();
                } catch (Exception e7) {
                    t.a("Utility", "close", e7);
                }
            }
            if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            }
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.ContentProviderClient, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Context context, String str, String str2, long j) {
        Throwable th;
        ContentProviderClient contentProviderClient;
        Cursor cursor = 0;
        cursor = 0;
        try {
            try {
                try {
                } catch (Exception e2) {
                    t.a("Utility", "close", e2);
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        cursor.close();
                    } catch (Exception e3) {
                        t.a("Utility", "close", e3);
                        throw th;
                    }
                }
                if (0 != 0 && Build.VERSION.SDK_INT >= 24) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            contentProviderClient = null;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
            }
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
        if (context == null) {
            t.a("Utility", "context is null");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            contentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(com.vivo.push.x.c);
            if (contentProviderClient != null) {
                try {
                    t.a("Utility", "client is null");
                    cursor = contentProviderClient.query(com.vivo.push.x.c, null, "appPkgName = ? and regId = ? sdkVersion = ? ", new String[]{str, str2, String.valueOf(j)}, null);
                } catch (Exception e5) {
                    e = e5;
                    t.a("Utility", "isOverdue", e);
                    if (0 != 0) {
                        cursor.close();
                    }
                    if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        contentProviderClient.close();
                    }
                    return false;
                }
            }
        } else {
            contentProviderClient = null;
        }
        if (cursor == 0) {
            cursor = context.getContentResolver().query(com.vivo.push.x.c, null, "appPkgName = ? and regId = ? sdkVersion = ? ", new String[]{str, str2, String.valueOf(j)}, null);
        }
        if (cursor == 0) {
            t.a("Utility", "cursor is null");
            if (cursor != 0) {
                try {
                    cursor.close();
                } catch (Exception e6) {
                    t.a("Utility", "close", e6);
                }
            }
            if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            }
            return false;
        } else if (!cursor.moveToFirst()) {
            if (cursor != 0) {
                cursor.close();
            }
            if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            }
            return false;
        } else {
            boolean parseBoolean = Boolean.parseBoolean(cursor.getString(cursor.getColumnIndex("clientState")));
            if (cursor != 0) {
                try {
                    cursor.close();
                } catch (Exception e7) {
                    t.a("Utility", "close", e7);
                }
            }
            if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            }
            return parseBoolean;
        }
    }

    public static boolean a(Context context, String str, boolean z) {
        Cursor a2;
        Cursor cursor = null;
        try {
            try {
                try {
                    Uri uri = com.vivo.push.x.e;
                    String[] strArr = new String[2];
                    strArr[0] = str;
                    strArr[1] = z ? "1" : "0";
                    a2 = a(uri, "appPkgName = ? and agreePrivacyStatement = ? ", strArr, context);
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            cursor.close();
                        } catch (Exception e2) {
                            t.a("Utility", "close", e2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                t.a("Utility", "syncAgreePrivacyStatement", e3);
                if (0 != 0) {
                    cursor.close();
                }
            }
        } catch (Exception e4) {
            t.a("Utility", "close", e4);
        }
        if (a2 == null) {
            t.a("Utility", "cursor is null");
            if (a2 != null) {
                try {
                    a2.close();
                } catch (Exception e5) {
                    t.a("Utility", "close", e5);
                }
            }
            return false;
        } else if (!a2.moveToFirst()) {
            if (a2 != null) {
                a2.close();
            }
            return false;
        } else {
            boolean parseBoolean = Boolean.parseBoolean(a2.getString(a2.getColumnIndex("agreePrivacyStatement")));
            if (a2 != null) {
                try {
                    a2.close();
                } catch (Exception e6) {
                    t.a("Utility", "close", e6);
                }
            }
            return parseBoolean;
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0081: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:49:0x0081 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Cursor a(Uri uri, String str, String[] strArr, Context context) {
        ContentProviderClient contentProviderClient;
        ContentProviderClient contentProviderClient2;
        Cursor cursor;
        ContentProviderClient contentProviderClient3 = null;
        try {
            try {
                if (context == null) {
                    t.a("Utility", "context is null");
                    return null;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                    if (contentProviderClient != null) {
                        try {
                            t.a("Utility", "client is null");
                            cursor = contentProviderClient.query(uri, null, str, strArr, null);
                        } catch (Exception e2) {
                            e = e2;
                            t.a("Utility", "queryContentResolver", e);
                            if (contentProviderClient != null) {
                                try {
                                    if (Build.VERSION.SDK_INT >= 24) {
                                        contentProviderClient.close();
                                    }
                                } catch (Exception e3) {
                                    t.a("Utility", "close", e3);
                                }
                            }
                            return null;
                        }
                    } else {
                        cursor = null;
                    }
                } else {
                    contentProviderClient = null;
                    cursor = null;
                }
                if (cursor == null) {
                    cursor = context.getContentResolver().query(uri, null, str, strArr, null);
                }
                if (cursor != null) {
                    if (contentProviderClient != null) {
                        try {
                            if (Build.VERSION.SDK_INT >= 24) {
                                contentProviderClient.close();
                            }
                        } catch (Exception e4) {
                            t.a("Utility", "close", e4);
                        }
                    }
                    return cursor;
                }
                t.a("Utility", "cursor is null");
                if (contentProviderClient != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 24) {
                            contentProviderClient.close();
                        }
                    } catch (Exception e5) {
                        t.a("Utility", "close", e5);
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                contentProviderClient3 = contentProviderClient2;
                if (contentProviderClient3 != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 24) {
                            contentProviderClient3.close();
                        }
                    } catch (Exception e6) {
                        t.a("Utility", "close", e6);
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            contentProviderClient = null;
        } catch (Throwable th2) {
            th = th2;
            if (contentProviderClient3 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int g(Context context, String str) {
        String obj;
        int intValue;
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            t.a("Utility", "getClientSdkVersion() error, context is null or pkgName is empty");
            return 0;
        }
        Object a2 = a(context, str, "sdk_version_vivo");
        if (a2 instanceof String) {
            obj = (String) a2;
        } else if (a2 instanceof Integer) {
            intValue = ((Integer) a2).intValue();
            str2 = "";
            if (intValue <= 0) {
                return intValue;
            }
            try {
                return Integer.parseInt(str2);
            } catch (Exception e2) {
                t.a("Utility", "getClientSdkVersion: ".concat(String.valueOf(e2)));
                return 0;
            }
        } else if (a2 == null) {
            return 0;
        } else {
            obj = a2.toString();
        }
        str2 = obj;
        intValue = 0;
        if (intValue <= 0) {
        }
    }

    public static int c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            t.a("Utility", "getClientSdkVersionCode() error, context is null or pkgName is empty");
            return 0;
        }
        int a2 = (int) a(context, str);
        return a2 <= 0 ? g(context, str) : a2;
    }

    public static boolean a(Collection<?> collection) {
        return collection == null || collection.size() <= 0;
    }
}