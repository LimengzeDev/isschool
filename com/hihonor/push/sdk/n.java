package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.common.data.UpMsgType;
import java.util.concurrent.Callable;

public class n implements Callable<Void> {
    public final /* synthetic */ s a;

    public n(s sVar) {
        this.a = sVar;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        s sVar = this.a;
        a0 a0Var = sVar.b;
        Context context = sVar.a;
        a0Var.getClass();
        try {
            d1 d1Var = new d1(UpMsgType.UNREGISTER_PUSH_TOKEN, null);
            d1Var.e = b.a();
            b.a(z.c.a(d1Var));
            d.b.a(context, null);
            return null;
        } catch (Exception e) {
            throw b.a(e);
        }
    }
}