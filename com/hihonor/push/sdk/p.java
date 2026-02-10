package com.hihonor.push.sdk;

import java.util.concurrent.Callable;

public class p implements Callable<Void> {
    public final /* synthetic */ s a;

    public p(s sVar) {
        this.a = sVar;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.a.b.a(true);
        return null;
    }
}