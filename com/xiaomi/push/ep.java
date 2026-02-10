package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.ay;
import com.xiaomi.push.dq;
import com.xiaomi.push.ih;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.ax;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class ep {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private long f419a;

    /* renamed from: a  reason: collision with other field name */
    private eo f421a;

    /* renamed from: a  reason: collision with other field name */
    private String f422a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f423a = false;

    /* renamed from: a  reason: collision with other field name */
    private ay f420a = ay.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        static final ep a = new ep();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static ep m348a() {
        return a.a;
    }

    public static eo a() {
        eo eoVar;
        synchronized (a.a) {
            eoVar = a.a.f421a;
        }
        return eoVar;
    }

    public synchronized void a(XMPushService xMPushService) {
        this.f421a = new eo(xMPushService);
        this.f422a = "";
        com.xiaomi.push.service.ax.a().a(new ax.a() { // from class: com.xiaomi.push.ep.1
            @Override // com.xiaomi.push.service.ax.a
            public void a(dq.b bVar) {
                if (bVar.m267e()) {
                    ep.m348a().m352a(bVar.e());
                }
            }
        });
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m353a() {
        return this.f423a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m352a(int i) {
        if (i > 0) {
            int i2 = i * 1000;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.a == i2 && this.f423a) {
                return;
            }
            this.f423a = true;
            this.f419a = System.currentTimeMillis();
            this.a = i2;
            com.xiaomi.channel.commonutils.logger.b.c("enable dot duration = " + i2 + " start = " + this.f419a);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private void m349a() {
        if (!this.f423a || System.currentTimeMillis() - this.f419a <= this.a) {
            return;
        }
        this.f423a = false;
        this.f419a = 0L;
    }

    boolean b() {
        m349a();
        return this.f423a && this.f420a.m125a() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public synchronized el m351a() {
        el elVar;
        elVar = null;
        if (b()) {
            elVar = a(av.d(this.f421a.f416a) ? 750 : 375);
        }
        return elVar;
    }

    private el a(int i) {
        ArrayList arrayList = new ArrayList();
        el elVar = new el(this.f422a, arrayList);
        if (!av.d(this.f421a.f416a)) {
            elVar.a(i.f(this.f421a.f416a));
        }
        ij ijVar = new ij(i);
        ib a2 = new ih.a().a(ijVar);
        try {
            elVar.b(a2);
        } catch (hv unused) {
        }
        LinkedList<ay.a> m126a = this.f420a.m126a();
        while (m126a.size() > 0) {
            try {
                ek a3 = a(m126a.getLast());
                if (a3 != null) {
                    a3.b(a2);
                }
                if (ijVar.a() > i) {
                    break;
                }
                if (a3 != null) {
                    arrayList.add(a3);
                }
                m126a.removeLast();
            } catch (hv | NoSuchElementException unused2) {
            }
        }
        return elVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public synchronized ek m350a() {
        ek ekVar;
        ekVar = new ek();
        ekVar.a(av.m113a((Context) this.f421a.f416a));
        ekVar.f393a = (byte) 0;
        ekVar.f397b = 1;
        ekVar.d((int) (System.currentTimeMillis() / 1000));
        return ekVar;
    }

    private ek a(ay.a aVar) {
        if (aVar.f165a == 0) {
            if (aVar.f166a instanceof ek) {
                return (ek) aVar.f166a;
            }
            return null;
        }
        ek m350a = m350a();
        m350a.a(ej.CHANNEL_STATS_COUNTER.a());
        m350a.c(aVar.f165a);
        m350a.c(aVar.f167a);
        return m350a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(ek ekVar) {
        this.f420a.a(ekVar);
    }
}