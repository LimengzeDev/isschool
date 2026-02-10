package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class fi extends fb {
    protected Exception a;

    /* renamed from: a  reason: collision with other field name */
    protected Socket f478a;
    protected XMPushService b;
    private int c;

    /* renamed from: c  reason: collision with other field name */
    String f479c;
    private String d;
    protected volatile long e;
    protected volatile long f;
    protected volatile long g;
    private long h;

    /* renamed from: a */
    protected abstract void mo372a(boolean z);

    public fi(XMPushService xMPushService, fc fcVar) {
        super(xMPushService, fcVar);
        this.a = null;
        this.f479c = null;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.b = xMPushService;
    }

    public Context a() {
        return this.b;
    }

    @Override // com.xiaomi.push.fb
    public void b(boolean z) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final long currentTimeMillis = System.currentTimeMillis();
        mo372a(z);
        com.xiaomi.push.service.m.a(this.b).m695c();
        if (z) {
            return;
        }
        this.b.a(new XMPushService.j(13) { // from class: com.xiaomi.push.fi.1
            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                Thread.yield();
                if (!fi.this.c() || fi.this.a(elapsedRealtime)) {
                    return;
                }
                com.xiaomi.push.service.m.a(fi.this.b).m694b();
                fi.this.b.a(22, (Exception) null);
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "check the ping-pong." + currentTimeMillis;
            }
        }, 10000L);
    }

    public String c() {
        return this.f464a;
    }

    @Override // com.xiaomi.push.fb
    /* renamed from: a */
    public String mo380a() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void a(int i, Exception exc) {
        if (b() == 2) {
            return;
        }
        a(2, i, exc);
        this.f464a = "";
        try {
            this.f478a.close();
        } catch (Throwable unused) {
        }
        this.e = 0L;
        this.f = 0L;
    }

    @Override // com.xiaomi.push.fb
    public void b(int i, Exception exc) {
        a(i, exc);
        if ((exc != null || i == 18) && this.g != 0) {
            a(exc);
        }
    }

    protected void a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.g < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            if (av.m117a((Context) this.b)) {
                int i = this.c + 1;
                this.c = i;
                if (i >= 2) {
                    String mo380a = mo380a();
                    com.xiaomi.channel.commonutils.logger.b.m14a("max short conn time reached, sink down current host:" + mo380a);
                    a(mo380a, 0L, exc);
                    this.c = 0;
                    return;
                }
                return;
            }
            return;
        }
        this.c = 0;
    }

    protected void a(String str, long j, Exception exc) {
        cd a = ch.a().a(fc.a(), false);
        if (a != null) {
            a.b(str, j, 0L, exc);
            ch.a().m202c();
        }
    }

    @Override // com.xiaomi.push.fb
    public void a(es[] esVarArr) {
        throw new fj("Don't support send Blob");
    }

    private void a(fc fcVar) {
        a(fcVar.c(), fcVar.m386a());
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x033d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(String str, int i) {
        StringBuilder sb;
        long j;
        int i2;
        String str2;
        boolean z;
        Iterator<String> it;
        String str3;
        cd cdVar;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        this.a = null;
        ArrayList<String> arrayList = new ArrayList<>();
        int intValue = com.xiaomi.channel.commonutils.logger.b.a("get bucket for host : " + str).intValue();
        cd a = a(str);
        com.xiaomi.channel.commonutils.logger.b.a(Integer.valueOf(intValue));
        if (a != null) {
            arrayList = a.a(true);
        }
        cd d = ch.a().d(str);
        if (d != null) {
            Iterator<String> it2 = d.a(true).iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                if (arrayList.indexOf(next) == -1) {
                    arrayList.add(next);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str);
        }
        long j2 = 0;
        this.g = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String m113a = av.m113a((Context) this.b);
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it3 = arrayList.iterator();
        String str10 = "";
        int i3 = 0;
        while (it3.hasNext()) {
            String next2 = it3.next();
            long currentTimeMillis = System.currentTimeMillis();
            this.f459a++;
            int i4 = i3 + 1;
            try {
                com.xiaomi.channel.commonutils.logger.b.m14a("begin to connect to " + next2);
                this.f478a = m391a();
                this.f478a.connect(cf.m191a(next2, i), 8000);
                com.xiaomi.channel.commonutils.logger.b.m14a("tcp connected");
                this.f478a.setTcpNoDelay(true);
                this.d = next2;
                mo392a();
                this.f460a = System.currentTimeMillis() - currentTimeMillis;
                this.f469b = m113a;
                if (a != null) {
                    it = it3;
                    sb = sb2;
                    str3 = m113a;
                    j = 0;
                    cdVar = a;
                    try {
                        a.b(next2, this.f460a, 0L);
                    } catch (Exception e) {
                        e = e;
                        str4 = str10;
                        str5 = str3;
                        try {
                            this.a = e;
                            com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next2);
                            sb.append("SMACK: Could not connect to ");
                            sb.append(next2);
                            sb.append(" port:");
                            sb.append(i);
                            sb.append(" err:");
                            sb.append(this.a.getClass().getSimpleName());
                            sb.append("\n");
                            if (TextUtils.isEmpty(str4)) {
                                str2 = next2;
                            } else {
                                str2 = str4 + "|" + next2;
                            }
                            eq.a(next2, this.a);
                            if (cdVar != null) {
                                str7 = str5;
                                cdVar.b(next2, System.currentTimeMillis() - currentTimeMillis, 0L, this.a);
                            } else {
                                str7 = str5;
                            }
                        } catch (Throwable th) {
                            th = th;
                            com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next2);
                            sb.append("SMACK: Could not connect to ");
                            sb.append(next2);
                            sb.append(" port:");
                            sb.append(i);
                            sb.append(" err:");
                            sb.append(this.a.getClass().getSimpleName());
                            sb.append("\n");
                            if (TextUtils.isEmpty(str4)) {
                                str8 = str4 + "|" + next2;
                            } else {
                                str8 = next2;
                            }
                            eq.a(next2, this.a);
                            if (cdVar == null) {
                                str9 = str5;
                                cdVar.b(next2, System.currentTimeMillis() - currentTimeMillis, 0L, this.a);
                            } else {
                                str9 = str5;
                            }
                            if (!TextUtils.equals(str9, av.m113a((Context) this.b))) {
                                throw th;
                            }
                            str2 = str8;
                            i2 = i4;
                            z = false;
                            ch.a().m202c();
                            int elapsedRealtime2 = (int) (SystemClock.elapsedRealtime() - elapsedRealtime);
                            if (z) {
                            }
                        }
                        if (TextUtils.equals(str7, av.m113a((Context) this.b))) {
                            str10 = str2;
                            sb2 = sb;
                            m113a = str7;
                            i3 = i4;
                            it3 = it;
                            j2 = j;
                            a = cdVar;
                        } else {
                            i2 = i4;
                            z = false;
                            ch.a().m202c();
                            int elapsedRealtime22 = (int) (SystemClock.elapsedRealtime() - elapsedRealtime);
                            if (z) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            this.a = new Exception("abnormal exception", th);
                            com.xiaomi.channel.commonutils.logger.b.a(th);
                            com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next2);
                            sb.append("SMACK: Could not connect to ");
                            sb.append(next2);
                            sb.append(" port:");
                            sb.append(i);
                            sb.append(" err:");
                            sb.append(this.a.getClass().getSimpleName());
                            sb.append("\n");
                            if (TextUtils.isEmpty(str10)) {
                                str2 = next2;
                            } else {
                                str2 = str10 + "|" + next2;
                            }
                            eq.a(next2, this.a);
                            if (cdVar != null) {
                                cdVar.b(next2, System.currentTimeMillis() - currentTimeMillis, 0L, this.a);
                            }
                            str6 = str3;
                        } catch (Throwable th3) {
                            th = th3;
                            str4 = str10;
                            str5 = str3;
                            com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next2);
                            sb.append("SMACK: Could not connect to ");
                            sb.append(next2);
                            sb.append(" port:");
                            sb.append(i);
                            sb.append(" err:");
                            sb.append(this.a.getClass().getSimpleName());
                            sb.append("\n");
                            if (TextUtils.isEmpty(str4)) {
                            }
                            eq.a(next2, this.a);
                            if (cdVar == null) {
                            }
                            if (!TextUtils.equals(str9, av.m113a((Context) this.b))) {
                            }
                        }
                        if (TextUtils.equals(str6, av.m113a((Context) this.b))) {
                            str7 = str6;
                            str10 = str2;
                            sb2 = sb;
                            m113a = str7;
                            i3 = i4;
                            it3 = it;
                            j2 = j;
                            a = cdVar;
                        } else {
                            i2 = i4;
                            z = false;
                            ch.a().m202c();
                            int elapsedRealtime222 = (int) (SystemClock.elapsedRealtime() - elapsedRealtime);
                            if (z) {
                            }
                        }
                    }
                } else {
                    it = it3;
                    sb = sb2;
                    str3 = m113a;
                    cdVar = a;
                    j = 0;
                }
                this.g = SystemClock.elapsedRealtime();
                com.xiaomi.channel.commonutils.logger.b.m14a("connected to " + next2 + " in " + this.f460a);
                str2 = str10;
                i2 = i4;
                z = true;
                break;
            } catch (Exception e2) {
                e = e2;
                it = it3;
                sb = sb2;
                cdVar = a;
                j = 0;
                str4 = str10;
                str5 = m113a;
            } catch (Throwable th4) {
                th = th4;
                it = it3;
                sb = sb2;
                str3 = m113a;
                cdVar = a;
                j = 0;
            }
        }
        sb = sb2;
        j = j2;
        i2 = i3;
        str2 = str10;
        z = false;
        ch.a().m202c();
        int elapsedRealtime2222 = (int) (SystemClock.elapsedRealtime() - elapsedRealtime);
        if (z) {
            if (this.h == j || SystemClock.elapsedRealtime() - this.h > 480000) {
                this.h = SystemClock.elapsedRealtime();
                eq.a(0, ej.BATCH_TCP_CONN_FAIL.a(), elapsedRealtime2222, str2, av.b(this.b.getApplicationContext()) ? 1 : 0);
            }
            throw new fj(sb.toString());
        }
        eq.a(0, ej.BATCH_TCP_CONN_SUCCESS.a(), elapsedRealtime2222, str2, i2);
    }

    /* renamed from: a  reason: collision with other method in class */
    protected synchronized void mo392a() {
    }

    public synchronized void e() {
        try {
            if (!c() && !b()) {
                a(0, 0, (Exception) null);
                a(this.f461a);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("WARNING: current xmpp has connected");
        } catch (IOException e) {
            throw new fj(e);
        }
    }

    public void c(final int i, final Exception exc) {
        av.b();
        this.b.a(new XMPushService.j(2) { // from class: com.xiaomi.push.fi.2
            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                fi.this.b.a(i, exc);
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "shutdown the connection. " + i + ", " + exc;
            }
        });
    }

    /* renamed from: a  reason: collision with other method in class */
    public Socket m391a() {
        return new Socket();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public cd a(final String str) {
        cd a = ch.a().a(str, false);
        if (!a.b()) {
            fz.a(new Runnable() { // from class: com.xiaomi.push.fi.3
                @Override // java.lang.Runnable
                public void run() {
                    ch.a().a(str, true);
                }
            });
        }
        return a;
    }

    public void f() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.f = SystemClock.elapsedRealtime();
    }
}