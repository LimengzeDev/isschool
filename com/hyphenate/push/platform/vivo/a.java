package com.hyphenate.push.platform.vivo;

import android.content.Context;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.push.PushListener;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.HanziToPinyin;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.util.VivoPushException;

public class a extends com.hyphenate.push.platform.a {
    private static final String a = "EMVivoPush";

    @Override // com.hyphenate.push.platform.a
    public String a(EMPushConfig eMPushConfig) {
        return eMPushConfig.getVivoAppId() + "#" + eMPushConfig.getVivoAppKey();
    }

    @Override // com.hyphenate.push.platform.a
    public EMPushType b() {
        return EMPushType.VIVOPUSH;
    }

    @Override // com.hyphenate.push.platform.a
    public void b(Context context) {
    }

    @Override // com.hyphenate.push.platform.a
    public void b(final Context context, EMPushConfig eMPushConfig, PushListener pushListener) {
        if (!PushClient.getInstance(context).isSupport()) {
            EMPushHelper.getInstance().onErrorResponse(b(), 1500L);
            return;
        }
        try {
            PushClient.getInstance(context).initialize();
            PushClient.getInstance(context).turnOnPush(new IPushActionListener() { // from class: com.hyphenate.push.platform.vivo.EMVivoPush$1
                public void onStateChanged(int i) {
                    if (i != 0) {
                        EMPushHelper.getInstance().onErrorResponse(a.this.b(), i);
                        return;
                    }
                    EMPushHelper.getInstance().onReceiveToken(a.this.b(), PushClient.getInstance(context).getRegId());
                }
            });
        } catch (VivoPushException e) {
            EMLog.e(a, "Vivo init failed: " + e.getCode() + HanziToPinyin.Token.SEPARATOR + e.getMessage());
        }
    }
}