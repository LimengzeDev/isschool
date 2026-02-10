package cn.jiguang.an;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.PointerIconCompat;
import cn.jiguang.an.a;
import com.company.NetSDK.SDK_NEWLOG_TYPE;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class d {

    /* renamed from: cn.jiguang.an.d$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.EnumC0010a.values().length];
            a = iArr;
            try {
                iArr[a.EnumC0010a.NOT_CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.EnumC0010a.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static StatFs a(File file, Context context) {
        String str;
        if (e()) {
            str = "External storage is not mounted or emulated.";
        } else {
            File b = b(file, context);
            if (b != null) {
                return new StatFs(b.getPath());
            }
            str = "Not possible to read external files directory";
        }
        cn.jiguang.w.a.e("SentryUtils", str);
        return null;
    }

    private static Float a(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting device battery level.", e);
            return null;
        }
    }

    private static Long a(ActivityManager.MemoryInfo memoryInfo) {
        return Long.valueOf(Build.VERSION.SDK_INT >= 16 ? memoryInfo.totalMem : Runtime.getRuntime().totalMemory());
    }

    private static Long a(StatFs statFs) {
        try {
            return Long.valueOf(d(statFs) * b(statFs));
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting total internal storage amount.", e);
            return null;
        }
    }

    private static Date a() {
        try {
            return cn.jiguang.ag.b.a(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        } catch (IllegalArgumentException e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting the device's boot time.", e);
            return null;
        }
    }

    public static JSONObject a(Context context) {
        StatFs a;
        ActivityManager.MemoryInfo d;
        try {
            JSONObject jSONObject = new JSONObject();
            if (cn.jiguang.ar.a.a().e(1005)) {
                jSONObject.put("archs", d());
            }
            jSONObject.put(com.alipay.sdk.cons.c.e, c(context));
            if (cn.jiguang.ar.a.a().e(1011)) {
                jSONObject.put("manufacturer", cn.jiguang.ag.a.u(context));
            }
            if (cn.jiguang.ar.a.a().e(1002)) {
                jSONObject.put("brand", cn.jiguang.ag.a.s(context));
            }
            jSONObject.put("family", f(context));
            if (cn.jiguang.ar.a.a().e(1013)) {
                jSONObject.put("model", cn.jiguang.ag.a.q(context));
            }
            jSONObject.put("model_id", Build.ID);
            Intent e = e(context);
            if (e != null) {
                jSONObject.put("battery_level", a(e));
                jSONObject.put("charging", b(e));
                jSONObject.put("battery_temperature", c(e));
            }
            int i = AnonymousClass1.a[a.a(context).ordinal()];
            jSONObject.put("online", i != 1 ? i != 2 ? null : true : false);
            jSONObject.put("orientation", g(context));
            jSONObject.put("simulator", h(context));
            if (cn.jiguang.ar.a.a().e(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW) && (d = d(context)) != null) {
                jSONObject.put("memory_size", a(d));
                jSONObject.put("free_memory", d.availMem);
                jSONObject.put("low_memory", d.lowMemory);
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                StatFs statFs = new StatFs(externalFilesDir.getPath());
                jSONObject.put("storage_size", a(statFs));
                jSONObject.put("free_storage", h(statFs));
            }
            if (cn.jiguang.ar.a.a().e(PointerIconCompat.TYPE_ZOOM_IN) && (a = a(externalFilesDir, context)) != null) {
                jSONObject.put("external_storage_size", i(a));
                jSONObject.put("external_free_storage", j(a));
            }
            if (cn.jiguang.ar.a.a().e(PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW)) {
                String d2 = cn.jiguang.ag.a.d(context);
                if (!TextUtils.isEmpty(d2)) {
                    String[] split = d2.split("\\*");
                    try {
                        jSONObject.put("screen_width_pixels", split[0]);
                        jSONObject.put("screen_height_pixels", split[1]);
                    } catch (Throwable unused) {
                    }
                }
                DisplayMetrics j = j(context);
                if (j != null) {
                    jSONObject.put("screen_density", j.density);
                    jSONObject.put("screen_dpi", j.densityDpi);
                }
            }
            jSONObject.put("boot_time", a());
            if (cn.jiguang.ar.a.a().e(SDK_NEWLOG_TYPE.SDK_NEWLOG_CLOSED_RECORD)) {
                jSONObject.put("timezone", cn.jiguang.ag.a.v(context));
            }
            if (cn.jiguang.ar.a.a().e(1001)) {
                jSONObject.put("id", cn.jiguang.h.a.f(context));
            }
            if (cn.jiguang.ar.a.a().e(1009)) {
                jSONObject.put("language", cn.jiguang.ag.a.t(context));
            }
            jSONObject.put("connection_type", a.b(context));
            return jSONObject;
        } catch (JSONException e2) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting Device.", e2);
            return null;
        }
    }

    private static long b(StatFs statFs) {
        return Build.VERSION.SDK_INT >= 18 ? statFs.getBlockSizeLong() : c(statFs);
    }

    private static File b(File file, Context context) {
        File[] i = i(context);
        if (i != null) {
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            for (File file2 : i) {
                if (file2 != null && (absolutePath == null || absolutePath.isEmpty() || !file2.getAbsolutePath().contains(absolutePath))) {
                    return file2;
                }
            }
        } else {
            cn.jiguang.w.a.e("SentryUtils", "Not possible to read getExternalFilesDirs");
        }
        return null;
    }

    private static Boolean b(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z = true;
            if (intExtra != 1 && intExtra != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting device charging state.", e);
            return null;
        }
    }

    private static String b() {
        return Build.CPU_ABI;
    }

    public static JSONObject b(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("build", Build.DISPLAY);
            jSONObject.put("kernel_version", f());
            jSONObject.put(com.alipay.sdk.cons.c.e, "Android");
            jSONObject.put("rooted", cn.jiguang.ag.a.i(context));
            if (cn.jiguang.ar.a.a().e(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW)) {
                jSONObject.put("version", cn.jiguang.ag.a.w(context));
            }
            return jSONObject;
        } catch (JSONException e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting OperatingSystem.", e);
            return null;
        }
    }

    private static int c(StatFs statFs) {
        return statFs.getBlockSize();
    }

    private static Float c(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("temperature", -1);
            if (intExtra != -1) {
                return Float.valueOf(intExtra / 10.0f);
            }
            return null;
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting battery temperature.", e);
            return null;
        }
    }

    private static String c() {
        return Build.CPU_ABI2;
    }

    private static String c(Context context) {
        if (Build.VERSION.SDK_INT >= 17) {
            return Settings.Global.getString(context.getContentResolver(), "device_name");
        }
        return null;
    }

    private static long d(StatFs statFs) {
        return Build.VERSION.SDK_INT >= 18 ? statFs.getBlockCountLong() : e(statFs);
    }

    private static ActivityManager.MemoryInfo d(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            cn.jiguang.w.a.b("SentryUtils", "Error getting MemoryInfo.");
            return null;
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting MemoryInfo.", e);
            return null;
        }
    }

    private static JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        for (String str : Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS : new String[]{b(), c()}) {
            jSONArray.put(str);
        }
        return jSONArray;
    }

    private static int e(StatFs statFs) {
        return statFs.getBlockCount();
    }

    private static Intent e(Context context) {
        return cn.jiguang.ap.a.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    private static boolean e() {
        String externalStorageState = Environment.getExternalStorageState();
        return ("mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) && !Environment.isExternalStorageEmulated();
    }

    private static long f(StatFs statFs) {
        return Build.VERSION.SDK_INT >= 18 ? statFs.getAvailableBlocksLong() : g(statFs);
    }

    private static String f() {
        String property = System.getProperty("os.version");
        File file = new File("/proc/version");
        if (file.canRead()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                return readLine;
            } catch (IOException e) {
                cn.jiguang.w.a.a("SentryUtils", "Exception while attempting to read kernel information", e);
                return property;
            }
        }
        return property;
    }

    private static String f(Context context) {
        try {
            String q = cn.jiguang.ag.a.q(context);
            if (TextUtils.isEmpty(q)) {
                return null;
            }
            return q.split(" ", -1)[0];
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting device family.", e);
            return null;
        }
    }

    private static int g(StatFs statFs) {
        return statFs.getAvailableBlocks();
    }

    private static cn.jiguang.am.a g(Context context) {
        Exception e;
        cn.jiguang.am.a aVar;
        try {
            aVar = b.a(context.getResources().getConfiguration().orientation);
            if (aVar == null) {
                try {
                    cn.jiguang.w.a.e("SentryUtils", "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)");
                    return null;
                } catch (Exception e2) {
                    e = e2;
                    cn.jiguang.w.a.a("SentryUtils", "Error getting device orientation.", e);
                    return aVar;
                }
            }
        } catch (Exception e3) {
            e = e3;
            aVar = null;
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Boolean h(Context context) {
        boolean z;
        String o;
        String u;
        String q;
        try {
            boolean z2 = false;
            if ((!Build.BRAND.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !Build.FINGERPRINT.startsWith("generic") && !Build.FINGERPRINT.startsWith(EnvironmentCompat.MEDIA_UNKNOWN) && !Build.HARDWARE.contains("goldfish") && !Build.HARDWARE.contains("ranchu")) {
                z = false;
                o = cn.jiguang.ag.a.o(context);
                if (!TextUtils.isEmpty(o)) {
                    if (!z && !o.contains("sdk_google") && !o.contains("google_sdk") && !o.contains("sdk") && !o.contains("sdk_x86") && !o.contains("vbox86p") && !o.contains("emulator") && !o.contains("simulator")) {
                        z = false;
                    }
                    z = true;
                }
                u = cn.jiguang.ag.a.u(context);
                if (!TextUtils.isEmpty(u)) {
                    if (!z && !u.contains("Genymotion")) {
                        z = false;
                    }
                    z = true;
                }
                q = cn.jiguang.ag.a.q(context);
                if (!TextUtils.isEmpty(q)) {
                    z = (z || q.contains("google_sdk") || q.contains("Emulator") || q.contains("Android SDK built for x86")) ? true : true;
                }
                return Boolean.valueOf(z);
            }
            z = true;
            o = cn.jiguang.ag.a.o(context);
            if (!TextUtils.isEmpty(o)) {
            }
            u = cn.jiguang.ag.a.u(context);
            if (!TextUtils.isEmpty(u)) {
            }
            q = cn.jiguang.ag.a.q(context);
            if (!TextUtils.isEmpty(q)) {
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            cn.jiguang.w.a.b("SentryUtils", "Error checking whether application is running in an emulator.", e);
            return null;
        }
    }

    private static Long h(StatFs statFs) {
        try {
            return Long.valueOf(f(statFs) * b(statFs));
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting unused internal storage amount.", e);
            return null;
        }
    }

    private static Long i(StatFs statFs) {
        try {
            return Long.valueOf(d(statFs) * b(statFs));
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting total external storage amount.", e);
            return null;
        }
    }

    private static File[] i(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            return context.getExternalFilesDirs(null);
        }
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            return new File[]{externalFilesDir};
        }
        return null;
    }

    private static DisplayMetrics j(Context context) {
        try {
            return context.getResources().getDisplayMetrics();
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting DisplayMetrics.", e);
            return null;
        }
    }

    private static Long j(StatFs statFs) {
        try {
            return Long.valueOf(f(statFs) * b(statFs));
        } catch (Exception e) {
            cn.jiguang.w.a.a("SentryUtils", "Error getting unused external storage amount.", e);
            return null;
        }
    }
}