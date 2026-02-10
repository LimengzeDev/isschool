package com.vivo.push.g;

import android.text.TextUtils;
import com.vivo.push.g.u;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;

/* compiled from: OnNotificationArrivedReceiveTask.java */
final class w implements u.a {
    final /* synthetic */ v a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(v vVar) {
        this.a = vVar;
    }

    @Override // com.vivo.push.g.u.a
    public final void a() {
        long k = com.vivo.push.m.a().k();
        if (k < 1400 && k != 1340) {
            com.vivo.push.util.t.b("OnNotificationArrivedTask", "引擎版本太低，不支持正向展示功能，pushEngineSDKVersion：".concat(String.valueOf(k)));
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("srt", "1");
        hashMap.put("message_id", String.valueOf(this.a.b.g()));
        String a = com.vivo.push.restructure.a.a().e().a();
        if (!TextUtils.isEmpty(a)) {
            hashMap.put(Constants.APP_ID, a);
        }
        hashMap.put(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE, "1");
        hashMap.put("dtp", "1");
        com.vivo.push.util.f.a(6L, hashMap);
    }

    @Override // com.vivo.push.g.u.a
    public final void b() {
        HashMap hashMap = new HashMap();
        hashMap.put("messageID", String.valueOf(this.a.b.g()));
        String a = com.vivo.push.restructure.a.a().e().a();
        if (!TextUtils.isEmpty(a)) {
            hashMap.put("remoteAppId", a);
        }
        com.vivo.push.util.f.a(2122L, hashMap);
    }
}