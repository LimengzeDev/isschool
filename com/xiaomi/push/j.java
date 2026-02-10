package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.mockito.asm.signature.SignatureVisitor;

public class j {
    private static volatile int a = 0;

    /* renamed from: a  reason: collision with other field name */
    private static Map<String, n> f871a = null;
    private static int b = -1;

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m590a() {
        return a() == 1;
    }

    /* renamed from: b  reason: collision with other method in class */
    public static boolean m595b() {
        return a() == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a() {
        int i;
        boolean z;
        if (a == 0) {
            try {
                i = 1;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("get isMIUI failed", th);
                a = 0;
            }
            if (TextUtils.isEmpty(m588a("ro.miui.ui.version.code")) && TextUtils.isEmpty(m588a("ro.miui.ui.version.name")) && TextUtils.isEmpty(m588a("ro.mi.os.version.code")) && TextUtils.isEmpty(m588a("ro.mi.os.version.name"))) {
                z = false;
                if (z) {
                    i = 2;
                }
                a = i;
                com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + a);
            }
            z = true;
            if (z) {
            }
            a = i;
            com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + a);
        }
        return a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static String m587a() {
        int a2 = s.a();
        return (!m590a() || a2 <= 0) ? "" : a2 < 2 ? "alpha" : a2 < 3 ? "development" : "stable";
    }

