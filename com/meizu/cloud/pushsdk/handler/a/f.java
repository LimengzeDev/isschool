package com.meizu.cloud.pushsdk.handler.a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;

public class f extends a<Boolean> {
    public f(Context context, com.meizu.cloud.pushsdk.handler.a aVar) {
        super(context, aVar);
    }

    @Override // com.meizu.cloud.pushsdk.handler.c
    public int a() {
        return 32;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.meizu.cloud.pushsdk.handler.a.a
    public void a(Boolean bool, com.meizu.cloud.pushsdk.notification.c cVar) {
        if (c() != null) {
            c().a(d(), bool.booleanValue());
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.c
    public boolean a(Intent intent) {
        DebugLogger.i("AbstractMessageHandler", "start UnRegisterMessageHandler match");
        return "com.meizu.flyme.push.intent.UNREGISTER.FEEDBACK".equals(intent.getAction()) || ("com.meizu.c2dm.intent.UNREGISTER".equals(intent.getAction()) && TextUtils.isEmpty(intent.getStringExtra("unregistered")));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.meizu.cloud.pushsdk.handler.a.a
    /* renamed from: l */
    public Boolean c(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("extra_app_is_unregister_success", false);
        String stringExtra = intent.getStringExtra("registration_error");
        String stringExtra2 = intent.getStringExtra("unregistered");
        DebugLogger.i("AbstractMessageHandler", "processUnRegisterCallback 5.0:" + booleanExtra + " 4.0:" + stringExtra + " 3.0:" + stringExtra2);
        if (TextUtils.isEmpty(stringExtra) || booleanExtra || !TextUtils.isEmpty(stringExtra2)) {
            com.meizu.cloud.pushsdk.util.b.f(d(), "", d().getPackageName());
            return true;
        }
        return false;
    }
}