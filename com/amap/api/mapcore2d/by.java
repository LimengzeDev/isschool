package com.amap.api.mapcore2d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransAnim.java */
public class by extends e {
    private w c;
    private w d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private bz l;
    private long m;
    private int n;

    public by(int i, int i2, w wVar, w wVar2, int i3, bz bzVar) {
        super(i, i2);
        this.c = wVar;
        this.d = wVar2;
        this.e = (int) wVar.e();
        this.f = (int) this.c.f();
        this.l = bzVar;
        this.i = (int) Math.abs(wVar2.e() - this.c.e());
        this.j = (int) Math.abs(wVar2.f() - this.c.f());
        this.m = System.currentTimeMillis();
        this.n = i;
    }

    private void b(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        this.m = currentTimeMillis;
        float f = ((int) (currentTimeMillis - this.m)) / i;
        this.g = (int) (this.i * f);
        this.h = (int) (this.j * f);
    }

    @Override // com.amap.api.mapcore2d.e
    protected void c() {
        this.l.c();
        l.a().b();
    }

    @Override // com.amap.api.mapcore2d.e
    protected void b() {
        this.l.c();
        n.a().b();
    }

    @Override // com.amap.api.mapcore2d.e
    protected void a() {
        b(this.n);
        int e = (int) this.d.e();
        int f = (int) this.d.f();
        if (!f()) {
            this.e = e;
            this.f = f;
            this.l.a(new w(f, e, false));
            return;
        }
        this.k++;
        this.e = a(this.e, e, this.g);
        int a = a(this.f, f, this.h);
        this.f = a;
        this.l.a(new w(a, this.e, false));
        if (this.e == e && this.f == f) {
            a(false);
            b(true);
            g();
        }
    }

    private int a(int i, int i2, int i3) {
        int i4;
        if (i2 > i) {
            i4 = i + i3;
            if (i4 >= i2) {
                this.k = 0;
                return i2;
            }
        } else {
            i4 = i - i3;
            if (i4 <= i2) {
                this.k = 0;
                return i2;
            }
        }
        return i4;
    }

    protected void g() {
        bm.a().b();
    }
}