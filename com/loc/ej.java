package com.loc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.hcnetsdk.jna.HCNetSDKByJNA;
import com.heytap.mcssdk.constant.Constants;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: Aps.java */
public final class ej {
    static int C = -1;
    private static boolean M = false;
    boolean H;
    private Handler P;
    private ev Q;
    private String R;
    private ek T;
    public static String[] F = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static String G = "android.permission.ACCESS_BACKGROUND_LOCATION";
    private static volatile boolean S = false;
    Context a = null;
    ConnectivityManager b = null;
    ex c = null;
    et d = null;
    ez e = null;
    fg f = null;
    ArrayList<dy> g = new ArrayList<>();
    a h = null;
    AMapLocationClientOption i = new AMapLocationClientOption();
    eo j = null;
    long k = 0;
    private int K = 0;
    fh l = null;
    boolean m = false;
    private String L = null;
    fe n = null;
    StringBuilder o = new StringBuilder();
    boolean p = true;
    boolean q = true;
    AMapLocationClientOption.GeoLanguage r = AMapLocationClientOption.GeoLanguage.DEFAULT;
    boolean s = true;
    boolean t = false;
    WifiInfo u = null;
    boolean v = true;
    private String N = null;
    StringBuilder w = null;
    boolean x = false;
    public boolean y = false;
    int z = 12;
    private boolean O = true;
    eq A = null;
    boolean B = false;
    en D = null;
    String E = null;
    IntentFilter I = null;
    LocationManager J = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Aps.java */
    /* renamed from: com.loc.ej$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AMapLocationClientOption.GeoLanguage.values().length];
            a = iArr;
            try {
                iArr[AMapLocationClientOption.GeoLanguage.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AMapLocationClientOption.GeoLanguage.ZH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AMapLocationClientOption.GeoLanguage.EN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Aps.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (!action.equals("android.net.wifi.SCAN_RESULTS")) {
                    if (!action.equals("android.net.wifi.WIFI_STATE_CHANGED") || ej.this.c == null) {
                        return;
                    }
                    ej.this.c.j();
                    return;
                }
                if (ej.this.c != null) {
                    ej.this.c.i();
                }
                try {
                    if (intent.getExtras() == null || !intent.getExtras().getBoolean("resultsUpdated", true) || ej.this.c == null) {
                        return;
                    }
                    ej.this.c.h();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                fj.a(th, "Aps", "onReceive");
            }
        }
    }

    public ej(boolean z) {
        this.H = z;
    }

    private static eo a(int i, String str) {
        eo eoVar = new eo("");
        eoVar.setErrorCode(i);
        eoVar.setLocationDetail(str);
        if (i == 15) {
            fo.a((String) null, 2151);
        }
        return eoVar;
    }

    private eo a(eo eoVar, bm bmVar, ei eiVar) {
        if (bmVar != null) {
            try {
                if (bmVar.a != null && bmVar.a.length != 0) {
                    fg fgVar = new fg();
                    String str = new String(bmVar.a, C.UTF8_NAME);
                    if (str.contains("\"status\":\"0\"")) {
                        eo a2 = fgVar.a(str, this.a, bmVar, eiVar);
                        a2.h(this.w.toString());
                        return a2;
                    } else if (str.contains("</body></html>")) {
                        eoVar.setErrorCode(5);
                        ex exVar = this.c;
                        if (exVar == null || !exVar.a(this.b)) {
                            eiVar.f("#0502");
                            this.o.append("请求可能被劫持了#0502");
                            fo.a((String) null, 2052);
                        } else {
                            eiVar.f("#0501");
                            this.o.append("您连接的是一个需要登录的网络，请确认已经登入网络#0501");
                            fo.a((String) null, 2051);
                        }
                        eoVar.setLocationDetail(this.o.toString());
                        return eoVar;
                    } else {
                        return null;
                    }
                }
            } catch (Throwable th) {
                eoVar.setErrorCode(4);
                fj.a(th, "Aps", "checkResponseEntity");
                eiVar.f("#0403");
                StringBuilder sb = this.o;
                sb.append("check response exception ex is" + th.getMessage() + "#0403");
                eoVar.setLocationDetail(this.o.toString());
                return eoVar;
            }
        }
        eoVar.setErrorCode(4);
        this.o.append("网络异常,请求异常#0403");
        eiVar.f("#0403");
        eoVar.h(this.w.toString());
        eoVar.setLocationDetail(this.o.toString());
        if (bmVar != null) {
            fo.a(bmVar.d, 2041);
        }
        return eoVar;
    }

    private StringBuilder a(StringBuilder sb) {
        if (sb == null) {
            sb = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        sb.append(this.d.m());
        sb.append(this.c.o());
        return sb;
    }

    private boolean a(long j) {
        if (!this.O) {
            this.O = true;
            return false;
        }
        if (fq.b() - j < 800) {
            if ((fq.a(this.j) ? fq.a() - this.j.getTime() : 0L) <= Constants.MILLS_OF_EXCEPTION_TIME) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0106 A[Catch: all -> 0x01fb, TRY_LEAVE, TryCatch #0 {all -> 0x01fb, blocks: (B:10:0x0052, B:12:0x007b, B:16:0x0086, B:18:0x008e, B:21:0x0096, B:22:0x0098, B:24:0x009e, B:25:0x00a8, B:29:0x00b1, B:31:0x00c4, B:33:0x00c8, B:34:0x00d2, B:37:0x00e8, B:39:0x00ee, B:41:0x00f2, B:44:0x0102, B:46:0x0106, B:42:0x00f9, B:43:0x00ff), top: B:100:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private eo b(boolean z, ei eiVar) {
        StringBuilder sb;
        StringBuilder sb2;
        String str;
        ek ekVar;
        String str2;
        eo a2;
        try {
            if (TextUtils.isEmpty(this.R)) {
                this.R = x.b(o.a(this.a) + "," + o.h(this.a));
            }
            StringBuilder sb3 = this.o;
            sb3.append("#id:");
            sb3.append(this.R);
        } catch (Throwable unused) {
        }
        eo eoVar = new eo("");
        try {
            byte[] m = m();
            long b = fq.b();
            this.k = b;
            eiVar.a(b);
            try {
                fj.c(this.a);
                ff a3 = this.n.a(this.a, m, fj.a(), fj.b(), z);
                a3.b();
                String c = a3.c();
                m.a(this.a);
                boolean z2 = !TextUtils.isEmpty(c) && c.contains("dualstack");
                int i = fc.a;
                if (m.a() && m.c() && z2) {
                    i = fc.b;
                }
                String a4 = m.b() ? null : fc.a(this.a).a(a3, i);
                eiVar.a(i == fc.b ? "v6" : "v4");
                bm a5 = this.n.a(a3);
                long b2 = fq.b();
                if (!TextUtils.isEmpty(a4)) {
                    if (a5.f) {
                        fc.a(this.a).a(false, i);
                        fc.a(this.a).a(i);
                    } else {
                        fc.a(this.a).a(true, i);
                    }
                }
                if (a5 != null && !TextUtils.isEmpty(a4)) {
                    if (!a5.f) {
                        eiVar.b(a4);
                        eiVar.c("SUCCESS");
                        ekVar = this.T;
                        if (ekVar != null) {
                            ekVar.d();
                        }
                        eiVar.b(b2);
                        if (a5 == null) {
                            if (!TextUtils.isEmpty(a5.c)) {
                                StringBuilder sb4 = this.o;
                                sb4.append("#csid:" + a5.c);
                            }
                            str2 = a5.d;
                            eoVar.h(this.w.toString());
                        } else {
                            str2 = "";
                        }
                        a2 = a(eoVar, a5, eiVar);
                        if (a2 == null) {
                            return a2;
                        }
                        byte[] b3 = ey.b(a5.a);
                        if (b3 == null) {
                            eoVar.setErrorCode(5);
                            eiVar.f("#0503");
                            this.o.append("解密数据失败#0503");
                            eoVar.setLocationDetail(this.o.toString());
                            fo.a(str2, 2053);
                            return eoVar;
                        }
                        eo a6 = this.f.a(eoVar, b3, eiVar);
                        if (fq.a(a6)) {
                            c(a6);
                            a6.setOffset(this.q);
                            a6.a(this.p);
                            a6.f(String.valueOf(this.r));
                            a6.e("new");
                            a6.setLocationDetail(this.o.toString());
                            this.E = a6.a();
                            return a6;
                        }
                        String b4 = a6.b();
                        this.L = b4;
                        fo.a(str2, !TextUtils.isEmpty(b4) ? 2062 : 2061);
                        a6.setErrorCode(6);
                        eiVar.f("#0601");
                        StringBuilder sb5 = this.o;
                        StringBuilder sb6 = new StringBuilder("location faile retype:");
                        sb6.append(a6.d());
                        sb6.append(" rdesc:");
                        sb6.append(TextUtils.isEmpty(this.L) ? "" : this.L);
                        sb6.append("#0601");
                        sb5.append(sb6.toString());
                        a6.h(this.w.toString());
                        a6.setLocationDetail(this.o.toString());
                        return a6;
                    }
                    eiVar.b(a4);
                    eiVar.c("FAIL");
                }
                eiVar.d("SUCCESS");
                ekVar = this.T;
                if (ekVar != null) {
                }
                eiVar.b(b2);
                if (a5 == null) {
                }
                a2 = a(eoVar, a5, eiVar);
                if (a2 == null) {
                }
            } catch (Throwable th) {
                fq.b();
                eiVar.d("FAIL");
                fc.a(this.a).a(false, fc.a);
                fj.a(th, "Aps", "getApsLoc req");
                fo.a("/mobile/binary", th);
                if (fq.d(this.a)) {
                    if (th instanceof k) {
                        k kVar = th;
                        if (kVar.a().contains("网络异常状态码")) {
                            eiVar.f("#0404");
                            StringBuilder sb7 = this.o;
                            sb7.append("网络异常，状态码错误#0404");
                            sb7.append(kVar.f());
                            eo a7 = a(4, this.o.toString());
                            a7.h(this.w.toString());
                            return a7;
                        } else if (kVar.f() == 23 || Math.abs((fq.b() - this.k) - this.i.getHttpTimeOut()) < 500) {
                            eiVar.f("#0402");
                            sb2 = this.o;
                            str = "网络异常，连接超时#0402";
                        } else {
                            sb = new StringBuilder("#0403,");
                        }
                    } else {
                        sb = new StringBuilder("#0403,");
                    }
                    sb.append(th.getMessage());
                    eiVar.f(sb.toString());
                    this.o.append("网络异常,请求异常#0403");
                    eo a72 = a(4, this.o.toString());
                    a72.h(this.w.toString());
                    return a72;
                }
                eiVar.f("#0401");
                sb2 = this.o;
                str = "网络异常，未连接到网络，请连接网络#0401";
                sb2.append(str);
                eo a722 = a(4, this.o.toString());
                a722.h(this.w.toString());
                return a722;
            }
        } catch (Throwable th2) {
            eiVar.f("#0301");
            StringBuilder sb8 = this.o;
            sb8.append("get parames error:" + th2.getMessage() + "#0301");
            fo.a((String) null, 2031);
            eo a8 = a(3, this.o.toString());
            a8.h(this.w.toString());
            return a8;
        }
    }

    private void b(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(x.c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.m = true;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x01c8, code lost:
        if (com.loc.fq.f(r16.a) == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01d9, code lost:
        if (com.loc.fq.f(r16.a) == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01db, code lost:
        r16.o.append("或后台运行没有后台定位权限");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e0, code lost:
        r1 = r16.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0260, code lost:
        if (r16.v == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x029b, code lost:
        if (r16.v == false) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:148:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String c(ei eiVar) {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String str2;
        StringBuilder sb3;
        StringBuilder sb4;
        String str3;
        int h = this.d.h();
        es e = this.d.e();
        es f = this.d.f();
        ArrayList<dy> arrayList = this.g;
        boolean z = arrayList == null || arrayList.isEmpty();
        String str4 = "";
        if (e == null && f == null && z) {
            if (this.b == null) {
                this.b = (ConnectivityManager) fq.a(this.a, "connectivity");
            }
            if (fq.c() >= 31) {
                if (fq.a(this.a) && !this.c.l()) {
                    this.z = 18;
                    this.o.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1802");
                    fo.a((String) null, (int) HCNetSDKByJNA.NET_DVR_GET_VERIFY_HOLIDAY_GROUP);
                    eiVar.f("#1802");
                    return "";
                }
            } else if (fq.a(this.a) && !this.c.k()) {
                this.z = 18;
                this.o.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1801");
                fo.a((String) null, (int) HCNetSDKByJNA.NET_DVR_GET_VERIFY_HOLIDAY_GROUP);
                eiVar.f("#1801");
                return "";
            }
            if (fq.c() >= 28) {
                if (this.J == null) {
                    this.J = (LocationManager) this.a.getApplicationContext().getSystemService("location");
                }
                if (!((Boolean) fm.a(this.J, "isLocationEnabled", new Object[0])).booleanValue()) {
                    this.z = 12;
                    this.o.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                    eiVar.f("#1206");
                    fo.a((String) null, 2121);
                    return "";
                }
            }
            if (!fq.e(this.a)) {
                this.z = 12;
                this.o.append("定位权限被禁用,请授予应用定位权限#1201");
                eiVar.f("#1201");
                fo.a((String) null, 2121);
                return "";
            } else if (fq.c() >= 24 && fq.c() < 28 && Settings.Secure.getInt(this.a.getContentResolver(), "location_mode", 0) == 0) {
                this.z = 12;
                eiVar.f("#1206");
                this.o.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                fo.a((String) null, 2121);
                return "";
            } else {
                String k = this.d.k();
                String d = this.c.d();
                if (this.c.a(this.b) && d != null) {
                    this.z = 12;
                    eiVar.f("#1202");
                    this.o.append("获取基站与获取WIFI的权限都被禁用，请在安全软件中打开应用的定位权限#1202");
                    fo.a((String) null, 2121);
                    return "";
                } else if (k != null) {
                    this.z = 12;
                    if (this.c.k()) {
                        eiVar.f("#1205");
                        sb4 = this.o;
                        str3 = "获取的WIFI列表为空，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限#1205";
                    } else {
                        eiVar.f("#1204");
                        sb4 = this.o;
                        str3 = "WIFI开关关闭，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限或者打开WIFI开关#1204";
                    }
                    sb4.append(str3);
                    fo.a((String) null, 2121);
                    return "";
                } else if (!this.c.k() && !this.d.n()) {
                    this.z = 19;
                    eiVar.f("#1901");
                    this.o.append("没有检查到SIM卡，并且WIFI开关关闭，请打开WIFI开关或者插入SIM卡#1901");
                    fo.a((String) null, (int) HCNetSDKByJNA.NET_DVR_SET_VERIFY_HOLIDAY_GROUP);
                    return "";
                } else {
                    if (this.c.k()) {
                        str2 = "#1302";
                        eiVar.f("#1302");
                        if (this.c.c() != null) {
                            this.o.append("获取到的基站和WIFI信息均为空，请检查是否授予APP定位权限");
                        } else {
                            this.o.append("获取到的基站和WIFI信息均为空，请移动到有WIFI的区域，若确定当前区域有WIFI，请检查是否授予APP定位权限");
                        }
                    } else {
                        eiVar.f("#1301");
                        sb3 = this.o;
                        str2 = "获取到的基站为空，并且关闭了WIFI开关，请您打开WIFI开关再发起定位#1301";
                    }
                    sb3.append(str2);
                    this.z = 13;
                    fo.a((String) null, (int) HCNetSDKByJNA.NET_DVR_SET_CARD_RIGHT_HOLIDAY_PLAN);
                    return "";
                }
            }
        }
        WifiInfo m = this.c.m();
        this.u = m;
        this.v = ex.a(m);
        String str5 = "cgi";
        if (h != 0) {
            if (h != 1) {
                if (h != 2) {
                    this.z = 11;
                    fo.a((String) null, 2111);
                    eiVar.f("#1101");
                    this.o.append("get cgi failure#1101");
                } else if (e != null) {
                    sb2 = new StringBuilder();
                    sb2.append(e.a);
                    sb2.append("#");
                    sb2.append(e.b);
                    sb2.append("#");
                    sb2.append(e.h);
                    sb2.append("#");
                    sb2.append(e.i);
                    sb2.append("#");
                    sb2.append(e.j);
                    sb2.append("#");
                    sb2.append("network");
                    sb2.append("#");
                    if (this.g.isEmpty()) {
                    }
                    str5 = "cgiwifi";
                    sb2.append(str5);
                }
            } else if (e != null) {
                sb2 = new StringBuilder();
                sb2.append(e.a);
                sb2.append("#");
                sb2.append(e.b);
                sb2.append("#");
                sb2.append(e.c);
                sb2.append("#");
                sb2.append(e.d);
                sb2.append("#");
                sb2.append("network");
                sb2.append("#");
                if (this.g.isEmpty()) {
                }
                str5 = "cgiwifi";
                sb2.append(str5);
            }
            if (TextUtils.isEmpty(str4)) {
                return str4;
            }
            if (!str4.startsWith("#")) {
                str4 = "#" + str4;
            }
            return fq.e() + str4;
        }
        boolean z2 = !this.g.isEmpty() || this.v;
        boolean z3 = f != null;
        if (!z3) {
            if (this.v && this.g.isEmpty()) {
                this.z = 2;
                eiVar.f("#0201");
                this.o.append("当前基站为伪基站，并且WIFI权限被禁用，请在安全软件中打开应用的定位权限#0201");
                fo.a((String) null, 2021);
                return "";
            } else if (this.g.size() == 1) {
                this.z = 2;
                if (!this.v) {
                    eiVar.f("#0202");
                    this.o.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                    fo.a((String) null, 2022);
                    return "";
                } else if (this.g.get(0).h) {
                    eiVar.f("#0202");
                    this.o.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                    fo.a((String) null, 2021);
                    return "";
                }
            }
        }
        String format = String.format(Locale.US, "#%s#", "network");
        if (z3) {
            sb2 = new StringBuilder();
            sb2.append(f.b());
            str5 = (!this.g.isEmpty() || this.v) ? "cgiwifi" : "cgiwifi";
            sb2.append("network");
            sb2.append("#");
            sb2.append(str5);
        } else if (z2) {
            sb2 = new StringBuilder();
            sb2.append(format);
            sb2.append("wifi");
        } else {
            this.z = 2;
            if (this.c.k()) {
                eiVar.f("#0204");
                sb = this.o;
                str = "当前基站为伪基站,并且没有搜索到WIFI，请移动到WIFI比较丰富的区域#0204";
            } else {
                eiVar.f("#0203");
                sb = this.o;
                str = "当前基站为伪基站,并且关闭了WIFI开关，请在设置中打开WIFI开关#0203";
            }
            sb.append(str);
            fo.a((String) null, 2022);
            if (TextUtils.isEmpty(str4)) {
            }
        }
        str4 = sb2.toString();
        if (TextUtils.isEmpty(str4)) {
        }
    }

    private static void c(eo eoVar) {
        if (eoVar.getErrorCode() == 0 && eoVar.getLocationType() == 0) {
            if ("-5".equals(eoVar.d()) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(eoVar.d()) || "2".equals(eoVar.d()) || "14".equals(eoVar.d()) || "24".equals(eoVar.d()) || "-1".equals(eoVar.d())) {
                eoVar.setLocationType(5);
            } else {
                eoVar.setLocationType(6);
            }
        }
    }

    private void d(eo eoVar) {
        if (eoVar != null) {
            this.j = eoVar;
        }
    }

    private void i() {
        if (this.n != null) {
            try {
                if (this.i == null) {
                    this.i = new AMapLocationClientOption();
                }
                this.n.a(this.i.getHttpTimeOut(), this.i.getLocationProtocol().equals(AMapLocationClientOption.AMapLocationProtocol.HTTPS), j());
            } catch (Throwable unused) {
            }
        }
    }

    private int j() {
        int i;
        if (this.i.getGeoLanguage() != null && (i = AnonymousClass1.a[this.i.getGeoLanguage().ordinal()]) != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
        }
        return 0;
    }

    private void k() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AMapLocationClientOption.GeoLanguage geoLanguage = AMapLocationClientOption.GeoLanguage.DEFAULT;
        boolean z5 = true;
        try {
            geoLanguage = this.i.getGeoLanguage();
            z = this.i.isNeedAddress();
            try {
                z3 = this.i.isOffset();
                try {
                    z4 = this.i.isLocationCacheEnable();
                } catch (Throwable unused) {
                    z5 = z3;
                    z2 = true;
                    boolean z6 = z2;
                    z3 = z5;
                    z4 = z6;
                    this.q = z3;
                    this.p = z;
                    this.s = z4;
                    this.r = geoLanguage;
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            z = true;
        }
        try {
            this.t = this.i.isOnceLocationLatest();
            this.B = this.i.isSensorEnable();
            if (z3 != this.q || z != this.p || z4 != this.s || geoLanguage != this.r) {
                r();
            }
        } catch (Throwable unused4) {
            z2 = z4;
            z5 = z3;
            boolean z62 = z2;
            z3 = z5;
            z4 = z62;
            this.q = z3;
            this.p = z;
            this.s = z4;
            this.r = geoLanguage;
        }
        this.q = z3;
        this.p = z;
        this.s = z4;
        this.r = geoLanguage;
    }

    private void l() {
        try {
            if (this.h == null) {
                this.h = new a();
            }
            if (this.I == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.I = intentFilter;
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.I.addAction("android.net.wifi.SCAN_RESULTS");
            }
            this.a.registerReceiver(this.h, this.I);
        } catch (Throwable th) {
            fj.a(th, "Aps", "initBroadcastListener");
        }
    }

    private byte[] m() throws Throwable {
        if (this.l == null) {
            this.l = new fh();
        }
        if (this.i == null) {
            this.i = new AMapLocationClientOption();
        }
        this.l.a(this.a, this.i.isNeedAddress(), this.i.isOffset(), this.d, this.c, this.b, this.E, this.Q);
        return this.l.a();
    }

    private boolean n() {
        return this.k == 0 || fq.b() - this.k > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
    }

    private void o() {
        ex exVar = this.c;
        if (exVar == null) {
            return;
        }
        exVar.a(this.m);
    }

    private boolean p() {
        ArrayList<dy> e = this.c.e();
        this.g = e;
        return e == null || e.size() <= 0;
    }

    private void q() {
        if (this.N != null) {
            this.N = null;
        }
        StringBuilder sb = this.w;
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    private void r() {
        try {
            ez ezVar = this.e;
            if (ezVar != null) {
                ezVar.a();
            }
            d(null);
            this.O = false;
            en enVar = this.D;
            if (enVar != null) {
                enVar.a();
            }
        } catch (Throwable th) {
            fj.a(th, "Aps", "cleanCache");
        }
    }

    public final eo a(double d, double d2) {
        try {
            String a2 = this.n.a(this.a, d, d2);
            if (a2.contains("\"status\":\"1\"")) {
                eo a3 = this.f.a(a2);
                a3.setLatitude(d);
                a3.setLongitude(d2);
                return a3;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:45|(1:47)(2:75|(1:77)(9:78|(1:80)|49|50|(2:53|(1:55)(2:56|(1:58)(2:59|(1:61)(1:62))))|63|(3:65|(1:71)(1:69)|70)|72|73))|48|49|50|(2:53|(0)(0))|63|(0)|72|73) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:20|(2:22|(1:24)(1:25))|26|(2:27|28)|(6:33|34|35|36|37|(2:39|40)(2:41|(2:43|44)(10:45|(1:47)(2:75|(1:77)(9:78|(1:80)|49|50|(2:53|(1:55)(2:56|(1:58)(2:59|(1:61)(1:62))))|63|(3:65|(1:71)(1:69)|70)|72|73))|48|49|50|(2:53|(0)(0))|63|(0)|72|73)))|85|34|35|36|37|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
        com.loc.fj.a(r0, "Aps", "getLocation getCgiListParam");
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:60:0x0154, B:63:0x015a, B:65:0x0164, B:68:0x016e, B:71:0x0178, B:72:0x017d), top: B:86:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eo a(ei eiVar) throws Throwable {
        String c;
        float f;
        eq eqVar;
        long b;
        boolean z;
        d();
        eiVar.e("conitue");
        if (this.a == null) {
            eiVar.f("#0101");
            this.o.append("context is null#0101");
            return a(1, this.o.toString());
        }
        int i = this.K + 1;
        this.K = i;
        if (i == 1) {
            o();
        }
        if (a(this.k) && fq.a(this.j)) {
            if (this.s && fi.a(this.j.getTime())) {
                this.j.setLocationType(2);
            }
            return this.j;
        }
        eq eqVar2 = this.A;
        if (eqVar2 != null) {
            if (this.B) {
                eqVar2.a();
            } else {
                eqVar2.b();
            }
        }
        try {
        } catch (Throwable th) {
            fj.a(th, "Aps", "getLocation getScanResultsParam");
        }
        if (!this.i.isOnceLocationLatest() && this.i.isOnceLocation()) {
            z = false;
            this.c.b(z);
            this.g = this.c.e();
            this.d.a(false, p());
            c = c(eiVar);
            this.N = c;
            if (TextUtils.isEmpty(c)) {
                this.w = a(this.w);
                if (this.c.n()) {
                    eo a2 = a(15, "networkLocation has been mocked!#1502");
                    eiVar.f("#1502");
                    a2.setMock(true);
                    a2.setTrustedLevel(4);
                    return a2;
                }
                eo a3 = this.e.a(this.d, n(), this.j, this.c, this.w, this.N, this.a, false);
                if (fq.a(a3)) {
                    a3.setTrustedLevel(2);
                } else {
                    a3 = b(true, eiVar);
                    if (!fq.a(a3)) {
                        eo a4 = this.e.a(this.d, false, this.j, this.c, this.w, this.N, this.a, true);
                        if (fq.a(a4)) {
                            eiVar.f("#0001");
                            a4.setTrustedLevel(2);
                            d(a4);
                            a3 = a4;
                        }
                        if (this.c != null && a3 != null) {
                            b = ex.b();
                            if (b > 15) {
                                a3.setTrustedLevel(1);
                            } else if (b <= 120) {
                                a3.setTrustedLevel(2);
                            } else if (b <= 600) {
                                a3.setTrustedLevel(3);
                            } else {
                                a3.setTrustedLevel(4);
                            }
                        }
                        this.e.a(this.N, this.w, a3, this.a, true);
                        fq.a(a3);
                        StringBuilder sb = this.w;
                        sb.delete(0, sb.length());
                        if (a3 != null) {
                            if (!this.B || (eqVar = this.A) == null) {
                                a3.setAltitude(0.0d);
                                f = 0.0f;
                                a3.setBearing(0.0f);
                            } else {
                                a3.setAltitude(eqVar.c());
                                a3.setBearing(this.A.d());
                                f = (float) this.A.e();
                            }
                            a3.setSpeed(f);
                        }
                        d(a3);
                        return this.j;
                    }
                    a3.e("new");
                    this.e.a(this.w.toString());
                    this.e.a(this.d.e());
                }
                d(a3);
                if (this.c != null) {
                    b = ex.b();
                    if (b > 15) {
                    }
                }
                this.e.a(this.N, this.w, a3, this.a, true);
                fq.a(a3);
                StringBuilder sb2 = this.w;
                sb2.delete(0, sb2.length());
                if (a3 != null) {
                }
                d(a3);
                return this.j;
            }
            return a(this.z, this.o.toString());
        }
        z = true;
        this.c.b(z);
        this.g = this.c.e();
        this.d.a(false, p());
        c = c(eiVar);
        this.N = c;
        if (TextUtils.isEmpty(c)) {
        }
    }

    public final eo a(eo eoVar) {
        this.D.a(this.s);
        return this.D.a(eoVar);
    }

    public final eo a(boolean z) {
        int i;
        String sb;
        if (this.c.n()) {
            i = 15;
            sb = "networkLocation has been mocked!#1502";
        } else if (!TextUtils.isEmpty(this.N)) {
            eo a2 = this.e.a(this.a, this.N, this.w, true, z);
            if (fq.a(a2)) {
                d(a2);
            }
            return a2;
        } else {
            i = this.z;
            sb = this.o.toString();
        }
        return a(i, sb);
    }

    public final eo a(boolean z, ei eiVar) {
        eiVar.e(z ? "statics" : "first");
        if (this.a == null) {
            eiVar.f("#0101");
            this.o.append("context is null#0101");
            fo.a((String) null, 2011);
            return a(1, this.o.toString());
        } else if (this.c.n()) {
            eiVar.f("#1502");
            return a(15, "networkLocation has been mocked!#1502");
        } else {
            b();
            if (TextUtils.isEmpty(this.N)) {
                return a(this.z, this.o.toString());
            }
            eo b = b(z, eiVar);
            if (fq.a(b) && !S) {
                this.e.a(this.w.toString());
                this.e.a(this.d.e());
                d(b);
            }
            S = true;
            return b;
        }
    }

    public final void a() {
        et etVar = this.d;
        if (etVar != null) {
            etVar.b();
        }
    }

    public final void a(Context context) {
        try {
            if (this.a != null) {
                return;
            }
            this.D = new en();
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            fq.b(applicationContext);
            if (this.c == null) {
                this.c = new ex(this.a, (WifiManager) fq.a(this.a, "wifi"), this.P);
            }
            if (this.d == null) {
                this.d = new et(this.a, this.P);
            }
            this.Q = new ev(context, this.P);
            if (this.e == null) {
                this.e = new ez();
            }
            if (this.f == null) {
                this.f = new fg();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            fj.a(th, "Aps", "initBase");
        }
    }

    public final void a(Handler handler) {
        this.P = handler;
    }

    public final void a(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() != 0) {
            return;
        }
        eu euVar = new eu();
        euVar.a = aMapLocation.getLocationType();
        euVar.d = aMapLocation.getTime();
        euVar.e = (int) aMapLocation.getAccuracy();
        euVar.b = aMapLocation.getLatitude();
        euVar.c = aMapLocation.getLongitude();
        if (aMapLocation.getLocationType() == 1) {
            this.Q.a(euVar);
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.i = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.i = new AMapLocationClientOption();
        }
        ex exVar = this.c;
        if (exVar != null) {
            this.i.isWifiActiveScan();
            exVar.a(this.i.isWifiScan(), this.i.isMockEnable(), AMapLocationClientOption.isOpenAlwaysScanWifi(), aMapLocationClientOption.getScanWifiInterval());
        }
        i();
        ez ezVar = this.e;
        if (ezVar != null) {
            ezVar.a(this.i);
        }
        fg fgVar = this.f;
        if (fgVar != null) {
            fgVar.a(this.i);
        }
        k();
    }

    public final void a(eo eoVar, int i) {
        if (eoVar != null && eoVar.getErrorCode() == 0) {
            eu euVar = new eu();
            euVar.d = eoVar.getTime();
            euVar.e = (int) eoVar.getAccuracy();
            euVar.b = eoVar.getLatitude();
            euVar.c = eoVar.getLongitude();
            euVar.a = i;
            euVar.g = Integer.parseInt(eoVar.d());
            euVar.h = eoVar.l();
            this.Q.b(euVar);
        }
    }

    public final void b() {
        this.n = fe.a(this.a);
        i();
        if (this.b == null) {
            this.b = (ConnectivityManager) fq.a(this.a, "connectivity");
        }
        if (this.l == null) {
            this.l = new fh();
        }
    }

    public final void b(ei eiVar) {
        try {
        } catch (Throwable th) {
            fj.a(th, "Aps", "initFirstLocateParam");
        }
        if (this.x) {
            return;
        }
        q();
        if (this.t) {
            l();
        }
        this.c.b(this.t);
        this.g = this.c.e();
        this.d.a(true, p());
        String c = c(eiVar);
        this.N = c;
        if (!TextUtils.isEmpty(c)) {
            this.w = a(this.w);
        }
        this.x = true;
    }

    public final void b(eo eoVar) {
        if (fq.a(eoVar)) {
            this.e.a(this.N, this.w, eoVar, this.a, true);
        }
    }

    public final void c() {
        if (this.A == null) {
            this.A = new eq(this.a);
        }
        l();
        this.c.b(false);
        this.g = this.c.e();
        this.d.a(false, p());
        this.e.a(this.a);
        b(this.a);
        this.y = true;
    }

    public final void d() {
        if (this.o.length() > 0) {
            StringBuilder sb = this.o;
            sb.delete(0, sb.length());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        et etVar;
        ex exVar;
        ArrayList<dy> arrayList;
        eq eqVar;
        a aVar;
        this.E = null;
        this.x = false;
        this.y = false;
        ez ezVar = this.e;
        if (ezVar != null) {
            ezVar.b(this.a);
        }
        en enVar = this.D;
        if (enVar != null) {
            enVar.a();
        }
        if (this.f != null) {
            this.f = null;
        }
        ev evVar = this.Q;
        if (evVar != null) {
            evVar.a(this.H);
        }
        try {
            Context context = this.a;
            if (context != null && (aVar = this.h) != null) {
                context.unregisterReceiver(aVar);
            }
        } finally {
            try {
                etVar = this.d;
                if (etVar != null) {
                }
                exVar = this.c;
                if (exVar != null) {
                }
                arrayList = this.g;
                if (arrayList != null) {
                }
                eqVar = this.A;
                if (eqVar != null) {
                }
                this.j = null;
                this.a = null;
                this.w = null;
                this.J = null;
            } finally {
            }
        }
        etVar = this.d;
        if (etVar != null) {
            etVar.a(this.H);
        }
        exVar = this.c;
        if (exVar != null) {
            exVar.c(this.H);
        }
        arrayList = this.g;
        if (arrayList != null) {
            arrayList.clear();
        }
        eqVar = this.A;
        if (eqVar != null) {
            eqVar.f();
        }
        this.j = null;
        this.a = null;
        this.w = null;
        this.J = null;
    }

    public final void f() {
        ek ekVar = this.T;
        if (ekVar != null) {
            ekVar.d();
        }
    }

    public final void g() {
        try {
            if (this.a == null) {
                return;
            }
            if (this.T == null) {
                this.T = new ek(this.a);
            }
            this.T.a(this.d, this.c, this.P);
        } catch (Throwable th) {
            an.b(th, "as", "stc");
        }
    }

    public final void h() {
        ek ekVar = this.T;
        if (ekVar != null) {
            ekVar.a();
        }
    }
}