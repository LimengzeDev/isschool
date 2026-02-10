package com.vivo.push.g;

import com.neutral.netsdk.HCNetSDK;

/* compiled from: UnbindAppSendCommandTask.java */
final class aj extends com.vivo.push.s {
    /* JADX INFO: Access modifiers changed from: package-private */
    public aj(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    protected final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.c cVar = (com.vivo.push.b.c) vVar;
        com.vivo.push.model.a a = com.vivo.push.util.z.a(this.a, com.vivo.push.restructure.a.a().f());
        if (a == null) {
            com.vivo.push.m.a().a(cVar.f(), HCNetSDK.NET_DVR_SET_RECORDCFG_V30, new Object[0]);
            return;
        }
        String a2 = a.a();
        if (a.c()) {
            com.vivo.push.m.a().a(cVar.f(), 1004, new Object[0]);
            vVar = new com.vivo.push.b.e();
        } else {
            int a3 = com.vivo.push.util.x.a(cVar);
            if (a3 != 0) {
                com.vivo.push.m.a().a(cVar.f(), a3, new Object[0]);
                return;
            }
        }
        com.vivo.push.a.a.a(this.a, a2, vVar);
    }
}