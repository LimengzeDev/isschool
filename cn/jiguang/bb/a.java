package cn.jiguang.bb;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import androidx.core.view.PointerIconCompat;
import cn.jiguang.ag.h;
import cn.jiguang.ao.g;
import cn.jiguang.ax.d;
import cn.jiguang.ax.e;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import com.coremedia.iso.boxes.UserBox;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import java.io.File;
import java.io.FileFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private static List<String> A = null;
    private static SimpleDateFormat B = null;
    private static long C = 0;
    private static String D = null;
    private static final FileFilter E;
    private static JSONObject F = null;
    public static JSONArray a = null;
    private static String b = "";
    private static String c = "";
    private static final byte[] d = {123, 98, 112, 68, 0, 52, 110, 54};
    private static final byte[] e = {67, 84, 120, 124, 54};
    private static final String f;
    private static final String g;
    private static final String h;
    private static final String i;
    private static final String j;
    private static final String k;
    private static final String l;
    private static final String m;
    private static final String n;
    private static final String o;
    private static final String p;
    private static final String q;
    private static final String r;
    private static final String s;
    private static final String t;
    private static final String u;
    private static final String v;
    private static final String w;
    private static final String x;
    private static Map<String, String> y;
    private static List<String> z;

    static {
        String b2 = cn.jiguang.ao.c.b(new byte[]{54});
        f = b2;
        String b3 = cn.jiguang.ao.c.b(new byte[]{62, 84, 65, 109, 105, 57, 117, 81, 84, 120});
        g = b3;
        String b4 = cn.jiguang.ao.c.b(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 124, 124, 117});
        h = b4;
        String b5 = cn.jiguang.ao.c.b(new byte[]{31, 83, 109, 103, 100, 112, 87, 69, 54, 109, 123, 100, 92, 65, 109, 109, 114});
        i = b5;
        String b6 = cn.jiguang.ao.c.b(new byte[]{54, 123, 98, 126, 66, 65, 126, 109, 57, 116, 93, 85, 117, 105, 98, 116, 84, 15, 41});
        j = b6;
        String b7 = cn.jiguang.ao.c.b(new byte[]{62, 84, 65, 109, 105, 57, 100, 67, 69, 107});
        k = b7;
        String b8 = cn.jiguang.ao.c.b(new byte[]{62, 93, 78, 109});
        l = b8;
        String b9 = cn.jiguang.ao.c.b(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 120, 120, 102});
        m = b9;
        String b10 = cn.jiguang.ao.c.b(new byte[]{62, 67, 89, 106, 124, 115, 124, 31, 80, 107, 97, 96, 60, 81, 80, 105});
        n = b10;
        String b11 = cn.jiguang.ao.c.b(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 123, 97, 120});
        o = b11;
        String b12 = cn.jiguang.ao.c.b(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 108, 123, 100});
        p = b12;
        String b13 = cn.jiguang.ao.c.b(new byte[]{31, 65, 122, 107, 98});
        q = b13;
        String b14 = cn.jiguang.ao.c.b(new byte[]{62, 84, 69, 111});
        r = b14;
        String b15 = cn.jiguang.ao.c.b(new byte[]{54, 107, 121, Byte.MAX_VALUE, 86, 73, 126});
        s = b15;
        String b16 = cn.jiguang.ao.c.b(new byte[]{31, 68, 120, 124, 119});
        t = b16;
        String b17 = cn.jiguang.ao.c.b(new byte[]{39, 102, 99, 95, 68, 108, 107, 98});
        u = b17;
        String b18 = cn.jiguang.ao.c.b(new byte[]{62, 67, 89, 106});
        v = b18;
        String b19 = cn.jiguang.ao.c.b(new byte[]{54, 123, 111, 98, 68, 69, 116, 39, 112, 126, 94, 84, 106});
        w = b19;
        String b20 = cn.jiguang.ao.c.b(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, Byte.MAX_VALUE, 122, 119, 124, 85, 87, 118, 122, 125});
        x = b20;
        y = new HashMap();
        z = new ArrayList();
        A = new ArrayList();
        B = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSSS Z");
        C = 31536000000L;
        y.put(b2, "p_root");
        y.put(b3, "p_data");
        y.put(b4, "p_etc");
        y.put(b5, "p_emu");
        y.put(b6, "p_emu0");
        y.put(b7, "p_user");
        y.put(b8, "p_mnt");
        y.put(b9, "p_app");
        y.put(b10, "p_papp");
        y.put(b11, "p_bin");
        y.put(b12, "p_usr");
        y.put(b13, "p_acct");
        y.put(b14, "p_dev");
        y.put(b15, "p_con");
        y.put(b16, "p_datas");
        y.put(b17, "p_pro");
        y.put(b18, "p_sys");
        y.put(b19, "p_sfont");
        y.put(b20, "p_fram");
        z.add(b3);
        z.add(b7);
        A.add(":00:00.");
        E = new FileFilter() { // from class: cn.jiguang.bb.a.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                String name = file.getName();
                if (name.startsWith("cpu")) {
                    for (int i2 = 3; i2 < name.length(); i2++) {
                        if (name.charAt(i2) < '0' || name.charAt(i2) > '9') {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }
        };
        a = new JSONArray();
    }

    public static String a(final Context context) {
        Object b2 = cn.jiguang.ax.d.b(context, (int) PointerIconCompat.TYPE_GRAB, true, false, (d.b) new d.a() { // from class: cn.jiguang.bb.a.1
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
                return a.i(context);
            }
        });
        if (b2 instanceof String) {
            D = (String) b2;
        }
        return D;
    }

    public static String a(Context context, int i2) {
        if (i2 != 53) {
            return null;
        }
        try {
            String d2 = d(context);
            if (TextUtils.isEmpty(d2)) {
                d2 = c(context);
            }
            JSONObject jSONObject = new JSONObject(d2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(JThirdPlatFormInterface.KEY_ROM_TYPE, (int) cn.jiguang.ah.d.p(context));
            jSONObject2.put("regid", cn.jiguang.ah.d.q(context));
            jSONObject.put("rom_info", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("cmd", 53);
            jSONObject3.put("content", jSONObject);
            return jSONObject3.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void a(Context context, String str) {
        cn.jiguang.ai.b.a(context, new cn.jiguang.ai.a("cn.jpush.preferences.v2", "n_udp_report_device_info", "").a(Base64.encodeToString(str.getBytes(), 2)));
        cn.jiguang.w.a.b("JDeviceHelper", "save device info:" + str);
    }

    private static String b(String str) {
        List<String> a2 = g.a(new String[]{cn.jiguang.ao.c.b(d) + str}, 1);
        StringBuilder sb = new StringBuilder();
        for (String str2 : a2) {
            if (str2.startsWith("Blocks")) {
                int indexOf = str2.indexOf("Blocks:");
                int indexOf2 = str2.indexOf("Free:");
                if (indexOf >= 0 && indexOf2 >= 0) {
                    sb.append(str2.substring(indexOf + 15, indexOf2));
                }
            }
            if (str2.contains("ID")) {
                int indexOf3 = str2.indexOf("ID:");
                int indexOf4 = str2.indexOf("Namelen:");
                if (indexOf3 >= 0 && indexOf4 >= 0) {
                    sb.append(str2.substring(indexOf3 + 3, indexOf4));
                }
            }
        }
        return sb.toString();
    }

    public static JSONArray b(final Context context) {
        if (cn.jiguang.ar.a.a().g(1022)) {
            return new JSONArray();
        }
        Object a2 = cn.jiguang.ax.e.a(context, 1022, new e.a() { // from class: cn.jiguang.bb.a.3
            @Override // cn.jiguang.ax.e.b
            public Object a() {
                return a.a.length() > 0 ? a.a.toString() : "";
            }

            @Override // cn.jiguang.ax.e.b
            public void a(Object obj) {
                try {
                    a.a = new JSONArray((String) obj);
                } catch (Throwable unused) {
                }
            }

            @Override // cn.jiguang.ax.e.b
            public Object b() {
                JSONArray j2 = a.j(context);
                return j2.length() > 0 ? j2.toString() : "";
            }
        });
        JSONArray jSONArray = new JSONArray();
        try {
            return !cn.jiguang.ax.e.a(a2) ? new JSONArray((String) a2) : jSONArray;
        } catch (Throwable unused) {
            return jSONArray;
        }
    }

    public static String c(Context context) {
        try {
            cn.jiguang.al.a a2 = cn.jiguang.al.a.a(context);
            JSONObject jSONObject = new JSONObject();
            if (cn.jiguang.ar.a.a().e(1022)) {
                jSONObject.put("sim_slots", b(context));
            }
            jSONObject.put(NewHtcHomeBadger.PACKAGENAME, context.getPackageName());
            jSONObject.put(com.alipay.sdk.sys.a.f, cn.jiguang.ah.d.b(context));
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
            jSONObject.put("apkversion", a2.a);
            jSONObject.put("systemversion", a2.b);
            if (cn.jiguang.ar.a.a().e(2009)) {
                jSONObject.put("modelnumber", a2.c);
            }
            if (cn.jiguang.ar.a.a().e(AMapException.CODE_AMAP_ID_NOT_EXIST)) {
                jSONObject.put("basebandversion", a2.d);
            }
            jSONObject.put("buildnumber", a2.e);
            jSONObject.put("channel", a2.f);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("PushSDKVer", cn.jiguang.ah.d.b(0));
            jSONObject2.put("StatisticSDKVer", cn.jiguang.ah.d.b(1));
            jSONObject2.put("ShareSDKVer", cn.jiguang.ah.d.b(2));
            jSONObject2.put("CoreSDKVer", cn.jiguang.ah.d.b(3));
            jSONObject2.put("SspSDKVer", cn.jiguang.ah.d.b(4));
            jSONObject2.put("VerificationSDKVer", cn.jiguang.ah.d.b(5));
            jSONObject.put("sdkver", jSONObject2);
            jSONObject.put("installation", a2.g);
            jSONObject.put("business", cn.jiguang.ah.d.g());
            jSONObject.put("device_id_status", cn.jiguang.ah.d.j(context));
            jSONObject.put("device_id", cn.jiguang.ah.d.h(context));
            if (cn.jiguang.ar.a.a().e(2012)) {
                jSONObject.put("resolution", a2.h);
            }
            if (cn.jiguang.ar.a.a().e(2000)) {
                jSONObject.put("android_id", a2.i);
            }
            if (cn.jiguang.ar.a.a().e(2007)) {
                jSONObject.put("mac_address", cn.jiguang.ah.d.c(context, ""));
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    private static String c(String str) {
        for (String str2 : g.a(new String[]{cn.jiguang.ao.c.b(e) + str}, 1)) {
            if (str2.startsWith("Access:")) {
                try {
                    String trim = str2.replace("Access:", "").trim();
                    for (String str3 : A) {
                        if (trim.contains(str3)) {
                            return null;
                        }
                    }
                    if (Math.abs(B.parse(trim).getTime() - System.currentTimeMillis()) > C) {
                        return trim;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    public static String d(Context context) {
        String str;
        String str2 = (String) cn.jiguang.ai.b.b(context, new cn.jiguang.ai.a("cn.jpush.preferences.v2", "n_udp_report_device_info", ""));
        if (TextUtils.isEmpty(str2)) {
            str = (String) cn.jiguang.ai.b.b(context, new cn.jiguang.ai.a("cn.jpush.preferences.v2", "udp_report_device_info", ""));
            if (!TextUtils.isEmpty(str)) {
                a(context, str);
            }
        } else {
            str = new String(Base64.decode(str2, 2));
        }
        cn.jiguang.w.a.b("JDeviceHelper", "read deviceinfo:" + str);
        return str;
    }

    public static JSONObject e(Context context) {
        try {
            String j2 = cn.jiguang.h.a.j(context);
            if (TextUtils.isEmpty(j2)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(j2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cid", jSONObject.optString("deviceId", ""));
            jSONObject2.put("imei", jSONObject.optString("imei", ""));
            jSONObject2.put("android_id", jSONObject.optString("androidId", ""));
            jSONObject2.put(UserBox.TYPE, jSONObject.optString(UserBox.TYPE, ""));
            jSONObject2.put("time_stamp", jSONObject.optLong("genIdTimeStamp", 0L));
            jSONObject2.put("f_type", jSONObject.optInt("deviceIdFromType", -1));
            jSONObject2.put("imei_udid", jSONObject.optString("newImei", ""));
            return jSONObject2;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDeviceHelper", "cid failed, " + th.getMessage());
            return null;
        }
    }

    public static JSONObject f(Context context) {
        try {
            JSONObject jSONObject = F;
            if (jSONObject != null && jSONObject.length() > 0) {
                return F;
            }
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb = new StringBuilder();
            Iterator<Map.Entry<String, String>> it = y.entrySet().iterator();
            while (true) {
                String str = "";
                if (!it.hasNext()) {
                    String c2 = cn.jiguang.ag.a.c(context, "");
                    sb.append(cn.jiguang.ag.a.q(context));
                    jSONObject2.put("p_imei", c2);
                    sb.append(c2);
                    String h2 = cn.jiguang.ag.a.h(context);
                    jSONObject2.put("p_android_id", h2);
                    sb.append(h2);
                    String string = cn.jiguang.bd.a.a(context).getString("joad");
                    jSONObject2.put("p_oaid", string);
                    sb.append(string);
                    jSONObject2.put("new_cid_all", h.c(sb.toString()));
                    cn.jiguang.w.a.b("JDeviceHelper", "ncid box data is aaa " + jSONObject2.toString());
                    F = jSONObject2;
                    return jSONObject2;
                }
                Map.Entry<String, String> next = it.next();
                String key = next.getKey();
                String b2 = b(key);
                if (!z.contains(key)) {
                    str = com.alipay.sdk.sys.a.b + c(key);
                }
                String str2 = b2 + str;
                sb.append(str2);
                jSONObject2.put(next.getValue(), str2);
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDeviceHelper", "ncid failed, " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String i(Context context) {
        double pow;
        int i2;
        Point point = new Point();
        boolean z2 = context instanceof Activity;
        if (z2) {
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    Rect rect = (Rect) cn.jiguang.ag.g.a(cn.jiguang.ag.g.a(((Activity) context).getWindowManager(), "getMaximumWindowMetrics", (Object[]) null, (Class[]) null), "getBounds", (Object[]) null, (Class[]) null);
                    point.x = rect.right - rect.left;
                    point.y = rect.bottom - rect.top;
                } catch (Exception unused) {
                }
            } else if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
            } else if (Build.VERSION.SDK_INT >= 13) {
                defaultDisplay.getSize(point);
            } else {
                point.x = defaultDisplay.getWidth();
                point.y = defaultDisplay.getHeight();
            }
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z2) {
            pow = Math.pow(point.x / displayMetrics.xdpi, 2.0d);
            i2 = point.y;
        } else {
            pow = Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d);
            i2 = displayMetrics.heightPixels;
        }
        return String.format(Locale.ENGLISH, "%.1f", Double.valueOf(Math.sqrt(pow + Math.pow(i2 / displayMetrics.ydpi, 2.0d))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONArray j(Context context) {
        JSONObject a2;
        List<cn.jiguang.ba.a> b2 = c.b(context.getApplicationContext());
        JSONArray jSONArray = new JSONArray();
        if (b2 != null) {
            for (cn.jiguang.ba.a aVar : b2) {
                if (aVar != null && (a2 = aVar.a()) != null) {
                    jSONArray.put(a2);
                }
            }
        }
        cn.jiguang.w.a.b("JDeviceHelper", "getSimInfos is " + jSONArray.toString());
        return jSONArray;
    }
}