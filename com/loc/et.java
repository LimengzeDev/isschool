package com.loc;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthNr;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: CgiManager.java */
public final class et {
    TelephonyManager b;
    SignalStrength d;
    private Context h;
    private er m;
    private TelephonyManager.CellInfoCallback q;
    private ek u;
    private boolean i = false;
    private boolean j = false;
    ArrayList<es> a = new ArrayList<>();
    private String k = null;
    private ArrayList<es> l = new ArrayList<>();
    private long n = 0;
    PhoneStateListener c = null;
    private boolean o = false;
    private Object p = new Object();
    private boolean r = false;
    boolean e = false;
    StringBuilder f = null;
    private String s = null;
    private String t = null;
    String g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CgiManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class a extends TelephonyManager.CellInfoCallback {
        a() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public final void onCellInfo(List<CellInfo> list) {
            try {
                if (fq.b() - et.this.n < 500) {
                    return;
                }
                et.b(et.this);
                et.this.a(et.this.t());
                et.this.a(list);
                et.this.n = fq.b();
            } catch (SecurityException e) {
                et.this.g = e.getMessage();
            } catch (Throwable th) {
                fj.a(th, "Cgi", "cellInfo");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CgiManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class b extends PhoneStateListener {
        b() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellInfoChanged(List<CellInfo> list) {
            try {
                if (et.this.u != null) {
                    et.this.u.c();
                }
                if (fq.b() - et.this.n < 500) {
                    return;
                }
                et.this.a(et.this.t());
                et.this.a(list);
                et.this.n = fq.b();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellLocationChanged(CellLocation cellLocation) {
            if (fq.b() - et.this.n < 500) {
                return;
            }
            try {
                et.this.a(cellLocation);
                et.this.a(et.this.u());
                et.this.n = fq.b();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i) {
            super.onDataConnectionStateChanged(i);
        }

        @Override // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            try {
                int state = serviceState.getState();
                if (state == 0) {
                    et.this.a(false, false);
                } else if (state != 1) {
                } else {
                    et.this.j();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthChanged(int i) {
            super.onSignalStrengthChanged(i);
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (signalStrength == null) {
                return;
            }
            et.this.d = signalStrength;
            try {
                if (et.this.u != null) {
                    et.this.u.c();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public et(Context context, Handler handler) {
        this.b = null;
        this.m = null;
        this.h = context;
        if (this.b == null) {
            this.b = (TelephonyManager) fq.a(context, "phone");
        }
        o();
        er erVar = new er(context, "cellAge", handler);
        this.m = erVar;
        erVar.a();
    }

    private static es a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        es esVar = new es(i, z);
        esVar.a = i2;
        esVar.b = i3;
        esVar.c = i4;
        esVar.d = i5;
        esVar.k = i6;
        return esVar;
    }

    private es a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        int i2;
        int i3;
        if (cellInfoCdma != null && cellInfoCdma.getCellIdentity() != null) {
            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
            if (cellIdentity.getSystemId() > 0 && cellIdentity.getNetworkId() >= 0 && cellIdentity.getBasestationId() >= 0) {
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                String[] a2 = fq.a(this.b);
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
                    es a3 = a(2, z, i2, i3, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
                    a3.h = cellIdentity2.getSystemId();
                    a3.i = cellIdentity2.getNetworkId();
                    a3.j = cellIdentity2.getBasestationId();
                    a3.f = cellIdentity2.getLatitude();
                    a3.g = cellIdentity2.getLongitude();
                    a3.s = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    return a3;
                }
                es a32 = a(2, z, i2, i3, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
                a32.h = cellIdentity2.getSystemId();
                a32.i = cellIdentity2.getNetworkId();
                a32.j = cellIdentity2.getBasestationId();
                a32.f = cellIdentity2.getLatitude();
                a32.g = cellIdentity2.getLongitude();
                a32.s = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                return a32;
            }
        }
        return null;
    }

    private static es a(CellInfoGsm cellInfoGsm, boolean z) {
        if (cellInfoGsm == null || cellInfoGsm.getCellIdentity() == null) {
            return null;
        }
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        es a2 = a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
        a2.o = cellInfoGsm.getCellIdentity().getBsic();
        a2.p = cellInfoGsm.getCellIdentity().getArfcn();
        a2.q = cellInfoGsm.getCellSignalStrength().getTimingAdvance();
        a2.s = cellInfoGsm.getCellSignalStrength().getDbm();
        return a2;
    }

    private static es a(CellInfoLte cellInfoLte, boolean z) {
        if (cellInfoLte == null || cellInfoLte.getCellIdentity() == null) {
            return null;
        }
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        es a2 = a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        a2.o = cellIdentity.getPci();
        if (Build.VERSION.SDK_INT >= 24) {
            a2.p = cellIdentity.getEarfcn();
        }
        a2.q = cellInfoLte.getCellSignalStrength().getTimingAdvance();
        a2.s = cellInfoLte.getCellSignalStrength().getDbm();
        return a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static es a(CellInfoNr cellInfoNr, boolean z) {
        int i;
        int i2;
        int i3;
        if (cellInfoNr == null || cellInfoNr.getCellIdentity() == null) {
            return null;
        }
        CellIdentityNr cellIdentityNr = (CellIdentityNr) cellInfoNr.getCellIdentity();
        int tac = cellIdentityNr.getTac();
        if (tac == Integer.MAX_VALUE && "HUAWEI".equals(Build.MANUFACTURER)) {
            try {
                tac = fm.b(cellIdentityNr, "getHwTac", new Object[0]);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        long nci = cellIdentityNr.getNci();
        try {
            i = Integer.parseInt(cellIdentityNr.getMccString());
            try {
                i2 = i;
                i3 = Integer.parseInt(cellIdentityNr.getMncString());
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                i2 = i;
                i3 = 0;
                es a2 = a(5, z, i2, i3, cellIdentityNr.getTac(), 0, ((CellSignalStrengthNr) cellInfoNr.getCellSignalStrength()).getSsRsrp());
                a2.e = nci;
                if (tac <= 16777215) {
                }
                a2.o = cellIdentityNr.getPci();
                a2.p = cellIdentityNr.getNrarfcn();
                a2.s = cellInfoNr.getCellSignalStrength().getDbm();
                return a2;
            }
        } catch (Throwable th3) {
            th = th3;
            i = 0;
        }
        es a22 = a(5, z, i2, i3, cellIdentityNr.getTac(), 0, ((CellSignalStrengthNr) cellInfoNr.getCellSignalStrength()).getSsRsrp());
        a22.e = nci;
        if (tac <= 16777215) {
            a22.c = 65535;
        } else if (tac > 65535) {
            a22.c = 65535;
            a22.q = tac;
        } else {
            a22.c = tac;
        }
        a22.o = cellIdentityNr.getPci();
        a22.p = cellIdentityNr.getNrarfcn();
        a22.s = cellInfoNr.getCellSignalStrength().getDbm();
        return a22;
    }

    private static es a(CellInfoWcdma cellInfoWcdma, boolean z) {
        if (cellInfoWcdma == null || cellInfoWcdma.getCellIdentity() == null) {
            return null;
        }
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        es a2 = a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        a2.o = cellIdentity.getPsc();
        a2.p = cellInfoWcdma.getCellIdentity().getUarfcn();
        a2.s = cellInfoWcdma.getCellSignalStrength().getDbm();
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(CellLocation cellLocation) {
        String[] a2 = fq.a(this.b);
        this.a.clear();
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            es esVar = new es(1, true);
            esVar.a = fq.e(a2[0]);
            esVar.b = fq.e(a2[1]);
            esVar.c = gsmCellLocation.getLac();
            esVar.d = gsmCellLocation.getCid();
            SignalStrength signalStrength = this.d;
            if (signalStrength != null) {
                int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                esVar.s = gsmSignalStrength == 99 ? Integer.MAX_VALUE : b(gsmSignalStrength);
            }
            esVar.r = false;
            this.m.a((er) esVar);
            this.a.add(esVar);
            return;
        }
        if (cellLocation instanceof CdmaCellLocation) {
            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
            es esVar2 = new es(2, true);
            esVar2.a = Integer.parseInt(a2[0]);
            esVar2.b = Integer.parseInt(a2[1]);
            esVar2.f = cdmaCellLocation.getBaseStationLatitude();
            esVar2.g = cdmaCellLocation.getBaseStationLongitude();
            esVar2.h = cdmaCellLocation.getSystemId();
            esVar2.i = cdmaCellLocation.getNetworkId();
            esVar2.j = cdmaCellLocation.getBaseStationId();
            SignalStrength signalStrength2 = this.d;
            if (signalStrength2 != null) {
                esVar2.s = signalStrength2.getCdmaDbm();
            }
            esVar2.r = false;
            this.m.a((er) esVar2);
            this.a.add(esVar2);
        }
    }

    public static boolean a(int i) {
        return i > 0 && i <= 15;
    }

    private static int b(int i) {
        return (i * 2) - 113;
    }

    private void b(boolean z, boolean z2) {
        if (!this.e && this.b != null && Build.VERSION.SDK_INT >= 29 && this.h.getApplicationInfo().targetSdkVersion >= 29) {
            if (this.q == null) {
                this.q = new a();
            }
            this.b.requestCellInfoUpdate(cj.a().b(), this.q);
            if (z2 || z) {
                for (int i = 0; !this.r && i < 20; i++) {
                    try {
                        Thread.sleep(5L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.j = false;
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.k = networkOperator;
            if (!TextUtils.isEmpty(networkOperator)) {
                this.j = true;
            }
        }
        this.n = fq.b();
    }

    static /* synthetic */ boolean b(et etVar) {
        etVar.r = true;
        return true;
    }

    private void o() {
        if (this.b == null) {
            return;
        }
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:2:0x0000, B:4:0x0004, B:5:0x000b, B:8:0x001b, B:10:0x0023, B:11:0x0026, B:13:0x002b, B:15:0x0031, B:17:0x0035, B:21:0x0044, B:27:0x0052, B:31:0x005b, B:35:0x0061, B:36:0x0064, B:37:0x0066, B:39:0x006a), top: B:44:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:2:0x0000, B:4:0x0004, B:5:0x000b, B:8:0x001b, B:10:0x0023, B:11:0x0026, B:13:0x002b, B:15:0x0031, B:17:0x0035, B:21:0x0044, B:27:0x0052, B:31:0x005b, B:35:0x0061, B:36:0x0064, B:37:0x0066, B:39:0x006a), top: B:44:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p() {
        PhoneStateListener phoneStateListener;
        try {
            if (this.c == null) {
                this.c = new b();
            }
            int i = 320;
            String str = "hasFineLocPerm";
            if (Build.VERSION.SDK_INT >= 31) {
                if (this.h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                    this.t = "hasNoFineLocPerm";
                    if (Build.VERSION.SDK_INT >= 17) {
                        if (Build.VERSION.SDK_INT >= 31) {
                            boolean z = true;
                            boolean z2 = this.h.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                            if (this.h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                                z = false;
                            }
                            if (z2 && z) {
                                i |= 1024;
                            }
                            this.s = z2 ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                            if (!z) {
                                str = "hasNoFineLocPerm";
                            }
                            this.t = str;
                        } else {
                            i |= 1024;
                        }
                    }
                    phoneStateListener = this.c;
                    if (phoneStateListener == null) {
                        this.b.listen(phoneStateListener, i);
                        return;
                    }
                    return;
                }
                this.t = "hasFineLocPerm";
            }
            i = 336;
            if (Build.VERSION.SDK_INT >= 17) {
            }
            phoneStateListener = this.c;
            if (phoneStateListener == null) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int q() {
        es e = e();
        if (e != null) {
            return e.l;
        }
        return 0;
    }

    private CellLocation r() {
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                this.g = null;
                return cellLocation;
            } catch (SecurityException e) {
                this.g = e.getMessage();
            } catch (Throwable th) {
                this.g = null;
                fj.a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    private boolean s() {
        return !this.e && fq.b() - this.n >= 45000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CellLocation t() {
        if (this.b == null) {
            return null;
        }
        return r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<CellInfo> u() {
        TelephonyManager telephonyManager;
        List<CellInfo> list;
        try {
            if (fq.c() >= 18 && (telephonyManager = this.b) != null) {
                try {
                    list = telephonyManager.getAllCellInfo();
                    try {
                        this.g = null;
                    } catch (SecurityException e) {
                        e = e;
                        this.g = e.getMessage();
                        return list;
                    }
                } catch (SecurityException e2) {
                    e = e2;
                    list = null;
                }
                return list;
            }
            return null;
        } catch (Throwable th) {
            fj.a(th, "Cgi", "getNewCells");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<dr> a() {
        ds dsVar;
        dt dtVar;
        ArrayList arrayList = new ArrayList();
        List<CellInfo> allCellInfo = this.b.getAllCellInfo();
        if (Build.VERSION.SDK_INT >= 17 && allCellInfo != null) {
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
                    ds dsVar2 = new ds(cellInfo.isRegistered(), true);
                    dsVar2.m = cellIdentity.getLatitude();
                    dsVar2.n = cellIdentity.getLongitude();
                    dsVar2.j = cellIdentity.getSystemId();
                    dsVar2.k = cellIdentity.getNetworkId();
                    dsVar2.l = cellIdentity.getBasestationId();
                    dsVar2.d = cellInfoCdma.getCellSignalStrength().getAsuLevel();
                    dsVar2.c = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    dsVar = dsVar2;
                } else {
                    if (cellInfo instanceof CellInfoGsm) {
                        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                        CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                        dt dtVar2 = new dt(cellInfo.isRegistered(), true);
                        dtVar2.a = String.valueOf(cellIdentity2.getMcc());
                        dtVar2.b = String.valueOf(cellIdentity2.getMnc());
                        dtVar2.j = cellIdentity2.getLac();
                        dtVar2.k = cellIdentity2.getCid();
                        dtVar2.c = cellInfoGsm.getCellSignalStrength().getDbm();
                        dtVar2.d = cellInfoGsm.getCellSignalStrength().getAsuLevel();
                        dtVar = dtVar2;
                        if (Build.VERSION.SDK_INT >= 24) {
                            dtVar2.m = cellIdentity2.getArfcn();
                            dtVar2.n = cellIdentity2.getBsic();
                            dtVar = dtVar2;
                        }
                    } else if (cellInfo instanceof CellInfoLte) {
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                        du duVar = new du(cellInfo.isRegistered());
                        duVar.a = String.valueOf(cellIdentity3.getMcc());
                        duVar.b = String.valueOf(cellIdentity3.getMnc());
                        duVar.l = cellIdentity3.getPci();
                        duVar.d = cellInfoLte.getCellSignalStrength().getAsuLevel();
                        duVar.k = cellIdentity3.getCi();
                        duVar.j = cellIdentity3.getTac();
                        duVar.n = cellInfoLte.getCellSignalStrength().getTimingAdvance();
                        duVar.c = cellInfoLte.getCellSignalStrength().getDbm();
                        dsVar = duVar;
                        if (Build.VERSION.SDK_INT >= 24) {
                            duVar.m = cellIdentity3.getEarfcn();
                            dsVar = duVar;
                        }
                    } else if (Build.VERSION.SDK_INT >= 18 && (cellInfo instanceof CellInfoWcdma)) {
                        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                        CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                        dv dvVar = new dv(cellInfo.isRegistered(), true);
                        dvVar.a = String.valueOf(cellIdentity4.getMcc());
                        dvVar.b = String.valueOf(cellIdentity4.getMnc());
                        dvVar.j = cellIdentity4.getLac();
                        dvVar.k = cellIdentity4.getCid();
                        dvVar.l = cellIdentity4.getPsc();
                        dvVar.d = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
                        dvVar.c = cellInfoWcdma.getCellSignalStrength().getDbm();
                        dtVar = dvVar;
                        if (Build.VERSION.SDK_INT >= 24) {
                            dvVar.m = cellIdentity4.getUarfcn();
                            dtVar = dvVar;
                        }
                    }
                    arrayList.add(dtVar);
                }
                arrayList.add(dsVar);
            }
        }
        return arrayList;
    }

    public final void a(ek ekVar) {
        this.u = ekVar;
    }

    final synchronized void a(List<CellInfo> list) {
        ArrayList<es> arrayList = this.l;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                CellInfo cellInfo = list.get(i);
                if (cellInfo != null) {
                    es esVar = null;
                    boolean isRegistered = cellInfo.isRegistered();
                    if (cellInfo instanceof CellInfoCdma) {
                        esVar = a((CellInfoCdma) cellInfo, isRegistered);
                    } else if (cellInfo instanceof CellInfoGsm) {
                        esVar = a((CellInfoGsm) cellInfo, isRegistered);
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        esVar = a((CellInfoWcdma) cellInfo, isRegistered);
                    } else if (cellInfo instanceof CellInfoLte) {
                        esVar = a((CellInfoLte) cellInfo, isRegistered);
                    } else if (Build.VERSION.SDK_INT >= 29 && (cellInfo instanceof CellInfoNr)) {
                        esVar = a((CellInfoNr) cellInfo, isRegistered);
                    }
                    if (esVar != null) {
                        this.m.a((er) esVar);
                        esVar.m = (short) Math.min(65535L, this.m.e((er) esVar));
                        esVar.r = true;
                        this.l.add(esVar);
                    }
                }
            }
            this.i = false;
            ArrayList<es> arrayList2 = this.l;
            if (arrayList2 != null && arrayList2.size() > 0) {
                this.i = true;
            }
        }
    }

    public final void a(boolean z) {
        PhoneStateListener phoneStateListener;
        this.m.a(z);
        this.n = 0L;
        synchronized (this.p) {
            this.o = true;
        }
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null && (phoneStateListener = this.c) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
            } catch (Throwable th) {
                fj.a(th, "CgiManager", "destroy");
            }
        }
        this.c = null;
        this.d = null;
        this.b = null;
    }

    public final void a(boolean z, boolean z2) {
        try {
            this.e = fq.a(this.h);
            if (s()) {
                b(z, z2);
                a(t());
                a(u());
            }
            if (this.e) {
                j();
            }
        } catch (SecurityException e) {
            this.g = e.getMessage();
        } catch (Throwable th) {
            fj.a(th, "CgiManager", "refresh");
        }
    }

    public final void b() {
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                String str = this.h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                String str2 = this.h.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                boolean z2 = true;
                if (!TextUtils.isEmpty(this.t) && !this.t.equals(str)) {
                    z = true;
                }
                if (TextUtils.isEmpty(this.s) || this.s.equals(str2)) {
                    z2 = z;
                }
                if (z2) {
                    p();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final synchronized ArrayList<es> c() {
        ArrayList<es> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<es> arrayList2 = this.a;
        if (arrayList2 != null) {
            Iterator<es> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList<es> d() {
        ArrayList<es> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<es> arrayList2 = this.l;
        if (arrayList2 != null) {
            Iterator<es> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        return arrayList;
    }

    public final synchronized es e() {
        if (this.e) {
            return null;
        }
        ArrayList<es> arrayList = this.a;
        if (arrayList.size() > 0) {
            return arrayList.get(0).clone();
        }
        return null;
    }

    public final synchronized es f() {
        if (this.e) {
            return null;
        }
        ArrayList<es> arrayList = this.l;
        if (arrayList.size() > 0) {
            Iterator<es> it = arrayList.iterator();
            while (it.hasNext()) {
                es next = it.next();
                if (next.n) {
                    return next.clone();
                }
            }
            return arrayList.get(0).clone();
        }
        return null;
    }

    public final int g() {
        return q() | (this.i ? 4 : 0) | (this.j ? 8 : 0);
    }

    public final int h() {
        return q() & 3;
    }

    public final TelephonyManager i() {
        return this.b;
    }

    final synchronized void j() {
        this.g = null;
        this.a.clear();
        this.l.clear();
        this.i = false;
        this.j = false;
    }

    public final String k() {
        return this.g;
    }

    public final String l() {
        return this.k;
    }

    public final synchronized String m() {
        if (this.e) {
            j();
        }
        StringBuilder sb = this.f;
        if (sb == null) {
            this.f = new StringBuilder();
        } else {
            sb.delete(0, sb.length());
        }
        if (h() == 1) {
            for (int i = 1; i < this.a.size(); i++) {
                StringBuilder sb2 = this.f;
                sb2.append("#");
                sb2.append(this.a.get(i).b);
                StringBuilder sb3 = this.f;
                sb3.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                sb3.append(this.a.get(i).c);
                StringBuilder sb4 = this.f;
                sb4.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                sb4.append(this.a.get(i).d);
            }
        }
        for (int i2 = 1; i2 < this.l.size(); i2++) {
            es esVar = this.l.get(i2);
            if (esVar.l != 1 && esVar.l != 3 && esVar.l != 4 && esVar.l != 5) {
                if (esVar.l == 2) {
                    StringBuilder sb5 = this.f;
                    sb5.append("#");
                    sb5.append(esVar.l);
                    StringBuilder sb6 = this.f;
                    sb6.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb6.append(esVar.a);
                    StringBuilder sb7 = this.f;
                    sb7.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb7.append(esVar.h);
                    StringBuilder sb8 = this.f;
                    sb8.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb8.append(esVar.i);
                    StringBuilder sb9 = this.f;
                    sb9.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb9.append(esVar.j);
                }
            }
            StringBuilder sb10 = this.f;
            sb10.append("#");
            sb10.append(esVar.l);
            StringBuilder sb11 = this.f;
            sb11.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb11.append(esVar.a);
            StringBuilder sb12 = this.f;
            sb12.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb12.append(esVar.b);
            StringBuilder sb13 = this.f;
            sb13.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb13.append(esVar.c);
            StringBuilder sb14 = this.f;
            sb14.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb14.append(esVar.a());
        }
        if (this.f.length() > 0) {
            this.f.deleteCharAt(0);
        }
        return this.f.toString();
    }

    public final boolean n() {
        try {
            TelephonyManager telephonyManager = this.b;
            if (telephonyManager != null) {
                if (!TextUtils.isEmpty(telephonyManager.getSimOperator())) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.b.getSimCountryIso())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            int a2 = fq.a(fq.c(this.h));
            return a2 == 0 || a2 == 4 || a2 == 2 || a2 == 5 || a2 == 3;
        } catch (Throwable unused2) {
            return false;
        }
    }
}