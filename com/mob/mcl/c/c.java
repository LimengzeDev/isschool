package com.mob.mcl.c;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public class c implements Future<e> {
    final CountDownLatch a = new CountDownLatch(1);
    final AtomicReference<e> b = new AtomicReference<>();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a */
    public e get() throws InterruptedException, ExecutionException {
        this.a.await();
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a */
    public e get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        if (!this.a.await(j, timeUnit)) {
            throw new TimeoutException("tcp get msg timeout");
        }
        return this.b.get();
    }

    public void a(e eVar) {
        synchronized (this.a) {
            this.b.set(eVar);
            this.a.countDown();
        }
    }
}