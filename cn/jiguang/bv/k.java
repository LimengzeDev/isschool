package cn.jiguang.bv;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

public class k {
    private static k c;
    Context a;
    public final LinkedList<m> b;
    private int d = 0;
    private byte[] e;
    private int f;

    public k(Context context) {
        this.a = context;
        this.b = m.a((String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.S()));
    }

    public static k a(Context context) {
        if (c == null) {
            synchronized (k.class) {
                if (c == null) {
                    c = new k(context);
                }
            }
        }
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private n a(int i) {
        double d;
        long j;
        String e = cn.jiguang.d.a.e(this.a);
        long f = cn.jiguang.d.a.f(this.a);
        String b = cn.jiguang.f.h.b(this.a);
        long currentTimeMillis = System.currentTimeMillis();
        Object a = cn.jiguang.bx.e.a(this.a, "get_loc_info", null);
        double d2 = 200.0d;
        if (a instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) a;
                double d3 = bundle.getDouble("lat");
                try {
                    d2 = bundle.getDouble("lot");
                    j = bundle.getLong("time");
                    d2 = d3;
                    d = d2;
                } catch (Throwable unused) {
                    double d4 = d2;
                    d2 = d3;
                    d = d4;
                    j = currentTimeMillis;
                    return new n(i, e, cn.jiguang.a.a.b, f, b, d2, d, j).a(c.d(this.a) ? cn.jiguang.bk.h.b() : 0);
                }
            } catch (Throwable unused2) {
                d = 200.0d;
            }
        } else {
            j = currentTimeMillis;
            d = 200.0d;
        }
        return new n(i, e, cn.jiguang.a.a.b, f, b, d2, d, j).a(c.d(this.a) ? cn.jiguang.bk.h.b() : 0);
    }

    private synchronized void a(m mVar) {
        this.b.add(mVar);
        cn.jiguang.bq.d.c("SisConnContext", "addSisReportInfo:" + mVar.a().toString());
        while (this.b.size() > 30) {
            this.b.removeFirst();
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<m> it = this.b.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        cn.jiguang.g.b.a(this.a, cn.jiguang.g.a.S().a((cn.jiguang.g.a<String>) jSONArray.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(InetAddress inetAddress, int i, DatagramSocket datagramSocket, byte[] bArr) {
        try {
            return cn.jiguang.f.i.c(c.a(c.a(datagramSocket, new DatagramPacket(bArr, bArr.length, inetAddress, i)))) == 0;
        } catch (Throwable th) {
            cn.jiguang.bq.d.l("SisConnContext", "report failed : " + th);
            return false;
        }
    }

    public l a(long j) {
        FutureTask futureTask = new FutureTask(new i(this));
        this.d = 0;
        cn.jiguang.bt.b.c(futureTask, new int[0]);
        if (j < 10) {
            j = 10;
        }
        try {
            return (l) futureTask.get(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            return null;
        }
    }

    public void a(int i, String str, int i2, long j, long j2, int i3) {
        if (g.a(str, i2)) {
            m mVar = new m();
            mVar.a = cn.jiguang.d.a.e(this.a);
            mVar.b = i;
            mVar.c = new g(str, i2);
            mVar.e = j;
            mVar.f = j2;
            mVar.k = i3;
            mVar.g = cn.jiguang.f.h.a(this.a);
            mVar.d = cn.jiguang.d.a.f(this.a);
            mVar.h = 200.0d;
            mVar.i = 200.0d;
            mVar.j = System.currentTimeMillis();
            Object a = cn.jiguang.bx.e.a(this.a, "get_loc_info", null);
            if (a instanceof Bundle) {
                try {
                    Bundle bundle = (Bundle) a;
                    mVar.h = bundle.getDouble("lat");
                    mVar.i = bundle.getDouble("lot");
                    mVar.j = bundle.getLong("time");
                } catch (Throwable unused) {
                }
            }
            a(mVar);
        }
    }

    public void a(final g gVar) {
        if (((Boolean) cn.jiguang.g.b.a(this.a, cn.jiguang.g.a.Y())).booleanValue()) {
            if (cn.jiguang.f.i.a(((Long) cn.jiguang.g.b.a(this.a, cn.jiguang.g.a.aa())).longValue(), (long) JConstants.HOUR)) {
                cn.jiguang.bt.b.a(new cn.jiguang.cm.b("SisConnContext#asyncSisReportIfNeed") { // from class: cn.jiguang.bv.k.1
                    @Override // cn.jiguang.cm.b
                    public void a() {
                        DatagramSocket datagramSocket;
                        Object th;
                        StringBuilder sb;
                        try {
                            datagramSocket = new DatagramSocket();
                            try {
                                String str = (String) cn.jiguang.g.b.a(k.this.a, cn.jiguang.g.a.S());
                                if (TextUtils.isEmpty(str)) {
                                    cn.jiguang.bq.d.c("SisConnContext", "reportInfo is Empty, quit report");
                                    try {
                                        datagramSocket.close();
                                        return;
                                    } catch (Throwable th2) {
                                        cn.jiguang.bq.d.i("SisConnContext", "sisReport ,close udpsocket error:" + th2.getMessage());
                                        return;
                                    }
                                }
                                byte[] a = c.a("DG", str);
                                cn.jiguang.bq.d.c("SisConnContext", "sis report data(" + a.length + ") at " + gVar.c + ":" + gVar.b);
                                if (k.this.a(gVar.c, gVar.b, datagramSocket, a)) {
                                    cn.jiguang.bq.d.c("SisConnContext", "report succeed : " + str);
                                    cn.jiguang.g.b.a(k.this.a, cn.jiguang.g.a.aa().a((cn.jiguang.g.a<Long>) Long.valueOf(SystemClock.elapsedRealtime())));
                                    cn.jiguang.g.b.a(k.this.a, cn.jiguang.g.a.S().a((cn.jiguang.g.a<String>) null));
                                } else {
                                    cn.jiguang.bq.d.i("SisConnContext", "report failed" + str);
                                }
                                try {
                                    datagramSocket.close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    sb = new StringBuilder();
                                    sb.append("sisReport ,close udpsocket error:");
                                    sb.append(th.getMessage());
                                    cn.jiguang.bq.d.i("SisConnContext", sb.toString());
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    cn.jiguang.bq.d.i("SisConnContext", "sisReport failed, error:" + th);
                                    if (datagramSocket != null) {
                                        try {
                                            datagramSocket.close();
                                        } catch (Throwable th5) {
                                            th = th5;
                                            sb = new StringBuilder();
                                            sb.append("sisReport ,close udpsocket error:");
                                            sb.append(th.getMessage());
                                            cn.jiguang.bq.d.i("SisConnContext", sb.toString());
                                        }
                                    }
                                } catch (Throwable th6) {
                                    if (datagramSocket != null) {
                                        try {
                                            datagramSocket.close();
                                        } catch (Throwable th7) {
                                            cn.jiguang.bq.d.i("SisConnContext", "sisReport ,close udpsocket error:" + th7.getMessage());
                                        }
                                    }
                                    throw th6;
                                }
                            }
                        } catch (Throwable th8) {
                            datagramSocket = null;
                            th = th8;
                        }
                    }
                }, new int[0]);
            } else {
                cn.jiguang.bq.d.c("SisConnContext", "sis report: not yet");
            }
        }
    }

    public void a(boolean z) {
        this.d = (z ? 1 : 2) | this.d;
        cn.jiguang.by.c.a().a(this.a, this.d);
    }

    public boolean a() {
        return false;
    }

    public byte[] a(Set<String> set) {
        int a = cn.jiguang.f.h.a(this.a);
        if (this.e == null || a != this.f) {
            this.f = a;
            try {
                this.e = c.a("UG", a(a).a(set).toString());
            } catch (Exception e) {
                throw new cn.jiguang.bx.f(2, "Failed to package data - " + e);
            }
        }
        return this.e;
    }

    public int b() {
        this.d = 3;
        int b = cn.jiguang.cn.a.e(this.a) ? 3 : cn.jiguang.by.c.a().b(this.d);
        cn.jiguang.bq.d.c("SisConnContext", "ipvsupport=" + this.d + ", prefer=" + b);
        return b;
    }
}