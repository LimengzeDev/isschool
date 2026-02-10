package com.xiaomi.push;

import android.os.SystemClock;
import com.xiaomi.push.en;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.util.Hashtable;

public class eq {
    private static final int a = ej.PING_RTT.a();

    /* renamed from: a  reason: collision with other field name */
    private static long f424a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        static Hashtable<Integer, Long> a = new Hashtable<>();
    }

    public static void a(String str, Exception exc) {
        try {
            en.a b = en.b(exc);
            ek m350a = ep.m348a().m350a();
            m350a.a(b.a.a());
            m350a.c(b.f413a);
            m350a.b(str);
            if (ep.a() != null && ep.a().f416a != null) {
                m350a.c(av.b(ep.a().f416a) ? 1 : 0);
            }
            ep.m348a().a(m350a);
        } catch (NullPointerException unused) {
        }
    }

    public static void b(String str, Exception exc) {
        try {
            en.a d = en.d(exc);
            ek m350a = ep.m348a().m350a();
            m350a.a(d.a.a());
            m350a.c(d.f413a);
            m350a.b(str);
            if (ep.a() != null && ep.a().f416a != null) {
                m350a.c(av.b(ep.a().f416a) ? 1 : 0);
            }
            ep.m348a().a(m350a);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(String str, int i, Exception exc) {
        ek m350a = ep.m348a().m350a();
        if (ep.a() != null && ep.a().f416a != null) {
            m350a.c(av.b(ep.a().f416a) ? 1 : 0);
        }
        if (i > 0) {
            m350a.a(ej.GSLB_REQUEST_SUCCESS.a());
            m350a.b(str);
            m350a.b(i);
            ep.m348a().a(m350a);
            return;
        }
        try {
            en.a a2 = en.a(exc);
            m350a.a(a2.a.a());
            m350a.c(a2.f413a);
            m350a.b(str);
            ep.m348a().a(m350a);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(XMPushService xMPushService, am.b bVar) {
        new em(xMPushService, bVar).a();
    }

    public static synchronized void a(int i, int i2) {
        synchronized (eq.class) {
            if (i2 < 16777215) {
                a.a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
            } else {
                com.xiaomi.channel.commonutils.logger.b.d("stats key should less than 16777215");
            }
        }
    }

    public static synchronized void a(int i, int i2, String str, int i3) {
        synchronized (eq.class) {
            long currentTimeMillis = System.currentTimeMillis();
            int i4 = (i << 24) | i2;
            if (a.a.containsKey(Integer.valueOf(i4))) {
                ek m350a = ep.m348a().m350a();
                m350a.a(i2);
                m350a.b((int) (currentTimeMillis - a.a.get(Integer.valueOf(i4)).longValue()));
                m350a.b(str);
                if (i3 > -1) {
                    m350a.c(i3);
                }
                ep.m348a().a(m350a);
                a.a.remove(Integer.valueOf(i2));
            } else {
                com.xiaomi.channel.commonutils.logger.b.d("stats key not found");
            }
        }
    }

    public static void a() {
        if (f424a == 0 || SystemClock.elapsedRealtime() - f424a > 7200000) {
            f424a = SystemClock.elapsedRealtime();
            a(0, a);
        }
    }

    public static void b() {
        a(0, a, null, -1);
    }

    public static void a(int i, int i2, int i3, String str, int i4) {
        ek m350a = ep.m348a().m350a();
        m350a.a((byte) i);
        m350a.a(i2);
        m350a.b(i3);
        m350a.b(str);
        m350a.c(i4);
        ep.m348a().a(m350a);
    }

    public static void a(int i) {
        ek m350a = ep.m348a().m350a();
        m350a.a(ej.CHANNEL_STATS_COUNTER.a());
        m350a.c(i);
        ep.m348a().a(m350a);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static byte[] m354a() {
        el m351a = ep.m348a().m351a();
        if (m351a != null) {
            return hq.a(m351a);
        }
        return null;
    }
}