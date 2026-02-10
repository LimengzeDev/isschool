package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CgiManager.java */
public final class gn {
    TelephonyManager c;
    CellLocation e;
    private Context l;
    private gl p;
    private Object q;
    int a = 0;
    ArrayList<gm> b = new ArrayList<>();
    private String m = null;
    private ArrayList<gm> n = new ArrayList<>();
    private int o = -113;
    long d = 0;
    private int r = 0;
    private long s = 0;
    boolean f = false;
    PhoneStateListener g = null;
    String h = null;
    boolean i = false;
    StringBuilder j = null;
    HandlerThread k = null;
    private boolean t = false;
    private Object u = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CgiManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a extends HandlerThread {
        public a(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                super.onLooperPrepared();
                synchronized (gn.this.u) {
                    if (!gn.this.t) {
                        gn.this.k();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                try {
                    super.run();
                } catch (Throwable unused) {
                    gn.this.c.listen(gn.this.g, 0);
                    gn.this.g = null;
                    quit();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public gn(Context context) {
        this.c = null;
        this.p = null;
        this.l = context;
        if (this.c == null) {
            this.c = (TelephonyManager) gy.a(context, "phone");
        }
        j();
        this.p = new gl();
    }

    private CellLocation a(Object obj, String str, Object... objArr) {
        CellLocation cellLocation;
        if (obj == null) {
            return null;
        }
        try {
            Object a2 = gw.a(obj, str, objArr);
            cellLocation = a2 != null ? (CellLocation) a2 : null;
        } catch (Throwable unused) {
        }
        if (b(cellLocation)) {
            return cellLocation;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.amap.api.mapcore2d.gm] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.telephony.cdma.CdmaCellLocation] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private CellLocation a(List<CellInfo> list) {
        GsmCellLocation gsmCellLocation;
        ?? r1;
        GsmCellLocation gsmCellLocation2 = null;
        if (list != null && !list.isEmpty()) {
            int i = 0;
            ?? r11 = list;
            while (true) {
                if (i < r11.size()) {
                    CellInfo cellInfo = (CellInfo) r11.get(i);
                    if (cellInfo != null) {
                        try {
                            boolean isRegistered = cellInfo.isRegistered();
                            if (cellInfo instanceof CellInfoCdma) {
                                CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                                if (a(cellInfoCdma.getCellIdentity())) {
                                    r11 = a(cellInfoCdma, isRegistered);
                                }
                            } else if (cellInfo instanceof CellInfoGsm) {
                                CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                                if (a(cellInfoGsm.getCellIdentity())) {
                                    r11 = a(cellInfoGsm, isRegistered);
                                }
                            } else if (cellInfo instanceof CellInfoWcdma) {
                                CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                                if (a(cellInfoWcdma.getCellIdentity())) {
                                    r11 = a(cellInfoWcdma, isRegistered);
                                }
                            } else if (cellInfo instanceof CellInfoLte) {
                                CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                                if (a(cellInfoLte.getCellIdentity())) {
                                    r11 = a(cellInfoLte, isRegistered);
                                }
                            }
                            if (r11 != 0) {
                                gsmCellLocation = null;
                                break;
                            }
                            try {
                                if (r11.k == 2) {
                                    r1 = new CdmaCellLocation();
                                    try {
                                        r1.setCellLocationData(r11.i, r11.e, r11.f, r11.g, r11.h);
                                        r1 = r1;
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    gsmCellLocation = new GsmCellLocation();
                                    try {
                                        gsmCellLocation.setLacAndCid(r11.c, r11.d);
                                    } catch (Throwable unused2) {
                                        r1 = 0;
                                        gsmCellLocation2 = gsmCellLocation;
                                    }
                                }
                            } catch (Throwable unused3) {
                                r1 = gsmCellLocation2;
                            }
                            GsmCellLocation gsmCellLocation3 = r1;
                            gsmCellLocation = gsmCellLocation2;
                            gsmCellLocation2 = gsmCellLocation3;
                        } catch (Throwable unused4) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                    i++;
                    r11 = r11;
                }
                r11 = 0;
                if (r11 != 0) {
                }
            }
            if (gsmCellLocation2 == null) {
                return gsmCellLocation;
            }
        }
        return gsmCellLocation2;
    }

    private static gm a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        gm gmVar = new gm(i, z);
        gmVar.a = i2;
        gmVar.b = i3;
        gmVar.c = i4;
        gmVar.d = i5;
        gmVar.j = i6;
        return gmVar;
    }

    private gm a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        int i2;
        int i3;
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        String[] a2 = gy.a(this.c);
        try {
            i = Integer.parseInt(a2[0]);
        } catch (Throwable unused) {
            i = 0;
        }
        try {
            i3 = Integer.parseInt(a2[1]);
            i2 = i;
        } catch (Throwable unused2) {
            i2 = i;
            i3 = 0;
            gm a3 = a(2, z, i2, i3, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
            a3.g = cellIdentity.getSystemId();
            a3.h = cellIdentity.getNetworkId();
            a3.i = cellIdentity.getBasestationId();
            a3.e = cellIdentity.getLatitude();
            a3.f = cellIdentity.getLongitude();
            return a3;
        }
        gm a32 = a(2, z, i2, i3, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
        a32.g = cellIdentity.getSystemId();
        a32.h = cellIdentity.getNetworkId();
        a32.i = cellIdentity.getBasestationId();
        a32.e = cellIdentity.getLatitude();
        a32.f = cellIdentity.getLongitude();
        return a32;
    }

    private static gm a(CellInfoGsm cellInfoGsm, boolean z) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        return a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
    }

    private static gm a(CellInfoLte cellInfoLte, boolean z) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        gm a2 = a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        a2.o = cellIdentity.getPci();
        return a2;
    }

    private static gm a(CellInfoWcdma cellInfoWcdma, boolean z) {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        gm a2 = a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        a2.o = cellIdentity.getPsc();
        return a2;
    }

    private static gm a(NeighboringCellInfo neighboringCellInfo, String[] strArr) {
        try {
            gm gmVar = new gm(1, false);
            gmVar.a = Integer.parseInt(strArr[0]);
            gmVar.b = Integer.parseInt(strArr[1]);
            gmVar.c = gw.b(neighboringCellInfo, "getLac", new Object[0]);
            gmVar.d = neighboringCellInfo.getCid();
            gmVar.j = gy.a(neighboringCellInfo.getRssi());
            return gmVar;
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getGsm");
            return null;
        }
    }

    private void a(CellLocation cellLocation, String[] strArr) {
        gm a2;
        if (cellLocation == null || this.c == null) {
            return;
        }
        this.b.clear();
        if (b(cellLocation)) {
            this.a = 1;
            this.b.add(c(cellLocation, strArr));
            List<NeighboringCellInfo> list = Build.VERSION.SDK_INT <= 28 ? (List) gw.a(this.c, "getNeighboringCellInfo", new Object[0]) : null;
            if (list == null || list.isEmpty()) {
                return;
            }
            for (NeighboringCellInfo neighboringCellInfo : list) {
                if (neighboringCellInfo != null && a(neighboringCellInfo.getLac(), neighboringCellInfo.getCid()) && (a2 = a(neighboringCellInfo, strArr)) != null && !this.b.contains(a2)) {
                    this.b.add(a2);
                }
            }
        }
    }

    public static boolean a(int i) {
        return i > 0 && i <= 15;
    }

    private static boolean a(int i, int i2) {
        return (i == -1 || i == 0 || i > 65535 || i2 == -1 || i2 == 0 || i2 == 65535 || i2 >= 268435455) ? false : true;
    }

    private static boolean a(CellIdentityCdma cellIdentityCdma) {
        return cellIdentityCdma != null && cellIdentityCdma.getSystemId() > 0 && cellIdentityCdma.getNetworkId() >= 0 && cellIdentityCdma.getBasestationId() >= 0;
    }

    private static boolean a(CellIdentityGsm cellIdentityGsm) {
        return cellIdentityGsm != null && c(cellIdentityGsm.getLac()) && d(cellIdentityGsm.getCid());
    }

    private static boolean a(CellIdentityLte cellIdentityLte) {
        return cellIdentityLte != null && c(cellIdentityLte.getTac()) && d(cellIdentityLte.getCi());
    }

    private static boolean a(CellIdentityWcdma cellIdentityWcdma) {
        return cellIdentityWcdma != null && c(cellIdentityWcdma.getLac()) && d(cellIdentityWcdma.getCid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        ArrayList<gm> arrayList;
        if (i == -113) {
            this.o = -113;
            return;
        }
        this.o = i;
        int i2 = this.a;
        if ((i2 != 1 && i2 != 2) || (arrayList = this.b) == null || arrayList.isEmpty()) {
            return;
        }
        try {
            this.b.get(0).j = this.o;
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(CellLocation cellLocation, String[] strArr) {
        boolean z;
        GsmCellLocation gsmCellLocation;
        if (cellLocation == null) {
            return;
        }
        this.b.clear();
        if (gy.c() < 5) {
            return;
        }
        try {
            boolean z2 = true;
            if (this.q != null) {
                try {
                    Field declaredField = cellLocation.getClass().getDeclaredField("mGsmCellLoc");
                    if (!declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    gsmCellLocation = (GsmCellLocation) declaredField.get(cellLocation);
                } catch (Throwable unused) {
                }
                if (gsmCellLocation != null && b(gsmCellLocation)) {
                    a(gsmCellLocation, strArr);
                    z = true;
                    if (z) {
                        return;
                    }
                }
                z = false;
                if (z) {
                }
            }
            if (b(cellLocation)) {
                this.a = 2;
                gm gmVar = new gm(2, true);
                gmVar.a = Integer.parseInt(strArr[0]);
                gmVar.b = Integer.parseInt(strArr[1]);
                gmVar.g = gw.b(cellLocation, "getSystemId", new Object[0]);
                gmVar.h = gw.b(cellLocation, "getNetworkId", new Object[0]);
                gmVar.i = gw.b(cellLocation, "getBaseStationId", new Object[0]);
                gmVar.j = this.o;
                gmVar.e = gw.b(cellLocation, "getBaseStationLatitude", new Object[0]);
                gmVar.f = gw.b(cellLocation, "getBaseStationLongitude", new Object[0]);
                if (gmVar.e != gmVar.f || gmVar.e <= 0) {
                    z2 = false;
                }
                if (gmVar.e < 0 || gmVar.f < 0 || gmVar.e == Integer.MAX_VALUE || gmVar.f == Integer.MAX_VALUE || z2) {
                    gmVar.e = 0;
                    gmVar.f = 0;
                }
                if (this.b.contains(gmVar)) {
                    return;
                }
                this.b.add(gmVar);
            }
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "hdlCdmaLocChange");
        }
    }

    private boolean b(CellLocation cellLocation) {
        boolean a2 = a(cellLocation);
        if (!a2) {
            this.a = 0;
        }
        return a2;
    }

    private int c(CellLocation cellLocation) {
        if (this.i || cellLocation == null) {
            return 0;
        }
        if (cellLocation instanceof GsmCellLocation) {
            return 1;
        }
        try {
            Class.forName("android.telephony.cdma.CdmaCellLocation");
            return 2;
        } catch (Throwable th) {
            gu.a(th, "Utils", "getCellLocT");
            return 0;
        }
    }

    private gm c(CellLocation cellLocation, String[] strArr) {
        GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
        gm gmVar = new gm(1, true);
        gmVar.a = gy.d(strArr[0]);
        gmVar.b = gy.d(strArr[1]);
        gmVar.c = gsmCellLocation.getLac();
        gmVar.d = gsmCellLocation.getCid();
        gmVar.j = this.o;
        return gmVar;
    }

    private static boolean c(int i) {
        return (i == -1 || i == 0 || i > 65535) ? false : true;
    }

    private static boolean d(int i) {
        return (i == -1 || i == 0 || i == 65535 || i >= 268435455) ? false : true;
    }

    private void j() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager == null) {
            return;
        }
        try {
            this.a = c(telephonyManager.getCellLocation());
        } catch (SecurityException e) {
            this.h = e.getMessage();
        } catch (Throwable th) {
            this.h = null;
            gu.a(th, "CgiManager", "CgiManager");
            this.a = 0;
        }
        try {
            int u = u();
            this.r = u;
            this.q = u != 1 ? u != 2 ? gy.a(this.l, "phone2") : gy.a(this.l, "phone2") : gy.a(this.l, "phone_msim");
        } catch (Throwable unused) {
        }
        if (this.k == null) {
            a aVar = new a("listenerPhoneStateThread");
            this.k = aVar;
            aVar.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        int i;
        this.g = new PhoneStateListener() { // from class: com.amap.api.mapcore2d.gn.1
            @Override // android.telephony.PhoneStateListener
            public final void onCellLocationChanged(CellLocation cellLocation) {
                try {
                    if (gn.this.a(cellLocation)) {
                        gn.this.e = cellLocation;
                        gn.this.f = true;
                        gn.this.s = gy.b();
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onServiceStateChanged(ServiceState serviceState) {
                try {
                    int state = serviceState.getState();
                    if (state == 0) {
                        gn.this.f();
                    } else if (state != 1) {
                    } else {
                        gn.this.h();
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onSignalStrengthChanged(int i2) {
                int i3 = -113;
                try {
                    int i4 = gn.this.a;
                    if (i4 == 1 || i4 == 2) {
                        i3 = gy.a(i2);
                    }
                    gn.this.b(i3);
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
                if (signalStrength == null) {
                    return;
                }
                int i2 = -113;
                try {
                    int i3 = gn.this.a;
                    if (i3 == 1) {
                        i2 = gy.a(signalStrength.getGsmSignalStrength());
                    } else if (i3 == 2) {
                        i2 = signalStrength.getCdmaDbm();
                    }
                    gn.this.b(i2);
                } catch (Throwable unused) {
                }
            }
        };
        try {
            i = gw.b("android.telephony.PhoneStateListener", gy.c() < 7 ? "LISTEN_SIGNAL_STRENGTH" : "LISTEN_SIGNAL_STRENGTHS");
        } catch (Throwable unused) {
            i = 0;
        }
        if (i == 0) {
            try {
                this.c.listen(this.g, 16);
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        try {
            this.c.listen(this.g, i | 16);
        } catch (Throwable unused3) {
        }
    }

    private CellLocation l() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                this.h = null;
                if (b(cellLocation)) {
                    this.e = cellLocation;
                    return cellLocation;
                }
            } catch (SecurityException e) {
                this.h = e.getMessage();
            } catch (Throwable th) {
                this.h = null;
                gu.a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    private boolean m() {
        return !this.i && gy.b() - this.d >= 10000;
    }

    private void n() {
        h();
    }

    private void o() {
        int d = d();
        if (d == 1) {
            if (this.b.isEmpty()) {
                this.a = 0;
            }
        } else if (d == 2 && this.b.isEmpty()) {
            this.a = 0;
        }
    }

    private void p() {
        if (!this.i && this.c != null) {
            CellLocation q = q();
            if (!b(q)) {
                q = r();
            }
            if (b(q)) {
                this.e = q;
                this.s = gy.b();
            } else if (gy.b() - this.s > JConstants.MIN) {
                this.e = null;
                this.b.clear();
                this.n.clear();
            }
        }
        CellLocation cellLocation = this.e;
        this.f = true;
        if (b(cellLocation)) {
            String[] a2 = gy.a(this.c);
            int c = c(this.e);
            if (c == 1) {
                a(this.e, a2);
            } else if (c == 2) {
                b(this.e, a2);
            }
        }
        try {
            if (gy.c() >= 18) {
                t();
            }
        } catch (Throwable unused) {
        }
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.m = networkOperator;
            if (TextUtils.isEmpty(networkOperator)) {
                return;
            }
            this.a |= 8;
        }
    }

    private CellLocation q() {
        TelephonyManager telephonyManager = this.c;
        CellLocation cellLocation = null;
        if (telephonyManager == null) {
            return null;
        }
        CellLocation l = l();
        if (b(l)) {
            return l;
        }
        if (gy.c() >= 18) {
            try {
                cellLocation = a(telephonyManager.getAllCellInfo());
            } catch (SecurityException e) {
                this.h = e.getMessage();
            }
        }
        if (cellLocation != null) {
            return cellLocation;
        }
        CellLocation a2 = a(telephonyManager, "getCellLocationExt", 1);
        return a2 != null ? a2 : a(telephonyManager, "getCellLocationGemini", 1);
    }

    private CellLocation r() {
        Object obj = this.q;
        CellLocation cellLocation = null;
        if (obj == null) {
            return null;
        }
        try {
            Class<?> s = s();
            if (s.isInstance(obj)) {
                Object cast = s.cast(obj);
                CellLocation a2 = a(cast, "getCellLocation", new Object[0]);
                if (a2 != null) {
                    return a2;
                }
                CellLocation a3 = a(cast, "getCellLocation", 1);
                if (a3 != null) {
                    return a3;
                }
                CellLocation a4 = a(cast, "getCellLocationGemini", 1);
                if (a4 != null) {
                    return a4;
                }
                cellLocation = a(cast, "getAllCellInfo", 1);
                if (cellLocation != null) {
                    return cellLocation;
                }
            }
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getSim2Cgi");
        }
        return cellLocation;
    }

    private Class<?> s() {
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        int i = this.r;
        try {
            return systemClassLoader.loadClass(i != 0 ? i != 1 ? i != 2 ? null : "android.telephony.TelephonyManager2" : "android.telephony.MSimTelephonyManager" : "android.telephony.TelephonyManager");
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getSim2TmClass");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void t() {
        SecurityException e;
        List<CellInfo> list;
        int size;
        int i;
        gm a2;
        long min;
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager == null) {
            return;
        }
        ArrayList<gm> arrayList = this.n;
        gl glVar = this.p;
        try {
            list = telephonyManager.getAllCellInfo();
            try {
                this.h = null;
            } catch (SecurityException e2) {
                e = e2;
                this.h = e.getMessage();
                if (list != null) {
                    if (arrayList != null) {
                    }
                    while (i < size) {
                    }
                }
                if (arrayList != null) {
                    return;
                }
                return;
            }
        } catch (SecurityException e3) {
            e = e3;
            list = null;
        }
        if (list != null && (size = list.size()) != 0) {
            if (arrayList != null) {
                arrayList.clear();
            }
            for (i = 0; i < size; i++) {
                CellInfo cellInfo = list.get(i);
                if (cellInfo != null) {
                    try {
                        boolean isRegistered = cellInfo.isRegistered();
                        if (cellInfo instanceof CellInfoCdma) {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            if (a(cellInfoCdma.getCellIdentity())) {
                                a2 = a(cellInfoCdma, isRegistered);
                                min = Math.min(65535L, glVar.a(a2));
                            }
                        } else if (cellInfo instanceof CellInfoGsm) {
                            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                            if (a(cellInfoGsm.getCellIdentity())) {
                                a2 = a(cellInfoGsm, isRegistered);
                                min = Math.min(65535L, glVar.a(a2));
                            }
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                            if (a(cellInfoWcdma.getCellIdentity())) {
                                a2 = a(cellInfoWcdma, isRegistered);
                                min = Math.min(65535L, glVar.a(a2));
                            }
                        } else if (cellInfo instanceof CellInfoLte) {
                            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                            if (a(cellInfoLte.getCellIdentity())) {
                                a2 = a(cellInfoLte, isRegistered);
                                min = Math.min(65535L, glVar.a(a2));
                            }
                        }
                        a2.l = (short) min;
                        arrayList.add(a2);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (arrayList != null || arrayList.size() <= 0) {
            return;
        }
        this.a |= 4;
        glVar.a(arrayList);
    }

    private int u() {
        try {
            Class.forName("android.telephony.MSimTelephonyManager");
            this.r = 1;
        } catch (Throwable unused) {
        }
        if (this.r == 0) {
            try {
                Class.forName("android.telephony.TelephonyManager2");
                this.r = 2;
            } catch (Throwable unused2) {
            }
        }
        return this.r;
    }

    public final ArrayList<gm> a() {
        return this.b;
    }

    final boolean a(CellLocation cellLocation) {
        String str;
        boolean z = false;
        if (cellLocation == null) {
            return false;
        }
        int c = c(cellLocation);
        if (c == 1) {
            try {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                return a(gsmCellLocation.getLac(), gsmCellLocation.getCid());
            } catch (Throwable th) {
                th = th;
                str = "cgiUseful Cgi.I_GSM_T";
            }
        } else if (c != 2) {
            return true;
        } else {
            try {
                if (gw.b(cellLocation, "getSystemId", new Object[0]) > 0 && gw.b(cellLocation, "getNetworkId", new Object[0]) >= 0) {
                    if (gw.b(cellLocation, "getBaseStationId", new Object[0]) >= 0) {
                        z = true;
                    }
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
                str = "cgiUseful Cgi.I_CDMA_T";
            }
        }
        gu.a(th, "CgiManager", str);
        return true;
    }

    public final ArrayList<gm> b() {
        return this.n;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.a & 3;
    }

    public final TelephonyManager e() {
        return this.c;
    }

    public final void f() {
        try {
            this.i = gy.a(this.l);
            if (m() || this.b.isEmpty()) {
                p();
                this.d = gy.b();
            }
            if (this.i) {
                n();
            } else {
                o();
            }
        } catch (SecurityException e) {
            this.h = e.getMessage();
        } catch (Throwable th) {
            gu.a(th, "CgiManager", com.alipay.sdk.widget.j.l);
        }
    }

    public final void g() {
        PhoneStateListener phoneStateListener;
        this.p.a();
        this.s = 0L;
        synchronized (this.u) {
            this.t = true;
        }
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null && (phoneStateListener = this.g) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
            } catch (Throwable th) {
                gu.a(th, "CgiManager", "destroy");
            }
        }
        this.g = null;
        HandlerThread handlerThread = this.k;
        if (handlerThread != null) {
            handlerThread.quit();
            this.k = null;
        }
        this.o = -113;
        this.c = null;
        this.q = null;
    }

    final void h() {
        this.h = null;
        this.e = null;
        this.a = 0;
        this.b.clear();
        this.n.clear();
    }

    public final String i() {
        return this.m;
    }
}