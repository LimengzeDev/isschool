package com.tencent.tbs.one.impl.a;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.tbs.one.TBSOnePrivacy;
import com.tencent.tbs.one.impl.a.a;
import com.xckj.base.Constant.ISConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class e {
    private static String a = "";
    private static String b = "";
    private static String c = "";
    private static String d = "";
    private static String e = null;
    private static boolean f = false;

    public static String a() {
        return a;
    }

    public static String a(long j) {
        return String.format(Locale.getDefault(), "%d(%s)", Long.valueOf(j), new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(j)));
    }

    public static String a(Context context) {
        return TBSOnePrivacy.AndroidId.get(context);
    }

    public static String a(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        if (iterable == null) {
            return "";
        }
        StringBuilder sb = null;
        for (CharSequence charSequence2 : iterable) {
            if (sb == null) {
                sb = new StringBuilder();
            } else {
                sb.append(charSequence);
            }
            sb.append(charSequence2);
        }
        return sb == null ? "" : sb.toString();
    }

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            int i = b2 & 255;
            if (i < 16) {
                sb.append("0");
            }
            sb.append(Long.toString(i, 16));
        }
        return sb.toString();
    }

    public static void a(String str) {
        a = str;
    }

    public static void a(boolean z) {
        f = z;
    }

    public static boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() != 0;
        } else if (obj instanceof String) {
            return Boolean.parseBoolean((String) obj);
        } else {
            return true;
        }
    }

    public static String b() {
        return b;
    }

    public static String b(Context context) {
        if (TBSOnePrivacy.DeviceModel.isDisabled()) {
            return "";
        }
        try {
            if (a.a(context, a.EnumC0041a.Mqq)) {
                SharedPreferences sharedPreferences = context.getSharedPreferences("uifa", 0);
                String string = sharedPreferences.getString("model", "");
                if (TextUtils.isEmpty(string)) {
                    String str = Build.MODEL;
                    sharedPreferences.edit().putString("model", str).commit();
                    return str;
                }
                return string;
            } else if (a.a(context, a.EnumC0041a.Mtt, a.EnumC0041a.SogouExplorer, a.EnumC0041a.SogouReader)) {
                return TBSOnePrivacy.DeviceModel.get(context);
            } else {
                String str2 = TBSOnePrivacy.DeviceModel.get(context);
                if (TextUtils.isEmpty(str2)) {
                    String str3 = Build.MODEL;
                    TBSOnePrivacy.DeviceModel.set(context, str3);
                    return str3;
                }
                return str2;
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void b(String str) {
        b = str;
    }

    public static String c() {
        return "";
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(b)) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Throwable unused) {
                return "";
            }
        }
        return b;
    }

    public static String d() {
        return Build.CPU_ABI;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(Context context) {
        String str;
        String replaceAll;
        if (TextUtils.isEmpty(e)) {
            StringBuilder sb = new StringBuilder();
            String str2 = Build.VERSION.RELEASE;
            try {
                str2 = new String(str2.getBytes("UTF-8"), "ISO8859-1");
            } catch (Exception unused) {
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "1.0";
            }
            sb.append(str2);
            sb.append("; ");
            Locale locale = Locale.getDefault();
            String language = locale.getLanguage();
            if (language != null) {
                sb.append(language.toLowerCase());
                String country = locale.getCountry();
                if (country != null) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    str = country.toLowerCase();
                }
                if ("REL".equals(Build.VERSION.CODENAME)) {
                    String b2 = b(context);
                    try {
                        b2 = new String(b2.getBytes("UTF-8"), "ISO8859-1");
                    } catch (Exception unused2) {
                    }
                    sb.append("; ");
                    if (TextUtils.isEmpty(b2)) {
                        b2 = "";
                    }
                    sb.append(b2);
                }
                String str3 = Build.ID;
                replaceAll = str3 != null ? null : str3.replaceAll("[一-龥]", "");
                sb.append(" Build/");
                if (TextUtils.isEmpty(replaceAll)) {
                    replaceAll = "00";
                }
                sb.append(replaceAll);
                String format = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", sb);
                e = format;
                return format;
            }
            str = ISConstant.LANGUAGE_STATE_ENGLISH;
            sb.append(str);
            if ("REL".equals(Build.VERSION.CODENAME)) {
            }
            String str32 = Build.ID;
            if (str32 != null) {
            }
            sb.append(" Build/");
            if (TextUtils.isEmpty(replaceAll)) {
            }
            sb.append(replaceAll);
            String format2 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", sb);
            e = format2;
            return format2;
        }
        return e;
    }

    public static List<ActivityManager.RunningAppProcessInfo> e(Context context) {
        ActivityManager activityManager;
        if (f || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        return activityManager.getRunningAppProcesses();
    }

    public static boolean e() {
        return f;
    }

    public static boolean f(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1;
    }
}