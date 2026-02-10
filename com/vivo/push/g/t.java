package com.vivo.push.g;

import com.vivo.push.model.UnvarnishedMessage;
import com.xckj.base.Constant.ISMsgConstant;

/* compiled from: OnMessageReceiveTask.java */
final class t extends aa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public t(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    protected final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.o oVar = (com.vivo.push.b.o) vVar;
        UnvarnishedMessage e = oVar.e();
        if (e != null && e.isTransMsgArrive()) {
            com.vivo.push.m.a().a(new com.vivo.push.b.h(String.valueOf(oVar.g())));
        }
        if (com.vivo.push.m.a().g() && !a(com.vivo.push.util.ag.c(this.a), oVar.d(), oVar.j())) {
            super.a(ISMsgConstant.MSG_GET_QUAN_EREA);
        } else if (e != null) {
            if (e.isTransMsgExpired()) {
                com.vivo.push.util.t.d("OnMessageTask", "tragetType is Expired msg =" + e.getMsgId());
                this.b.onTransmissionMessageExpired(e);
                super.a(0);
                return;
            }
            int targetType = e.getTargetType();
            long msgId = e.getMsgId();
            com.vivo.push.util.t.d("OnMessageTask", "tragetType is " + targetType + " ; messageId is " + msgId);
            this.b.onTransmissionMessage(this.a, e);
            super.a(0);
        } else {
            super.a(2807);
            com.vivo.push.util.t.a("OnMessageTask", " message is null");
        }
    }
}