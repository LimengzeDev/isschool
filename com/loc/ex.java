package com.loc;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.heytap.mcssdk.constant.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* compiled from: WifiManagerWrapper.java */
public final class ex {
    static long d;
    static long e;
    static long f;
    public static long g;
    static long h;
    private ek E;
    WifiManager a;
    Context i;
    ew t;
    public static HashMap<String, Long> w = new HashMap<>(36);
    public static long x = 0;
    static int y = 0;
    public static long A = 0;
    ArrayList<dy> b = new ArrayList<>();
    ArrayList<dy> c = new ArrayList<>();
    boolean j = false;
    StringBuilder k = null;
    boolean l = true;
    boolean m = true;
    boolean n = true;
    private volatile WifiInfo C = null;
    String o = null;
    TreeMap<Integer, dy> p = null;
    public boolean q = true;
    public boolean r = true;
    public boolean s = false;
    String u = "";
    long v = 0;
    ConnectivityManager z = null;
    private long D = 30000;
    volatile boolean B = false;

    public ex(Context context, WifiManager wifiManager, Handler handler) {
        this.a = wifiManager;
        this.i = context;
        ew ewVar = new ew(context, "wifiAgee", handler);
        this.t = ewVar;
        ewVar.a();
    }

    private void A() {
        try {
            if (fq.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                this.r = this.a.isWifiEnabled();
            }
        } catch (Throwable unused) {
        }
    }

    private boolean B() {
        this.q = v();
        A();
        if (this.q && this.l) {
            if (f == 0) {
                return true;
            }
            if (fq.b() - f >= 4900 && fq.b() - g >= 1500) {
                fq.b();
                return true;
            }
        }
        return false;
    }

    private static boolean a(int i) {
        int i2 = 20;
        try {
            i2 = WifiManager.calculateSignalLevel(i, 20);
        } catch (ArithmeticException e2) {
            fj.a(e2, "Aps", "wifiSigFine");
        }
        return i2 > 0;
    }

    public static boolean a(WifiInfo wifiInfo) {
        return (wifiInfo == null || TextUtils.isEmpty(wifiInfo.getSSID()) || !fq.a(wifiInfo.getBSSID())) ? false : true;
    }

    public static long b() {
        return ((fq.b() - x) / 1000) + 1;
    }

    private void d(boolean z) {
        String valueOf;
        ArrayList<dy> arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (fq.b() - g > Constants.MILLS_OF_HOUR) {
            g();
        }
        if (this.p == null) {
            this.p = new TreeMap<>(Collections.reverseOrder());
        }
        this.p.clear();
        if (this.s && z) {
            try {
                this.c.clear();
            } catch (Throwable unused) {
            }
        }
        int size = this.b.size();
        this.v = 0L;
        for (int i = 0; i < size; i++) {
            dy dyVar = this.b.get(i);
            if (dyVar.h) {
                this.v = dyVar.f;
            }
            if (fq.a(dyVar != null ? dy.a(dyVar.a) : "") && (size <= 20 || a(dyVar.c))) {
                if (this.s && z) {
                    this.c.add(dyVar);
                }
                if (!TextUtils.isEmpty(dyVar.b)) {
                    valueOf = "<unknown ssid>".equals(dyVar.b) ? "unkwn" : String.valueOf(i);
                    this.p.put(Integer.valueOf((dyVar.c * 25) + i), dyVar);
                }
                dyVar.b = valueOf;
                this.p.put(Integer.valueOf((dyVar.c * 25) + i), dyVar);
            }
        }
        this.b.clear();
        for (dy dyVar2 : this.p.values()) {
            this.b.add(dyVar2);
        }
        this.p.clear();
    }

