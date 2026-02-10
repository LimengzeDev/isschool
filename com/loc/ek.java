package com.loc;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.google.common.primitives.UnsignedBytes;
import com.loc.bd;
import com.loc.cs;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;

/* compiled from: CollectionManager.java */
public final class ek implements ee {
    private static long k;
    Context a;
    Cdo d;
    bn e;
    private Handler g;
    private LocationManager h;
    private a i;
    private ArrayList<cu> f = new ArrayList<>();
    ex b = null;
    et c = null;
    private volatile boolean j = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CollectionManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class a implements LocationListener {
        private ek a;

        a(ek ekVar) {
            this.a = ekVar;
        }

        final void a() {
            this.a = null;
        }

        final void a(ek ekVar) {
            this.a = ekVar;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                ek ekVar = this.a;
                if (ekVar != null) {
                    ekVar.a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CollectionManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class b extends ck {
        private int b;
        private Location c;

        b(int i) {
            this.b = i;
        }

        b(ek ekVar, Location location) {
            this(1);
            this.c = location;
        }

        private void b() {
            try {
                if (this.c == null || !ek.this.j || fq.m(ek.this.a)) {
                    return;
                }
                Bundle extras = this.c.getExtras();
                int i = extras != null ? extras.getInt("satellites") : 0;
                if (fq.a(this.c, i)) {
                    return;
                }
                if (ek.this.b != null && !ek.this.b.s) {
                    ek.this.b.f();
                }
                ArrayList<dy> a = ek.this.b.a();
                List<dr> a2 = ek.this.c.a();
                cs.a aVar = new cs.a();
                dx dxVar = new dx();
                dxVar.i = this.c.getAccuracy();
                dxVar.f = this.c.getAltitude();
                dxVar.d = this.c.getLatitude();
                dxVar.h = this.c.getBearing();
                dxVar.e = this.c.getLongitude();
                dxVar.j = this.c.isFromMockProvider();
                dxVar.a = this.c.getProvider();
                dxVar.g = this.c.getSpeed();
                dxVar.l = (byte) i;
                dxVar.b = System.currentTimeMillis();
                dxVar.c = this.c.getTime();
                dxVar.k = this.c.getTime();
                aVar.a = dxVar;
                aVar.b = a;
                WifiInfo c = ek.this.b.c();
                if (c != null) {
                    aVar.c = dy.a(c.getBSSID());
                }
                aVar.d = ex.A;
                aVar.f = this.c.getTime();
                aVar.g = (byte) o.n(ek.this.a);
                aVar.h = o.s(ek.this.a);
                aVar.e = ek.this.b.k();
                aVar.j = fq.a(ek.this.a);
                aVar.i = a2;
                cu a3 = Cdo.a(aVar);
                if (a3 == null) {
                    return;
                }
                synchronized (ek.this.f) {
                    ek.this.f.add(a3);
                    if (ek.this.f.size() >= 5) {
                        ek.this.e();
                    }
                }
                ek.this.d();
            } catch (Throwable th) {
                fj.a(th, "cl", "coll");
            }
        }

        private void c() {
            if (fq.m(ek.this.a)) {
                return;
            }
            bd bdVar = null;
            try {
                long unused = ek.k = System.currentTimeMillis();
                if (ek.this.e.f.c()) {
                    bdVar = bd.a(new File(ek.this.e.a), ek.this.e.b);
                    ArrayList arrayList = new ArrayList();
                    byte[] f = ek.f();
                    if (f == null) {
                        try {
                            bdVar.close();
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    List b = ek.b(bdVar, ek.this.e, arrayList, f);
                    if (b != null && b.size() != 0) {
                        ek.this.e.f.a(true);
                        if (Cdo.a(x.b(Cdo.a(ey.a(f), p.b(f, Cdo.a(), x.c()), b)))) {
                            ek.b(bdVar, arrayList);
                        }
                    }
                    try {
                        bdVar.close();
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                if (bdVar != null) {
                    try {
                        bdVar.close();
                    } catch (Throwable unused4) {
                    }
                }
            } catch (Throwable th) {
                try {
                    an.b(th, "leg", "uts");
                    if (bdVar != null) {
                        try {
                            bdVar.close();
                        } catch (Throwable unused5) {
                        }
                    }
                } catch (Throwable th2) {
                    if (bdVar != null) {
                        try {
                            bdVar.close();
                        } catch (Throwable unused6) {
                        }
                    }
                    throw th2;
                }
            }
        }

        @Override // com.loc.ck
        public final void a() {
            int i = this.b;
            if (i == 1) {
                b();
            } else if (i == 2) {
                c();
            } else if (i == 3) {
                ek.this.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ek(Context context) {
        this.a = null;
        this.a = context;
        bn bnVar = new bn();
        this.e = bnVar;
        bt.a(this.a, bnVar, al.k, 100, 1024000, "0");
        bn bnVar2 = this.e;
        int i = fi.g;
        boolean z = fi.e;
        int i2 = fi.f;
        bnVar2.f = new cf(context, i, "kKey", new cd(context, z, i2, i2 * 10, "carrierLocKey"));
        this.e.e = new aw();
    }

    private static int a(byte[] bArr) {
        return ((bArr[0] & UnsignedBytes.MAX_VALUE) << 24) | (bArr[3] & UnsignedBytes.MAX_VALUE) | ((bArr[2] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[1] & UnsignedBytes.MAX_VALUE) << 16);
    }

    private static byte[] a(int i) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            if (keyGenerator == null) {
                return null;
            }
            keyGenerator.init(i);
            return keyGenerator.generateKey().getEncoded();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
        if (r9 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
        if (r9 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ce, code lost:
        if (r9 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d0, code lost:
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00eb, code lost:
        if (r9 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x011d, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<cu> b(bd bdVar, bn bnVar, List<String> list, byte[] bArr) {
        String[] list2;
        String[] strArr;
        InputStream inputStream;
        bd.b bVar;
        String str;
        byte[] a2;
        byte[] bArr2;
        ArrayList arrayList = new ArrayList();
        try {
            File b2 = bdVar.b();
            if (b2 == null || !b2.exists() || (list2 = b2.list()) == null) {
                return arrayList;
            }
            int length = list2.length;
            char c = 0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str2 = list2[i];
                if (str2.contains(".0")) {
                    inputStream = null;
                    try {
                        str = str2.split("\\.")[c];
                    } catch (Throwable unused) {
                    }
                    try {
                        bVar = bdVar.a(str);
                    } catch (Throwable unused2) {
                        strArr = list2;
                        bVar = null;
                        if (inputStream != null) {
                        }
                        if (bVar == null) {
                        }
                        try {
                            bVar.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (bVar != null) {
                        try {
                            inputStream = bVar.a();
                        } catch (Throwable unused4) {
                            strArr = list2;
                        }
                        if (inputStream != null) {
                            byte[] bArr3 = new byte[2];
                            inputStream.read(bArr3);
                            int b3 = fq.b(bArr3);
                            if (b3 == 0 || b3 > 65535) {
                                break;
                            }
                            byte[] bArr4 = new byte[b3];
                            inputStream.read(bArr4);
                            byte[] bArr5 = new byte[2];
                            int i3 = 0;
                            while (inputStream.read(bArr5) >= 0) {
                                try {
                                    byte[] bArr6 = new byte[fq.b(bArr5)];
                                    inputStream.read(bArr6);
                                    a2 = p.a(bArr4, bArr6, x.c());
                                    i3 += a2.length;
                                    bArr2 = new byte[4];
                                    inputStream.read(bArr2);
                                    strArr = list2;
                                } catch (Throwable unused5) {
                                    strArr = list2;
                                }
                                try {
                                    arrayList.add(new cu(a(bArr2), p.b(bArr, x.b(a2), x.c())));
                                    list2 = strArr;
                                } catch (Throwable unused6) {
                                    if (inputStream != null) {
                                    }
                                    if (bVar == null) {
                                    }
                                    bVar.close();
                                }
                            }
                            strArr = list2;
                            i2 += i3;
                            try {
                                list.add(str);
                            } catch (Throwable unused7) {
                            }
                            try {
                            } catch (Throwable unused8) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable unused9) {
                                    }
                                }
                                if (bVar == null) {
                                    i++;
                                    list2 = strArr;
                                    c = 0;
                                }
                                bVar.close();
                            }
                            if (i2 <= bnVar.f.b()) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable unused10) {
                                    }
                                }
                                if (bVar == null) {
                                    i++;
                                    list2 = strArr;
                                    c = 0;
                                }
                                bVar.close();
                            } else if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable unused11) {
                                }
                            }
                        } else if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused12) {
                            }
                        }
                    }
                    try {
                        bVar.close();
                    } catch (Throwable unused13) {
                    }
                }
                strArr = list2;
                i++;
                list2 = strArr;
                c = 0;
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable unused14) {
                }
            }
        } catch (Throwable th) {
            an.b(th, "aps", "upc");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(bd bdVar, List<String> list) {
        if (bdVar != null) {
            try {
                for (String str : list) {
                    bdVar.c(str);
                }
                bdVar.close();
            } catch (Throwable th) {
                an.b(th, "aps", "dlo");
            }
        }
    }

    private static byte[] b(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    private static byte[] c(int i) {
        return new byte[]{(byte) ((i & 65280) >> 8), (byte) (i & 255)};
    }

    static /* synthetic */ byte[] f() {
        return a(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        ArrayList<cu> arrayList;
        try {
            if (!fq.m(this.a) && (arrayList = this.f) != null && arrayList.size() != 0) {
                ArrayList arrayList2 = new ArrayList();
                synchronized (this.f) {
                    arrayList2.addAll(this.f);
                    this.f.clear();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] a2 = a(256);
                if (a2 == null) {
                    return;
                }
                byteArrayOutputStream.write(c(a2.length));
                byteArrayOutputStream.write(a2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    cu cuVar = (cu) it.next();
                    byte[] b2 = cuVar.b();
                    if (b2.length >= 10 && b2.length <= 65535) {
                        byte[] b3 = p.b(a2, b2, x.c());
                        byteArrayOutputStream.write(c(b3.length));
                        byteArrayOutputStream.write(b3);
                        byteArrayOutputStream.write(b(cuVar.a()));
                    }
                }
                bo.a(Long.toString(System.currentTimeMillis()), byteArrayOutputStream.toByteArray(), this.e);
            }
        } catch (Throwable th) {
            fj.a(th, "clm", "wtD");
        }
    }

    @Override // com.loc.ee
    public final ed a(ec ecVar) {
        try {
            fd fdVar = new fd();
            fdVar.a(ecVar.b);
            fdVar.b(ecVar.a);
            fdVar.a(ecVar.d);
            bg.a();
            bm a2 = bg.a(fdVar);
            ed edVar = new ed();
            edVar.c = a2.a;
            edVar.b = a2.b;
            edVar.a = 200;
            return edVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        LocationManager locationManager;
        if (fq.m(this.a)) {
            return;
        }
        try {
            a aVar = this.i;
            if (aVar != null && (locationManager = this.h) != null) {
                locationManager.removeUpdates(aVar);
            }
            a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.a();
            }
            if (this.j) {
                g();
                this.b.a((ek) null);
                this.c.a((ek) null);
                this.c = null;
                this.b = null;
                this.g = null;
                this.j = false;
            }
        } catch (Throwable th) {
            fj.a(th, "clm", "stc");
        }
    }

    public final void a(Location location) {
        try {
            Handler handler = this.g;
            if (handler != null) {
                handler.post(new b(this, location));
            }
        } catch (Throwable th) {
            an.b(th, "cl", "olcc");
        }
    }

    public final void a(et etVar, ex exVar, Handler handler) {
        LocationManager locationManager;
        if (this.j || etVar == null || exVar == null || handler == null || fq.m(this.a)) {
            return;
        }
        this.j = true;
        this.c = etVar;
        this.b = exVar;
        exVar.a(this);
        this.c.a(this);
        this.g = handler;
        try {
            if (this.h == null && handler != null) {
                this.h = (LocationManager) this.a.getSystemService("location");
            }
            if (this.i == null) {
                this.i = new a(this);
            }
            this.i.a(this);
            a aVar = this.i;
            if (aVar != null && (locationManager = this.h) != null) {
                locationManager.requestLocationUpdates("passive", 1000L, -1.0f, aVar);
            }
            if (this.d == null) {
                Cdo cdo = new Cdo("6.1.0", l.f(this.a), "S128DF1572465B890OE3F7A13167KLEI", l.c(this.a), this);
                this.d = cdo;
                cdo.a(o.v(this.a)).b(o.h(this.a)).c(o.a(this.a)).d(o.g(this.a)).e(o.y(this.a)).f(o.i(this.a)).g(Build.MODEL).h(Build.MANUFACTURER).i(Build.BRAND).a(Build.VERSION.SDK_INT).j(Build.VERSION.RELEASE).a(dy.a(o.k(this.a))).k(o.k(this.a));
                Cdo.b();
            }
        } catch (Throwable th) {
            fj.a(th, "col", "init");
        }
    }

    public final void b() {
        try {
            Handler handler = this.g;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.loc.ek.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (ek.this.d == null || ek.this.b == null) {
                                return;
                            }
                            Cdo.b(ek.this.b.a());
                        } catch (Throwable th) {
                            fj.a(th, "cl", "upwr");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            fj.a(th, "cl", "upw");
        }
    }

    public final void c() {
        et etVar;
        try {
            if (this.d == null || (etVar = this.c) == null) {
                return;
            }
            Cdo.a(etVar.a());
        } catch (Throwable th) {
            fj.a(th, "cl", "upc");
        }
    }

    public final void d() {
        try {
            if (!fq.m(this.a) && System.currentTimeMillis() - k >= 60000) {
                cj.a().b(new b(2));
            }
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        try {
            cj.a().b(new b(3));
        } catch (Throwable unused) {
        }
    }
}