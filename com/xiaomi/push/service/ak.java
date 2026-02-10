package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.push.cd;
import com.xiaomi.push.ch;
import com.xiaomi.push.dc;
import com.xiaomi.push.dq;
import com.xiaomi.push.ej;
import com.xiaomi.push.eq;
import com.xiaomi.push.es;
import com.xiaomi.push.fc;
import com.xiaomi.push.fm;
import com.xiaomi.push.fn;
import com.xiaomi.push.fo;
import com.xiaomi.push.fp;
import com.xiaomi.push.ga;
import com.xiaomi.push.service.am;
import java.util.Date;

public class ak {
    private XMPushService a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ak(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    public void a(fp fpVar) {
        if (!"5".equals(fpVar.k())) {
            b(fpVar);
        }
        String k = fpVar.k();
        if (TextUtils.isEmpty(k)) {
            k = "1";
            fpVar.l("1");
        }
        if (k.equals("0")) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Received wrong packet with chid = 0 : " + fpVar.mo397a());
        }
        if (fpVar instanceof fn) {
            fm a = fpVar.a("kick");
            if (a != null) {
                String l = fpVar.l();
                String a2 = a.a(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE);
                String a3 = a.a("reason");
                com.xiaomi.channel.commonutils.logger.b.m14a("kicked by server, chid=" + k + " res=" + am.b.a(l) + " type=" + a2 + " reason=" + a3);
                if ("wait".equals(a2)) {
                    am.b a4 = am.a().a(k, l);
                    if (a4 != null) {
                        this.a.a(a4);
                        a4.a(am.c.unbind, 3, 0, a3, a2);
                        return;
                    }
                    return;
                }
                this.a.a(k, l, 3, a3, a2);
                am.a().m664a(k, l);
                return;
            }
        } else if (fpVar instanceof fo) {
            fo foVar = (fo) fpVar;
            if ("redir".equals(foVar.b())) {
                fm a5 = foVar.a("hosts");
                if (a5 != null) {
                    a(a5);
                    return;
                }
                return;
            }
        }
        this.a.m632b().a(this.a, k, fpVar);
    }

    public void a(es esVar) {
        if (5 != esVar.a()) {
            c(esVar);
        }
        try {
            b(esVar);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("handle Blob chid = " + esVar.a() + " cmd = " + esVar.m356a() + " packetid = " + esVar.e() + " failure ", e);
        }
    }

