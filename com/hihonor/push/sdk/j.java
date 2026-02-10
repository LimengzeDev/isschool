package com.hihonor.push.sdk;

public class j implements Runnable {
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ l b;

    public j(l lVar, HonorPushCallback honorPushCallback) {
        this.b = lVar;
        this.a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.b.d;
        sVar.a(new q(sVar), this.a);
    }
}