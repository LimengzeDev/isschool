package com.hihonor.push.sdk;

public class f implements Runnable {
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l c;

    public f(l lVar, HonorPushCallback honorPushCallback, boolean z) {
        this.c = lVar;
        this.a = honorPushCallback;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.c.d;
        sVar.a(new m(sVar, this.b), this.a);
    }
}