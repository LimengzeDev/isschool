package com.vivo.push.g;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.tbs.reader.ITbsReader;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.util.NotifyAdapterUtil;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.base.Constant.ISMsgConstant;
import java.util.HashMap;

/* compiled from: NotifyInnerClientClickTask.java */
public final class d extends aa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public d(com.vivo.push.v vVar) {
        super(vVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dc A[Catch: Exception -> 0x01b0, TryCatch #0 {Exception -> 0x01b0, blocks: (B:18:0x00b1, B:20:0x00b8, B:22:0x00c2, B:24:0x00ce, B:30:0x00dc, B:54:0x01a3, B:31:0x00ee, B:33:0x0101, B:35:0x010b, B:36:0x011b, B:40:0x012c, B:42:0x0132, B:44:0x013e, B:46:0x015e, B:48:0x0164, B:49:0x016b, B:51:0x018a, B:53:0x018e, B:39:0x0124), top: B:61:0x00b1 }] */
    @Override // com.vivo.push.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(com.vivo.push.v vVar) {
        Intent intent;
        boolean z;
        com.vivo.push.b.p pVar = (com.vivo.push.b.p) vVar;
        if (pVar == null) {
            com.vivo.push.util.t.d("NotifyInnerClientTask", "current onNotifyArrivedCommand is null");
            return;
        }
        InsideNotificationItem f = pVar.f();
        if (f == null) {
            com.vivo.push.util.t.d("NotifyInnerClientTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage a = com.vivo.push.util.u.a(f);
        boolean equals = this.a.getPackageName().equals(pVar.d());
        if (equals) {
            NotifyAdapterUtil.cancelNotify(this.a);
        }
        if (equals) {
            com.vivo.push.b.x xVar = new com.vivo.push.b.x(1030L);
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE, ISMsgConstant.CHAT_TYPE_CHARGE_NO);
            hashMap.put("messageID", String.valueOf(pVar.e()));
            hashMap.put("platform", this.a.getPackageName());
            String a2 = com.vivo.push.restructure.a.a().e().a();
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put("remoteAppId", a2);
            }
            xVar.a(hashMap);
            com.vivo.push.m.a().a(xVar);
            com.vivo.push.util.t.d("NotifyInnerClientTask", "notification is clicked by skip type[" + a.getSkipType() + "]");
            com.vivo.push.util.t.d("NotifyInnerClientTask", "notification is clicked by skip content[" + a.getSkipContent() + "]");
            try {
                if (a.getSkipType() == 2) {
                    String skipContent = a.getSkipContent();
                    if (!TextUtils.isEmpty(skipContent)) {
                        String lowerCase = skipContent.toLowerCase();
                        if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://")) {
                            z = true;
                            if (z) {
                                return;
                            }
                            intent = new Intent("android.intent.action.VIEW", Uri.parse(skipContent));
                            intent.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
                        }
                    }
                    z = false;
                    if (z) {
                    }
                } else {
                    intent = new Intent(pVar.g());
                    if (!TextUtils.isEmpty(pVar.h()) && !TextUtils.isEmpty(pVar.i())) {
                        intent.setComponent(new ComponentName(pVar.h(), pVar.i()));
                    }
                    String packageName = intent.getComponent() == null ? null : intent.getComponent().getPackageName();
                    if (!TextUtils.isEmpty(packageName) && !this.a.getPackageName().equals(packageName)) {
                        com.vivo.push.util.t.a("NotifyInnerClientTask", "inner activity component error : local pkgName is " + this.a.getPackageName() + "; but remote pkgName is " + packageName);
                        return;
                    }
                    if (pVar.j() != null) {
                        intent.setData(pVar.j());
                    }
                    intent.setSelector(null);
                    intent.setPackage(this.a.getPackageName());
                    intent.addFlags(335544320);
                    ActivityInfo resolveActivityInfo = intent.resolveActivityInfo(this.a.getPackageManager(), WXMediaMessage.THUMB_LENGTH_LIMIT);
                    if (resolveActivityInfo != null && !resolveActivityInfo.exported) {
                        com.vivo.push.util.t.d("NotifyInnerClientTask", "activity is not exported : " + resolveActivityInfo.toString());
                    }
                }
                intent.putExtras(pVar.k());
                this.a.startActivity(intent);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        com.vivo.push.util.t.a("NotifyInnerClientTask", "notify is " + a + " ; isMatch is " + equals);
    }
}