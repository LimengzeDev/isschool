package com.amap.api.mapcore2d;

/* compiled from: GeoPoint.java */
public class w {
    private long a;
    private long b;
    private double c;
    private double d;

    public w() {
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.a = 0L;
        this.b = 0L;
    }

    public w(int i, int i2) {
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.a = i;
        this.b = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(double d, double d2, boolean z) {
        this.a = Long.MIN_VALUE;
        this.b = Long.MIN_VALUE;
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        if (z) {
            this.a = (long) (d * 1000000.0d);
            this.b = (long) (d2 * 1000000.0d);
            return;
        }
        this.c = d;
        this.d = d2;
    }

    public void a(double d) {
        this.d = d;
    }

    public void b(double d) {
        this.c = d;
    }

    private w(double d, double d2, long j, long j2) {
        this.c = d;
        this.d = d2;
        this.a = j;
        this.b = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            w wVar = (w) obj;
            return this.a == wVar.a && this.b == wVar.b && Double.doubleToLongBits(this.c) == Double.doubleToLongBits(wVar.c) && Double.doubleToLongBits(this.d) == Double.doubleToLongBits(wVar.d);
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        long doubleToLongBits = Double.doubleToLongBits(this.c);
        long doubleToLongBits2 = Double.doubleToLongBits(this.d);
        return ((((((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public int a() {
        return (int) this.b;
    }

    public int b() {
        return (int) this.a;
    }

    public long c() {
        return this.b;
    }

    public long d() {
        return this.a;
    }

    public double e() {
        if (Double.doubleToLongBits(this.d) == Double.doubleToLongBits(Double.MIN_VALUE)) {
            this.d = (r.a(this.b) * 2.003750834E7d) / 180.0d;
        }
        return this.d;
    }

    public double f() {
        if (Double.doubleToLongBits(this.c) == Double.doubleToLongBits(Double.MIN_VALUE)) {
            this.c = ((Math.log(Math.tan(((r.a(this.a) + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d;
        }
        return this.c;
    }

    public w g() {
        return new w(this.c, this.d, this.a, this.b);
    }
}