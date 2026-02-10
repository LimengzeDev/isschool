package com.tencent.tbs.one.impl.a.a;

import com.tencent.tbs.one.impl.a.a.d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

public final class e extends d {
    private Executor c;
    private boolean d;
    private AtomicInteger b = new AtomicInteger();
    private List<c> e = new ArrayList();

    public e(Executor executor) {
        this.c = executor;
    }

    @Override // com.tencent.tbs.one.impl.a.a.d
    public final void a() {
        this.b.incrementAndGet();
    }

    @Override // com.tencent.tbs.one.impl.a.a.d
    public final void a(c cVar) {
        cVar.b = this;
        this.d = true;
        cVar.a();
        this.d = false;
        c[] cVarArr = (c[]) this.e.toArray(new c[0]);
        this.e.clear();
        for (c cVar2 : cVarArr) {
            this.c.execute(cVar2);
        }
    }

    @Override // com.tencent.tbs.one.impl.a.a.d
    public final void b() {
        d.a aVar;
        if (this.b.decrementAndGet() > 0 || (aVar = this.a) == null) {
            return;
        }
        aVar.a();
    }

    @Override // com.tencent.tbs.one.impl.a.a.d
    public final void b(c cVar) {
        if (this.d) {
            this.e.add(cVar);
        } else {
            this.c.execute(cVar);
        }
    }
}