    public void b(es esVar) {
        String m356a = esVar.m356a();
        if (esVar.a() == 0) {
            if ("PING".equals(m356a)) {
                byte[] m360a = esVar.m360a();
                if (m360a != null && m360a.length > 0) {
                    dq.j a = dq.j.a(m360a);
                    if (a.m314b()) {
                        ax.a().a(a.m312a());
                    }
                }
                if (!"com.xiaomi.xmsf".equals(this.a.getPackageName())) {
                    this.a.m629a();
                }
                if ("1".equals(esVar.e())) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("received a server ping");
                } else {
                    eq.b();
                }
                this.a.m633b();
                return;
            } else if ("SYNC".equals(m356a)) {
                if ("CONF".equals(esVar.m363b())) {
                    ax.a().a(dq.b.a(esVar.m360a()));
                    return;
                } else if (TextUtils.equals("U", esVar.m363b())) {
                    dq.k a2 = dq.k.a(esVar.m360a());
                    dc.a(this.a).a(a2.m316a(), a2.m319b(), new Date(a2.m315a()), new Date(a2.m318b()), a2.c() * 1024, a2.e());
                    es esVar2 = new es();
                    esVar2.a(0);
                    esVar2.a(esVar.m356a(), "UCA");
                    esVar2.a(esVar.e());
                    XMPushService xMPushService = this.a;
                    xMPushService.a(new aw(xMPushService, esVar2));
                    return;
                } else if (TextUtils.equals("P", esVar.m363b())) {
                    dq.i a3 = dq.i.a(esVar.m360a());
                    es esVar3 = new es();
                    esVar3.a(0);
                    esVar3.a(esVar.m356a(), "PCA");
                    esVar3.a(esVar.e());
                    dq.i iVar = new dq.i();
                    if (a3.m310a()) {
                        iVar.a(a3.m309a());
                    }
                    esVar3.a(iVar.a(), (String) null);
                    XMPushService xMPushService2 = this.a;
                    xMPushService2.a(new aw(xMPushService2, esVar3));
                    com.xiaomi.channel.commonutils.logger.b.m14a("ACK msgP: id = " + esVar.e());
                    return;
                } else {
                    return;
                }
            } else if ("NOTIFY".equals(esVar.m356a())) {
                dq.h a4 = dq.h.a(esVar.m360a());
                com.xiaomi.channel.commonutils.logger.b.m14a("notify by server err = " + a4.c() + " desc = " + a4.m306a());
                return;
            } else {
                return;
            }
        }
        String num = Integer.toString(esVar.a());
        if ("SECMSG".equals(esVar.m356a())) {
            if (!esVar.m359a()) {
                this.a.m632b().a(this.a, num, esVar);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("Recv SECMSG errCode = " + esVar.b() + " errStr = " + esVar.m366c());
        } else if ("BIND".equals(m356a)) {
            dq.d a5 = dq.d.a(esVar.m360a());
            String g = esVar.g();
            am.b a6 = am.a().a(num, g);
            if (a6 == null) {
                return;
            }
            if (a5.m277a()) {
                com.xiaomi.channel.commonutils.logger.b.m14a("SMACK: channel bind succeeded, chid=" + esVar.a());
                a6.a(am.c.binded, 1, 0, (String) null, (String) null);
                return;
            }
            String m276a = a5.m276a();
            if ("auth".equals(m276a)) {
                if ("invalid-sig".equals(a5.m278b())) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("SMACK: bind error invalid-sig token = " + a6.c + " sec = " + a6.h);
                    eq.a(0, ej.BIND_INVALID_SIG.a(), 1, null, 0);
                }
                a6.a(am.c.unbind, 1, 5, a5.m278b(), m276a);
                am.a().m664a(num, g);
            } else if ("cancel".equals(m276a)) {
                a6.a(am.c.unbind, 1, 7, a5.m278b(), m276a);
                am.a().m664a(num, g);
            } else if ("wait".equals(m276a)) {
                this.a.a(a6);
                a6.a(am.c.unbind, 1, 7, a5.m278b(), m276a);
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("SMACK: channel bind failed, chid=" + num + " reason=" + a5.m278b());
        } else if ("KICK".equals(m356a)) {
            dq.g a7 = dq.g.a(esVar.m360a());
            String g2 = esVar.g();
            String m301a = a7.m301a();
            String m303b = a7.m303b();
            com.xiaomi.channel.commonutils.logger.b.m14a("kicked by server, chid=" + num + " res= " + am.b.a(g2) + " type=" + m301a + " reason=" + m303b);
            if ("wait".equals(m301a)) {
                am.b a8 = am.a().a(num, g2);
                if (a8 != null) {
                    this.a.a(a8);
                    a8.a(am.c.unbind, 3, 0, m303b, m301a);
                    return;
                }
                return;
            }
            this.a.a(num, g2, 3, m303b, m301a);
            am.a().m664a(num, g2);
        }
    }

    private void b(fp fpVar) {
        am.b a;
        String l = fpVar.l();
        String k = fpVar.k();
        if (TextUtils.isEmpty(l) || TextUtils.isEmpty(k) || (a = am.a().a(k, l)) == null) {
            return;
        }
        ga.a(this.a, a.f962a, ga.a(fpVar.mo397a()), true, true, System.currentTimeMillis());
    }

    private void c(es esVar) {
        am.b a;
        String g = esVar.g();
        String num = Integer.toString(esVar.a());
        if (TextUtils.isEmpty(g) || TextUtils.isEmpty(num) || (a = am.a().a(num, g)) == null) {
            return;
        }
        ga.a(this.a, a.f962a, esVar.c(), true, true, System.currentTimeMillis());
    }

    private void a(fm fmVar) {
        String c = fmVar.c();
        if (TextUtils.isEmpty(c)) {
            return;
        }
        String[] split = c.split(";");
        cd a = ch.a().a(fc.a(), false);
        if (a == null || split.length <= 0) {
            return;
        }
        a.a(split);
        this.a.a(20, (Exception) null);
        this.a.a(true);
    }
}