    /* renamed from: a  reason: collision with other method in class */
    public static String m588a(String str) {
        try {
            try {
                return (String) ax.a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to get property. " + e);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c  reason: collision with other method in class */
    public static boolean m596c() {
        if (b < 0) {
            b = !m599f() ? 1 : 0;
        }
        return b > 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m591a(Context context) {
        return context != null && m592a(context.getPackageName());
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m592a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    /* renamed from: b  reason: collision with other method in class */
    public static String m593b() {
        String a2 = q.a("ro.miui.region", "");
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.vendor.oplus.regionmark", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = m594b(q.a("ro.product.country.region", ""));
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(a2)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("get region from system, region = " + a2);
        }
        if (TextUtils.isEmpty(a2)) {
            String country = Locale.getDefault().getCountry();
            com.xiaomi.channel.commonutils.logger.b.m14a("locale.default.country = " + country);
            return country;
        }
        return a2;
    }

    public static n a(String str) {
        n b2 = b(str);
        return b2 == null ? n.Global : b2;
    }

    private static n b(String str) {
        m589a();
        return f871a.get(str.toUpperCase());
    }

    /* renamed from: a  reason: collision with other method in class */
    private static void m589a() {
        if (f871a != null) {
            return;
        }
        HashMap hashMap = new HashMap();
        f871a = hashMap;
        hashMap.put("CN", n.China);
        f871a.put("FI", n.Europe);
        f871a.put("SE", n.Europe);
        f871a.put("NO", n.Europe);
        f871a.put("FO", n.Europe);
        f871a.put("EE", n.Europe);
        f871a.put("LV", n.Europe);
        f871a.put("LT", n.Europe);
        f871a.put("BY", n.Europe);
        f871a.put("MD", n.Europe);
        f871a.put("UA", n.Europe);
        f871a.put("PL", n.Europe);
        f871a.put("CZ", n.Europe);
        f871a.put("SK", n.Europe);
        f871a.put("HU", n.Europe);
        f871a.put("DE", n.Europe);
        f871a.put("AT", n.Europe);
        f871a.put("CH", n.Europe);
        f871a.put("LI", n.Europe);
        f871a.put("GB", n.Europe);
        f871a.put("IE", n.Europe);
        f871a.put("NL", n.Europe);
        f871a.put("BE", n.Europe);
        f871a.put("LU", n.Europe);
        f871a.put("FR", n.Europe);
        f871a.put("RO", n.Europe);
        f871a.put("BG", n.Europe);
        f871a.put("RS", n.Europe);
        f871a.put("MK", n.Europe);
        f871a.put("AL", n.Europe);
        f871a.put("GR", n.Europe);
        f871a.put("SI", n.Europe);
        f871a.put("HR", n.Europe);
        f871a.put("IT", n.Europe);
        f871a.put("SM", n.Europe);
        f871a.put("MT", n.Europe);
        f871a.put("ES", n.Europe);
        f871a.put("PT", n.Europe);
        f871a.put("AD", n.Europe);
        f871a.put("CY", n.Europe);
        f871a.put("DK", n.Europe);
        f871a.put("IS", n.Europe);
        f871a.put("UK", n.Europe);
        f871a.put("EL", n.Europe);
        f871a.put("RU", n.Russia);
        f871a.put("IN", n.India);
    }

    /* renamed from: d  reason: collision with other method in class */
    public static boolean m597d() {
        return !n.China.name().equalsIgnoreCase(a(m593b()).name());
    }

    public static int a(Context context) {
        String m588a = m588a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(m588a) || !TextUtils.isDigitsOnly(m588a)) {
            return 0;
        }
        return Integer.parseInt(m588a);
    }

    public static int b() {
        String m588a = m588a("ro.mi.os.version.code");
        if (TextUtils.isEmpty(m588a) || !TextUtils.isDigitsOnly(m588a)) {
            return 0;
        }
        return Integer.parseInt(m588a);
    }

    public static String c() {
        return m588a("ro.mi.os.version.name");
    }

    public static String d() {
        return m588a("ro.mi.os.version.incremental");
    }

    public static boolean a(int i) {
        String m588a = m588a("ro.mi.os.version.code");
        return !TextUtils.isEmpty(m588a) && TextUtils.isDigitsOnly(m588a) && Integer.parseInt(m588a) >= i;
    }

    /* renamed from: e  reason: collision with other method in class */
    public static boolean m598e() {
        return a(1);
    }

    public static String e() {
        return m598e() ? d() : Build.VERSION.INCREMENTAL;
    }

    public static String f() {
        return m588a("ro.miui.ui.version.name");
    }

    public static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    private static String m594b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] split = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        return split.length > 0 ? split[0] : str;
    }

    public static String a(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.toString() + " " + a(intent.getExtras());
    }

    public static String a(Bundle bundle) {
        StringBuilder sb = new StringBuilder("Bundle[");
        if (bundle == null) {
            sb.append("null");
        } else {
            boolean z = true;
            for (String str : bundle.keySet()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(SignatureVisitor.INSTANCEOF);
                Object obj = bundle.get(str);
                if (obj instanceof int[]) {
                    sb.append(Arrays.toString((int[]) obj));
                } else if (obj instanceof byte[]) {
                    sb.append(Arrays.toString((byte[]) obj));
                } else if (obj instanceof boolean[]) {
                    sb.append(Arrays.toString((boolean[]) obj));
                } else if (obj instanceof short[]) {
                    sb.append(Arrays.toString((short[]) obj));
                } else if (obj instanceof long[]) {
                    sb.append(Arrays.toString((long[]) obj));
                } else if (obj instanceof float[]) {
                    sb.append(Arrays.toString((float[]) obj));
                } else if (obj instanceof double[]) {
                    sb.append(Arrays.toString((double[]) obj));
                } else if (obj instanceof String[]) {
                    sb.append(Arrays.toString((String[]) obj));
                } else if (obj instanceof CharSequence[]) {
                    sb.append(Arrays.toString((CharSequence[]) obj));
                } else if (obj instanceof Parcelable[]) {
                    sb.append(Arrays.toString((Parcelable[]) obj));
                } else if (obj instanceof Bundle) {
                    sb.append(a((Bundle) obj));
                } else {
                    sb.append(obj);
                }
                z = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: f  reason: collision with other method in class */
    public static boolean m599f() {
        String str;
        String str2 = "";
        try {
            str = q.a("ro.miui.ui.version.code", "");
        } catch (Exception unused) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            try {
                str2 = q.a("ro.mi.os.version.code", "");
            } catch (Exception unused2) {
            }
        } else {
            str2 = str;
        }
        return !TextUtils.isEmpty(str2);
    }

    public static String g() {
        return m588a("ro.build.characteristics");
    }

    public static String h() {
        return m588a("ro.product.manufacturer");
    }
}