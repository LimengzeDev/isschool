package com.hihonor.push.sdk;

import android.util.Log;
import org.json.JSONException;

public class a implements k0<HonorPushDataMsg> {
    public final /* synthetic */ HonorMessageService a;

    public a(HonorMessageService honorMessageService) {
        this.a = honorMessageService;
    }

    @Override // com.hihonor.push.sdk.k0
    public void a(a1<HonorPushDataMsg> a1Var) {
        if (a1Var.e()) {
            HonorPushDataMsg c = a1Var.c();
            if (c != null) {
                Log.i("HonorMessageService", "onMessageReceived. msgId is " + c.getMsgId());
                this.a.onMessageReceived(c);
                return;
            }
            Log.i("HonorMessageService", "parse remote data failed.");
            return;
        }
        boolean z = a1Var.b() instanceof JSONException;
    }
}