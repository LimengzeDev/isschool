package cn.jiguang.t;

import android.content.Context;
import android.os.Build;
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
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import cn.jiguang.ag.i;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
public class b {
    private Context a;
    private final TelephonyManager b;
    private cn.jiguang.u.a c;
    private boolean d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a extends PhoneStateListener {
        private a() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            cn.jiguang.u.a aVar;
            int networkId;
            try {
                super.onSignalStrengthsChanged(signalStrength);
                b.this.c.f = signalStrength.getGsmSignalStrength();
                CellLocation cellLocation = b.this.b.getCellLocation();
                if (cellLocation == null) {
                    return;
                }
                if (!(cellLocation instanceof GsmCellLocation)) {
                    if (cellLocation instanceof CdmaCellLocation) {
                        CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                        b.this.c.e = cdmaCellLocation.getBaseStationId();
                        aVar = b.this.c;
                        networkId = cdmaCellLocation.getNetworkId();
                    }
                    b.this.b.listen(this, 0);
                }
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                b.this.c.e = gsmCellLocation.getCid();
                aVar = b.this.c;
                networkId = gsmCellLocation.getLac();
                aVar.d = networkId;
                b.this.b.listen(this, 0);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, boolean z) {
        this.a = context;
        this.d = z;
        this.b = (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public cn.jiguang.u.a a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.b == null) {
            cn.jiguang.w.a.f("JLocationCell", "get telephonyManager failed");
            return;
        }
        cn.jiguang.u.a aVar = new cn.jiguang.u.a();
        this.c = aVar;
        aVar.a = cn.jiguang.ah.d.i(this.a);
        String a2 = i.a(this.a, this.d);
        if (a2.length() > 3) {
            this.c.b = Integer.parseInt(a2.substring(0, 3));
            this.c.c = Integer.parseInt(a2.substring(3));
        }
        this.c.i = i.b(this.a, this.d);
        int c = i.c(this.a);
        this.c.g = cn.jiguang.ah.d.a(c);
        this.c.h = cn.jiguang.ah.d.a(this.a, c);
        if (Build.VERSION.SDK_INT <= 17) {
            this.b.listen(new a(), 256);
            return;
        }
        List<CellInfo> allCellInfo = this.b.getAllCellInfo();
        if (allCellInfo == null || allCellInfo.size() <= 0) {
            return;
        }
        for (CellInfo cellInfo : allCellInfo) {
            if (cellInfo != null) {
                if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                    CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
                    this.c.f = cellSignalStrength.getDbm();
                    this.c.e = cellIdentity.getCi();
                    this.c.d = cellIdentity.getTac();
                    if (this.c.e < 268435455) {
                        return;
                    }
                } else if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellSignalStrengthGsm cellSignalStrength2 = cellInfoGsm.getCellSignalStrength();
                    CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                    this.c.f = cellSignalStrength2.getDbm();
                    this.c.e = cellIdentity2.getCid();
                    this.c.d = cellIdentity2.getLac();
                    if (this.c.e < 65535) {
                        return;
                    }
                } else if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellSignalStrengthCdma cellSignalStrength3 = cellInfoCdma.getCellSignalStrength();
                    CellIdentityCdma cellIdentity3 = cellInfoCdma.getCellIdentity();
                    this.c.f = cellSignalStrength3.getDbm();
                    this.c.e = cellIdentity3.getBasestationId();
                    this.c.d = cellIdentity3.getNetworkId();
                    if (this.c.e < 65535) {
                        return;
                    }
                } else if (cellInfo instanceof CellInfoWcdma) {
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    CellSignalStrengthWcdma cellSignalStrength4 = cellInfoWcdma.getCellSignalStrength();
                    CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                    this.c.f = cellSignalStrength4.getDbm();
                    this.c.e = cellIdentity4.getCid();
                    this.c.d = cellIdentity4.getLac();
                    if (this.c.e < 268435455) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }
}