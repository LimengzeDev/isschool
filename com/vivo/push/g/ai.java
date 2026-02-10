package com.vivo.push.g;

import com.neutral.netsdk.HCNetSDK;

/* compiled from: SendCommandTask.java */
final class ai extends com.vivo.push.s {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ai(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    protected final void a(com.vivo.push.v vVar) {
        if (this.a == null) {
            com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask " + vVar + " ; mContext is Null");
        } else if (vVar == null) {
            com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask pushCommand is Null");
        } else {
            com.vivo.push.model.a a = com.vivo.push.util.z.a(this.a, com.vivo.push.restructure.a.a().f());
            int b = vVar.b();
            if (b != 2009) {
                if (b == 2011) {
                    com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask pushCommand is " + ((com.vivo.push.b.w) vVar).d());
                } else {
                    switch (b) {
                        case HCNetSDK.NET_DVR_SET_ALARMHOSTSUBSYSTEM_CFG /* 2002 */:
                        case 2003:
                        case 2004:
                        case 2005:
                            if (a == null || a.c()) {
                                com.vivo.push.m.a().a(((com.vivo.push.b.c) vVar).f(), HCNetSDK.NET_DVR_SET_RECORDCFG_V30);
                                break;
                            } else {
                                com.vivo.push.b.c cVar = (com.vivo.push.b.c) vVar;
                                int a2 = com.vivo.push.util.x.a(cVar);
                                if (a2 != 0) {
                                    com.vivo.push.m.a().a(cVar.f(), a2);
                                    return;
                                }
                            }
                            break;
                    }
                }
            } else if (com.vivo.push.util.t.b()) {
                com.vivo.push.m.a();
                com.vivo.push.restructure.a.a().e().e();
                com.vivo.push.util.c cVar2 = new com.vivo.push.util.c();
                cVar2.a(this.a, "com.vivo.push_preferences.hybridapptoken_v1");
                cVar2.b();
                new com.vivo.push.util.y(this.a).b();
            }
            if (a == null) {
                com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask " + vVar + " ; pushPkgInfo is Null");
                return;
            }
            String a3 = a.a();
            if (a.c()) {
                try {
                    com.vivo.push.m.a().a(((com.vivo.push.b.c) vVar).f(), 1004);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                vVar = new com.vivo.push.b.e();
                com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask " + vVar + " ; pkgName is InBlackList ");
            }
            com.vivo.push.a.a.a(this.a, a3, vVar);
        }
    }
}