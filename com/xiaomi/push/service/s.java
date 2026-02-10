package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.fj;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.util.Collection;

public class s extends XMPushService.j {
    private XMPushService a;

    /* renamed from: a  reason: collision with other field name */
    private String f1036a;

    /* renamed from: a  reason: collision with other field name */
    private byte[] f1037a;
    private String b;
    private String c;

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "register app";
    }

    public s(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.a = xMPushService;
        this.f1036a = str;
        this.f1037a = bArr;
        this.b = str2;
        this.c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo345a() {
        am.b next;
        p m708a = q.m708a((Context) this.a);
        if (m708a == null) {
            try {
                m708a = q.a(this.a, this.f1036a, this.b, this.c);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to register push account. " + e);
            }
        }
        if (m708a == null) {
            com.xiaomi.channel.commonutils.logger.b.d("no account for registration.");
            t.a(this.a, ErrorCode.ERROR_AUTHERICATION_ERROR, "no account.");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("do registration now.");
        Collection<am.b> m660a = am.a().m660a("5");
        if (m660a.isEmpty()) {
            next = m708a.a(this.a);
            w.a(this.a, next);
            am.a().a(next);
        } else {
            next = m660a.iterator().next();
        }
        if (this.a.m635c()) {
            try {
                if (next.f960a == am.c.binded) {
                    w.a(this.a, this.f1036a, this.f1037a);
                } else if (next.f960a == am.c.unbind) {
                    t.a(this.f1036a, this.f1037a);
                    XMPushService xMPushService = this.a;
                    xMPushService.getClass();
                    xMPushService.a(new XMPushService.b(next));
                }
                return;
            } catch (fj e2) {
                com.xiaomi.channel.commonutils.logger.b.d("meet error, disconnect connection. " + e2);
                this.a.a(10, e2);
                return;
            }
        }
        t.a(this.f1036a, this.f1037a);
        this.a.a(true);
    }
}