package com.tencent.tbs.one.impl.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class h<T> extends b<T> {
    private List<b<T>> b;
    private b<T> c;

    public h(b<T>[] bVarArr) {
        this.b = new ArrayList(Arrays.asList(bVarArr));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.b
    public final void a() {
        c();
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void b() {
        super.b();
        b<T> bVar = this.c;
        if (bVar != null) {
            bVar.b();
        }
    }

    final void c() {
        this.c = this.b.remove(0);
        final boolean z = this.b.size() == 0;
        this.c.a((m) new m<T>() { // from class: com.tencent.tbs.one.impl.a.h.1
            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i, int i2) {
                h.this.a(i2);
            }

            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i, String str, Throwable th) {
                g.a(str, th);
                if (!z) {
                    h hVar = h.this;
                    if (!hVar.a) {
                        hVar.c();
                        return;
                    }
                }
                h.this.a(i, str, th);
            }

            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(T t) {
                h.this.a((h) t);
            }
        });
    }
}