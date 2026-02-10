package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.graphics.PointF;
import com.amap.api.mapcore2d.az;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MapProjection.java */
public class av {
    az.c p;
    public int a = 256;
    public int b = 256;
    float c = 1.0f;
    private double q = 116.39716d;
    private double r = 39.91669d;
    public double d = 156543.0339d;
    int e = 0;
    double f = -2.003750834E7d;
    double g = 2.003750834E7d;
    public int h = q.d;
    public int i = q.c;
    public float j = 10.0f;
    public double k = 0.0d;
    public w l = null;
    public w m = null;
    public Point n = null;
    public a o = null;
    private double s = 0.01745329251994329d;

    public av(az.c cVar) {
        this.p = cVar;
    }

    public void a() {
        double d = (this.g * 2.0d) / this.a;
        this.d = d;
        float f = this.j;
        int i = (int) f;
        this.k = (d / (1 << i)) / ((f + 1.0f) - i);
        w a2 = a(new w(this.r, this.q, true));
        this.l = a2;
        this.m = a2.g();
        this.n = new Point(this.p.c() / 2, this.p.d() / 2);
        a aVar = new a();
        this.o = aVar;
        aVar.a = -2.0037508E7f;
        this.o.b = 2.0037508E7f;
        this.o.c = 2.0037508E7f;
        this.o.d = -2.0037508E7f;
    }

    public void a(Point point) {
        this.n = point;
    }

