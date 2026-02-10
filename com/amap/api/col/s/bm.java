package com.amap.api.col.s;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: DeviceInfo.java */
public final class bm {
    private static String A = "";
    private static String B = "";
    private static boolean C = false;
    private static boolean D = false;
    private static String E = "";
    private static boolean F = false;
    private static boolean G = false;
    private static long H = 0;
    private static int I = 0;
    private static String J = null;
    private static String K = "";
    private static boolean L = true;
    private static boolean M = false;
    private static String N = "";
    private static boolean O = false;
    private static int P = -1;
    private static boolean Q = false;
    private static int R = -1;
    private static boolean S = false;
    private static volatile b T = null;
    static String a = "";
    static String b = "";
    static volatile boolean c = true;
    public static boolean d = false;
    static String e = "";
    static boolean f = false;
    public static a g = null;
    static int h = -1;
    static String i = "";
    static String j = "";
    private static String k = null;
    private static boolean l = false;
    private static volatile boolean m = false;
    private static String n = "";
    private static boolean o = false;
    private static boolean p = false;
    private static boolean q = false;
    private static String r = "";
    private static String s = "";
    private static boolean t = false;
    private static boolean u = false;
    private static String v = "";
    private static boolean w = false;
    private static String x = "";
    private static boolean y = false;
    private static String z = "";

    /* compiled from: DeviceInfo.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        dd a(byte[] bArr, Map<String, String> map);

        String a();

        String a(Context context, String str);

        String a(String str, String str2, String str3, String str4);

        Map<String, String> b();
    }

    static /* synthetic */ boolean h() {
        p = true;
        return true;
    }

    public static String a() {
        return k;
    }

