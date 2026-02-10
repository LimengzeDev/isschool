package com.xiaomi.push.service;

import com.xiaomi.push.es;
import com.xiaomi.push.fj;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
public class c extends XMPushService.j {
    private XMPushService a;

    /* renamed from: a  reason: collision with other field name */
    private es[] f1002a;

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "batch send message.";
    }

    public c(XMPushService xMPushService, es[] esVarArr) {
        super(4);
        this.a = xMPushService;
        this.f1002a = esVarArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo345a() {
        try {
            es[] esVarArr = this.f1002a;
            if (esVarArr != null) {
                this.a.a(esVarArr);
            }
        } catch (fj e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.a.a(10, e);
        }
    }
}