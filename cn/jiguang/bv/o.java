package cn.jiguang.bv;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Set;
import java.util.concurrent.Callable;

public class o implements Callable<l> {
    private final k a;
    private final p b;
    private final f c;
    private Set<String> d;
    private g e;

    public o(k kVar, g gVar, Set<String> set) {
        this.a = kVar;
        this.b = null;
        this.c = null;
        this.e = gVar;
        this.d = set;
    }

    public o(k kVar, p pVar, f fVar) {
        this.a = kVar;
        this.b = pVar;
        this.c = fVar;
    }

    private static void a(Context context, l lVar) {
        if (lVar == null || lVar.a()) {
            return;
        }
        String a = g.a(lVar.a);
        String a2 = g.a(lVar.b);
        String c = cn.jiguang.f.h.c(context);
        cn.jiguang.bq.d.c("SisTask", "updateSisInfo ips=" + a + " sslIps=" + a2 + " net=" + c);
        a(context, a, a2);
        cn.jiguang.g.a[] aVarArr = new cn.jiguang.g.a[6];
        aVarArr[0] = cn.jiguang.g.a.d(false).a((cn.jiguang.g.a<String>) g.a(lVar.c));
        aVarArr[1] = cn.jiguang.g.a.d(true).a((cn.jiguang.g.a<String>) g.a(lVar.d));
        aVarArr[2] = cn.jiguang.g.a.ab().a((cn.jiguang.g.a<String>) g.a(lVar.e));
        aVarArr[3] = cn.jiguang.g.a.ae().a((cn.jiguang.g.a<String>) (lVar.f != null ? lVar.f.toString() : null));
        aVarArr[4] = cn.jiguang.g.a.Y().a((cn.jiguang.g.a<Boolean>) Boolean.valueOf(lVar.h));
        aVarArr[5] = cn.jiguang.g.a.Z().a((cn.jiguang.g.a<Long>) Long.valueOf(SystemClock.elapsedRealtime()));
        cn.jiguang.g.b.a(context, aVarArr);
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.R().a((cn.jiguang.g.a<String>) c));
        cn.jiguang.bk.h.a(context, lVar.i);
    }

    private static void a(Context context, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        String str3 = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.X());
        String str4 = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.W());
        if (TextUtils.isEmpty(str4)) {
            cn.jiguang.g.a<String> W = cn.jiguang.g.a.W();
            cn.jiguang.g.b.a(context, W.a((cn.jiguang.g.a<String>) (str + "-sis-" + currentTimeMillis)));
        } else {
            String[] split = str4.split("-sis-");
            if (split == null || split.length <= 0) {
                cn.jiguang.g.a<String> W2 = cn.jiguang.g.a.W();
                cn.jiguang.g.b.a(context, W2.a((cn.jiguang.g.a<String>) (str + "-sis-" + currentTimeMillis)));
            } else if (!TextUtils.equals(split[0], str)) {
                cn.jiguang.g.a<String> W3 = cn.jiguang.g.a.W();
                cn.jiguang.g.b.a(context, W3.a((cn.jiguang.g.a<String>) (str + "-sis-" + currentTimeMillis)));
            } else if (split.length > 1 && g.b(split[1])) {
                cn.jiguang.g.a<String> W4 = cn.jiguang.g.a.W();
                cn.jiguang.g.b.a(context, W4.a((cn.jiguang.g.a<String>) (str + "-sis-" + currentTimeMillis)));
            }
        }
        if (TextUtils.isEmpty(str3)) {
            cn.jiguang.g.a<String> X = cn.jiguang.g.a.X();
            cn.jiguang.g.b.a(context, X.a((cn.jiguang.g.a<String>) (str2 + "-sis-" + currentTimeMillis)));
            return;
        }
        String[] split2 = str3.split("-sis-");
        if (split2 == null || split2.length <= 0) {
            cn.jiguang.g.a<String> X2 = cn.jiguang.g.a.X();
            cn.jiguang.g.b.a(context, X2.a((cn.jiguang.g.a<String>) (str2 + "-sis-" + currentTimeMillis)));
        } else if (!TextUtils.equals(split2[0], str2)) {
            cn.jiguang.g.a<String> X3 = cn.jiguang.g.a.X();
            cn.jiguang.g.b.a(context, X3.a((cn.jiguang.g.a<String>) (str2 + "-sis-" + currentTimeMillis)));
        } else if (split2.length <= 1 || !g.b(split2[1])) {
        } else {
            cn.jiguang.g.a<String> X4 = cn.jiguang.g.a.X();
            cn.jiguang.g.b.a(context, X4.a((cn.jiguang.g.a<String>) (str2 + "-sis-" + currentTimeMillis)));
        }
    }

    private Object[] a(DatagramSocket datagramSocket, InetAddress inetAddress, int i) {
        Object[] objArr = new Object[2];
        objArr[1] = 0;
        try {
            byte[] a = this.a.a(this.d);
            String b = cn.jiguang.cf.b.a().b(inetAddress.getHostAddress(), i);
            DatagramPacket datagramPacket = new DatagramPacket(a, a.length, inetAddress, i);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                byte[] a2 = c.a(datagramSocket, datagramPacket);
                objArr[1] = Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis);
                try {
                    l lVar = new l(new String(c.a(a2)));
                    if (lVar.a()) {
                        objArr[0] = 6;
                        cn.jiguang.cf.b.a().c(b, 6);
                        return objArr;
                    }
                    cn.jiguang.cf.b.a().c(b, 0);
                    a(this.a.a, lVar);
                    lVar.g = new g(inetAddress, i);
                    objArr[0] = lVar;
                    return objArr;
                } catch (cn.jiguang.bx.f e) {
                    objArr[0] = Integer.valueOf(e.a());
                    cn.jiguang.cf.b.a().c(b, e.a());
                    return objArr;
                }
            } catch (Exception unused) {
                cn.jiguang.cf.b.a().c(b, 3);
                objArr[0] = 3;
                objArr[1] = Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis);
                return objArr;
            }
        } catch (cn.jiguang.bx.f e2) {
            objArr[0] = Integer.valueOf(e2.a());
            return objArr;
        }
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a */
    public l call() {
        try {
            if (this.c != null) {
                return a(this.c.a(this.a.b()));
            }
            return a(this.e);
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("SisTask", "run e:" + th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00fa, code lost:
        if (r5 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l a(g gVar) {
        DatagramSocket datagramSocket;
        Object[] a;
        if (gVar == null || gVar.c == null) {
            return null;
        }
        try {
            datagramSocket = new DatagramSocket();
            try {
                if (!TextUtils.isEmpty(cn.jiguang.bu.a.l)) {
                    gVar.c = InetAddress.getByName(cn.jiguang.bu.a.l);
                }
                if (cn.jiguang.bu.a.m > 0) {
                    gVar.b = cn.jiguang.bu.a.m;
                }
                cn.jiguang.bq.d.c("SisTask", "send sis:" + gVar.c + " port:" + gVar.b);
                a = a(datagramSocket, gVar.c, gVar.b);
            } catch (Throwable th) {
                th = th;
                try {
                    cn.jiguang.bq.d.i("SisTask", "sis e:" + th);
                } catch (Throwable th2) {
                    if (datagramSocket != null) {
                        try {
                            datagramSocket.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            datagramSocket = null;
        }
        if (a[0] instanceof l) {
            boolean z = gVar.c instanceof Inet4Address;
            this.a.a(z);
            cn.jiguang.g.b.a(this.a.a, cn.jiguang.g.a.b(z).a((cn.jiguang.g.a<String>) gVar.toString()));
            p pVar = this.b;
            if (pVar != null) {
                pVar.a(a[0]);
            }
            l lVar = (l) a[0];
            try {
                datagramSocket.close();
            } catch (Throwable unused2) {
            }
            return lVar;
        }
        int intValue = ((Integer) a[0]).intValue();
        long longValue = ((Long) a[1]).longValue();
        cn.jiguang.bq.d.i("SisTask", "sis failed(" + intValue + "):" + gVar.c + " port:" + gVar.b);
        this.a.a(1, gVar.c.getHostAddress(), gVar.b, cn.jiguang.d.b.b(this.a.a), longValue, intValue);
        try {
            datagramSocket.close();
        } catch (Throwable unused3) {
            return null;
        }
    }
}