    public static String b() {
        try {
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            a aVar = g;
            return aVar == null ? "" : aVar.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void a(a aVar) {
        if (g == null) {
            g = aVar;
        }
    }

    public static a c() {
        return g;
    }

    public static String a(final Context context) {
        if (TextUtils.isEmpty(b)) {
            if (context == null) {
                return "";
            }
            String L2 = L(context);
            b = L2;
            if (!TextUtils.isEmpty(L2)) {
                return b;
            }
            if (c() == null || m) {
                return "";
            }
            m = true;
            eb.a().b(new ec() { // from class: com.amap.api.col.s.bm.1
                @Override // com.amap.api.col.s.ec
                public final void a() {
                    try {
                        Map<String, String> b2 = bm.g.b();
                        String a2 = bm.g.a(bm.h(context), "", "", bm.t(context));
                        if (TextUtils.isEmpty(a2)) {
                            return;
                        }
                        cx.a();
                        String a3 = bm.g.a(context, new String(cx.a(bm.g.a(a2.getBytes(), b2)).a));
                        if (TextUtils.isEmpty(a3)) {
                            return;
                        }
                        bm.b = a3;
                    } catch (Throwable unused) {
                    }
                }
            });
            return "";
        }
        return b;
    }

    public static String b(Context context) {
        try {
            return G(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static String c(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String t2 = t(context);
            if (t2 != null && t2.length() >= 5) {
                return t2.substring(3, 5);
            }
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static int d(Context context) {
        try {
            return J(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static int e(Context context) {
        try {
            return H(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static String f(Context context) {
        try {
            return F(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private static String x(Context context) {
        try {
            String b2 = cm.b(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(b2) ? cm.b(context, "Alvin2", "UTDID", "") : b2;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String y(Context context) {
        FileInputStream fileInputStream = null;
        try {
            if (bu.a(context, "android.permission.READ_EXTERNAL_STORAGE") && "mounted".equals(Environment.getExternalStorageState())) {
                String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
                File file = new File(absolutePath + "/.UTSystemConfig/Global/Alvin2.xml");
                XmlPullParser newPullParser = Xml.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    newPullParser.setInput(fileInputStream2, "utf-8");
                    boolean z2 = false;
                    for (int eventType = newPullParser.getEventType(); 1 != eventType; eventType = newPullParser.next()) {
                        if (eventType != 2) {
                            if (eventType == 3) {
                                z2 = false;
                            } else if (eventType == 4 && z2) {
                                String text = newPullParser.getText();
                                try {
                                    fileInputStream2.close();
                                } catch (Throwable unused) {
                                }
                                return text;
                            }
                        } else if (newPullParser.getAttributeCount() > 0) {
                            int attributeCount = newPullParser.getAttributeCount();
                            for (int i2 = 0; i2 < attributeCount; i2++) {
                                String attributeValue = newPullParser.getAttributeValue(i2);
                                if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        return "";
                    }
                    fileInputStream.close();
                }
            }
            if (fileInputStream == null) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        try {
            fileInputStream.close();
        } catch (Throwable unused4) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeviceInfo.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class c implements ServiceConnection {
        private static String a;
        private Context b;
        private int c;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        c(Context context, int i) {
            this.b = context;
            this.c = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:3:0x0008, B:15:0x0050, B:10:0x0017, B:11:0x003a, B:12:0x0044), top: B:25:0x0008 }] */
        @Override // android.content.ServiceConnection
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean z;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                int i = this.c;
                if (i == 2) {
                    obtain.writeInterfaceToken(bu.c("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U"));
                } else if (i == 4) {
                    obtain.writeInterfaceToken(bu.c("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ"));
                } else if (i != 5) {
                    z = false;
                    if (z) {
                        iBinder.transact(1, obtain, obtain2, 0);
                        obtain2.readException();
                        String unused = bm.n = obtain2.readString();
                    }
                } else {
                    obtain.writeInterfaceToken(bu.c("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                    obtain.writeString(this.b.getPackageName());
                    obtain.writeString(a());
                    obtain.writeString(bu.c("IT1VJRA"));
                }
                z = true;
                if (z) {
                }
            } catch (Throwable th) {
                try {
                    cg.a(th, "oac", String.valueOf(this.c));
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        private String a() {
            try {
                if (!TextUtils.isEmpty(a)) {
                    return a;
                }
                byte[] digest = MessageDigest.getInstance(bu.c("IU0hBMQ")).digest(this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 64).signatures[0].toByteArray());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b : digest) {
                    stringBuffer.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                }
                String stringBuffer2 = stringBuffer.toString();
                if (!TextUtils.isEmpty(stringBuffer2)) {
                    a = stringBuffer2;
                }
                return stringBuffer2;
            } catch (Throwable unused) {
                return "";
            }
        }
    }

    private static String a(Context context, int i2) {
        try {
            Intent intent = new Intent();
            if (i2 == 2) {
                intent.setAction(bu.c("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(bu.c("UY29tLmh1YXdlaS5od2lk"));
            } else if (i2 == 4) {
                intent.setClassName(bu.c("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), bu.c("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else if (i2 == 5) {
                intent.setClassName(bu.c("YY29tLmhleXRhcC5vcGVuaWQ"), bu.c("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(bu.c("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            } else {
                o = true;
                return n;
            }
            c cVar = new c(context, i2);
            if (context.bindService(intent, cVar, 1)) {
                int i3 = 0;
                while (i3 < 100 && TextUtils.isEmpty(n)) {
                    i3++;
                    Thread.sleep(15L);
                }
                context.unbindService(cVar);
            }
            return n;
        } catch (Throwable th) {
            cg.a(th, "oa", String.valueOf(i2));
            o = true;
            return n;
        }
    }

    private static String z(Context context) {
        try {
            Class<?> cls = Class.forName(bu.c("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object invoke = cls.getMethod(bu.c("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (invoke != null) {
                String str = (String) invoke;
                n = str;
                return str;
            }
        } catch (Throwable th) {
            cg.a(th, "oa", "xm");
            o = true;
        }
        return n;
    }

    private static String A(Context context) {
        try {
            Cursor query = context.getContentResolver().query(Uri.parse(bu.c("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (query != null) {
                while (query.moveToNext()) {
                    int columnCount = query.getColumnCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= columnCount) {
                            break;
                        } else if (bu.c("IdmFsdWU").equals(query.getColumnName(i2))) {
                            n = query.getString(i2);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                query.close();
            }
        } catch (Throwable th) {
            o = true;
            cg.a(th, "oa", "vivo");
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String B(Context context) {
        if (bu.c("IeGlhb21p").equalsIgnoreCase(Build.MANUFACTURER)) {
            return z(context);
        }
        if (bu.c("Idml2bw").equalsIgnoreCase(Build.MANUFACTURER)) {
            return A(context);
        }
        if (bu.c("IaHVhd2Vp").equalsIgnoreCase(Build.MANUFACTURER)) {
            return a(context, 2);
        }
        if (bu.c("Mc2Ftc3VuZw").equalsIgnoreCase(Build.MANUFACTURER)) {
            return a(context, 4);
        }
        if (bu.c("IT1BQTw").equalsIgnoreCase(Build.MANUFACTURER) || bu.c("MT25lUGx1cw").equalsIgnoreCase(Build.MANUFACTURER)) {
            return a(context, 5);
        }
        o = true;
        return n;
    }

    public static String g(final Context context) {
        if (o) {
            return "";
        }
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        if (p) {
            return n;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            eb.a().b(new ec() { // from class: com.amap.api.col.s.bm.2
                @Override // com.amap.api.col.s.ec
                public final void a() {
                    bm.B(context);
                    bm.h();
                }
            });
            return n;
        }
        p = true;
        return B(context);
    }

    public static String h(Context context) {
        String str;
        if (q) {
            String str2 = a;
            return str2 == null ? "" : str2;
        }
        try {
            str = a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return a;
        }
        if (c(context, bu.c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (!TextUtils.isEmpty(a)) {
            q = true;
            return a;
        }
        try {
            String x2 = x(context);
            a = x2;
            if (!TextUtils.isEmpty(x2)) {
                q = true;
                return a;
            }
        } catch (Throwable unused2) {
        }
        try {
            a = y(context);
            q = true;
        } catch (Throwable unused3) {
        }
        String str3 = a;
        return str3 == null ? "" : str3;
    }

    public static String i(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        if (!TextUtils.isEmpty(s)) {
            return s;
        }
        if (t) {
            return s;
        }
        if (c(context, bu.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            if (Build.VERSION.SDK_INT >= 26) {
                String str = (String) bu.a(Build.class, "MZ2V0U2VyaWFs", new Class[0]).invoke(Build.class, new Object[0]);
                t = true;
                return str;
            }
            if (Build.VERSION.SDK_INT >= 9) {
                s = Build.SERIAL;
                t = true;
            }
            String str2 = s;
            return str2 == null ? "" : str2;
        }
        return "";
    }

    public static String j(Context context) {
        if (!TextUtils.isEmpty(r)) {
            return r;
        }
        if (u) {
            return r;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), bu.c(new String(cd.a(13))));
            r = string;
            u = true;
            return string == null ? "" : string;
        } catch (Throwable unused) {
            return r;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    public static String k(Context context) {
        if (Build.VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30) {
            try {
                String str = v;
                if (str != null && !"".equals(str)) {
                    return v;
                }
                if (w) {
                    return v;
                }
                if (!c(context, bu.c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                    return v;
                }
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                v = wifiManager.getConnectionInfo().getMacAddress();
                if (bu.c("YMDI6MDA6MDA6MDA6MDA6MDA").equals(v) || bu.c("YMDA6MDA6MDA6MDA6MDA6MDA").equals(v)) {
                    v = C(context);
                }
                w = true;
            } catch (Throwable unused) {
            }
        }
        return v;
    }

    private static String C(Context context) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] bArr = null;
                    if (Build.VERSION.SDK_INT >= 9 && (Build.VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30)) {
                        bArr = networkInterface.getHardwareAddress();
                    }
                    if (bArr == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : bArr) {
                        String upperCase = Integer.toHexString(b2 & 255).toUpperCase();
                        if (upperCase.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(upperCase);
                        sb.append(":");
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] d() {
        return new String[]{"", ""};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String l(Context context) {
        TelephonyManager K2;
        if (y) {
            return x;
        }
        try {
            P(context);
            K2 = K(context);
        } catch (Throwable unused) {
        }
        if (K2 == null) {
            return x;
        }
        String networkOperator = K2.getNetworkOperator();
        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
            x = networkOperator.substring(3);
            y = true;
            return x;
        }
        y = true;
        return x;
    }

    public static int m(Context context) {
        try {
            return J(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int n(Context context) {
        try {
            return H(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String o(Context context) {
        String str;
        StringBuilder sb;
        try {
            str = z;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return z;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        if (i3 > i2) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("*");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("*");
            sb.append(i2);
        }
        z = sb.toString();
        return z;
    }

    public static String a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            if (Build.VERSION.SDK_INT < 21) {
                return "";
            }
            if (!TextUtils.isEmpty(i)) {
                return i;
            }
            if (D) {
                return i;
            }
            TelephonyManager K2 = K(context);
            if (h == -1) {
                Method a2 = bu.a(TelephonyManager.class, "UZ2V0UGhvbmVDb3VudA=", new Class[0]);
                if (a2 != null) {
                    try {
                        h = ((Integer) a2.invoke(K2, new Object[0])).intValue();
                    } catch (Throwable unused) {
                    }
                }
                h = 0;
            }
            Method a3 = bu.a(TelephonyManager.class, "MZ2V0SW1laQ=", Integer.TYPE);
            if (a3 == null) {
                h = 0;
                D = true;
                return "";
            }
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < h; i2++) {
                try {
                    sb.append((String) a3.invoke(K2, Integer.valueOf(i2)));
                    sb.append(str);
                } catch (Throwable unused2) {
                }
            }
            String sb2 = sb.toString();
            if (sb2.length() == 0) {
                h = 0;
                D = true;
                return "";
            }
            String substring = sb2.substring(0, sb2.length() - 1);
            i = substring;
            D = true;
            return substring;
        } catch (Throwable unused3) {
            return "";
        }
    }

    public static String q(Context context) {
        String str;
        try {
            String r2 = r(context);
            try {
                if (TextUtils.isEmpty(r2)) {
                    r2 = a(context);
                }
                if (TextUtils.isEmpty(r2)) {
                    r2 = h(context);
                }
                if (TextUtils.isEmpty(r2)) {
                    r2 = g(context);
                }
                if (TextUtils.isEmpty(r2)) {
                    r2 = j(context);
                }
                return TextUtils.isEmpty(r2) ? D(context) : r2;
            } catch (Throwable unused) {
                return str;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    private static String D(Context context) {
        if (!TextUtils.isEmpty(E)) {
            return E;
        }
        try {
            String b2 = cm.b(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(b2)) {
                E = "amap" + UUID.randomUUID().toString().replace("_", "").toLowerCase();
                SharedPreferences.Editor a2 = cm.a(context, "open_common");
                cm.a(a2, "a1", bu.b(E));
                cm.a(a2);
            } else {
                E = bu.c(b2);
            }
        } catch (Throwable unused) {
        }
        return E;
    }

    public static String r(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        String str = A;
        if (str != null && !"".equals(str)) {
            return A;
        }
        if (F) {
            return A;
        }
        if (!c(context, bu.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return A;
        }
        TelephonyManager K2 = K(context);
        if (K2 == null) {
            return "";
        }
        Method a2 = bu.a(K2.getClass(), "QZ2V0RGV2aWNlSWQ", new Class[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            a2 = bu.a(K2.getClass(), "QZ2V0SW1laQ==", new Class[0]);
        }
        if (a2 != null) {
            A = (String) a2.invoke(K2, new Object[0]);
        }
        if (A == null) {
            A = "";
        }
        F = true;
        return A;
    }

    public static String s(Context context) {
        String str;
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            str = B;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return B;
        }
        if (!c(context, bu.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return B;
        }
        TelephonyManager K2 = K(context);
        if (K2 == null) {
            return "";
        }
        if (G) {
            return B;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Method a2 = bu.a(K2.getClass(), "QZ2V0TWVpZA==", new Class[0]);
            if (a2 != null) {
                B = (String) a2.invoke(K2, new Object[0]);
            }
            if (B == null) {
                B = "";
            }
            G = true;
        }
        return B;
    }

    public static String t(Context context) {
        try {
            return F(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static long e() {
        long blockCount;
        long blockCount2;
        long j2 = H;
        if (j2 != 0) {
            return j2;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            if (Build.VERSION.SDK_INT >= 18) {
                blockCount = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                blockCount2 = (statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            } else {
                blockCount = (statFs.getBlockCount() * statFs.getBlockSize()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                blockCount2 = (statFs2.getBlockCount() * statFs2.getBlockSize()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            H = blockCount + blockCount2;
        } catch (Throwable unused) {
        }
        return H;
    }

    public static int u(Context context) {
        int i2 = I;
        if (i2 != 0) {
            return i2;
        }
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 16) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return 0;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            i3 = (int) (memoryInfo.totalMem / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
        } else {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(new File("/proc/meminfo")));
                    try {
                        i3 = Integer.valueOf(bufferedReader2.readLine().split("\\s+")[1]).intValue();
                        bufferedReader2.close();
                    } catch (Throwable unused) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        int i4 = i3 / 1024;
                        I = i4;
                        return i4;
                    }
                } catch (IOException unused2) {
                }
            } catch (Throwable unused3) {
            }
        }
        int i42 = i3 / 1024;
        I = i42;
        return i42;
    }

    public static String f() {
        if (!TextUtils.isEmpty(J)) {
            return J;
        }
        String property = System.getProperty("os.arch");
        J = property;
        return property;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String v(Context context) {
        try {
            return G(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean E(Context context) {
        int simState;
        TelephonyManager K2 = K(context);
        return (K2 == null || (simState = K2.getSimState()) == 0 || simState == 1) ? false : true;
    }

    private static String F(Context context) throws InvocationTargetException, IllegalAccessException {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        boolean E2 = E(context);
        if (L != E2) {
            if (E2) {
                K = "";
                M = false;
            }
            L = E2;
        }
        String str = K;
        if (str != null && !"".equals(str)) {
            return K;
        }
        if (M) {
            return K;
        }
        if (L) {
            if (!c(context, bu.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return K;
            }
            TelephonyManager K2 = K(context);
            if (K2 == null) {
                return "";
            }
            Method a2 = bu.a(K2.getClass(), "UZ2V0U3Vic2NyaWJlcklk", new Class[0]);
            if (a2 != null) {
                K = (String) a2.invoke(K2, new Object[0]);
            }
            if (K == null) {
                K = "";
            }
            M = true;
            return K;
        }
        return "";
    }

    private static String G(Context context) {
        if (O) {
            return N;
        }
        P(context);
        if (!c(context, bu.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return N;
        }
        TelephonyManager K2 = K(context);
        if (K2 == null) {
            return N;
        }
        String simOperatorName = K2.getSimOperatorName();
        N = simOperatorName;
        if (TextUtils.isEmpty(simOperatorName)) {
            N = K2.getNetworkOperatorName();
        }
        O = true;
        return N;
    }

    private static int H(Context context) {
        if (Q) {
            return P;
        }
        P(context);
        if (context == null || !c(context, bu.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return P;
        }
        ConnectivityManager I2 = I(context);
        if (I2 == null) {
            return P;
        }
        NetworkInfo activeNetworkInfo = I2.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            Q = true;
            return P;
        }
        int type = activeNetworkInfo.getType();
        P = type;
        Q = true;
        return type;
    }

    private static ConnectivityManager I(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    private static int J(Context context) {
        if (S) {
            return R;
        }
        P(context);
        if (!c(context, bu.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return R;
        }
        TelephonyManager K2 = K(context);
        if (K2 == null) {
            return R;
        }
        int networkType = K2.getNetworkType();
        R = networkType;
        S = true;
        return networkType;
    }

    private static TelephonyManager K(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    private static String L(Context context) {
        if (c) {
            String str = null;
            try {
                str = M(context);
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(str)) {
                c = false;
                return "";
            }
            try {
                byte[] bytes = bu.c("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
                return new String(bn.a(bu.c("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), bn.b(str), bytes), "UTF-8");
            } catch (Throwable unused2) {
                c = false;
                return "";
            }
        }
        return "";
    }

    private static String M(Context context) {
        String str;
        try {
            str = N(context);
        } catch (Throwable unused) {
            str = "";
        }
        return !TextUtils.isEmpty(str) ? str : context == null ? "" : context.getSharedPreferences(bu.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(bq.a(bu.c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    private static String N(Context context) {
        RandomAccessFile randomAccessFile;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        String[] split;
        String a2 = bq.a(bu.c("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String O2 = O(context);
        if (TextUtils.isEmpty(O2)) {
            return "";
        }
        File file = new File(O2 + File.separator + bu.c("KYmFja3Vwcw"), bu.c("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                file.delete();
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int read = randomAccessFile.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        } catch (Throwable unused) {
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            a(byteArrayOutputStream2);
                            a(randomAccessFile);
                            return "";
                        }
                    }
                    str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                randomAccessFile = null;
            }
            if (!TextUtils.isEmpty(str) && str.contains(bu.c("SIw")) && (split = str.split(bu.c("SIw"))) != null && split.length == 2 && TextUtils.equals(a2, split[0])) {
                String str2 = split[1];
                a(byteArrayOutputStream);
                a(randomAccessFile);
                return str2;
            }
            a(byteArrayOutputStream);
            a(randomAccessFile);
        }
        return "";
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    private static String O(Context context) {
        if (Build.VERSION.SDK_INT < 9) {
            return null;
        }
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            Class<?> cls = Class.forName(bu.c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(bu.c("MZ2V0Vm9sdW1lTGlzdA"), new Class[0]);
            Method method2 = cls.getMethod(bu.c("FZ2V0UGF0aA"), new Class[0]);
            Method method3 = cls.getMethod(bu.c("DaXNSZW1vdmFibGU"), new Class[0]);
            Object invoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(invoke);
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = Array.get(invoke, i2);
                String str = (String) method2.invoke(obj, new Object[0]);
                if (!((Boolean) method3.invoke(obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void g() {
        P = -1;
        Q = false;
        R = -1;
        S = false;
        N = "";
        O = false;
        x = "";
        y = false;
    }

    /* compiled from: DeviceInfo.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class b {
        private static Context a;
        private static BroadcastReceiver b;
        private static ConnectivityManager c;
        private static NetworkRequest d;
        private static ConnectivityManager.NetworkCallback e;

        public final void a(Context context) {
            if (Build.VERSION.SDK_INT >= 24) {
                if (bm.c(context, bu.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && c == null) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    c = connectivityManager;
                    if (connectivityManager != null) {
                        d = new NetworkRequest.Builder().addCapability(0).addCapability(1).build();
                        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.amap.api.col.s.bm.b.2
                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onLost(Network network) {
                                super.onLost(network);
                                bm.g();
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onAvailable(Network network) {
                                super.onAvailable(network);
                                bm.g();
                            }
                        };
                        e = networkCallback;
                        c.registerNetworkCallback(d, networkCallback);
                        a = context;
                    }
                }
            } else if (context == null || b != null) {
            } else {
                b = new BroadcastReceiver() { // from class: com.amap.api.col.s.bm.b.1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        if (bu.c("WYW5kcm9pZC5uZXQuY29ubi5DT05ORUNUSVZJVFlfQ0hBTkdF").equals(intent.getAction())) {
                            bm.g();
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(bu.c("WYW5kcm9pZC5uZXQuY29ubi5DT05ORUNUSVZJVFlfQ0hBTkdF"));
                context.registerReceiver(b, intentFilter);
            }
        }
    }

    private static synchronized b P(Context context) {
        synchronized (bm.class) {
            if (T == null) {
                if (context == null) {
                    return null;
                }
                b bVar = new b();
                T = bVar;
                bVar.a(context.getApplicationContext());
            }
            return T;
        }
    }

    public static String p(Context context) {
        ConnectivityManager I2;
        NetworkInfo activeNetworkInfo;
        try {
            return (!c(context, bu.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (I2 = I(context)) == null || (activeNetworkInfo = I2.getActiveNetworkInfo()) == null) ? "" : activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }
}