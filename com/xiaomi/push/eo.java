package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;

public class eo implements fe {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    fb f415a;

    /* renamed from: a  reason: collision with other field name */
    XMPushService f416a;

    /* renamed from: a  reason: collision with other field name */
    private Exception f417a;
    private long e;
    private long f;

    /* renamed from: a  reason: collision with other field name */
    private long f414a = 0;
    private long b = 0;
    private long c = 0;
    private long d = 0;

    /* renamed from: a  reason: collision with other field name */
    private String f418a = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    public eo(XMPushService xMPushService) {
        this.e = 0L;
        this.f = 0L;
        this.f416a = xMPushService;
        b();
        int myUid = Process.myUid();
        try {
            this.f = TrafficStats.getUidRxBytes(myUid);
            this.e = TrafficStats.getUidTxBytes(myUid);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Failed to obtain traffic data during initialization: " + e);
            this.f = -1L;
            this.e = -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Exception a() {
        return this.f417a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m347a() {
        XMPushService xMPushService = this.f416a;
        if (xMPushService == null) {
            return;
        }
        String m113a = av.m113a((Context) xMPushService);
        boolean b = av.b(this.f416a);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f414a;
        if (j > 0) {
            this.b += elapsedRealtime - j;
            this.f414a = 0L;
        }
        long j2 = this.c;
        if (j2 != 0) {
            this.d += elapsedRealtime - j2;
            this.c = 0L;
        }
        if (b) {
            if ((!TextUtils.equals(this.f418a, m113a) && this.b > 30000) || this.b > 5400000) {
                c();
            }
            this.f418a = m113a;
            if (this.f414a == 0) {
                this.f414a = elapsedRealtime;
            }
            if (this.f416a.m635c()) {
                this.c = elapsedRealtime;
            }
        }
    }

    private void b() {
        this.b = 0L;
        this.d = 0L;
        this.f414a = 0L;
        this.c = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (av.m117a((Context) this.f416a)) {
            this.f414a = elapsedRealtime;
        }
        if (this.f416a.m635c()) {
            this.c = elapsedRealtime;
        }
    }

    private synchronized void c() {
        com.xiaomi.channel.commonutils.logger.b.c("stat connpt = " + this.f418a + " netDuration = " + this.b + " ChannelDuration = " + this.d + " channelConnectedTime = " + this.c);
        ek ekVar = new ek();
        ekVar.f393a = (byte) 0;
        ekVar.a(ej.CHANNEL_ONLINE_RATE.a());
        ekVar.a(this.f418a);
        ekVar.d((int) (System.currentTimeMillis() / 1000));
        ekVar.b((int) (this.b / 1000));
        ekVar.c((int) (this.d / 1000));
        ep.m348a().a(ekVar);
        b();
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar) {
        this.a = 0;
        this.f417a = null;
        this.f415a = fbVar;
        this.f418a = av.m113a((Context) this.f416a);
        eq.a(0, ej.CONN_SUCCESS.a());
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, int i, Exception exc) {
        long j;
        if (this.a == 0 && this.f417a == null) {
            this.a = i;
            this.f417a = exc;
            eq.b(fbVar.mo380a(), exc);
        }
        if (i == 22 && this.c != 0) {
            long m378a = fbVar.m378a() - this.c;
            if (m378a < 0) {
                m378a = 0;
            }
            this.d += m378a + (fh.b() / 2);
            this.c = 0L;
        }
        m347a();
        int myUid = Process.myUid();
        long j2 = -1;
        try {
            j2 = TrafficStats.getUidRxBytes(myUid);
            j = TrafficStats.getUidTxBytes(myUid);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Failed to obtain traffic data: " + e);
            j = -1L;
        }
        com.xiaomi.channel.commonutils.logger.b.c("Stats rx=" + (j2 - this.f) + ", tx=" + (j - this.e));
        this.f = j2;
        this.e = j;
    }

    @Override // com.xiaomi.push.fe
    public void b(fb fbVar) {
        m347a();
        this.c = SystemClock.elapsedRealtime();
        eq.a(0, ej.CONN_SUCCESS.a(), fbVar.mo380a(), fbVar.a());
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, Exception exc) {
        eq.a(0, ej.CHANNEL_CON_FAIL.a(), 1, fbVar.mo380a(), av.b(this.f416a) ? 1 : 0);
        m347a();
    }
}