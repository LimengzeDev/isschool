package com.xiaomi.push.service;

import com.xiaomi.push.es;
import com.xiaomi.push.fj;
import com.xiaomi.push.service.XMPushService;

public class aw extends XMPushService.j {
    private es a;

    /* renamed from: a  reason: collision with other field name */
    private XMPushService f978a;

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send a message.";
    }

    public aw(XMPushService xMPushService, es esVar) {
        super(4);
        this.f978a = xMPushService;
        this.a = esVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo345a() {
        try {
            es esVar = this.a;
            if (esVar != null) {
                if (e.a(esVar)) {
                    this.a.c(System.currentTimeMillis() - this.a.m355a());
                }
                this.f978a.a(this.a);
            }
        } catch (fj e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f978a.a(10, e);
        }
    }
}