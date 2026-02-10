package cn.jiguang.f;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import cn.jpush.android.service.PushReceiver;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.security.auth.x500.X500Principal;

public class a {
    private static String a = null;
    private static Boolean b = null;
    private static String c = "";
    private static int d = 0;
    private static String e = "";
    private static String f = "";
    private static String g = "";
    private static String h = "";
    private static PackageInfo i;
    private static HashMap<String, HashMap<Integer, PackageInfo>> j;
    private static final HashMap<Integer, PackageInfo> k;
    private static int l;

    static {
        HashMap<String, HashMap<Integer, PackageInfo>> hashMap = new HashMap<>();
        j = hashMap;
        hashMap.put("com.huawei.hwid", null);
        k = new HashMap<>();
        l = 0;
    }

    public static ComponentInfo a(Context context, String str, Class<?> cls) {
        int i2;
        PackageInfo b2;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            cn.jiguang.bq.d.i("AndroidUtil", "Action - hasComponent, invalide param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            i2 = Service.class.isAssignableFrom(cls) ? 4 : BroadcastReceiver.class.isAssignableFrom(cls) ? 2 : Activity.class.isAssignableFrom(cls) ? 1 : ContentProvider.class.isAssignableFrom(cls) ? 8 : 0;
            b2 = b(context, str, i2);
        } catch (Throwable th) {
            cn.jiguang.bq.d.j("AndroidUtil", "hasComponent error:" + th);
        }
        if (b2 == null) {
            return null;
        }
        ComponentInfo[] componentInfoArr = i2 != 1 ? i2 != 2 ? i2 != 4 ? i2 != 8 ? null : b2.providers : b2.services : b2.receivers : b2.activities;
        if (componentInfoArr == null) {
            return null;
        }
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (cls.isAssignableFrom(Class.forName(componentInfo.name, false, cls.getClassLoader()))) {
                return componentInfo;
            }
        }
        return null;
    }

    private static PackageInfo a(int i2) {
        PackageInfo packageInfo = i;
        if (packageInfo == null || (i2 != 0 && (l & i2) == 0)) {
            HashMap<Integer, PackageInfo> hashMap = k;
            if (!hashMap.containsKey(Integer.valueOf(i2)) || hashMap.get(Integer.valueOf(i2)) == null) {
                if (i2 != 0 || hashMap.size() <= 0) {
                    return null;
                }
                for (Integer num : hashMap.keySet()) {
                    PackageInfo packageInfo2 = k.get(Integer.valueOf(num.intValue()));
                    if (packageInfo2 != null) {
                        return packageInfo2;
                    }
                }
                return null;
            }
            return hashMap.get(Integer.valueOf(i2));
        }
        return packageInfo;
    }

    public static PackageInfo a(Context context, int i2) {
        return b(context, c(context), i2);
    }

    public static ProviderInfo a(Context context, String str, String str2) {
        ProviderInfo[] providerInfoArr;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                PackageInfo b2 = b(context, str, 8);
                if (b2 != null && b2.providers != null && b2.providers.length != 0) {
                    for (ProviderInfo providerInfo : b2.providers) {
                        if (str2.equals(providerInfo.authority)) {
                            return providerInfo;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static String a(Context context) {
        String c2;
        if (TextUtils.isEmpty(a)) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    String processName = Application.getProcessName();
                    a = processName;
                    if (!TextUtils.isEmpty(processName)) {
                        return a;
                    }
                }
                c2 = f.c();
                a = c2;
            } catch (Throwable th) {
                cn.jiguang.bq.d.j("AndroidUtil", "#unexcepted - getCurProcessName failed:" + th.getMessage());
            }
            if (TextUtils.isEmpty(c2)) {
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
    public static String a(Context context, Intent intent, String str) {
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

    public static String a(Context context, String str) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), str), 128).processName;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static List<String> a(Context context, List<String> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!c(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static void a(Context context, Intent intent) {
        try {
            context.sendBroadcast(intent);
        } catch (Throwable th) {
            cn.jiguang.bq.d.j("AndroidUtil", "send broadcast failed: " + th.getMessage());
        }
    }

    public static void a(Context context, String str, int i2) {
        int i3;
        Notification notification;
        if (!f(context)) {
            cn.jiguang.bq.d.c("AndroidUtil", "not debuggable");
            return;
        }
        cn.jiguang.bq.d.c("AndroidUtil", "action:showPermanentNotification");
        Intent intent = new Intent(context, PushReceiver.class);
        intent.setAction("noti_open_proxy");
        intent.addCategory(context.getPackageName());
        intent.putExtra("debug_notification", true);
        intent.putExtra("toastText", str);
        intent.putExtra(com.alipay.sdk.packet.e.p, i2);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 134217728);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        try {
            i3 = context.getPackageManager().getApplicationInfo(context.getApplicationContext().getPackageName(), 0).icon;
        } catch (Throwable th) {
            cn.jiguang.bq.d.e("AndroidUtil", "failed to get application info and icon.", th);
            i3 = 17301586;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT >= 11) {
            Notification.Builder when = new Notification.Builder(context.getApplicationContext()).setContentTitle("Jiguang提示：包名和AppKey不匹配").setContentText("请到 Portal 上获取您的包名和AppKey并更新AndroidManifest相应字段").setContentIntent(broadcast).setSmallIcon(i3).setTicker(str).setWhen(currentTimeMillis);
            if (Build.VERSION.SDK_INT >= 26) {
                if (notificationManager.getNotificationChannel("JPush_Notification") == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("JPush_Notification", "JPush_Notification", 3));
                }
                when.setChannelId("JPush_Notification");
            }
            notification = when.getNotification();
            notification.flags = 34;
        } else {
            Notification notification2 = new Notification(i3, str, currentTimeMillis);
            notification2.flags = 34;
            try {
                f.a(notification2, "setLatestEventInfo", new Object[]{context, "Jiguang提示：包名和AppKey不匹配", "请到 Portal 上获取您的包名和AppKey并更新AndroidManifest相应字段", broadcast}, new Class[]{Context.class, CharSequence.class, CharSequence.class, PendingIntent.class});
            } catch (Exception unused) {
            }
            notification = notification2;
        }
        d = 10000;
        notificationManager.notify(10000, notification);
    }

    public static boolean a() {
        boolean z;
        try {
            z = Environment.getExternalStorageState().equals("mounted");
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("AndroidUtil", "isSdcardExist exception: " + th);
            z = false;
        }
        if (!z) {
            cn.jiguang.bq.d.c("AndroidUtil", "SDCard is not mounted");
        }
        return z;
    }

    public static boolean a(Context context, int i2, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("configID", i2);
            bundle.putBoolean("isFromJCore", z);
            Object a2 = cn.jiguang.bl.a.a(null, "isCanCollect", bundle, null);
            if (a2 instanceof Boolean) {
                return ((Boolean) a2).booleanValue();
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    private static synchronized PackageInfo b(Context context, int i2) {
        int i3;
        String str;
        String str2;
        synchronized (a.class) {
            String c2 = c(context);
            PackageInfo a2 = a(i2);
            if (a2 != null) {
                return a2;
            }
            cn.jiguang.bq.d.c("AndroidUtil", "no l p info cache, call sys api");
            if (l == 0) {
                i3 = i2 | 15 | 4288;
                if (Build.VERSION.SDK_INT >= 28) {
                    i3 |= 134217728;
                }
            } else {
                i3 = i2;
            }
            l = i3 | l;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(c2, l);
            if (packageInfo == null) {
                cn.jiguang.bq.d.i("AndroidUtil", "g l p info failed, p info is null");
                packageInfo = context.getPackageManager().getPackageInfo(c2, i2);
                if (packageInfo != null) {
                    k.put(Integer.valueOf(i2), packageInfo);
                    str = "AndroidUtil";
                    str2 = "get l p info again success for l p is null, flag: " + i2;
                }
                return packageInfo;
            }
            i = packageInfo;
            str = "AndroidUtil";
            str2 = "get l p info success, flag: " + i2 + ", flags: " + l;
            cn.jiguang.bq.d.c(str, str2);
            return packageInfo;
        }
    }

    public static PackageInfo b(Context context, String str, int i2) {
        String str2;
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str) || i2 < 0) {
            str2 = "get third p info failed, because param is illegal";
        } else {
            try {
                int indexOf = str.indexOf(":");
                if (indexOf > 0) {
                    String substring = str.substring(0, indexOf);
                    cn.jiguang.bq.d.i("AndroidUtil", "get p info has p name, origin: " + str + ", new: " + substring);
                    str = substring;
                }
                if (TextUtils.equals(c(context), str)) {
                    return b(context, i2);
                }
                if (a(context, (int) NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_AUDIO_INFO, true) && a(context, 1100, true)) {
                    HashMap<Integer, PackageInfo> hashMap = j.get(str);
                    if (hashMap != null) {
                        packageInfo = hashMap.get(Integer.valueOf(i2));
                        if (packageInfo != null) {
                            if (TextUtils.isEmpty(packageInfo.packageName)) {
                                packageInfo = null;
                            }
                            cn.jiguang.bq.d.c("AndroidUtil", "get third p info by mem-cache, p name: " + str + ", flag: " + i2 + ", pinfo: " + packageInfo);
                            return packageInfo;
                        }
                    } else {
                        packageInfo = null;
                    }
                    try {
                        cn.jiguang.bq.d.f("AndroidUtil", "get third p info by sys api, p name: " + str + ", flag: " + i2);
                        packageInfo = context.getPackageManager().getPackageInfo(str, i2);
                    } catch (Throwable unused) {
                    }
                    if (j.containsKey(str)) {
                        HashMap<Integer, PackageInfo> hashMap2 = new HashMap<>();
                        hashMap2.put(Integer.valueOf(i2), packageInfo == null ? new PackageInfo() : packageInfo);
                        j.put(str, hashMap2);
                        cn.jiguang.bq.d.c("AndroidUtil", "cache third p info, p name: " + str + ", flag: " + i2);
                    }
                    return packageInfo;
                }
                cn.jiguang.bq.d.i("AndroidUtil", "configID 1105/1100 is not can collect,so return null ");
                return null;
            } catch (Throwable th) {
                str2 = "get p info failed, error: " + th.getMessage();
            }
        }
        cn.jiguang.bq.d.i("AndroidUtil", str2);
        return null;
    }

    public static ProviderInfo b(Context context, String str, Class<? extends ContentProvider> cls) {
        try {
            return context.getPackageManager().getProviderInfo(new ComponentName(str, cls.getName()), 65536);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String b() {
        FileInputStream fileInputStream;
        byte[] bArr;
        int i2;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream("/proc/self/cmdline");
                try {
                    bArr = new byte[256];
                    i2 = 0;
                    while (true) {
                        int read = fileInputStream.read();
                        if (read <= 0 || i2 >= 256) {
                            break;
                        }
                        bArr[i2] = (byte) read;
                        i2++;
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
        if (i2 <= 0) {
            fileInputStream.close();
            return "";
        }
        String str = new String(bArr, 0, i2, "UTF-8");
        try {
            fileInputStream.close();
        } catch (Throwable unused4) {
        }
        return str;
    }

    public static String b(Context context, String str) {
        try {
            return context.getPackageManager().getReceiverInfo(new ComponentName(context.getPackageName(), str), 128).processName;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean b(Context context) {
        if (b == null) {
            b = Boolean.valueOf(context.getPackageName().equals(a(context)));
        }
        return b.booleanValue();
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(c)) {
            String packageName = context.getPackageName();
            c = packageName;
            return packageName;
        }
        return c;
    }

    public static boolean c(Context context, String str) {
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 23) {
                if (context.getApplicationInfo().targetSdkVersion < 23) {
                    String permissionToOp = AppOpsManager.permissionToOp(str);
                    if (permissionToOp != null) {
                        z = ((AppOpsManager) context.getSystemService("appops")).noteProxyOpNoThrow(permissionToOp, context.getPackageName()) == 0;
                    }
                    return z;
                } else if (context.checkSelfPermission(str) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("AndroidUtil", "checkPermission error:" + th.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(Context context) {
        String str;
        if (context == null) {
            return -1;
        }
        Intent intent = null;
        try {
            intent = cn.jiguang.cn.e.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), context.getPackageName() + cn.jiguang.a.a.a, null);
        } catch (SecurityException unused) {
            str = "getChargedStatus SecurityException";
            cn.jiguang.bq.d.i("AndroidUtil", str);
            if (intent == null) {
            }
        } catch (Exception e2) {
            str = "getChargedStatus unkown exception:" + e2.getMessage();
            cn.jiguang.bq.d.i("AndroidUtil", str);
            if (intent == null) {
            }
        }
        if (intent == null) {
            return -1;
        }
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == 2 || intExtra == 5) {
            return intent.getIntExtra("plugged", -1);
        }
        return -1;
    }

    public static synchronized String d(Context context, String str) {
        synchronized (a.class) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("defaultImei", str);
                Object a2 = cn.jiguang.bl.a.a(context, "getImei", bundle, null);
                if (a2 instanceof String) {
                    return (String) a2;
                }
            } catch (Exception unused) {
            }
            return "";
        }
    }

    public static String e(Context context, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("defaultString", str);
            Object a2 = cn.jiguang.bl.a.a(context, "getWifiMac", bundle, null);
            return a2 instanceof String ? (String) a2 : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean e(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            if (!c(context, "android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    public static boolean f(Context context) {
        try {
            cn.jiguang.bq.d.c("AndroidUtil", "isDebug:" + ((context.getApplicationInfo().flags & 2) != 0));
            X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
            String[] strArr = {"CN=Android Debug", "O=Android", "C=US"};
            PackageInfo a2 = a(context, 64);
            if (a2 != null) {
                Signature[] signatureArr = a2.signatures;
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                boolean z = false;
                for (Signature signature : signatureArr) {
                    try {
                        X509Certificate x509Certificate = (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
                        z = x509Certificate.getSubjectX500Principal().equals(x500Principal);
                        cn.jiguang.bq.d.c("AndroidUtil", "debuggable :" + z);
                        if (z) {
                            break;
                        }
                        String str = null;
                        try {
                            str = x509Certificate.getSubjectX500Principal().getName();
                        } catch (Exception unused) {
                        }
                        cn.jiguang.bq.d.c("AndroidUtil", "certName:" + str);
                        if (str != null && str.contains(strArr[0]) && str.contains(strArr[1]) && str.contains(strArr[2])) {
                            return true;
                        }
                    } catch (Throwable unused2) {
                    }
                }
                return z;
            }
            return false;
        } catch (Throwable unused3) {
            return false;
        }
    }

    public static boolean f(Context context, String str) {
        return (g.a(str) || b(context, str, 0) == null) ? false : true;
    }

    public static void g(Context context) {
        try {
            if (d != 0) {
                ((NotificationManager) context.getSystemService("notification")).cancel(d);
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("AndroidUtil", "[canclePermanentNotification] failed:" + th.getMessage());
        }
    }

    public static boolean g(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("empty params");
        }
        try {
            PackageInfo b2 = b(context, 4096);
            if (b2 != null) {
                for (String str2 : b2.requestedPermissions) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.j("AndroidUtil", "hasPermissionDefined error:" + th.getMessage());
        }
        return false;
    }

    public static String h(Context context) {
        String i2 = i(context);
        if (TextUtils.isEmpty(i2)) {
            return i2;
        }
        return i2 + "/data/";
    }

    public static String i(Context context) {
        if (context == null) {
            return "";
        }
        try {
            Object a2 = cn.jiguang.bl.a.a(context, "getExternalSdPath", null, null);
            if (a2 instanceof String) {
                return (String) a2;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static synchronized String j(Context context) {
        synchronized (a.class) {
            try {
                Object a2 = cn.jiguang.bl.a.a(context, "getWifiBssid", null, null);
                if (a2 instanceof String) {
                    return (String) a2;
                }
            } catch (Exception unused) {
            }
            return "";
        }
    }

    public static String k(Context context) {
        try {
            Object a2 = cn.jiguang.bl.a.a(context, "getAndroidId", null, null);
            return a2 instanceof String ? (String) a2 : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean l(Context context) {
        try {
            Object a2 = cn.jiguang.bl.a.a(context, "checkDeviceRooted", null, null);
            if (a2 instanceof Boolean) {
                return ((Boolean) a2).booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String m(Context context) {
        try {
            Object a2 = cn.jiguang.bl.a.a(context, "getNetworkType", null, null);
            return a2 instanceof String ? (String) a2 : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String n(Context context) {
        Object invoke;
        String str = null;
        int i2 = -1;
        if (context != null) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("country_detector");
                if (systemService != null) {
                    Method declaredMethod = systemService.getClass().getDeclaredMethod("detectCountry", new Class[0]);
                    if (declaredMethod != null && (invoke = declaredMethod.invoke(systemService, new Object[0])) != null) {
                        String str2 = (String) invoke.getClass().getDeclaredMethod("getCountryIso", new Class[0]).invoke(invoke, new Object[0]);
                        try {
                            i2 = ((Integer) invoke.getClass().getDeclaredMethod("getSource", new Class[0]).invoke(invoke, new Object[0])).intValue();
                            str = str2;
                        } catch (Throwable th) {
                            th = th;
                            str = str2;
                            cn.jiguang.bq.d.l("AndroidUtil", "getCountryCode failed, error :" + th);
                            cn.jiguang.bq.d.c("AndroidUtil", "get CountCode = " + str + " source = " + i2);
                            if (i2 != 0) {
                            }
                        }
                    }
                } else {
                    cn.jiguang.bq.d.c("AndroidUtil", "country_detector is null");
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        cn.jiguang.bq.d.c("AndroidUtil", "get CountCode = " + str + " source = " + i2);
        return (i2 != 0 || i2 == 1) ? str : "";
    }

    public static String o(Context context) {
        return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    public static String p(Context context) {
        try {
            Object a2 = cn.jiguang.bl.a.a(context, "getManufacturer", null, null);
            return a2 instanceof String ? (String) a2 : "0*0";
        } catch (Exception unused) {
            return "0*0";
        }
    }

    public static String q(Context context) {
        try {
            Object a2 = cn.jiguang.bl.a.a(context, "getBrand", null, null);
            return a2 instanceof String ? (String) a2 : "";
        } catch (Exception unused) {
            return "";
        }
    }
}