package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.ct;
import com.xiaomi.push.es;
import com.xiaomi.push.fb;
import com.xiaomi.push.fj;
import com.xiaomi.push.fp;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.gv;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.hv;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.ay;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
public final class w {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(XMPushService xMPushService) {
        p m708a = q.m708a(xMPushService.getApplicationContext());
        if (m708a != null) {
            am.b a = q.m708a(xMPushService.getApplicationContext()).a(xMPushService);
            com.xiaomi.channel.commonutils.logger.b.m14a("prepare account. " + a.f962a);
            a(xMPushService, a);
            am.a().a(a);
            a(xMPushService, m708a, 172800);
        }
    }

    private static void a(final XMPushService xMPushService, final p pVar, int i) {
        ay.a(xMPushService).a(new ay.a("MSAID", i) { // from class: com.xiaomi.push.service.w.1
            @Override // com.xiaomi.push.service.ay.a
            void a(ay ayVar) {
                com.xiaomi.push.ao a = com.xiaomi.push.ao.a(xMPushService);
                String a2 = ayVar.a("MSAID", "msaid");
                String mo102a = a.mo102a();
                if (TextUtils.isEmpty(mo102a) || TextUtils.equals(a2, mo102a)) {
                    return;
                }
                ayVar.a("MSAID", "msaid", mo102a);
                hf hfVar = new hf();
                hfVar.b(pVar.d);
                hfVar.c(gq.ClientInfoUpdate.f561a);
                hfVar.a(aj.a());
                hfVar.a(new HashMap());
                a.a(hfVar.m510a());
                byte[] a3 = hq.a(w.a(xMPushService.getPackageName(), pVar.d, hfVar, gg.Notification));
                XMPushService xMPushService2 = xMPushService;
                xMPushService2.a(xMPushService2.getPackageName(), a3, true);
            }
        });
    }

    private static String a(hc hcVar) {
        if (hcVar.f682a != null && hcVar.f682a.f600b != null) {
            String str = hcVar.f682a.f600b.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return hcVar.f688b;
    }

    static es a(p pVar, Context context, hc hcVar) {
        try {
            es esVar = new es();
            esVar.a(5);
            esVar.c(pVar.f1031a);
            esVar.b(a(hcVar));
            esVar.a("SECMSG", "message");
            String str = pVar.f1031a;
            hcVar.f683a.f610a = str.substring(0, str.indexOf("@"));
            hcVar.f683a.f614c = str.substring(str.indexOf("/") + 1);
            esVar.a(hq.a(hcVar), pVar.c);
            esVar.a((short) 1);
            com.xiaomi.channel.commonutils.logger.b.m14a("try send mi push message. packagename:" + hcVar.f688b + " action:" + hcVar.f681a);
            return esVar;
        } catch (NullPointerException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    static es a(XMPushService xMPushService, byte[] bArr) {
        hc hcVar = new hc();
        try {
            hq.a(hcVar, bArr);
            return a(q.m708a((Context) xMPushService), xMPushService, hcVar);
        } catch (hv e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends hr<T, ?>> hc a(String str, String str2, T t, gg ggVar) {
        return a(str, str2, t, ggVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends hr<T, ?>> hc b(String str, String str2, T t, gg ggVar) {
        return a(str, str2, t, ggVar, false);
    }

    private static <T extends hr<T, ?>> hc a(String str, String str2, T t, gg ggVar, boolean z) {
        byte[] a = hq.a(t);
        hc hcVar = new hc();
        gv gvVar = new gv();
        gvVar.f609a = 5L;
        gvVar.f610a = "fakeid";
        hcVar.a(gvVar);
        hcVar.a(ByteBuffer.wrap(a));
        hcVar.a(ggVar);
        hcVar.b(z);
        hcVar.b(str);
        hcVar.a(false);
        hcVar.a(str2);
        return hcVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static hc a(String str, String str2) {
        hf hfVar = new hf();
        hfVar.b(str2);
        hfVar.c("package uninstalled");
        hfVar.a(fp.i());
        hfVar.a(false);
        return a(str, str2, hfVar, gg.Notification);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static hc b(String str, String str2) {
        hf hfVar = new hf();
        hfVar.b(str2);
        hfVar.c(gq.AppDataCleared.f561a);
        hfVar.a(aj.a());
        hfVar.a(false);
        return a(str, str2, hfVar, gg.Notification);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(final XMPushService xMPushService, am.b bVar) {
        bVar.a((Messenger) null);
        bVar.a(new am.b.a() { // from class: com.xiaomi.push.service.w.2
            @Override // com.xiaomi.push.service.am.b.a
            public void a(am.c cVar, am.c cVar2, int i) {
                if (cVar2 == am.c.binded) {
                    t.a(XMPushService.this, true);
                    t.a(XMPushService.this);
                } else if (cVar2 == am.c.unbind) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("onChange unbind");
                    t.a(XMPushService.this, ErrorCode.ERROR_SERVICE_UNAVAILABLE, " the push is not connected.");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(XMPushService xMPushService, String str, byte[] bArr) {
        ct.a(str, xMPushService.getApplicationContext(), bArr);
        fb m627a = xMPushService.m627a();
        if (m627a != null) {
            if (m627a.mo373a()) {
                es a = a(xMPushService, bArr);
                if (a != null) {
                    m627a.b(a);
                    return;
                } else {
                    t.a(xMPushService, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "not a valid message");
                    return;
                }
            }
            throw new fj("Don't support XMPP connection.");
        }
        throw new fj("try send msg while connection is null.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(XMPushService xMPushService, hc hcVar) {
        ct.a(hcVar.b(), xMPushService.getApplicationContext(), hcVar, -1);
        fb m627a = xMPushService.m627a();
        if (m627a != null) {
            if (m627a.mo373a()) {
                es a = a(q.m708a((Context) xMPushService), xMPushService, hcVar);
                if (a != null) {
                    m627a.b(a);
                    return;
                }
                return;
            }
            throw new fj("Don't support XMPP connection.");
        }
        throw new fj("try send msg while connection is null.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }
}