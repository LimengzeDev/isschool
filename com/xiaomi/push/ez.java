package com.xiaomi.push;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.dq;
import com.xiaomi.push.fb;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;

public class ez extends fi {
    private eu a;

    /* renamed from: a  reason: collision with other field name */
    private ev f448a;

    /* renamed from: a  reason: collision with other field name */
    private Thread f449a;

    /* renamed from: a  reason: collision with other field name */
    private byte[] f450a;

    @Override // com.xiaomi.push.fb
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo373a() {
        return true;
    }

    public ez(XMPushService xMPushService, fc fcVar) {
        super(xMPushService, fcVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public synchronized byte[] m374a() {
        if (this.f450a == null && !TextUtils.isEmpty(this.f464a)) {
            String m672a = com.xiaomi.push.service.ax.m672a();
            this.f450a = com.xiaomi.push.service.ar.a(this.f464a.getBytes(), (this.f464a.substring(this.f464a.length() / 2) + m672a.substring(m672a.length() / 2)).getBytes());
        }
        return this.f450a;
    }

    private es a(boolean z) {
        ey eyVar = new ey();
        if (z) {
            eyVar.a("1");
        }
        byte[] m354a = eq.m354a();
        if (m354a != null) {
            dq.j jVar = new dq.j();
            jVar.a(a.a(m354a));
            eyVar.a(jVar.a(), (String) null);
        }
        return eyVar;
    }

    @Override // com.xiaomi.push.fi
    /* renamed from: a  reason: collision with other method in class */
    protected void mo372a(boolean z) {
        if (this.f448a != null) {
            es a = a(z);
            com.xiaomi.channel.commonutils.logger.b.m14a("[Slim] SND ping id=" + a.e());
            b(a);
            f();
            return;
        }
        throw new fj("The BlobWriter is null.");
    }

    @Override // com.xiaomi.push.fb
    public synchronized void a(am.b bVar) {
        er.a(bVar, c(), this);
    }

    @Override // com.xiaomi.push.fb
    public synchronized void a(String str, String str2) {
        er.a(str, str2, this);
    }

    @Override // com.xiaomi.push.fi
    protected synchronized void a(int i, Exception exc) {
        eu euVar = this.a;
        if (euVar != null) {
            euVar.b();
            this.a = null;
        }
        ev evVar = this.f448a;
        if (evVar != null) {
            try {
                evVar.b();
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("SlimConnection shutdown cause exception: " + e);
            }
            this.f448a = null;
        }
        this.f450a = null;
        super.a(i, exc);
    }

    @Override // com.xiaomi.push.fi, com.xiaomi.push.fb
    public void a(es[] esVarArr) {
        for (es esVar : esVarArr) {
            b(esVar);
        }
    }

    @Override // com.xiaomi.push.fb
    @Deprecated
    public void a(fp fpVar) {
        b(es.a(fpVar, (String) null));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.fi
    /* renamed from: a */
    public synchronized void mo392a() {
        h();
        this.f448a.a();
    }

    private void h() {
        try {
            this.a = new eu(this.f478a.getInputStream(), this);
            this.f448a = new ev(this.f478a.getOutputStream(), this);
            Thread thread = new Thread("Blob Reader (" + this.b + ")") { // from class: com.xiaomi.push.ez.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        ez.this.a.m368a();
                    } catch (Exception e) {
                        ez.this.c(9, e);
                    }
                }
            };
            this.f449a = thread;
            thread.start();
        } catch (Exception e) {
            throw new fj("Error to init reader and writer", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(fp fpVar) {
        if (fpVar == null) {
            return;
        }
        for (fb.a aVar : this.f467a.values()) {
            aVar.a(fpVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(es esVar) {
        if (esVar == null) {
            return;
        }
        if (com.xiaomi.push.service.e.a(esVar)) {
            es esVar2 = new es();
            esVar2.a(esVar.a());
            esVar2.a("SYNC", "ACK_RTT");
            esVar2.a(esVar.e());
            esVar2.b(esVar.m362b());
            esVar2.a(esVar.m365c());
            this.f463a.a(new com.xiaomi.push.service.aw(this.f463a, esVar2));
        }
        if (esVar.m359a()) {
            com.xiaomi.channel.commonutils.logger.b.m14a("[Slim] RCV blob chid=" + esVar.a() + "; id=" + esVar.e() + "; errCode=" + esVar.b() + "; err=" + esVar.m366c());
        }
        if (esVar.a() == 0) {
            if ("PING".equals(esVar.m356a())) {
                com.xiaomi.channel.commonutils.logger.b.m14a("[Slim] RCV ping id=" + esVar.e());
                g();
            } else if ("CLOSE".equals(esVar.m356a())) {
                c(13, null);
            }
        }
        for (fb.a aVar : this.f467a.values()) {
            aVar.a(esVar);
        }
    }

    @Override // com.xiaomi.push.fb
    public void b(es esVar) {
        ev evVar = this.f448a;
        if (evVar != null) {
            try {
                int a = evVar.a(esVar);
                this.d = SystemClock.elapsedRealtime();
                String f = esVar.f();
                if (!TextUtils.isEmpty(f)) {
                    ga.a(this.f463a, f, a, false, true, System.currentTimeMillis());
                }
                for (fb.a aVar : this.f470b.values()) {
                    aVar.a(esVar);
                }
                return;
            } catch (Exception e) {
                throw new fj(e);
            }
        }
        throw new fj("the writer is null.");
    }
}