package com.tencent.tbs.one.impl.a;

import java.io.File;
import java.util.concurrent.Callable;

public abstract class c<T> extends b<T> {
    final File b;
    final long c;
    k d;

    public c(File file, long j) {
        this.b = file;
        this.c = j;
    }

    private void d() {
        k kVar = this.d;
        if (kVar != null) {
            kVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.b
    public final void a() {
        o.d(new Runnable() { // from class: com.tencent.tbs.one.impl.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c cVar = c.this;
                    final File file = cVar.b;
                    final Callable<Boolean> callable = new Callable<Boolean>() { // from class: com.tencent.tbs.one.impl.a.c.1.1
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Boolean call() {
                            return Boolean.valueOf(!c.this.a);
                        }
                    };
                    cVar.d = (k) k.a(new Callable<k>() { // from class: com.tencent.tbs.one.impl.a.k.1
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ k call() {
                            if (((Boolean) callable.call()).booleanValue()) {
                                return k.a(file);
                            }
                            throw new Exception("Aborted");
                        }
                    }, file, c.this.c);
                    c.this.c();
                } catch (Exception e) {
                    c.this.a(e);
                }
            }
        });
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public void a(int i, String str, Throwable th) {
        d();
        super.a(i, str, th);
    }

    public abstract void a(Exception exc);

    @Override // com.tencent.tbs.one.impl.a.b
    public void a(T t) {
        d();
        super.a((c<T>) t);
    }

    public abstract void c();
}