package cn.jiguang.v;

import android.content.Context;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import cn.jiguang.api.JCoreManager;
import com.amap.api.services.geocoder.GeocodeSearch;
import java.util.List;

public class b {
    protected Location a;
    public Context b;
    public h c;
    public long d = 0;
    public long e = 0;
    public int f = 0;
    private LocationManager g;
    private boolean h;
    private GpsStatus.Listener i;
    private GnssStatus.Callback j;

    public b(Context context) {
        this.b = JCoreManager.getAppContext(context);
        this.g = (LocationManager) context.getSystemService("location");
        if (Build.VERSION.SDK_INT < 24 || context.getApplicationInfo().targetSdkVersion < 31) {
            this.i = new c(this);
        } else {
            this.j = new a(this);
        }
    }

    private boolean a(Context context, String str) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean c() {
        LocationManager locationManager;
        try {
            if (d() && (locationManager = this.g) != null) {
                if (!locationManager.isProviderEnabled(GeocodeSearch.GPS) && !this.g.isProviderEnabled("network")) {
                    if (!this.g.isProviderEnabled("passive")) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean d() {
        return cn.jiguang.ah.d.a(this.b, "android.permission.ACCESS_FINE_LOCATION") && cn.jiguang.ah.d.a(this.b, "android.permission.ACCESS_COARSE_LOCATION") && a(this.b, "android.permission.ACCESS_FINE_LOCATION") && a(this.b, "android.permission.ACCESS_COARSE_LOCATION");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:7|(1:40)(1:11)|(2:12|13)|(2:14|(2:16|17)(2:31|(2:33|34)(1:35)))|18|19|(2:21|22)|24) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a2, code lost:
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
        cn.jiguang.w.a.b("CellHelper", "getNeighborCell error:" + r1.getMessage());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098 A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:31:0x0092, B:33:0x0098), top: B:42:0x0092 }] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0079 -> B:42:0x0092). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private d e() {
        String str;
        String str2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ?? r7;
        CellLocation cellLocation;
        List<NeighboringCellInfo> list = null;
        if (c()) {
            TelephonyManager telephonyManager = (TelephonyManager) this.b.getSystemService("phone");
            String str3 = "";
            if (telephonyManager == null || telephonyManager.getSimState() != 5) {
                str = "";
                str2 = str;
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
            } else {
                String a = cn.jiguang.ag.i.a(this.b, false);
                if (a == null || a.length() < 3) {
                    i5 = 0;
                    i2 = 0;
                } else {
                    i2 = Integer.parseInt(a.substring(0, 3));
                    i5 = Integer.parseInt(a.substring(3));
                }
                try {
                    cellLocation = telephonyManager.getCellLocation();
                    r7 = cellLocation instanceof GsmCellLocation;
                } catch (Throwable th) {
                    th = th;
                    r7 = 0;
                    cn.jiguang.w.a.b("CellHelper", "getCellLocation error:" + th.getMessage());
                    i3 = 0;
                    r7 = r7;
                    if (Build.VERSION.SDK_INT < 31) {
                    }
                    String b = cn.jiguang.ag.i.b(this.b, false);
                    int c = cn.jiguang.ag.i.c(this.b);
                    str2 = cn.jiguang.ah.d.a(c);
                    str = cn.jiguang.ah.d.a(this.b, c);
                    int i6 = i5;
                    str3 = b;
                    i = i6;
                    i4 = r7;
                    d dVar = new d();
                    dVar.a(i2);
                    dVar.b(i4);
                    dVar.c(i);
                    dVar.d(i3);
                    dVar.a(list);
                    dVar.a(str3);
                    dVar.b(str2);
                    dVar.c(str);
                    return dVar;
                }
                try {
                    if (r7 != 0) {
                        int lac = ((GsmCellLocation) cellLocation).getLac();
                        i3 = ((GsmCellLocation) cellLocation).getCid();
                        r7 = lac;
                    } else if (cellLocation instanceof CdmaCellLocation) {
                        int networkId = ((CdmaCellLocation) cellLocation).getNetworkId();
                        i5 = ((CdmaCellLocation) cellLocation).getSystemId();
                        i3 = ((CdmaCellLocation) cellLocation).getBaseStationId();
                        r7 = networkId;
                    } else {
                        i3 = 0;
                        r7 = 0;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cn.jiguang.w.a.b("CellHelper", "getCellLocation error:" + th.getMessage());
                    i3 = 0;
                    r7 = r7;
                    if (Build.VERSION.SDK_INT < 31) {
                    }
                    String b2 = cn.jiguang.ag.i.b(this.b, false);
                    int c2 = cn.jiguang.ag.i.c(this.b);
                    str2 = cn.jiguang.ah.d.a(c2);
                    str = cn.jiguang.ah.d.a(this.b, c2);
                    int i62 = i5;
                    str3 = b2;
                    i = i62;
                    i4 = r7;
                    d dVar2 = new d();
                    dVar2.a(i2);
                    dVar2.b(i4);
                    dVar2.c(i);
                    dVar2.d(i3);
                    dVar2.a(list);
                    dVar2.a(str3);
                    dVar2.b(str2);
                    dVar2.c(str);
                    return dVar2;
                }
                if (Build.VERSION.SDK_INT < 31) {
                    list = (List) cn.jiguang.ag.g.a(telephonyManager, "getNeighboringCellInfo", (Object[]) null, (Class[]) null);
                }
                String b22 = cn.jiguang.ag.i.b(this.b, false);
                int c22 = cn.jiguang.ag.i.c(this.b);
                str2 = cn.jiguang.ah.d.a(c22);
                str = cn.jiguang.ah.d.a(this.b, c22);
                int i622 = i5;
                str3 = b22;
                i = i622;
                i4 = r7;
            }
            d dVar22 = new d();
            dVar22.a(i2);
            dVar22.b(i4);
            dVar22.c(i);
            dVar22.d(i3);
            dVar22.a(list);
            dVar22.a(str3);
            dVar22.b(str2);
            dVar22.c(str);
            return dVar22;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Location a(boolean z) {
        try {
            if (this.g != null && c()) {
                return z ? this.g.getLastKnownLocation(GeocodeSearch.GPS) : this.g.getLastKnownLocation("network");
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.w.a.b("CellHelper", "getLocation error:" + th);
            return null;
        }
    }

    public void a() {
        try {
            if (this.h) {
                cn.jiguang.w.a.b("CellHelper", "g is on listening");
                return;
            }
            boolean b = f.a().b();
            boolean c = c();
            cn.jiguang.w.a.b("CellHelper", " init checkSafeStatus = " + b + " , deviceEnv=" + c);
            if (!b) {
                cn.jiguang.y.a.a(this.b, "loc_info_v2", "g", 2);
            }
            if (!c) {
                cn.jiguang.y.a.a(this.b, "loc_info_v2", "g", -6);
            }
            if (b && this.g != null && c) {
                new Handler(Looper.getMainLooper()).post(new cn.jiguang.ah.e() { // from class: cn.jiguang.v.b.1
                    @Override // cn.jiguang.ah.e
                    public void a() {
                        try {
                            if (Build.VERSION.SDK_INT < 24 || b.this.b.getApplicationInfo().targetSdkVersion < 31) {
                                b.this.g.addGpsStatusListener(b.this.i);
                            } else {
                                b.this.g.registerGnssStatusCallback(b.this.j);
                            }
                        } catch (Throwable th) {
                            cn.jiguang.w.a.f("CellHelper", "addGpsStatusListener error:" + th);
                        }
                    }
                });
                this.h = true;
                cn.jiguang.w.a.b("CellHelper", "g is start listening");
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.b("CellHelper", "init error:" + th);
            this.h = false;
        }
    }

    public void a(h hVar) {
        this.c = hVar;
    }

    public void b() {
        try {
            d e = e();
            if (e != null) {
                this.c.a(e);
            } else {
                cn.jiguang.y.a.a(this.b, "loc_info_v2", "c", -6);
            }
        } catch (Throwable th) {
            cn.jiguang.y.a.a(this.b, "loc_info_v2", "c", -1);
            cn.jiguang.w.a.f("CellHelper", "startScanCell error:" + th);
        }
    }
}