    public w a(w wVar) {
        if (wVar == null) {
            return null;
        }
        return new w(((Math.log(Math.tan((((wVar.b() / 1000000.0d) + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d, ((wVar.a() / 1000000.0d) * 2.003750834E7d) / 180.0d, false);
    }

    PointF a(w wVar, w wVar2, Point point, double d) {
        PointF pointF;
        PointF pointF2 = null;
        if (wVar == null || wVar2 == null) {
            return null;
        }
        try {
            pointF = new PointF();
        } catch (Throwable th) {
            th = th;
        }
        try {
            pointF.x = (float) (((wVar.e() - wVar2.e()) / d) + point.x);
            pointF.y = (float) (point.y - ((wVar.f() - wVar2.f()) / d));
            return pointF;
        } catch (Throwable th2) {
            th = th2;
            pointF2 = pointF;
            cm.a(th, "MapProjection", "convertProjectionToScreen");
            return pointF2;
        }
    }

    public w b(w wVar) {
        if (wVar == null) {
            return null;
        }
        return new w((int) (((float) (((Math.atan(Math.exp((((float) ((wVar.f() * 180.0d) / 2.003750834E7d)) * 3.141592653589793d) / 180.0d)) * 2.0d) - 1.5707963267948966d) * 57.29577951308232d)) * 1000000.0d), (int) (((float) ((wVar.e() * 180.0d) / 2.003750834E7d)) * 1000000.0d));
    }

    public w a(PointF pointF, w wVar, Point point, double d, a aVar) {
        return b(b(pointF, wVar, point, d, aVar));
    }

    w b(PointF pointF, w wVar, Point point, double d, a aVar) {
        az.c cVar = this.p;
        if (cVar == null || pointF == null || wVar == null || point == null || aVar == null) {
            return null;
        }
        PointF c = cVar.g().c(pointF);
        double e = wVar.e() + ((c.x - point.x) * d);
        double f = wVar.f() - ((c.y - point.y) * d);
        while (e < aVar.a) {
            e += aVar.b - aVar.a;
        }
        double d2 = e;
        while (d2 > aVar.b) {
            d2 -= aVar.b - aVar.a;
        }
        while (f < aVar.d) {
            f += aVar.c - aVar.d;
        }
        double d3 = f;
        while (d3 > aVar.c) {
            d3 -= aVar.c - aVar.d;
        }
        return new w(d3, d2, false);
    }

    public PointF b(w wVar, w wVar2, Point point, double d) {
        if (this.p == null || wVar == null || wVar2 == null || point == null) {
            return null;
        }
        return this.p.g().b(a(a(wVar), wVar2, point, d));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        float f = this.j;
        int i = (int) f;
        return ((double) (f - ((float) i))) < az.a ? i : i + 1;
    }

    public PointF a(int i, int i2) {
        double d;
        int i3 = this.a;
        double d2 = this.k;
        double d3 = (i * i3 * d2) + this.f;
        int i4 = this.e;
        if (i4 == 0) {
            d = this.g - ((i2 * i3) * d2);
        } else {
            d = i4 == 1 ? (i2 + 1) * i3 * d2 : 0.0d;
        }
        return a(new w(d, d3, false), this.l, this.n, this.k);
    }

    public ArrayList<bs> a(w wVar, int i, int i2, int i3) {
        int i4;
        double d;
        int i5;
        int i6;
        int f;
        int i7;
        int i8;
        int f2;
        double d2 = this.k;
        double e = wVar.e();
        double d3 = this.f;
        int i9 = (int) ((e - d3) / (this.a * d2));
        double d4 = (i4 * i9 * d2) + d3;
        int i10 = this.e;
        if (i10 == 0) {
            i5 = (int) ((this.g - wVar.f()) / (this.a * d2));
            d = this.g - ((i8 * f2) * d2);
        } else if (i10 == 1) {
            i5 = (int) ((wVar.f() - this.g) / (this.a * d2));
            d = (f + 1) * i6 * d2;
        } else {
            d = 0.0d;
            i5 = 0;
        }
        PointF a2 = a(new w(d, d4, false), wVar, this.n, d2);
        bs bsVar = new bs(i9, i5, b(), -1);
        bsVar.g = a2;
        ArrayList<bs> arrayList = new ArrayList<>();
        arrayList.add(bsVar);
        int i11 = 1;
        while (true) {
            int i12 = i9 - i11;
            int i13 = i12;
            boolean z = false;
            while (true) {
                i7 = i9 + i11;
                if (i13 > i7) {
                    break;
                }
                int i14 = i5 + i11;
                int i15 = i5;
                try {
                    PointF a3 = a(i13, i14, i9, i5, a2, i2, i3);
                    if (a3 != null) {
                        boolean z2 = !z ? true : z;
                        bs bsVar2 = new bs(i13, i14, b(), -1);
                        bsVar2.g = a3;
                        arrayList.add(bsVar2);
                        z = z2;
                    }
                    int i16 = i15 - i11;
                    PointF a4 = a(i13, i16, i9, i15, a2, i2, i3);
                    if (a4 != null) {
                        boolean z3 = !z ? true : z;
                        bs bsVar3 = new bs(i13, i16, b(), -1);
                        bsVar3.g = a4;
                        arrayList.add(bsVar3);
                        z = z3;
                    }
                    i13++;
                    i5 = i15;
                } catch (Error e2) {
                    cm.a(e2, "MapProjection", "getTilesInDomain");
                }
            }
            int i17 = i5;
            int i18 = (i17 + i11) - 1;
            while (i18 > i17 - i11) {
                int i19 = i7;
                PointF a5 = a(i7, i18, i9, i17, a2, i2, i3);
                if (a5 != null) {
                    boolean z4 = !z ? true : z;
                    bs bsVar4 = new bs(i19, i18, b(), -1);
                    bsVar4.g = a5;
                    arrayList.add(bsVar4);
                    z = z4;
                }
                PointF a6 = a(i12, i18, i9, i17, a2, i2, i3);
                if (a6 != null) {
                    boolean z5 = !z ? true : z;
                    bs bsVar5 = new bs(i12, i18, b(), -1);
                    bsVar5.g = a6;
                    arrayList.add(bsVar5);
                    z = z5;
                }
                i18--;
                i7 = i19;
            }
            if (!z) {
                break;
            }
            i11++;
            i5 = i17;
        }
        return arrayList;
    }

    PointF a(int i, int i2, int i3, int i4, PointF pointF, int i5, int i6) {
        PointF pointF2 = new PointF();
        pointF2.x = ((i - i3) * this.a) + pointF.x;
        int i7 = this.e;
        if (i7 == 0) {
            pointF2.y = ((i2 - i4) * this.a) + pointF.y;
        } else if (i7 == 1) {
            pointF2.y = pointF.y - ((i2 - i4) * this.a);
        }
        if (pointF2.x + this.a <= 0.0f || pointF2.x >= i5 || pointF2.y + this.a <= 0.0f || pointF2.y >= i6) {
            return null;
        }
        return pointF2;
    }

    public void a(PointF pointF, PointF pointF2, float f) {
        if (this.l == null) {
            return;
        }
        double[] b = b(pointF, pointF2);
        this.l.b(b[1]);
        this.l.a(b[0]);
    }

    public w a(PointF pointF, PointF pointF2) {
        double[] b = b(pointF, pointF2);
        w wVar = new w(this.l.b(), this.l.a());
        wVar.b(b[1]);
        wVar.a(b[0]);
        return wVar;
    }

    private double[] b(PointF pointF, PointF pointF2) {
        double d = this.k;
        w b = b(pointF, this.l, this.n, d, this.o);
        w b2 = b(pointF2, this.l, this.n, d, this.o);
        double e = b2.e() - b.e();
        double f = b2.f() - b.f();
        double e2 = this.l.e() + e;
        double f2 = this.l.f() + f;
        while (e2 < this.o.a) {
            e2 += this.o.b - this.o.a;
        }
        while (e2 > this.o.b) {
            e2 -= this.o.b - this.o.a;
        }
        while (f2 < this.o.d) {
            f2 += this.o.c - this.o.d;
        }
        while (f2 > this.o.c) {
            f2 -= this.o.c - this.o.d;
        }
        return new double[]{e2, f2};
    }

    public float a(w wVar, w wVar2) {
        if (wVar == null || wVar2 == null) {
            return 0.0f;
        }
        double a2 = r.a(wVar.c());
        double a3 = r.a(wVar.d());
        double a4 = r.a(wVar2.c());
        double a5 = r.a(wVar2.d());
        double d = this.s;
        double d2 = a2 * d;
        double d3 = a3 * d;
        double d4 = a4 * d;
        double d5 = a5 * d;
        double sin = Math.sin(d2);
        double sin2 = Math.sin(d3);
        double cos = Math.cos(d2);
        double cos2 = Math.cos(d3);
        double sin3 = Math.sin(d4);
        double sin4 = Math.sin(d5);
        double cos3 = Math.cos(d4);
        double cos4 = Math.cos(d5);
        double[] dArr = {cos * cos2, cos2 * sin, sin2};
        double[] dArr2 = {cos3 * cos4, cos4 * sin3, sin4};
        return (float) (Math.asin(Math.sqrt((((dArr[0] - dArr2[0]) * (dArr[0] - dArr2[0])) + ((dArr[1] - dArr2[1]) * (dArr[1] - dArr2[1]))) + ((dArr[2] - dArr2[2]) * (dArr[2] - dArr2[2]))) / 2.0d) * 1.27420015798544E7d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MapProjection.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a {
        float a;
        float b;
        float c;
        float d;

        a() {
        }
    }
}