    public static String p() {
        return String.valueOf(fq.b() - g);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0087 A[Catch: all -> 0x0103, SecurityException -> 0x010e, TryCatch #2 {SecurityException -> 0x010e, all -> 0x0103, blocks: (B:4:0x0005, B:6:0x000f, B:8:0x0025, B:10:0x002b, B:12:0x0034, B:13:0x0038, B:15:0x003e, B:16:0x0050, B:18:0x0058, B:23:0x006e, B:25:0x0087, B:27:0x0091, B:29:0x0097, B:31:0x009f, B:33:0x00af, B:37:0x00ba, B:39:0x00dc, B:41:0x00ef, B:42:0x00f1, B:43:0x00fd, B:20:0x0060, B:21:0x0066, B:22:0x0069, B:7:0x0016), top: B:50:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f A[Catch: all -> 0x0103, SecurityException -> 0x010e, TryCatch #2 {SecurityException -> 0x010e, all -> 0x0103, blocks: (B:4:0x0005, B:6:0x000f, B:8:0x0025, B:10:0x002b, B:12:0x0034, B:13:0x0038, B:15:0x003e, B:16:0x0050, B:18:0x0058, B:23:0x006e, B:25:0x0087, B:27:0x0091, B:29:0x0097, B:31:0x009f, B:33:0x00af, B:37:0x00ba, B:39:0x00dc, B:41:0x00ef, B:42:0x00f1, B:43:0x00fd, B:20:0x0060, B:21:0x0066, B:22:0x0069, B:7:0x0016), top: B:50:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<dy> r() {
        List<ScanResult> list;
        long b;
        int size;
        int i;
        if (this.a != null) {
            try {
                if (fq.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                    list = this.a.getScanResults();
                } else {
                    fj.a(new Exception("gst_n_aws"), "OPENSDK_WMW", "gsr_n_aws");
                    list = null;
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    HashMap<String, Long> hashMap = new HashMap<>(36);
                    if (list != null) {
                        for (ScanResult scanResult : list) {
                            hashMap.put(scanResult.BSSID, Long.valueOf(scanResult.timestamp));
                        }
                    }
                    if (w.isEmpty() || !w.equals(hashMap)) {
                        w = hashMap;
                        b = fq.b();
                    }
                    this.o = null;
                    ArrayList arrayList = new ArrayList();
                    this.u = "";
                    this.C = m();
                    if (a(this.C)) {
                        this.u = this.C.getBSSID();
                    }
                    if (list != null && list.size() > 0) {
                        size = list.size();
                        for (i = 0; i < size; i++) {
                            ScanResult scanResult2 = list.get(i);
                            dy dyVar = new dy(!TextUtils.isEmpty(this.u) && this.u.equals(scanResult2.BSSID));
                            dyVar.b = scanResult2.SSID;
                            dyVar.d = scanResult2.frequency;
                            dyVar.e = scanResult2.timestamp;
                            dyVar.a = dy.a(scanResult2.BSSID);
                            dyVar.c = (short) scanResult2.level;
                            if (Build.VERSION.SDK_INT >= 17) {
                                dyVar.g = (short) ((SystemClock.elapsedRealtime() - (scanResult2.timestamp / 1000)) / 1000);
                                if (dyVar.g < 0) {
                                    dyVar.g = (short) 0;
                                }
                            }
                            dyVar.f = fq.b();
                            arrayList.add(dyVar);
                        }
                    }
                    this.t.a((List) arrayList);
                    return arrayList;
                }
                b = fq.b();
                x = b;
                this.o = null;
                ArrayList arrayList2 = new ArrayList();
                this.u = "";
                this.C = m();
                if (a(this.C)) {
                }
                if (list != null) {
                    size = list.size();
                    while (i < size) {
                    }
                }
                this.t.a((List) arrayList2);
                return arrayList2;
            } catch (SecurityException e2) {
                this.o = e2.getMessage();
            } catch (Throwable th) {
                this.o = null;
                fj.a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    private int s() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    private boolean t() {
        long b = fq.b() - d;
        if (b < 4900) {
            return false;
        }
        if (!u() || b >= 9900) {
            if (y > 1) {
                long j = this.D;
                if (j == 30000) {
                    j = fi.n() != -1 ? fi.n() : 30000L;
                }
                if (Build.VERSION.SDK_INT >= 28 && b < j) {
                    return false;
                }
            }
            if (this.a != null) {
                d = fq.b();
                int i = y;
                if (i < 2) {
                    y = i + 1;
                }
                if (fq.c(this.i, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF")) {
                    return this.a.startScan();
                }
                fj.a(new Exception("n_cws"), "OPENSDK_WMW", "wfs_n_cws");
            }
            return false;
        }
        return false;
    }

    private boolean u() {
        if (this.z == null) {
            this.z = (ConnectivityManager) fq.a(this.i, "connectivity");
        }
        return a(this.z);
    }

    private boolean v() {
        if (this.a == null) {
            return false;
        }
        return fq.g(this.i);
    }

    private void w() {
        if (B()) {
            long b = fq.b();
            if (b - e >= Constants.MILLS_OF_EXCEPTION_TIME) {
                this.b.clear();
                h = g;
            }
            x();
            if (b - e >= Constants.MILLS_OF_EXCEPTION_TIME) {
                for (int i = 20; i > 0 && g == h; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private void x() {
        if (B()) {
            try {
                if (t()) {
                    f = fq.b();
                }
            } catch (Throwable th) {
                fj.a(th, "WifiManager", "wifiScan");
            }
        }
    }

    private void y() {
        if (h != g) {
            List<dy> list = null;
            try {
                list = r();
            } catch (Throwable th) {
                fj.a(th, "WifiManager", "updateScanResult");
            }
            h = g;
            if (list == null) {
                this.b.clear();
                return;
            }
            this.b.clear();
            this.b.addAll(list);
        }
    }

    private void z() {
        try {
            if (this.a == null) {
                return;
            }
            int s = s();
            if (this.b == null) {
                this.b = new ArrayList<>();
            }
            if (s == 0 || s == 1 || s == 4) {
                g();
            }
        } catch (Throwable unused) {
        }
    }

    public final ArrayList<dy> a() {
        if (this.s) {
            b(true);
            return this.c;
        }
        return this.c;
    }

    public final void a(ek ekVar) {
        this.E = ekVar;
    }

    public final void a(boolean z) {
        Context context = this.i;
        if (!fi.m() || !this.n || this.a == null || context == null || !z || fq.c() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) fm.a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                fm.a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            fj.a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public final void a(boolean z, boolean z2, boolean z3, long j) {
        this.l = z;
        this.m = z2;
        this.n = z3;
        if (j < Constants.MILLS_OF_EXCEPTION_TIME) {
            this.D = Constants.MILLS_OF_EXCEPTION_TIME;
        } else {
            this.D = j;
        }
    }

    public final boolean a(ConnectivityManager connectivityManager) {
        try {
            if (fq.a(connectivityManager.getActiveNetworkInfo()) == 1) {
                return a(c());
            }
            return false;
        } catch (Throwable th) {
            fj.a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public final void b(boolean z) {
        if (z) {
            w();
        } else {
            x();
        }
        boolean z2 = false;
        if (this.B) {
            this.B = false;
            z();
        }
        y();
        if (fq.b() - g > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
            this.b.clear();
        }
        e = fq.b();
        if (this.b.isEmpty()) {
            g = fq.b();
            List<dy> r = r();
            if (r != null) {
                this.b.addAll(r);
                z2 = true;
            }
        }
        d(z2);
    }

    public final WifiInfo c() {
        try {
            if (this.a != null) {
                if (fq.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                    return this.a.getConnectionInfo();
                }
                fj.a(new Exception("gci_n_aws"), "OPENSDK_WMW", "gci_n_aws");
                return null;
            }
            return null;
        } catch (Throwable th) {
            fj.a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    public final void c(boolean z) {
        g();
        this.b.clear();
        this.t.a(z);
    }

    public final String d() {
        return this.o;
    }

    public final ArrayList<dy> e() {
        if (this.b == null) {
            return null;
        }
        ArrayList<dy> arrayList = new ArrayList<>();
        if (!this.b.isEmpty()) {
            arrayList.addAll(this.b);
        }
        return arrayList;
    }

    public final void f() {
        try {
            this.s = true;
            List<dy> r = r();
            if (r != null) {
                this.b.clear();
                this.b.addAll(r);
            }
            d(true);
        } catch (Throwable unused) {
        }
    }

    public final void g() {
        this.C = null;
        this.b.clear();
    }

    public final void h() {
        A = System.currentTimeMillis();
        ek ekVar = this.E;
        if (ekVar != null) {
            ekVar.b();
        }
    }

    public final void i() {
        if (this.a != null && fq.b() - g > 4900) {
            g = fq.b();
        }
    }

    public final void j() {
        if (this.a == null) {
            return;
        }
        this.B = true;
    }

    public final boolean k() {
        return this.q;
    }

    public final boolean l() {
        return this.r;
    }

    public final WifiInfo m() {
        this.C = c();
        return this.C;
    }

    public final boolean n() {
        return this.j;
    }

    public final String o() {
        boolean z;
        String str;
        StringBuilder sb = this.k;
        if (sb == null) {
            this.k = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        this.j = false;
        int size = this.b.size();
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i < size) {
            String a = dy.a(this.b.get(i).a);
            if (!this.m && !"<unknown ssid>".equals(this.b.get(i).b)) {
                z2 = true;
            }
            if (TextUtils.isEmpty(this.u) || !this.u.equals(a)) {
                z = z3;
                str = "nb";
            } else {
                str = "access";
                z = true;
            }
            this.k.append(String.format(Locale.US, "#%s,%s", a, str));
            i++;
            z3 = z;
        }
        if (this.b.size() == 0) {
            z2 = true;
        }
        if (!this.m && !z2) {
            this.j = true;
        }
        if (!z3 && !TextUtils.isEmpty(this.u)) {
            StringBuilder sb2 = this.k;
            sb2.append("#");
            sb2.append(this.u);
            this.k.append(",access");
        }
        return this.k.toString();
    }

    public final long q() {
        return this.v;
    }
}