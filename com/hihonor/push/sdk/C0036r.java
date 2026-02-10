package com.hihonor.push.sdk;

import java.util.List;

/* renamed from: com.hihonor.push.sdk.r  reason: case insensitive filesystem */
public class C0036r implements k0<List<HonorPushDataMsg>> {
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ s b;

    public C0036r(s sVar, HonorPushCallback honorPushCallback) {
        this.b = sVar;
        this.a = honorPushCallback;
    }

    @Override // com.hihonor.push.sdk.k0
    public void a(a1<List<HonorPushDataMsg>> a1Var) {
        if (a1Var.e()) {
            s sVar = this.b;
            HonorPushCallback honorPushCallback = this.a;
            List<HonorPushDataMsg> c = a1Var.c();
            sVar.getClass();
            b1.a(new t(sVar, honorPushCallback, c));
            return;
        }
        s.a(this.b, this.a, -1, a1Var.b().toString());
    }
}