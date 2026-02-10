package com.loc;

/* compiled from: Cgi.java */
public final class es {
    public int l;
    public boolean n;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public long e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = -113;
    public short m = 0;
    public int o = 32767;
    public int p = Integer.MAX_VALUE;
    public int q = Integer.MAX_VALUE;
    public boolean r = true;
    public int s = 99;
    public long t = 0;

    public es(int i, boolean z) {
        this.l = i;
        this.n = z;
    }

    private String e() {
        int i = this.l;
        return this.l + "#" + this.a + "#" + this.b + "#0#" + a();
    }

    private String f() {
        return this.l + "#" + this.h + "#" + this.i + "#" + this.j;
    }

    public final long a() {
        return this.l == 5 ? this.e : this.d;
    }

    public final String b() {
        int i = this.l;
        if (i != 1) {
            if (i == 2) {
                return f();
            }
            if (i != 3 && i != 4 && i != 5) {
                return null;
            }
        }
        return e();
    }

    public final String c() {
        String b = b();
        if (b == null || b.length() <= 0) {
            return "";
        }
        boolean z = this.r;
        return (z ? 1 : 0) + "#" + b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final es clone() {
        es esVar = new es(this.l, this.n);
        esVar.a = this.a;
        esVar.b = this.b;
        esVar.c = this.c;
        esVar.d = this.d;
        esVar.e = this.e;
        esVar.f = this.f;
        esVar.g = this.g;
        esVar.h = this.h;
        esVar.i = this.i;
        esVar.j = this.j;
        esVar.k = this.k;
        esVar.m = this.m;
        esVar.o = this.o;
        esVar.p = this.p;
        esVar.q = this.q;
        esVar.r = this.r;
        esVar.s = this.s;
        esVar.t = this.t;
        return esVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof es)) {
            es esVar = (es) obj;
            int i = esVar.l;
            if (i != 1) {
                return i != 2 ? i != 3 ? i != 4 ? i == 5 && this.l == 5 && esVar.c == this.c && esVar.e == this.e && esVar.q == this.q : this.l == 4 && esVar.c == this.c && esVar.d == this.d && esVar.b == this.b : this.l == 3 && esVar.c == this.c && esVar.d == this.d && esVar.b == this.b : this.l == 2 && esVar.j == this.j && esVar.i == this.i && esVar.h == this.h;
            } else if (this.l == 1 && esVar.c == this.c && esVar.d == this.d && esVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i;
        int hashCode2 = String.valueOf(this.l).hashCode();
        if (this.l == 2) {
            hashCode = String.valueOf(this.j).hashCode() + String.valueOf(this.i).hashCode();
            i = this.h;
        } else {
            hashCode = String.valueOf(this.c).hashCode() + String.valueOf(this.d).hashCode();
            i = this.b;
        }
        return hashCode2 + hashCode + String.valueOf(i).hashCode();
    }
}