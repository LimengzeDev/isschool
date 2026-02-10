package cn.jiguang.ag;

import android.app.AppOpsManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.MediaDrm;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.core.view.PointerIconCompat;
import cn.jiguang.ax.d;
import cn.jiguang.ax.e;
import cn.jiguang.internal.JConstants;
import com.amap.api.services.core.AMapException;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;

public class a {
    private static String A = null;
    private static String B = null;
    private static String C = null;
    private static String D = null;
    private static String E = null;
    private static final char[] F;
    private static String a = null;
    private static String b = "";
    private static String c = null;
    private static String d = "";
    private static WifiInfo e = null;
    private static String f = "";
    private static String g = "";
    private static String h = "";
    private static int i = 0;
    private static int j = 0;
    private static String k = null;
    private static String l = "";
    private static String m = "";
    private static String n = "";
    private static String o = "";
    private static Boolean p = null;
    private static Boolean q = null;
    private static String r = "";
    private static long s = 3600000;
    private static long t = 0;
    private static String u = "";
    private static long v;
    private static HashMap<String, HashMap<Integer, PackageInfo>> w;
    private static String x;
    private static String y;
    private static String z;

    static {
        HashMap<String, HashMap<Integer, PackageInfo>> hashMap = new HashMap<>();
        w = hashMap;
        hashMap.put("com.huawei.hwid", null);
        F = "0123456789ABCDEF".toCharArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static WifiInfo C(Context context) {
        if (!e.a("getConnectWifiInfo", a(1505))) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager != null && a(context, "android.permission.ACCESS_WIFI_STATE")) {
                    e = wifiManager.getConnectionInfo();
                    cn.jiguang.w.a.b("AndroidUtil", "getConnectWifiInfo - wifiInfo:" + e.toString());
                }
            } catch (Throwable unused) {
            }
        }
        return e;
    }

    private static String D(Context context) {
        if (cn.jiguang.ar.a.a().e(2007) && cn.jiguang.ar.a.a().e(1606)) {
            WifiInfo C2 = C(context);
            if (C2 != null && !e.a("getWifiMacAddressInternal", a(1606), 3)) {
                k = C2.getMacAddress();
                cn.jiguang.w.a.b("AndroidUtil", "get mac addr by api, value is: " + k);
            }
            return k;
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String E(Context context) {
        String str = "";
        try {
            if (!JConstants.isAndroidQ(context, false, "do not getImei") && a(context, "android.permission.READ_PHONE_STATE")) {
                str = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                cn.jiguang.w.a.f("AndroidUtil", "imei is : " + str);
                return str;
            }
            return "";
        } catch (Exception e2) {
            cn.jiguang.w.a.h("AndroidUtil", e2.getMessage());
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String F(Context context) {
        String str = "";
        try {
            if (!JConstants.isAndroidQ(context, false, "do not getImsi") && a(context, "android.permission.READ_PHONE_STATE")) {
                str = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
                cn.jiguang.w.a.f("AndroidUtil", "imsi is : " + str);
                return str;
            }
            return "";
        } catch (Throwable th) {
            cn.jiguang.w.a.f("AndroidUtil", "getImsi failed:" + th.getMessage());
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String G(Context context) {
        String str;
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
            try {
                cn.jiguang.w.a.b("AndroidUtil", "android id is " + str);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = "";
        }
        return h.e(str) ? str : "";
    }

    private static int a(int i2) {
        int d2 = cn.jiguang.ar.a.a().d(i2);
        if (d2 <= 0) {
            return 600000;
        }
        return d2;
    }

    public static Intent a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intent parseUri = Intent.parseUri(str, i2);
        Intent intent = new Intent(parseUri);
        parseUri.addCategory("android.intent.category.BROWSABLE");
        parseUri.setComponent(null);
        if (Build.VERSION.SDK_INT >= 15) {
            parseUri.setSelector(null);
        }
        return intent;
    }

    public static PackageInfo a(Context context, int i2) {
        return a(context, b(context), i2);
    }

    public static PackageInfo a(Context context, String str, int i2) {
        if (context == null || TextUtils.isEmpty(str) || i2 < 0) {
            cn.jiguang.w.a.f("AndroidUtil", "get third p info failed, because param is illegal");
            return null;
        }
        return cn.jiguang.h.a.a(context, str, i2);
    }

    private static File a(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            return !parentFile.getName().equals("0") ? a(parentFile) : parentFile;
        }
        return null;
    }

    public static String a() {
        if (TextUtils.isEmpty(u)) {
            try {
                if (e.a("getPhoneIp", a(1503), 1)) {
                    return "";
                }
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement = inetAddresses.nextElement();
                        if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                            String hostAddress = nextElement.getHostAddress();
                            u = hostAddress;
                            return hostAddress;
                        }
                    }
                }
                return "";
            } catch (Exception e2) {
                cn.jiguang.w.a.f("AndroidUtil", "getPI:" + e2.getMessage());
                return "";
            }
        }
        return u;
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
                a2 = g.a();
                a = a2;
            } catch (Throwable th) {
                cn.jiguang.w.a.g("AndroidUtil", "#unexcepted - getCurProcessName failed:" + th.getMessage());
            }
            if (TextUtils.isEmpty(a2)) {
                a = u();
                return a;
            }
            return a;
        }
        return a;
    }

    public static String a(Context context, String str, String str2) {
        try {
            return (String) g.a(context.getClassLoader().loadClass("android.os.SystemProperties"), "get", new Object[]{str, str2}, new Class[]{String.class, String.class});
        } catch (IllegalArgumentException e2) {
            throw e2;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(final Context context, final String str, boolean z2) {
        if (cn.jiguang.ar.a.a().e(2007)) {
            d.a aVar = new d.a() { // from class: cn.jiguang.ag.a.9
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.r;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.r = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.j(context, str);
                }
            };
            Object a2 = Build.VERSION.SDK_INT <= 28 ? cn.jiguang.ax.d.a(context, 2007, 1800000L, 864000000L, aVar) : cn.jiguang.ax.d.a(context, 2007, z2, e.a("getWifiMac", a(2007), 3), aVar);
            if (a2 != null && (a2 instanceof String)) {
                r = (String) a2;
            }
            return r;
        }
        return r;
    }

    public static synchronized String a(final Context context, boolean z2) {
        synchronized (a.class) {
            if (cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT) && cn.jiguang.ar.a.a().e(1608)) {
                Object a2 = cn.jiguang.ax.d.a(context, 1608, z2, e.a("getWifiSsid", a(1608), 3), new d.a() { // from class: cn.jiguang.ag.a.2
                    @Override // cn.jiguang.ax.d.b
                    public Object a() {
                        return a.f;
                    }

                    @Override // cn.jiguang.ax.d.b
                    public void a(Object obj) {
                        if (obj instanceof String) {
                            String unused = a.f = (String) obj;
                        }
                    }

                    @Override // cn.jiguang.ax.d.b
                    public Object b() {
                        WifiInfo C2 = a.C(context);
                        if (C2 != null) {
                            String unused = a.f = C2.getSSID();
                            cn.jiguang.w.a.b("AndroidUtil", "get ssid by api, value is: " + a.f);
                        }
                        return a.f;
                    }

                    @Override // cn.jiguang.ax.d.a, cn.jiguang.ax.d.b
                    public void b(Object obj) {
                        if (obj instanceof String) {
                            String unused = a.g = (String) obj;
                        }
                    }
                });
                if (a2 instanceof String) {
                    f = (String) a2;
                }
                cn.jiguang.w.a.b("AndroidUtil", "lastCacheWifiSSID=" + g + " wifiSSID=" + f + " isFromNetwork=" + z2);
                if (!TextUtils.isEmpty(g) && !TextUtils.isEmpty(f) && !TextUtils.equals(f, g) && Build.VERSION.SDK_INT >= 29 && z2) {
                    cn.jiguang.w.a.b("AndroidUtil", "ssid change,so update mac");
                    a(context, "", true);
                }
                return f;
            }
            cn.jiguang.w.a.b("AndroidUtil", "getWifiSsid, not can get ssid");
            return "";
        }
    }

    public static String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = bArr[i2] & 255;
            int i4 = i2 * 2;
            char[] cArr2 = F;
            cArr[i4] = cArr2[i3 >>> 4];
            cArr[i4 + 1] = cArr2[i3 & 15];
        }
        return new String(cArr);
    }

    public static boolean a(Context context, String str) {
        try {
            boolean z2 = true;
            if (Build.VERSION.SDK_INT >= 23) {
                if (context.getApplicationInfo().targetSdkVersion < 23) {
                    String permissionToOp = AppOpsManager.permissionToOp(str);
                    if (permissionToOp != null) {
                        z2 = ((AppOpsManager) context.getSystemService("appops")).noteProxyOpNoThrow(permissionToOp, context.getPackageName()) == 0;
                    }
                    return z2;
                } else if (context.checkSelfPermission(str) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("AndroidUtil", "checkPermission error:" + th.getMessage());
            return false;
        }
    }

    public static String b() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/sys/kernel/random/boot_id"));
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            return readLine;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(Context context) {
        if (TextUtils.isEmpty(b)) {
            String packageName = context.getPackageName();
            b = packageName;
            return packageName;
        }
        return b;
    }

    public static synchronized String b(Context context, String str) {
        synchronized (a.class) {
        }
        return "";
    }

    public static synchronized String b(final Context context, boolean z2) {
        synchronized (a.class) {
            if (cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT) && cn.jiguang.ar.a.a().e(1601)) {
                Object a2 = cn.jiguang.ax.d.a(context, 1601, z2, e.a("getWifiBssid", a(1601), 3), new d.a() { // from class: cn.jiguang.ag.a.3
                    @Override // cn.jiguang.ax.d.b
                    public Object a() {
                        return a.h;
                    }

                    @Override // cn.jiguang.ax.d.b
                    public void a(Object obj) {
                        if (obj instanceof String) {
                            String unused = a.h = (String) obj;
                        }
                    }

                    @Override // cn.jiguang.ax.d.b
                    public Object b() {
                        WifiInfo C2 = a.C(context);
                        if (C2 != null) {
                            String unused = a.h = C2.getBSSID();
                            if (a.h == null || a.h.startsWith("02:00:00:")) {
                                String unused2 = a.h = "";
                            }
                            cn.jiguang.w.a.b("AndroidUtil", "get bssid by api, value is: " + a.h);
                        }
                        return a.h;
                    }
                });
                if (a2 instanceof String) {
                    h = (String) a2;
                }
                return h;
            }
            return "";
        }
    }

    public static String c() {
        MediaDrm mediaDrm;
        MediaDrm mediaDrm2 = null;
        try {
            mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(propertyByteArray);
            String a2 = a(messageDigest.digest());
            if (Build.VERSION.SDK_INT >= 28) {
                mediaDrm.close();
                return a2;
            }
            mediaDrm.release();
            return a2;
        } catch (Exception unused2) {
            mediaDrm2 = mediaDrm;
            if (Build.VERSION.SDK_INT >= 28) {
                if (mediaDrm2 != null) {
                    mediaDrm2.close();
                }
            } else if (mediaDrm2 != null) {
                mediaDrm2.release();
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            mediaDrm2 = mediaDrm;
            if (Build.VERSION.SDK_INT >= 28) {
                if (mediaDrm2 != null) {
                    mediaDrm2.close();
                }
            } else if (mediaDrm2 != null) {
                mediaDrm2.release();
            }
            throw th;
        }
    }

    public static synchronized String c(final Context context, String str) {
        synchronized (a.class) {
            String str2 = "";
            if (cn.jiguang.ar.a.a().e(PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR)) {
                Object a2 = cn.jiguang.ax.d.a(context, (int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR, 1800000L, 864000000L, new d.a() { // from class: cn.jiguang.ag.a.4
                    @Override // cn.jiguang.ax.d.b
                    public Object a() {
                        return a.m;
                    }

                    @Override // cn.jiguang.ax.d.b
                    public void a(Object obj) {
                        if (obj instanceof String) {
                            String unused = a.m = (String) obj;
                        }
                    }

                    @Override // cn.jiguang.ax.d.b
                    public Object b() {
                        return a.E(context);
                    }
                });
                if (a2 instanceof String) {
                    str2 = (String) a2;
                }
            }
            if (h.e(str2)) {
                str = str2;
            }
        }
        return str;
    }

    public static String c(final Context context, boolean z2) {
        try {
            d.a aVar = new d.a() { // from class: cn.jiguang.ag.a.6
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.o;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.o = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.G(context);
                }
            };
            boolean b2 = cn.jiguang.s.b.b();
            cn.jiguang.w.a.b("AndroidUtil", "onlyVerifiSDK=" + b2);
            if (cn.jiguang.ar.a.a().f(2000)) {
                Object a2 = b2 ? cn.jiguang.ax.d.a(context, 2000, 259200000L, z2, aVar) : cn.jiguang.ax.d.a(context, 2000, 1800000L, 259200000L, aVar);
                return a2 instanceof String ? (String) a2 : "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean c(Context context) {
        String str = context.getApplicationInfo().sourceDir;
        if (h.a(str)) {
            cn.jiguang.w.a.h("AndroidUtil", "Unexpected: cannot get pk installed path");
            return false;
        }
        cn.jiguang.w.a.b("AndroidUtil", "Current pk installed path: " + str);
        if (str.startsWith("/system/app/")) {
            return true;
        }
        if (str.startsWith("/data/app/")) {
            return false;
        }
        cn.jiguang.w.a.e("AndroidUtil", "NOTE: the pk does not installed in system/data. ");
        return false;
    }

    public static String d(final Context context) {
        if (context != null && context.getResources() != null && cn.jiguang.ar.a.a().e(2012)) {
            Object b2 = cn.jiguang.ax.d.b(context, 2012, true, false, (d.b) new d.a() { // from class: cn.jiguang.ag.a.1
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
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    if (displayMetrics == null) {
                        return "0*0";
                    }
                    int i2 = displayMetrics.widthPixels;
                    int i3 = displayMetrics.heightPixels;
                    return i2 + "*" + i3;
                }
            });
            if (b2 instanceof String) {
                return (String) b2;
            }
        }
        return "0*0";
    }

    public static synchronized String d(final Context context, String str) {
        synchronized (a.class) {
            String str2 = "";
            if (cn.jiguang.ar.a.a().e(PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_BROADCAST)) {
                Object a2 = cn.jiguang.ax.d.a(context, (int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_BROADCAST, 1800000L, 259200000L, new d.a() { // from class: cn.jiguang.ag.a.5
                    @Override // cn.jiguang.ax.d.b
                    public Object a() {
                        return a.n;
                    }

                    @Override // cn.jiguang.ax.d.b
                    public void a(Object obj) {
                        if (obj instanceof String) {
                            String unused = a.n = (String) obj;
                        }
                    }

                    @Override // cn.jiguang.ax.d.b
                    public Object b() {
                        return a.F(context);
                    }
                });
                if (a2 instanceof String) {
                    str2 = (String) a2;
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                str = str2;
            }
        }
        return str;
    }

    public static String e(Context context) {
        if (context == null) {
            return "";
        }
        try {
            if (TextUtils.isEmpty(d) && !e.a("getExternalSdPath", 30000L)) {
                File externalFilesDir = JConstants.getAppContext(context).getExternalFilesDir(null);
                Objects.requireNonNull(externalFilesDir);
                File file = externalFilesDir;
                File a2 = a(externalFilesDir);
                if (a2 != null) {
                    d = a2.getAbsolutePath();
                }
                cn.jiguang.w.a.b("AndroidUtil", "get sd ex path: " + d);
            }
        } catch (Throwable unused) {
        }
        return TextUtils.isEmpty(d) ? "/storage/emulated/0" : d;
    }

    public static boolean e(Context context, String str) {
        return (h.a(str) || a(context, str, 0) == null) ? false : true;
    }

    public static synchronized int f(Context context) {
        synchronized (a.class) {
            if (cn.jiguang.ar.a.a().e(1500) && cn.jiguang.ar.a.a().e(1505)) {
                WifiInfo C2 = C(context);
                if (C2 != null && !e.a("getWifiRssi", a(1505), 3)) {
                    i = C2.getRssi();
                    cn.jiguang.w.a.b("AndroidUtil", "get rssi by api, value is: " + i);
                }
                return i;
            }
            return 0;
        }
    }

    public static boolean f(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                return packageManager.resolveActivity(launchIntentForPackage, 65536) != null;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static synchronized int g(Context context) {
        synchronized (a.class) {
            if (cn.jiguang.ar.a.a().e(1500) && cn.jiguang.ar.a.a().e(1505)) {
                WifiInfo C2 = C(context);
                if (C2 != null && !e.a("getWifiNetWorkId", a(1505), 3)) {
                    j = C2.getNetworkId();
                    cn.jiguang.w.a.b("AndroidUtil", "get net id by api, value is: " + j);
                }
                return j;
            }
            return -1;
        }
    }

    public static boolean g(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            String[] split = str.split("\\|");
            if (split.length <= 1) {
                return false;
            }
            Intent r2 = r(split[1]);
            r2.setPackage(split[0]);
            return packageManager.resolveActivity(r2, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String h(Context context) {
        return c(context, false);
    }

    public static boolean h(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("empty params");
        }
        try {
            PackageInfo a2 = a(context, 4096);
            if (a2 != null) {
                for (String str2 : a2.requestedPermissions) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.g("AndroidUtil", "hasPermissionDefined error:" + th.getMessage());
        }
        return false;
    }

    public static boolean i(final Context context) {
        if (cn.jiguang.ar.a.a().e(2500)) {
            Object a2 = cn.jiguang.ax.e.a(context, 2500, new e.a() { // from class: cn.jiguang.ag.a.7
                @Override // cn.jiguang.ax.e.b
                public Object a() {
                    return a.p;
                }

                @Override // cn.jiguang.ax.e.b
                public void a(Object obj) {
                    if (obj instanceof Boolean) {
                        Boolean unused = a.p = Boolean.valueOf(((Boolean) obj).booleanValue());
                    }
                }

                @Override // cn.jiguang.ax.e.b
                public Object b() {
                    return Boolean.valueOf(new cn.jiguang.an.c(context).a());
                }
            });
            if (a2 instanceof Boolean) {
                return ((Boolean) a2).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String j(Context context, String str) {
        String str2;
        if (cn.jiguang.h.a.i(context)) {
            String k2 = k(context);
            if (!h.f(k2)) {
                k2 = l(context);
            }
            if (h.f(k2)) {
                str = k2;
            }
            str2 = "getWifiMac:" + str;
        } else {
            str2 = "[getWifiMac] lbs disabled";
        }
        cn.jiguang.w.a.b("AndroidUtil", str2);
        return str;
    }

    public static boolean j(final Context context) {
        if (cn.jiguang.ar.a.a().e(1027)) {
            Object a2 = cn.jiguang.ax.e.a(context, 1027, new e.a() { // from class: cn.jiguang.ag.a.8
                @Override // cn.jiguang.ax.e.b
                public Object a() {
                    return a.q;
                }

                @Override // cn.jiguang.ax.e.b
                public void a(Object obj) {
                    if (obj instanceof Boolean) {
                        Boolean unused = a.q = Boolean.valueOf(((Boolean) obj).booleanValue());
                    }
                }

                @Override // cn.jiguang.ax.e.b
                public Object b() {
                    return Boolean.valueOf(c.a(context).a(false).b(true).c(false).a());
                }
            });
            if (a2 instanceof Boolean) {
                return ((Boolean) a2).booleanValue();
            }
        }
        return false;
    }

    public static String k(Context context) {
        String str = "";
        if (Build.VERSION.SDK_INT >= 23 || !a(context, "android.permission.ACCESS_WIFI_STATE")) {
            return "";
        }
        try {
            str = D(context);
            cn.jiguang.w.a.b("AndroidUtil", "mac address from WifiManager:" + str);
            return str;
        } catch (Exception e2) {
            cn.jiguang.w.a.b("AndroidUtil", "get mac from wifiManager failed ", e2);
            return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
        r3 = new java.lang.StringBuilder();
        r5 = r4.length;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
        if (r6 >= r5) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
        r3.append(java.lang.String.format(java.util.Locale.ENGLISH, "%02x:", java.lang.Byte.valueOf(r4[r6])));
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
        if (r3.length() <= 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
        r3.deleteCharAt(r3.length() - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
        r2 = r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
        cn.jiguang.w.a.b("AndroidUtil", "mac address from NetworkInterface:" + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
        r3 = r12;
        r12 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a7, code lost:
        cn.jiguang.w.a.f("AndroidUtil", "get mac from NetworkInterface failed:" + r12.getMessage());
        r12 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String l(Context context) {
        String str;
        boolean z2;
        boolean z3;
        byte[] hardwareAddress;
        try {
            z3 = a(context, "android.permission.ACCESS_WIFI_STATE") ? ((WifiManager) context.getApplicationContext().getSystemService("wifi")).isWifiEnabled() : false;
            try {
            } catch (Exception e2) {
                z2 = z3;
                e = e2;
                str = "";
            }
        } catch (Exception e3) {
            e = e3;
            str = "";
            z2 = false;
        }
        if (!z3) {
            cn.jiguang.w.a.b("AndroidUtil", "not get mac address for wifi disabled");
            return "";
        }
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        while (true) {
            if (!networkInterfaces.hasMoreElements()) {
                str = "";
                break;
            }
            NetworkInterface nextElement = networkInterfaces.nextElement();
            if ("wlan0".equalsIgnoreCase(nextElement.getName()) && (hardwareAddress = nextElement.getHardwareAddress()) != null && hardwareAddress.length != 0) {
                break;
            }
        }
        if (z3) {
            cn.jiguang.w.a.b("AndroidUtil", "mac address is dropped, which is " + str);
            return "";
        }
        return str;
    }

    public static boolean m(Context context) {
        String a2 = a(context, "ro.product.brand", "");
        cn.jiguang.w.a.b("AndroidUtil", "brand = " + a2);
        String a3 = a(context, "ro.miui.ui.version.name", "");
        if (TextUtils.isEmpty(a2) || !"Xiaomi".equals(a2) || TextUtils.isEmpty(a3)) {
            return true;
        }
        String a4 = a(context, "ro.build.version.incremental", "");
        if (TextUtils.isEmpty(a4) || !a4.startsWith("V7.1")) {
            return true;
        }
        cn.jiguang.w.a.f("AndroidUtil", "7.1 will not get wifi list");
        return false;
    }

    public static String n(Context context) {
        return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    public static String o(Context context) {
        if (cn.jiguang.ar.a.a().e(PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW)) {
            Object b2 = cn.jiguang.ax.d.b(context, (int) PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW, true, false, (d.b) new d.a() { // from class: cn.jiguang.ag.a.10
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.x;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.x = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.s(Build.PRODUCT);
                }
            });
            if (b2 instanceof String) {
                x = (String) b2;
            }
        }
        return x;
    }

    public static String p(Context context) {
        if (cn.jiguang.ar.a.a().e(1007)) {
            Object a2 = cn.jiguang.ax.d.a(context, 1007, new d.a() { // from class: cn.jiguang.ag.a.11
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.y;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.y = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.s(Build.FINGERPRINT);
                }
            });
            if (a2 instanceof String) {
                y = (String) a2;
            }
        }
        return y;
    }

    public static String q(Context context) {
        if (cn.jiguang.ar.a.a().e(2009)) {
            Object b2 = cn.jiguang.ax.d.b(context, 2009, true, false, (d.b) new d.a() { // from class: cn.jiguang.ag.a.12
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.z;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.z = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.s(Build.MODEL);
                }
            });
            if (b2 instanceof String) {
                z = (String) b2;
            }
        }
        return z;
    }

    private static Intent r(String str) {
        return a(str, Build.VERSION.SDK_INT >= 22 ? 4 : 0);
    }

    public static String r(Context context) {
        return cn.jiguang.ar.a.a().e(AMapException.CODE_AMAP_ID_NOT_EXIST) ? a(context, "gsm.version.baseband", "baseband") : "";
    }

    public static String s(Context context) {
        if (cn.jiguang.ar.a.a().e(AMapException.CODE_AMAP_SERVICE_MAINTENANCE)) {
            Object b2 = cn.jiguang.ax.d.b(context, (int) AMapException.CODE_AMAP_SERVICE_MAINTENANCE, true, false, (d.b) new d.a() { // from class: cn.jiguang.ag.a.13
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.A;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.A = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.s(String.format(Locale.ENGLISH, Build.BRAND, new Object[0]));
                }
            });
            if (b2 instanceof String) {
                A = (String) b2;
            }
        }
        return A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String s(String str) {
        if (str != null) {
            return str.trim();
        }
        return null;
    }

    public static String t(final Context context) {
        if (cn.jiguang.ar.a.a().e(2006)) {
            Object b2 = cn.jiguang.ax.d.b(context, 2006, true, false, (d.b) new d.a() { // from class: cn.jiguang.ag.a.14
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.B;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.B = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.s(context.getResources().getConfiguration().locale.toString());
                }
            });
            if (b2 instanceof String) {
                B = (String) b2;
            }
        }
        return B;
    }

    private static String u() {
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

    public static String u(Context context) {
        if (cn.jiguang.ar.a.a().e(2008)) {
            Object b2 = cn.jiguang.ax.d.b(context, 2008, true, false, (d.b) new d.a() { // from class: cn.jiguang.ag.a.15
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.C;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.C = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    return a.s(Build.MANUFACTURER);
                }
            });
            if (b2 instanceof String) {
                C = (String) b2;
            }
        }
        return C;
    }

    public static String v(Context context) {
        Object b2 = cn.jiguang.ax.d.b(context, 2014, false, false, (d.b) new d.a() { // from class: cn.jiguang.ag.a.16
            @Override // cn.jiguang.ax.d.b
            public Object a() {
                return a.D;
            }

            @Override // cn.jiguang.ax.d.b
            public void a(Object obj) {
                if (obj instanceof String) {
                    String unused = a.D = (String) obj;
                }
            }

            @Override // cn.jiguang.ax.d.b
            public Object b() {
                StringBuilder sb;
                String str;
                long rawOffset = TimeZone.getDefault().getRawOffset() / JConstants.HOUR;
                int i2 = (rawOffset > 0L ? 1 : (rawOffset == 0L ? 0 : -1));
                if (i2 > 0) {
                    sb = new StringBuilder();
                    str = "+";
                } else if (i2 < 0) {
                    sb = new StringBuilder();
                    sb.append("-");
                    sb.append(rawOffset);
                    return sb.toString().replace("--", "-");
                } else {
                    sb = new StringBuilder();
                    str = "";
                }
                sb.append(str);
                sb.append(rawOffset);
                return sb.toString().replace("--", "-");
            }
        });
        if (b2 instanceof String) {
            D = (String) b2;
        }
        return D;
    }

    public static String w(Context context) {
        if (cn.jiguang.ar.a.a().e(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW)) {
            Object a2 = cn.jiguang.ax.d.a(context, (int) PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, 1800000L, 259200000L, new d.a() { // from class: cn.jiguang.ag.a.17
                @Override // cn.jiguang.ax.d.b
                public Object a() {
                    return a.E;
                }

                @Override // cn.jiguang.ax.d.b
                public void a(Object obj) {
                    if (obj instanceof String) {
                        String unused = a.E = (String) obj;
                    }
                }

                @Override // cn.jiguang.ax.d.b
                public Object b() {
                    String format = String.format(Locale.ENGLISH, Build.VERSION.RELEASE, new Object[0]);
                    if (TextUtils.isEmpty(format)) {
                        return null;
                    }
                    return format.trim();
                }
            });
            if (a2 instanceof String) {
                E = (String) a2;
            }
        }
        return E;
    }

    public static String x(Context context) {
        return String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime());
    }
}