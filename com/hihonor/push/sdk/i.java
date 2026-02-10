package com.hihonor.push.sdk;

public class i implements Runnable {
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ l b;

    public i(l lVar, HonorPushCallback honorPushCallback) {
        this.b = lVar;
        this.a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.b.d;
        sVar.a(new p(sVar), this.a);
    }
}