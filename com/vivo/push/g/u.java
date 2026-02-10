package com.vivo.push.g;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;
import java.util.HashMap;

/* compiled from: OnNotificationArrivedReceiveTask.java */
public final class u extends aa {

    /* compiled from: OnNotificationArrivedReceiveTask.java */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    protected final void a(com.vivo.push.v vVar) {
        if (vVar == null) {
            com.vivo.push.util.t.a("OnNotificationArrivedTask", "command is null");
            return;
        }
        com.vivo.push.b.q qVar = (com.vivo.push.b.q) vVar;
        boolean d = com.vivo.push.util.z.d(this.a, this.a.getPackageName());
        if (!d && !qVar.f()) {
            com.vivo.push.b.x xVar = new com.vivo.push.b.x(2101L);
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("messageID", String.valueOf(qVar.g()));
            String a2 = com.vivo.push.restructure.a.a().e().a();
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put("remoteAppId", a2);
            }
            xVar.a(hashMap);
            com.vivo.push.m.a().a(xVar);
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "PushMessageReceiver " + this.a.getPackageName() + " isMsgNoShowOnForeground :" + qVar.g());
            return;
        }
        com.vivo.push.m.a().a(new com.vivo.push.b.h(String.valueOf(qVar.g())));
        if (com.vivo.push.m.a().g() && !a(com.vivo.push.util.ag.c(this.a), qVar.e(), qVar.j())) {
            com.vivo.push.b.x xVar2 = new com.vivo.push.b.x(1021L);
            HashMap<String, String> hashMap2 = new HashMap<>();
            hashMap2.put("messageID", String.valueOf(qVar.g()));
            String a3 = com.vivo.push.restructure.a.a().e().a();
            if (!TextUtils.isEmpty(a3)) {
                hashMap2.put("remoteAppId", a3);
            }
            xVar2.a(hashMap2);
            com.vivo.push.m.a().a(xVar2);
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "vertifyMsg not match =" + qVar.g());
            return;
        }
        InsideNotificationItem d2 = qVar.d();
        if (d2 != null) {
            int targetType = d2.getTargetType();
            String targetContent = d2.getTargetContent();
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "targetType is " + targetType + " ; target is " + targetContent);
            com.vivo.push.t.c(new v(this, d2, qVar, d));
            return;
        }
        com.vivo.push.util.t.a("OnNotificationArrivedTask", "notify is null");
        Context context = this.a;
        com.vivo.push.util.t.c(context, "通知内容为空，" + qVar.g());
        com.vivo.push.util.f.a(qVar.g(), 1027L);
    }
}