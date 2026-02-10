package com.vivo.push.g;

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
import java.util.Map;

/* compiled from: NotifyOpenClientClickTask.java */
public final class e extends aa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public e(com.vivo.push.v vVar) {
        super(vVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        Intent parseUri;
        String str;
        com.vivo.push.b.p pVar = (com.vivo.push.b.p) vVar;
        InsideNotificationItem f = pVar.f();
        if (f == null) {
            com.vivo.push.util.t.d("NotifyOpenClientTask", "current notification item is null");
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
            com.vivo.push.util.t.d("NotifyOpenClientTask", "notification is clicked by skip type[" + a.getSkipType() + "]");
            int skipType = a.getSkipType();
            boolean z = true;
            if (skipType == 1) {
                new Thread(new f(this, this.a, a.getParams())).start();
                a(a);
                return;
            } else if (skipType == 2) {
                String skipContent = a.getSkipContent();
                if (!skipContent.startsWith("http://") && !skipContent.startsWith("https://")) {
                    z = false;
                }
                if (z) {
                    Uri parse = Uri.parse(skipContent);
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
                    b(intent, a.getParams());
                    try {
                        this.a.startActivity(intent);
                    } catch (Exception unused) {
                        com.vivo.push.util.t.a("NotifyOpenClientTask", "startActivity error : ".concat(String.valueOf(parse)));
                    }
                } else {
                    com.vivo.push.util.t.a("NotifyOpenClientTask", "url not legal");
                }
                a(a);
                return;
            } else if (skipType == 3) {
                a(a);
                return;
            } else if (skipType == 4) {
                String skipContent2 = a.getSkipContent();
                try {
                    parseUri = Intent.parseUri(skipContent2, 1);
                    str = parseUri.getPackage();
                } catch (Exception e) {
                    com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity error : ".concat(String.valueOf(skipContent2)), e);
                }
                if (!TextUtils.isEmpty(str) && !this.a.getPackageName().equals(str)) {
                    com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity error : local pkgName is " + this.a.getPackageName() + "; but remote pkgName is " + parseUri.getPackage());
                    return;
                }
                String packageName = parseUri.getComponent() == null ? null : parseUri.getComponent().getPackageName();
                if (!TextUtils.isEmpty(packageName) && !this.a.getPackageName().equals(packageName)) {
                    com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity component error : local pkgName is " + this.a.getPackageName() + "; but remote pkgName is " + parseUri.getPackage());
                    return;
                }
                parseUri.setSelector(null);
                parseUri.setPackage(this.a.getPackageName());
                parseUri.addFlags(335544320);
                b(parseUri, a.getParams());
                ActivityInfo resolveActivityInfo = parseUri.resolveActivityInfo(this.a.getPackageManager(), WXMediaMessage.THUMB_LENGTH_LIMIT);
                if (resolveActivityInfo != null && !resolveActivityInfo.exported) {
                    com.vivo.push.util.t.a("NotifyOpenClientTask", "activity is not exported : " + resolveActivityInfo.toString());
                    return;
                }
                this.a.startActivity(parseUri);
                a(a);
                return;
            } else {
                com.vivo.push.util.t.a("NotifyOpenClientTask", "illegitmacy skip type error : " + a.getSkipType());
                return;
            }
        }
        com.vivo.push.util.t.a("NotifyOpenClientTask", "notify is " + a + " ; isMatch is " + equals);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent b(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }

    private void a(UPSNotificationMessage uPSNotificationMessage) {
        com.vivo.push.t.c(new g(this, uPSNotificationMessage));
    }
}