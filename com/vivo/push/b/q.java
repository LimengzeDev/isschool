package com.vivo.push.b;

import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;

/* compiled from: OnNotifyArrivedReceiveCommand.java */
public final class q extends v {
    protected InsideNotificationItem a;
    private String b;

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final String toString() {
        return "OnNotifyArrivedCommand";
    }

    public q() {
        super(4);
    }

    public final InsideNotificationItem d() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        String b = com.vivo.push.util.u.b(this.a);
        this.b = b;
        dVar.a("notification_v1", b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        String a = dVar.a("notification_v1");
        this.b = a;
        if (TextUtils.isEmpty(a)) {
            return;
        }
        InsideNotificationItem a2 = com.vivo.push.util.u.a(this.b);
        this.a = a2;
        if (a2 != null) {
            a2.setMsgId(g());
        }
    }

    public final String e() {
        if (TextUtils.isEmpty(this.b)) {
            InsideNotificationItem insideNotificationItem = this.a;
            if (insideNotificationItem == null) {
                return null;
            }
            return com.vivo.push.util.u.b(insideNotificationItem);
        }
        return this.b;
    }

    public final boolean f() {
        InsideNotificationItem insideNotificationItem = this.a;
        return insideNotificationItem != null && insideNotificationItem.isNoShowOnForeground();
    }
}