package com.vivo.push.g;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import com.vivo.push.sdk.PushMessageCallback;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OnNotificationArrivedReceiveTask.java */
public final class v implements Runnable {
    final /* synthetic */ InsideNotificationItem a;
    final /* synthetic */ com.vivo.push.b.q b;
    final /* synthetic */ boolean c;
    final /* synthetic */ u d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(u uVar, InsideNotificationItem insideNotificationItem, com.vivo.push.b.q qVar, boolean z) {
        this.d = uVar;
        this.a = insideNotificationItem;
        this.b = qVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        Context context6;
        char c;
        Context context7;
        Context context8;
        Context context9;
        if (this.a.isNoShowOnForeground()) {
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "msg " + this.a.getMsgId() + " no show on foreground");
            this.d.b.onForegroundMessageArrived(com.vivo.push.util.u.a(this.a));
        } else if (this.a.isAppInstallCompleteMsg()) {
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "msg " + this.a.getMsgId() + " notify app install");
            this.d.b.onAppInstallCompleteShowMsg(this.a.getThirdPackageName());
        } else {
            PushMessageCallback pushMessageCallback = this.d.b;
            context = this.d.a;
            NotifyArriveCallbackByUser onNotificationMessageArrived = pushMessageCallback.onNotificationMessageArrived(context, com.vivo.push.util.u.a(this.a));
            int a = this.d.a(onNotificationMessageArrived);
            if (a > 0) {
                com.vivo.push.util.f.a(a, this.d.a(this.b.g()));
                return;
            }
            int b = this.d.b();
            if (b > 0) {
                StringBuilder sb = new StringBuilder("pkg name : ");
                context8 = this.d.a;
                sb.append(context8.getPackageName());
                sb.append(" notify channel switch is ");
                sb.append(b);
                com.vivo.push.util.t.b("OnNotificationArrivedTask", sb.toString());
                context9 = this.d.a;
                com.vivo.push.util.t.b(context9, "允许通知开关或者推送通知渠道开关关闭，导致通知无法展示，请到设置页打开应用通知开关 ".concat(String.valueOf(b)));
                com.vivo.push.util.f.a(b, this.d.a(this.b.g()));
            } else if (!this.c || !this.a.isOperateMsg() || com.vivo.push.util.ah.a().a(this.a.getWindowPeriod())) {
                context2 = this.d.a;
                InsideNotificationItem insideNotificationItem = this.a;
                long g = this.b.g();
                PushMessageCallback pushMessageCallback2 = this.d.b;
                context3 = this.d.a;
                com.vivo.push.util.o oVar = new com.vivo.push.util.o(context2, insideNotificationItem, g, pushMessageCallback2.isAllowNet(context3), new w(this), onNotificationMessageArrived);
                boolean isShowBigPicOnMobileNet = this.a.isShowBigPicOnMobileNet();
                String purePicUrl = this.a.getPurePicUrl();
                if (TextUtils.isEmpty(purePicUrl)) {
                    purePicUrl = this.a.getCoverUrl();
                }
                if (!TextUtils.isEmpty(purePicUrl)) {
                    com.vivo.push.util.t.c("OnNotificationArrivedTask", "showCode=".concat(String.valueOf(isShowBigPicOnMobileNet)));
                    if (!isShowBigPicOnMobileNet) {
                        context5 = this.d.a;
                        com.vivo.push.util.t.a(context5, "mobile net unshow");
                        context6 = this.d.a;
                        NetworkInfo a2 = com.vivo.push.util.w.a(context6);
                        if (a2 != null && a2.getState() == NetworkInfo.State.CONNECTED) {
                            int type = a2.getType();
                            c = type == 1 ? (char) 2 : type == 0 ? (char) 1 : (char) 3;
                        } else {
                            c = 0;
                        }
                        if (c == 1) {
                            purePicUrl = null;
                            this.a.clearCoverUrl();
                            this.a.clearPurePicUrl();
                        }
                    } else {
                        context4 = this.d.a;
                        com.vivo.push.util.t.a(context4, "mobile net show");
                    }
                }
                oVar.execute(this.a.getIconUrl(), purePicUrl);
            } else {
                com.vivo.push.util.f.a(1017L, this.d.a(this.b.g()));
                context7 = this.d.a;
                com.vivo.push.util.t.b(context7, "内部运营消息不在窗口期内，不做展示");
            }
        }
    }
}