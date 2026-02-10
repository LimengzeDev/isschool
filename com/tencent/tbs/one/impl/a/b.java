package com.tencent.tbs.one.impl.a;

import java.util.ArrayList;

public abstract class b<T> {
    public boolean a;
    private final Object b = new Object();
    private ArrayList<m<T>> c = new ArrayList<>();
    private boolean d;
    private boolean e;
    private int f;
    private T g;
    private int h;
    private String i;
    private Throwable j;

    public abstract void a();

    public final void a(int i) {
        synchronized (this.b) {
            int i2 = this.f;
            if (i - i2 > 2) {
                this.f = i;
                for (m mVar : (m[]) this.c.toArray(new m[0])) {
                    mVar.a(i2, i);
                }
            }
        }
    }

    public void a(int i, String str, Throwable th) {
        synchronized (this.b) {
            this.d = false;
            this.f = 0;
            this.h = i;
            this.i = str;
            this.j = th;
            m[] mVarArr = (m[]) this.c.toArray(new m[0]);
            this.c.clear();
            for (m mVar : mVarArr) {
                mVar.a(i, str, th);
            }
        }
    }

    public final void a(m<T> mVar) {
        synchronized (this.b) {
            if (this.e) {
                if (mVar != null) {
                    mVar.a(0, 100);
                    mVar.a(this.g);
                }
                return;
            }
            int i = this.h;
            if (i != 0) {
                if (mVar != null) {
                    mVar.a(i, this.i, this.j);
                }
                return;
            }
            if (mVar != null) {
                mVar.a(0, this.f);
                this.c.add(mVar);
            }
            if (this.d) {
                return;
            }
            this.d = true;
            a();
        }
    }

    public void a(T t) {
        synchronized (this.b) {
            this.d = false;
            this.e = true;
            int i = this.f;
            this.f = 100;
            this.g = t;
            m[] mVarArr = (m[]) this.c.toArray(new m[0]);
            this.c.clear();
            for (m mVar : mVarArr) {
                mVar.a(i, 100);
                mVar.a(t);
            }
        }
    }

    public void b() {
        this.a = true;
    }
}