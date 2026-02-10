package com.amap.api.col.s;

import com.amap.api.col.s.ea;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ThreadPool.java */
public final class eb extends ed {
    private static eb c = new eb(new ea.a().a("amap-global-threadPool").a());

    public static eb a() {
        return c;
    }

    private eb(ea eaVar) {
        try {
            this.a = new ThreadPoolExecutor(eaVar.a(), eaVar.b(), eaVar.d(), TimeUnit.SECONDS, eaVar.c(), eaVar);
            this.a.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            cj.c(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }
}