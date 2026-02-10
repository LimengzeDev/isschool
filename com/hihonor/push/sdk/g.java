package com.hihonor.push.sdk;

public class g implements Runnable {
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ l b;

    public g(l lVar, HonorPushCallback honorPushCallback) {
        this.b = lVar;
        this.a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.b.d;
        sVar.a(new n(sVar), this.a);
    }
}