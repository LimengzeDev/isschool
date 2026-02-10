package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.httplibrary.ErrorCodeUtil;
import com.xiaomi.push.af;
import com.xiaomi.push.gg;
import com.xiaomi.push.gm;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.gy;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.ai;

public class o extends af.a {
    private Context a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f92a = false;

    @Override // com.xiaomi.push.af.a
    /* renamed from: a */
    public String mo149a() {
        return ISMsgConstant.CHAT_TYPE_CHARGE_NO;
    }

    public o(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        ah a = ah.a(this.a);
        gy gyVar = new gy();
        if (this.f92a) {
            gyVar.a(0);
            gyVar.b(0);
        } else {
            gyVar.a(ai.a(a, gm.MISC_CONFIG));
            gyVar.b(ai.a(a, gm.PLUGIN_CONFIG));
        }
        hf hfVar = new hf(ErrorCodeUtil.ERROR_UNKNOWN, false);
        hfVar.c(gq.DailyCheckClientConfig.f561a);
        hfVar.a(hq.a(gyVar));
        com.xiaomi.channel.commonutils.logger.b.b("OcVersionCheckJob", "-->check version: checkMessage=", gyVar);
        u.a(this.a).a((u) hfVar, gg.Notification, (gt) null);
    }
}