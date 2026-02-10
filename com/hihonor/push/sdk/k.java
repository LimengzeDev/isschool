package com.hihonor.push.sdk;

public class k implements Runnable {
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ l b;

    public k(l lVar, HonorPushCallback honorPushCallback) {
        this.b = lVar;
        this.a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.b.d;
        HonorPushCallback honorPushCallback = this.a;
        sVar.getClass();
        if (honorPushCallback == null) {
            return;
        }
        a1 a = b.a(new p0(sVar.a));
        C0036r c0036r = new C0036r(sVar, honorPushCallback);
        a.getClass();
        a.a(new t0(o0.c.a, c0036r));
    }
}