package com.vivo.push.util;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: PushPackageUtils.java */
public final class z {
    private static Boolean a;
    private static String b;

    public static com.vivo.push.model.a a(Context context, n nVar) {
        com.vivo.push.model.a e;
        Context applicationContext = ContextDelegate.getContext(context).getApplicationContext();
        com.vivo.push.model.a c = c(applicationContext);
        if (c != null) {
            t.d("PushPackageUtils", "get system push info :".concat(String.valueOf(c)));
            return c;
        }
        List<String> a2 = nVar.a(applicationContext);
        com.vivo.push.model.a e2 = e(applicationContext, applicationContext.getPackageName());
        if (a2 == null || a2.size() <= 0) {
            if (e2 != null && e2.d()) {
                c = e2;
            }
            t.a("PushPackageUtils", "findAllPushPackages error: find no package!");
            e2 = c;
        } else {
            com.vivo.push.model.a aVar = null;
            String a3 = ae.b(applicationContext).a("com.vivo.push.cur_pkg", null);
            com.vivo.push.model.a aVar2 = (TextUtils.isEmpty(a3) || !a(applicationContext, a3, "com.vivo.pushservice.action.METHOD") || (aVar2 = e(applicationContext, a3)) == null || !aVar2.d()) ? null : null;
            e2 = (e2 == null || !e2.d()) ? null : null;
            if (aVar2 == null) {
                aVar2 = null;
            }
            if (e2 == null || (aVar2 != null && (!e2.c() ? !(aVar2.c() || e2.b() > aVar2.b()) : !(aVar2.c() && e2.b() > aVar2.b())))) {
                e2 = aVar2;
            }
            HashMap hashMap = new HashMap();
            if (e2 == null) {
                e2 = null;
            } else if (e2.c()) {
                aVar = e2;
                e2 = null;
            }
            int size = a2.size();
            for (int i = 0; i < size; i++) {
                String str = a2.get(i);
                if (!TextUtils.isEmpty(str) && (e = e(applicationContext, str)) != null) {
                    hashMap.put(str, e);
                    if (e.d()) {
                        if (e.c()) {
                            if (aVar == null || e.b() > aVar.b()) {
                                aVar = e;
                            }
                        } else if (e2 == null || e.b() > e2.b()) {
                            e2 = e;
                        }
                    }
                }
            }
            if (e2 == null) {
                t.d("PushPackageUtils", "findSuitablePushPackage, all push app in balck list.");
                e2 = aVar;
            }
        }
        if (e2 != null) {
            if (e2.c()) {
                t.a(applicationContext, "查找最优包为:" + e2.a() + "(" + e2.b() + ", Black)");
                t.d("PushPackageUtils", "finSuitablePushPackage" + e2.a() + "(" + e2.b() + ", Black)");
            } else {
                t.a(applicationContext, "查找最优包为:" + e2.a() + "(" + e2.b() + ")");
                t.d("PushPackageUtils", "finSuitablePushPackage" + e2.a() + "(" + e2.b() + ")");
            }
        } else {
            t.b(applicationContext, "查找最优包为空!");
            t.d("PushPackageUtils", "finSuitablePushPackage is null");
        }
        return e2;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110 A[Catch: Exception -> 0x00f0, TRY_ENTER, TryCatch #0 {Exception -> 0x00f0, blocks: (B:73:0x00ec, B:77:0x00f4, B:79:0x00f8, B:90:0x0110, B:92:0x0115, B:94:0x0119), top: B:108:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:73:0x00ec, B:77:0x00f4, B:79:0x00f8, B:90:0x0110, B:92:0x0115, B:94:0x0119), top: B:108:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context) {
        ContentProviderClient contentProviderClient;
        String str;
        Cursor cursor;
        if (TextUtils.isEmpty(b)) {
            Cursor cursor2 = null;
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 24) {
                        contentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(com.vivo.push.x.a);
                        if (contentProviderClient != null) {
                            try {
                                try {
                                    t.a("PushPackageUtils", "client is null");
                                    cursor = contentProviderClient.query(com.vivo.push.x.a, null, null, null, null);
                                } catch (Exception e) {
                                    e = e;
                                    str = null;
                                    t.a("PushPackageUtils", "getSystemPush", e);
                                    if (cursor2 != null) {
                                    }
                                    if (contentProviderClient != null) {
                                        contentProviderClient.close();
                                    }
                                    return str;
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (cursor2 != null) {
                                    try {
                                        cursor2.close();
                                    } catch (Exception e2) {
                                        t.a("PushPackageUtils", "close", e2);
                                        throw th;
                                    }
                                }
                                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                                    contentProviderClient.close();
                                }
                                throw th;
                            }
                        } else {
                            cursor = null;
                        }
                    } else {
                        contentProviderClient = null;
                        cursor = null;
                    }
                    if (cursor == null) {
                        try {
                            try {
                                cursor = context.getContentResolver().query(com.vivo.push.x.a, null, null, null, null);
                            } catch (Exception e3) {
                                e = e3;
                                str = null;
                                cursor2 = cursor;
                                t.a("PushPackageUtils", "getSystemPush", e);
                                if (cursor2 != null) {
                                }
                                if (contentProviderClient != null) {
                                }
                                return str;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                            }
                            if (contentProviderClient != null) {
                                contentProviderClient.close();
                            }
                            throw th;
                        }
                    }
                } catch (Exception e4) {
                    t.a("PushPackageUtils", "close", e4);
                }
            } catch (Exception e5) {
                e = e5;
                contentProviderClient = null;
                str = null;
            } catch (Throwable th3) {
                th = th3;
                contentProviderClient = null;
            }
            if (cursor == null) {
                t.a("PushPackageUtils", "cursor is null");
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception e6) {
                        t.a("PushPackageUtils", "close", e6);
                    }
                }
                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                }
                return null;
            }
            boolean z = false;
            str = null;
            while (cursor.moveToNext()) {
                try {
                    if ("pushPkgName".equals(cursor.getString(cursor.getColumnIndex("name")))) {
                        str = cursor.getString(cursor.getColumnIndex("value"));
                    } else if ("pushEnable".equals(cursor.getString(cursor.getColumnIndex("name")))) {
                        z = Boolean.parseBoolean(cursor.getString(cursor.getColumnIndex("value")));
                    }
                } catch (Exception e7) {
                    e = e7;
                    cursor2 = cursor;
                    t.a("PushPackageUtils", "getSystemPush", e);
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        contentProviderClient.close();
                    }
                    return str;
                }
            }
            b = str;
            if (TextUtils.isEmpty(str)) {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception e8) {
                        t.a("PushPackageUtils", "close", e8);
                    }
                }
                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                }
                return null;
            } else if (z) {
                if (cursor != null) {
                    cursor.close();
                }
                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                }
                return str;
            } else {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception e9) {
                        t.a("PushPackageUtils", "close", e9);
                    }
                }
                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                }
                return null;
            }
        }
        return b;
    }

    private static com.vivo.push.model.a c(Context context) {
        String a2 = a(context);
        ApplicationInfo applicationInfo = null;
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        com.vivo.push.model.a aVar = new com.vivo.push.model.a(a2);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(a2, 128);
            if (packageInfo != null) {
                aVar.a(packageInfo.versionCode);
                aVar.a(packageInfo.versionName);
                applicationInfo = packageInfo.applicationInfo;
            }
            if (applicationInfo != null) {
                aVar.a(ag.a(context, a2));
            }
            aVar.a(a(context, a2));
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            t.b("PushPackageUtils", "PackageManager NameNotFoundException is null", e);
            return null;
        }
    }

    private static com.vivo.push.model.a e(Context context, String str) {
        ApplicationInfo applicationInfo;
        if (!TextUtils.isEmpty(str)) {
            if (a(context, str, "com.vivo.pushservice.action.METHOD") || a(context, str, "com.vivo.pushservice.action.RECEIVE")) {
                com.vivo.push.model.a aVar = new com.vivo.push.model.a(str);
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 128);
                    if (packageInfo != null) {
                        aVar.a(packageInfo.versionCode);
                        aVar.a(packageInfo.versionName);
                        applicationInfo = packageInfo.applicationInfo;
                    } else {
                        applicationInfo = null;
                    }
                    if (applicationInfo != null) {
                        aVar.a(ag.a(context, str));
                    }
                    aVar.a(a(context, str));
                    return aVar;
                } catch (Exception e) {
                    t.a("PushPackageUtils", "getPushPackageInfo exception: ", e);
                }
            }
        }
        return null;
    }

    public static boolean a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent.setPackage(str);
            PackageManager packageManager = context.getPackageManager();
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 576);
            if (queryIntentServices == null || queryIntentServices.size() <= 0) {
                t.a("PushPackageUtils", "isEnablePush error: can not find push service.");
            } else {
                int size = queryIntentServices.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    ResolveInfo resolveInfo = queryIntentServices.get(i);
                    if (resolveInfo != null && resolveInfo.serviceInfo != null) {
                        String str2 = resolveInfo.serviceInfo.name;
                        boolean z2 = resolveInfo.serviceInfo.exported;
                        if ("com.vivo.push.sdk.service.PushService".equals(str2) && z2) {
                            boolean z3 = resolveInfo.serviceInfo.enabled;
                            int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(str, "com.vivo.push.sdk.service.PushService"));
                            z = componentEnabledSetting == 1 || (componentEnabledSetting == 0 && z3);
                        }
                    }
                }
                return z;
            }
        }
        return false;
    }

    private static boolean a(Context context, String str, String str2) {
        List<ResolveInfo> list;
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        try {
            list = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            list = null;
        }
        return list != null && list.size() > 0;
    }

    public static boolean c(Context context, String str) {
        return a(context, str, "com.vivo.pushclient.action.RECEIVE");
    }

    public static boolean d(Context context, String str) {
        return a(context, str, "com.vivo.pushservice.action.RECEIVE");
    }

    private static String f(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                byte[] digest = MessageDigest.getInstance("SHA256").digest(context.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b2 : digest) {
                    String upperCase = Integer.toHexString(b2 & 255).toUpperCase(Locale.US);
                    if (upperCase.length() == 1) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(upperCase);
                }
                return stringBuffer.toString();
            } catch (Exception e) {
                t.a("PushPackageUtils", " getSignatureSHA exception ".concat(String.valueOf(e)));
            }
        }
        return null;
    }

    public static boolean b(Context context) {
        ProviderInfo resolveContentProvider;
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = null;
        if (context != null && !TextUtils.isEmpty("com.vivo.push.sdk.service.SystemPushConfig") && (resolveContentProvider = context.getPackageManager().resolveContentProvider("com.vivo.push.sdk.service.SystemPushConfig", 128)) != null) {
            str = resolveContentProvider.packageName;
        }
        Boolean valueOf = Boolean.valueOf("BCC35D4D3606F154F0402AB7634E8490C0B244C2675C3C6238986987024F0C02".equals(f(context, str)));
        a = valueOf;
        return valueOf.booleanValue();
    }

    public static int b(Context context, String str) {
        int i = a(context, str, "com.vivo.pushservice.action.RECEIVE") ? 0 : -1;
        if (a(context, str, "com.vivo.pushclient.action.RECEIVE")) {
            return 1;
        }
        return i;
    }
}