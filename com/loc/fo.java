package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.hcnetsdk.jna.HCNetSDKByJNA;
import com.heytap.mcssdk.constant.IntentConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ReportUtil.java */
public final class fo {
    public SparseArray<Long> a = new SparseArray<>();
    public int b = -1;
    public long c = 0;
    String[] d = {"ol", "cl", "gl", "ha", "bs", "ds"};
    public int e = -1;
    public long f = -1;
    private static List<br> i = new ArrayList();
    private static JSONArray j = null;
    static AMapLocation g = null;
    static boolean h = false;

    /* compiled from: ReportUtil.java */
    /* renamed from: com.loc.fo$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static String a(int i2) {
        if (i2 != 2011) {
            if (i2 != 2031) {
                if (i2 != 2041) {
                    if (i2 != 2081) {
                        if (i2 != 2091) {
                            if (i2 != 2111) {
                                if (i2 != 2121) {
                                    if (i2 != 2141) {
                                        if (i2 != 2021) {
                                            if (i2 != 2022) {
                                                if (i2 != 2061) {
                                                    if (i2 != 2062) {
                                                        switch (i2) {
                                                            case 2051:
                                                                return "NeedLoginNetWork\t";
                                                            case 2052:
                                                                return "MaybeIntercepted";
                                                            case 2053:
                                                                return "DecryptResponseException";
                                                            case 2054:
                                                                return "ParserDataException";
                                                            default:
                                                                switch (i2) {
                                                                    case HCNetSDKByJNA.NET_DVR_SET_WEEK_PLAN_CFG /* 2101 */:
                                                                        return "BindAPSServiceException";
                                                                    case HCNetSDKByJNA.NET_DVR_GET_DOOR_STATUS_HOLIDAY_PLAN /* 2102 */:
                                                                        return "AuthClientScodeFail";
                                                                    case HCNetSDKByJNA.NET_DVR_SET_DOOR_STATUS_HOLIDAY_PLAN /* 2103 */:
                                                                        return "NotConfigAPSService";
                                                                    default:
                                                                        switch (i2) {
                                                                            case HCNetSDKByJNA.NET_DVR_SET_CARD_RIGHT_HOLIDAY_PLAN /* 2131 */:
                                                                                return "NoCgiOAndWifiInfo";
                                                                            case HCNetSDKByJNA.NET_DVR_GET_VERIFY_HOLIDAY_GROUP /* 2132 */:
                                                                                return "AirPlaneModeAndWifiOff";
                                                                            case HCNetSDKByJNA.NET_DVR_SET_VERIFY_HOLIDAY_GROUP /* 2133 */:
                                                                                return "NoCgiAndWifiOff";
                                                                            default:
                                                                                switch (i2) {
                                                                                    case 2151:
                                                                                        return "MaybeMockNetLoc";
                                                                                    case 2152:
                                                                                        return "MaybeMockGPSLoc";
                                                                                    case 2153:
                                                                                        return "UNSUPPORT_COARSE_LBSLOC";
                                                                                    case 2154:
                                                                                        return "UNSUPPORT_CONTINUE_LOC";
                                                                                    default:
                                                                                        return "";
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                    }
                                                    return "ServerLocFail";
                                                }
                                                return "ServerRetypeError";
                                            }
                                            return "OnlyOneWifiButNotMain";
                                        }
                                        return "OnlyMainWifi";
                                    }
                                    return "NoEnoughStatellites";
                                }
                                return "NotLocPermission";
                            }
                            return "ErrorCgiInfo";
                        }
                        return "InitException";
                    }
                    return "LocalLocException";
                }
                return "ResponseResultIsNull";
            }
            return "CreateApsReqException";
        }
        return "ContextIsNull";
    }

    public static void a(long j2, long j3) {
        try {
            if (h) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gpsTime:");
            stringBuffer.append(fq.a(j2, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(",");
            stringBuffer.append("sysTime:");
            stringBuffer.append(fq.a(j3, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(",");
            long t = fi.t();
            int i2 = (0L > t ? 1 : (0L == t ? 0 : -1));
            String a = i2 != 0 ? fq.a(t, "yyyy-MM-dd HH:mm:ss.SSS") : "0";
            stringBuffer.append("serverTime:");
            stringBuffer.append(a);
            a("checkgpstime", stringBuffer.toString());
            if (i2 != 0 && Math.abs(j2 - t) < 31536000000L) {
                stringBuffer.append(", correctError");
                a("checkgpstimeerror", stringBuffer.toString());
            }
            stringBuffer.delete(0, stringBuffer.length());
            h = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized void a(Context context) {
        synchronized (fo.class) {
            if (context != null) {
                try {
                    if (fi.a()) {
                        List<br> list = i;
                        if (list != null && list.size() > 0) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(i);
                            bs.b(arrayList, context);
                            i.clear();
                        }
                        f(context);
                    }
                } catch (Throwable th) {
                    fj.a(th, "ReportUtil", "destroy");
                }
            }
        }
    }

    public static void a(Context context, int i2, int i3, long j2, long j3) {
        if (i2 == -1 || i3 == -1) {
            return;
        }
        try {
            a(context, "O012", i2, i3, j2, j3);
        } catch (Throwable th) {
            fj.a(th, "ReportUtil", "reportServiceAliveTime");
        }
    }

    public static void a(Context context, long j2, boolean z) {
        if (context != null) {
            try {
                if (fi.a()) {
                    a(context, j2, z, "O015");
                }
            } catch (Throwable th) {
                fj.a(th, "ReportUtil", "reportGPSLocUseTime");
            }
        }
    }

    private static void a(Context context, long j2, boolean z, String str) {
        a(context, str, !z ? "abroad" : "domestic", Long.valueOf(j2).intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0034 A[Catch: all -> 0x00f0, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:4:0x0003, B:8:0x000b, B:26:0x0034, B:37:0x0047, B:39:0x004b, B:40:0x0052, B:42:0x008b, B:45:0x0098, B:46:0x00d9, B:48:0x00eb, B:43:0x0091), top: B:58:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void a(Context context, AMapLocation aMapLocation) {
        int i2;
        synchronized (fo.class) {
            try {
                if (fq.a(aMapLocation)) {
                    int locationType = aMapLocation.getLocationType();
                    boolean z = false;
                    if (locationType == 1) {
                        i2 = 0;
                    } else if (locationType == 2 || locationType == 4) {
                        i2 = 1;
                    } else if (locationType == 11) {
                        i2 = 4;
                    } else if (locationType == 8) {
                        i2 = 3;
                    } else if (locationType != 9) {
                        i2 = 0;
                        if (z) {
                            int c = fi.c();
                            if (c != 0) {
                                if (i2 == 0 || i2 == 4) {
                                    if (c == 2) {
                                        return;
                                    }
                                } else if (c == 1) {
                                    return;
                                }
                            }
                            if (j == null) {
                                j = new JSONArray();
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("lon", fq.b(aMapLocation.getLongitude()));
                            jSONObject.put("lat", fq.b(aMapLocation.getLatitude()));
                            jSONObject.put(IntentConstant.TYPE, i2);
                            jSONObject.put("timestamp", fq.a());
                            if (aMapLocation.getCoordType().equalsIgnoreCase("WGS84")) {
                                jSONObject.put("coordType", 1);
                            } else {
                                jSONObject.put("coordType", 2);
                            }
                            if (i2 == 0) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("accuracy", fq.c(aMapLocation.getAccuracy()));
                                jSONObject2.put("altitude", fq.c(aMapLocation.getAltitude()));
                                jSONObject2.put("bearing", fq.c(aMapLocation.getBearing()));
                                jSONObject2.put("speed", fq.c(aMapLocation.getSpeed()));
                                jSONObject.put("extension", jSONObject2);
                            }
                            JSONArray put = j.put(jSONObject);
                            j = put;
                            if (put.length() >= fi.b()) {
                                f(context);
                            }
                        }
                    } else {
                        i2 = 2;
                    }
                    z = true;
                    if (z) {
                    }
                }
            } catch (Throwable th) {
                fj.a(th, "ReportUtil", "recordOfflineLocLog");
            }
        }
    }

    public static void a(Context context, AMapLocation aMapLocation, ei eiVar) {
        int i2;
        if (aMapLocation == null) {
            return;
        }
        try {
            if (!"gps".equalsIgnoreCase(aMapLocation.getProvider()) && aMapLocation.getLocationType() != 1) {
                String str = a(aMapLocation) ? "abroad" : "domestic";
                String str2 = "cache";
                if (aMapLocation.getErrorCode() != 0) {
                    int errorCode = aMapLocation.getErrorCode();
                    if (errorCode == 4 || errorCode == 5 || errorCode == 6 || errorCode == 11) {
                        str2 = "net";
                    }
                    i2 = 0;
                } else {
                    int locationType = aMapLocation.getLocationType();
                    if (locationType == 5 || locationType == 6) {
                        str2 = "net";
                    }
                    i2 = 1;
                }
                a(context, "O016", str2, str, i2, aMapLocation.getErrorCode(), eiVar);
            }
        } catch (Throwable th) {
            fj.a(th, "ReportUtil", "reportBatting");
        }
    }

    private static void a(Context context, String str, int i2, int i3, long j2, long j3) {
        if (context != null) {
            try {
                if (fi.a()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("param_int_first", i2);
                    jSONObject.put("param_int_second", i3);
                    jSONObject.put("param_long_first", j2);
                    jSONObject.put("param_long_second", j3);
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fj.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    private static void a(Context context, String str, String str2, int i2) {
        if (context != null) {
            try {
                if (fi.a()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(null)) {
                        jSONObject.put("param_string_second", (Object) null);
                    }
                    if (i2 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i2);
                    }
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fj.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    private static void a(Context context, String str, String str2, String str3, int i2, int i3, ei eiVar) {
        if (context != null) {
            try {
                if (fi.a()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("param_string_second", str3);
                    }
                    if (i2 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i2);
                    }
                    if (i3 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_second", i3);
                    }
                    if (eiVar != null) {
                        if (!TextUtils.isEmpty(eiVar.d())) {
                            jSONObject.put("dns", eiVar.d());
                        }
                        if (!TextUtils.isEmpty(eiVar.e())) {
                            jSONObject.put("domain", eiVar.e());
                        }
                        if (!TextUtils.isEmpty(eiVar.f())) {
                            jSONObject.put(IntentConstant.TYPE, eiVar.f());
                        }
                        if (!TextUtils.isEmpty(eiVar.g())) {
                            jSONObject.put("reason", eiVar.g());
                        }
                        if (!TextUtils.isEmpty(eiVar.c())) {
                            jSONObject.put("ip", eiVar.c());
                        }
                        if (!TextUtils.isEmpty(eiVar.b())) {
                            jSONObject.put("stack", eiVar.b());
                        }
                        if (eiVar.h() > 0) {
                            jSONObject.put("ctime", String.valueOf(eiVar.h()));
                        }
                        if (eiVar.a() > 0) {
                            jSONObject.put("ntime", String.valueOf(eiVar.a()));
                        }
                    }
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fj.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    public static synchronized void a(Context context, String str, JSONObject jSONObject) {
        synchronized (fo.class) {
            if (context != null) {
                try {
                    if (fi.a()) {
                        br brVar = new br(context, "loc", "6.1.0", str);
                        if (jSONObject != null) {
                            brVar.a(jSONObject.toString());
                        }
                        i.add(brVar);
                        if (i.size() >= 30) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(i);
                            bs.b(arrayList, context);
                            i.clear();
                        }
                    }
                } catch (Throwable th) {
                    fj.a(th, "ReportUtil", "applyStatistics");
                }
            }
        }
    }

    public static void a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        try {
            if (g == null) {
                if (!fq.a(aMapLocation)) {
                    g = aMapLocation2;
                    return;
                }
                g = aMapLocation.clone();
            }
            if (fq.a(g) && fq.a(aMapLocation2)) {
                AMapLocation clone = aMapLocation2.clone();
                if (g.getLocationType() != 1 && g.getLocationType() != 9 && !"gps".equalsIgnoreCase(g.getProvider()) && g.getLocationType() != 7 && clone.getLocationType() != 1 && clone.getLocationType() != 9 && !"gps".equalsIgnoreCase(clone.getProvider()) && clone.getLocationType() != 7) {
                    long abs = Math.abs(clone.getTime() - g.getTime()) / 1000;
                    if (abs <= 0) {
                        abs = 1;
                    }
                    if (abs <= 1800) {
                        float a = fq.a(g, clone);
                        float f = a / ((float) abs);
                        if (a > 30000.0f && f > 1000.0f) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(g.getLatitude());
                            sb.append(",");
                            sb.append(g.getLongitude());
                            sb.append(",");
                            sb.append(g.getAccuracy());
                            sb.append(",");
                            sb.append(g.getLocationType());
                            sb.append(",");
                            if (aMapLocation.getTime() != 0) {
                                sb.append(fq.a(g.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb.append(g.getTime());
                            }
                            sb.append("#");
                            sb.append(clone.getLatitude());
                            sb.append(",");
                            sb.append(clone.getLongitude());
                            sb.append(",");
                            sb.append(clone.getAccuracy());
                            sb.append(",");
                            sb.append(clone.getLocationType());
                            sb.append(",");
                            if (clone.getTime() != 0) {
                                sb.append(fq.a(clone.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb.append(clone.getTime());
                            }
                            a("bigshiftstatistics", sb.toString());
                            sb.delete(0, sb.length());
                        }
                    }
                }
                g = clone;
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, int i2) {
        a(str, String.valueOf(i2), a(i2));
    }

    public static void a(String str, String str2) {
        try {
            an.b(fj.c(), str2, str);
        } catch (Throwable th) {
            fj.a(th, "ReportUtil", "reportLog");
        }
    }

    public static void a(String str, String str2, String str3) {
        try {
            an.a(fj.c(), "/mobile/binary", str3, str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, Throwable th) {
        try {
            if (th instanceof k) {
                an.a(fj.c(), str, (k) th);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean a(AMapLocation aMapLocation) {
        return fq.a(aMapLocation) ? !fj.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) : "http://abroad.apilocate.amap.com/mobile/binary".equals(fj.c);
    }

    public static void b(Context context, long j2, boolean z) {
        if (context != null) {
            try {
                if (fi.a()) {
                    a(context, j2, z, "O024");
                }
            } catch (Throwable th) {
                fj.a(th, "ReportUtil", "reportCoarseLocUseTime");
            }
        }
    }

    private static void f(Context context) {
        try {
            JSONArray jSONArray = j;
            if (jSONArray == null || jSONArray.length() <= 0) {
                return;
            }
            bq.a(new bp(context, fj.c(), j.toString()), context);
            j = null;
        } catch (Throwable th) {
            fj.a(th, "ReportUtil", "writeOfflineLocLog");
        }
    }

    public final void a(Context context, int i2) {
        try {
            int i3 = this.b;
            if (i3 == i2) {
                return;
            }
            if (i3 != -1 && i3 != i2) {
                this.a.append(this.b, Long.valueOf((fq.b() - this.c) + this.a.get(this.b, 0L).longValue()));
            }
            this.c = fq.b() - fp.a(context, "pref1", this.d[i2], 0L);
            this.b = i2;
        } catch (Throwable th) {
            fj.a(th, "ReportUtil", "setLocationType");
        }
    }

    public final void a(Context context, AMapLocationClientOption aMapLocationClientOption) {
        try {
            int i2 = AnonymousClass1.a[aMapLocationClientOption.getLocationMode().ordinal()];
            int i3 = 3;
            if (i2 == 1) {
                i3 = 4;
            } else if (i2 == 2) {
                i3 = 5;
            } else if (i2 != 3) {
                i3 = -1;
            }
            int i4 = this.e;
            if (i4 == i3) {
                return;
            }
            if (i4 != -1 && i4 != i3) {
                this.a.append(this.e, Long.valueOf((fq.b() - this.f) + this.a.get(this.e, 0L).longValue()));
            }
            this.f = fq.b() - fp.a(context, "pref1", this.d[i3], 0L);
            this.e = i3;
        } catch (Throwable th) {
            fj.a(th, "ReportUtil", "setLocationMode");
        }
    }

    public final void b(Context context) {
        try {
            long b = fq.b() - this.c;
            int i2 = this.b;
            if (i2 != -1) {
                this.a.append(this.b, Long.valueOf(b + this.a.get(i2, 0L).longValue()));
            }
            long b2 = fq.b() - this.f;
            int i3 = this.e;
            if (i3 != -1) {
                this.a.append(this.e, Long.valueOf(b2 + this.a.get(i3, 0L).longValue()));
            }
            SharedPreferences.Editor a = fp.a(context, "pref1");
            for (int i4 = 0; i4 < this.d.length; i4++) {
                long longValue = this.a.get(i4, 0L).longValue();
                if (longValue > 0 && longValue > fp.a(context, "pref1", this.d[i4], 0L)) {
                    fp.a(a, this.d[i4], longValue);
                }
            }
            fp.a(a);
        } catch (Throwable th) {
            fj.a(th, "ReportUtil", "saveLocationTypeAndMode");
        }
    }

    public final int c(Context context) {
        try {
            long a = fp.a(context, "pref1", this.d[2], 0L);
            long a2 = fp.a(context, "pref1", this.d[0], 0L);
            long a3 = fp.a(context, "pref1", this.d[1], 0L);
            if (a == 0 && a2 == 0 && a3 == 0) {
                return -1;
            }
            long j2 = a2 - a;
            long j3 = a3 - a;
            return a > j2 ? a > j3 ? 2 : 1 : j2 > j3 ? 0 : 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final int d(Context context) {
        try {
            long a = fp.a(context, "pref1", this.d[3], 0L);
            long a2 = fp.a(context, "pref1", this.d[4], 0L);
            long a3 = fp.a(context, "pref1", this.d[5], 0L);
            if (a == 0 && a2 == 0 && a3 == 0) {
                return -1;
            }
            return a > a2 ? a > a3 ? 3 : 5 : a2 > a3 ? 4 : 5;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final void e(Context context) {
        try {
            SharedPreferences.Editor a = fp.a(context, "pref1");
            int i2 = 0;
            while (true) {
                String[] strArr = this.d;
                if (i2 >= strArr.length) {
                    fp.a(a);
                    return;
                } else {
                    fp.a(a, strArr[i2], 0L);
                    i2++;
                }
            }
        } catch (Throwable unused) {
        }
    }
}