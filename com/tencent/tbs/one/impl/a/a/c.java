package com.tencent.tbs.one.impl.a.a;

import com.tencent.tbs.one.impl.a.a.d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class c implements Runnable {
    d b;
    private boolean d;
    private AtomicBoolean e = new AtomicBoolean();
    AtomicBoolean a = new AtomicBoolean();
    List<c> c = new ArrayList();
    private List<Runnable> f = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        List<c> list = this.c;
        if (list == null || list.size() <= 0) {
            b();
        } else {
            for (c cVar : this.c) {
                cVar.b = this.b;
                cVar.f.add(new Runnable() { // from class: com.tencent.tbs.one.impl.a.a.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        c cVar2 = c.this;
                        for (c cVar3 : cVar2.c) {
                            if (!cVar3.a.get()) {
                                return;
                            }
                        }
                        cVar2.b();
                    }
                });
                cVar.a();
            }
        }
        this.b.a();
    }

    public final void a(int i, String str, Throwable th) {
        d.a aVar = this.b.a;
        if (aVar != null) {
            aVar.a(i, str, th);
        }
    }

    final void b() {
        if (this.e.compareAndSet(false, true)) {
            this.b.b(this);
        }
    }

    public final void b(c cVar) {
        this.c.add(cVar);
    }

    public final void c() {
        if (this.a.compareAndSet(false, true)) {
            for (Runnable runnable : this.f) {
                runnable.run();
            }
            this.b.b();
        }
    }
}