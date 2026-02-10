package com.xiaomi.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class i {
    private static String a = null;

    /* renamed from: a  reason: collision with other field name */
    private static final Set<String> f864a;
    private static String b = null;
    private static String c = "";
    private static String d;
    private static String e;
    private static final String f = String.valueOf((char) 2);

    /* renamed from: a  reason: collision with other field name */
    private static final String[] f865a = {"--", "a-", "u-", "v-", "o-", "g-", "d-"};

    private static double a(double d2) {
        int i = 1;
        while (true) {
            double d3 = i;
            if (d3 >= d2) {
                return d3;
            }
            i <<= 1;
        }
    }

    @Deprecated
    public static String b(Context context) {
        return null;
    }

    @Deprecated
    public static String c(Context context) {
        return null;
    }

    @Deprecated
    public static String d(Context context) {
        return null;
    }

    @Deprecated
    public static String e(Context context) {
        return "";
    }

    static {
        HashSet hashSet = new HashSet();
        f864a = hashSet;
        hashSet.add("com.xiaomi.xmsf");
        hashSet.add("com.xiaomi.finddevice");
        hashSet.add("com.miui.securitycenter");
    }

    /* renamed from: a  reason: collision with other method in class */
    private static String m580a(int i) {
        if (i > 0) {
            String[] strArr = f865a;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return f865a[0];
    }

    public static synchronized String a(Context context, boolean z) {
        String str;
        int i;
        synchronized (i.class) {
            if (d == null) {
                String mo102a = ao.a(context).mo102a();
                if (TextUtils.isEmpty(mo102a) || mo102a.startsWith("00000000-0000-0000-0000-000000000000")) {
                    mo102a = a(context);
                    if (TextUtils.isEmpty(mo102a)) {
                        mo102a = g(context);
                        i = 6;
                    } else {
                        i = 5;
                    }
                } else {
                    i = 4;
                }
                com.xiaomi.channel.commonutils.logger.b.b("devid rule select:" + i);
                if (i == 3) {
                    d = mo102a;
                } else {
                    d = m580a(i) + bc.b(mo102a);
                }
            }
            str = d;
        }
        return str;
    }

    public static String a(Context context) {
        if (j.m591a(context)) {
            String str = b;
            if (str != null) {
                return str;
            }
            try {
                b = Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m14a("failure to get androidId: " + th);
            }
            return b;
        }
        return null;
    }

    public static String f(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    public static int a() {
        Object a2 = ax.a("android.os.UserHandle", "myUserId", new Object[0]);
        if (a2 == null) {
            return -1;
        }
        return ((Integer) Integer.class.cast(a2)).intValue();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static String m579a() {
        return a(b()) + "GB";
    }

    public static int b() {
        BufferedReader bufferedReader;
        Throwable th;
        String[] split;
        if (new File("/proc/meminfo").exists()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                } catch (IOException unused) {
                }
                try {
                    String readLine = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(readLine) && (split = readLine.split("\\s+")) != null && split.length >= 2 && TextUtils.isDigitsOnly(split[1])) {
                        Integer.parseInt(split[1]);
                    }
                    bufferedReader.close();
                } catch (Exception unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused4) {
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        }
        return 0;
    }

    private static float a(int i) {
        float f2 = ((((((i + 102400) / 524288) + 1) * 512) * 1024) / 1024.0f) / 1024.0f;
        double d2 = f2;
        return d2 > 0.5d ? (float) Math.ceil(d2) : f2;
    }

    /* renamed from: b  reason: collision with other method in class */
    public static String m584b() {
        double a2 = a(((a(Environment.getDataDirectory()) / 1024.0d) / 1024.0d) / 1024.0d);
        return a2 + "GB";
    }

    private static long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    public static String c() {
        return b() + "KB";
    }

    public static String d() {
        long a2 = a(Environment.getDataDirectory());
        return (a2 / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) + "KB";
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m582a(Context context) {
        Intent a2 = m.a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), (String) null, (Handler) null);
        if (a2 != null) {
            int intExtra = a2.getIntExtra("status", -1);
            return intExtra == 2 || intExtra == 5;
        }
        return false;
    }

    /* renamed from: b  reason: collision with other method in class */
    public static boolean m585b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m581a() {
        return a() <= 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m583a(Context context, String str) {
        PackageInfo packageInfo = (PackageInfo) ax.a((Object) context.getPackageManager(), "getPackageInfoAsUser", str, 0, Integer.valueOf((int) TbsLog.TBSLOG_CODE_SDK_INIT));
        return packageInfo == null || packageInfo.applicationInfo == null || (packageInfo.applicationInfo.flags & 8388608) != 8388608;
    }

    private static String g(Context context) {
        String string = context.getSharedPreferences("device_info", 0).getString("default_id", null);
        if (TextUtils.isEmpty(string)) {
            String h = h(context);
            a(context, h);
            return h;
        }
        return string;
    }

    private static void a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("device_info", 0);
        if (TextUtils.isEmpty(sharedPreferences.getString("default_id", null))) {
            sharedPreferences.edit().putString("default_id", str).apply();
        } else {
            com.xiaomi.channel.commonutils.logger.b.m14a("default_id exist,do not change it.");
        }
    }

    private static String h(Context context) {
        String str = Build.BRAND;
        String a2 = k.a();
        int i = Build.VERSION.SDK_INT;
        String str2 = Build.VERSION.RELEASE;
        String e2 = j.e();
        int a3 = a();
        String packageName = context.getPackageName();
        long currentTimeMillis = System.currentTimeMillis();
        String a4 = bc.a(16);
        return az.a(str + "_" + a2 + "_" + i + "_" + str2 + "_" + e2 + "_" + a3 + "_" + packageName + "_" + currentTimeMillis + "_" + a4);
    }
}