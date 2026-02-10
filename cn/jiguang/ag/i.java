package cn.jiguang.ag;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.lang.reflect.InvocationTargetException;

public class i {
    public static String a = "";
    private static String b = "";
    private static int c = 0;
    private static String d = "";
    private static String e = "";

    private static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if ("wifi".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("2g".equals(str)) {
            return 2;
        }
        if ("3g".equals(str)) {
            return 3;
        }
        if ("4g".equals(str)) {
            return 4;
        }
        return "5g".equals(str) ? 5 : 0;
    }

    public static String a(int i) {
        cn.jiguang.w.a.a("TeleonyManagerUtils", "getRadioType - networkType:" + i);
        String str = (i == 4 || i == 7 || i == 5 || i == 6 || i == 12 || i == 14) ? "cdma" : i == 13 ? "lte" : "gsm";
        cn.jiguang.w.a.a("TeleonyManagerUtils", "getRadioType - radioType:" + str);
        return str;
    }

    public static String a(Context context) {
        if (cn.jiguang.ar.a.a().e(1504) && cn.jiguang.ah.d.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (e.a("getNetworkType", 600000L)) {
                return b;
            }
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    return EnvironmentCompat.MEDIA_UNKNOWN;
                }
                String typeName = activeNetworkInfo.getTypeName();
                String subtypeName = activeNetworkInfo.getSubtypeName();
                if (typeName == null) {
                    typeName = EnvironmentCompat.MEDIA_UNKNOWN;
                } else if (!h.a(subtypeName)) {
                    typeName = typeName + "," + subtypeName;
                }
                b = typeName.toLowerCase();
                cn.jiguang.w.a.b("TeleonyManagerUtils", "getNetworkType by api, value: " + b);
                return b;
            } catch (Throwable th) {
                cn.jiguang.w.a.f("TeleonyManagerUtils", "getNetworkType failed, " + th.getMessage());
                return EnvironmentCompat.MEDIA_UNKNOWN;
            }
        }
        return "";
    }

    public static String a(Context context, int i) {
        String d2 = d(context);
        cn.jiguang.w.a.a("TeleonyManagerUtils", "getCurrentNetType - type:" + d2);
        if (TextUtils.isEmpty(d2) || TextUtils.equals(d2, EnvironmentCompat.MEDIA_UNKNOWN)) {
            try {
                Object a2 = g.a((Class<?>) TelephonyManager.class, "getNetworkClass", new Object[]{Integer.valueOf(i)}, new Class[]{Integer.TYPE});
                if (((Integer) a2).intValue() == 0) {
                    d2 = EnvironmentCompat.MEDIA_UNKNOWN;
                } else if (((Integer) a2).intValue() == 1) {
                    d2 = "2g";
                } else if (((Integer) a2).intValue() == 2) {
                    d2 = "3g";
                } else if (((Integer) a2).intValue() == 3) {
                    d2 = "4g";
                }
                cn.jiguang.w.a.b("TeleonyManagerUtils", "step2 - type:" + d2);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | Exception unused) {
            }
        }
        return TextUtils.isEmpty(d2) ? EnvironmentCompat.MEDIA_UNKNOWN : d2;
    }

    public static String a(Context context, boolean z) {
        if ((z || cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_COAXIAL_ALARMLOCAL)) && cn.jiguang.ah.d.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (e.a("getNetworkOperator")) {
                return d;
            }
            try {
                d = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
                cn.jiguang.w.a.b("TeleonyManagerUtils", "getNetworkOperator by api");
            } catch (Throwable th) {
                cn.jiguang.w.a.f("TeleonyManagerUtils", "getNetworkOperator failed, " + th.getMessage());
            }
            return d;
        }
        return "";
    }

    public static void a() {
        d = "";
        a = "";
        e = "";
    }

    public static int b(Context context) {
        return a(d(context));
    }

    private static String b(int i) {
        cn.jiguang.w.a.a("TeleonyManagerUtils", "getNetworkClass networkType:" + i);
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2g";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3g";
            case 13:
                return "4g";
            default:
                switch (i) {
                    case 16:
                        return "2g";
                    case 17:
                        return "3g";
                    case 18:
                    case 19:
                        return "4g";
                    case 20:
                        return "5g";
                    default:
                        return EnvironmentCompat.MEDIA_UNKNOWN;
                }
        }
    }

    public static String b(Context context, boolean z) {
        if ((z || cn.jiguang.ar.a.a().e(1507)) && cn.jiguang.ah.d.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (e.a("getNetworkOperatorName")) {
                return e;
            }
            try {
                e = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
                cn.jiguang.w.a.b("TeleonyManagerUtils", "getNetworkOperatorName by api");
            } catch (Throwable th) {
                cn.jiguang.w.a.f("TeleonyManagerUtils", "getNetworkOperatorName failed, " + th.getMessage());
            }
            return e;
        }
        return "";
    }

    public static int c(Context context) {
        try {
            if (cn.jiguang.ar.a.a().e(1504)) {
                if (e.a("getIntNetworkType")) {
                    return c;
                }
                c = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
                cn.jiguang.w.a.b("TeleonyManagerUtils", "getNetworkType int by api");
                return c;
            }
            return 0;
        } catch (Throwable th) {
            Log.e("TeleonyManagerUtils", "getIntNetworkType failed: " + th.getMessage());
            return 0;
        }
    }

    public static String d(Context context) {
        String b2;
        boolean e2 = cn.jiguang.ar.a.a().e(1504);
        String str = EnvironmentCompat.MEDIA_UNKNOWN;
        if (e2 && cn.jiguang.ah.d.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (e.a("getCurrentNetType")) {
                return a;
            }
            if (context == null) {
                return EnvironmentCompat.MEDIA_UNKNOWN;
            }
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    if (activeNetworkInfo.getType() == 1) {
                        b2 = "wifi";
                    } else if (activeNetworkInfo.getType() == 0) {
                        b2 = b(activeNetworkInfo.getSubtype());
                    }
                    str = b2;
                }
                cn.jiguang.w.a.b("TeleonyManagerUtils", "getCurrentNetType by api");
            } catch (Throwable th) {
                cn.jiguang.w.a.f("TeleonyManagerUtils", "getCurrentNetType failed, " + th.getMessage());
            }
            a = str;
        }
        return str;
    }
}