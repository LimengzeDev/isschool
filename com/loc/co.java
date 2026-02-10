package com.loc;

import android.os.SystemClock;
import com.loc.cr;
import java.util.List;

/* compiled from: FpsBufferBuilder.java */
public final class co extends cn {
    public co() {
        super(2048);
    }

    private int a(long j, List<dy> list) {
        b(list);
        int size = list.size();
        if (size > 0) {
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                dy dyVar = list.get(i);
                iArr[i] = dk.a(this.a, dyVar.a == j && dyVar.a != -1, dyVar.a, (short) dyVar.c, this.a.a(dyVar.b), dyVar.g, (short) dyVar.d);
            }
            return dj.a(this.a, dj.a(this.a, iArr));
        }
        return -1;
    }

    private int a(cr.a aVar) {
        int i;
        int i2;
        cp cpVar;
        int i3;
        int i4;
        int i5;
        byte b;
        int i6;
        a(aVar.f);
        int size = aVar.f.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            dr drVar = aVar.f.get(i7);
            if (drVar instanceof dt) {
                dt dtVar = (dt) drVar;
                i6 = !dtVar.i ? de.a(this.a, dtVar.j, dtVar.k, dtVar.c, dtVar.l) : de.a(this.a, dtVar.b(), dtVar.c(), dtVar.j, dtVar.k, dtVar.c, dtVar.m, dtVar.n, dtVar.d, dtVar.l);
                i5 = -1;
                b = 1;
            } else if (drVar instanceof du) {
                du duVar = (du) drVar;
                i6 = df.a(this.a, duVar.b(), duVar.c(), duVar.j, duVar.k, duVar.l, duVar.c, duVar.m, duVar.d);
                i5 = -1;
                b = 3;
            } else if (drVar instanceof ds) {
                ds dsVar = (ds) drVar;
                boolean z = dsVar.i;
                cp cpVar2 = this.a;
                int i8 = dsVar.j;
                int i9 = dsVar.k;
                int i10 = dsVar.l;
                int i11 = dsVar.m;
                int i12 = dsVar.n;
                int i13 = dsVar.c;
                i6 = !z ? cy.a(cpVar2, i8, i9, i10, i11, i12, i13) : cy.a(cpVar2, i8, i9, i10, i11, i12, i13, dsVar.d);
                i5 = -1;
                b = 2;
            } else if (drVar instanceof dv) {
                dv dvVar = (dv) drVar;
                i6 = di.a(this.a, dvVar.b(), dvVar.c(), dvVar.j, dvVar.k, dvVar.l, dvVar.c, dvVar.m, dvVar.d);
                i5 = -1;
                b = 4;
            } else {
                i5 = -1;
                b = 0;
                i6 = -1;
            }
            if (i6 == i5) {
                return i5;
            }
            iArr[i7] = db.a(this.a, drVar.h ? (byte) 1 : (byte) 0, drVar.i ? (byte) 1 : (byte) 0, (short) drVar.g, b, i6);
        }
        int a = this.a.a(aVar.b);
        int a2 = cz.a(this.a, iArr);
        int size2 = aVar.g.size();
        int[] iArr2 = new int[size2];
        for (int i14 = 0; i14 < size2; i14++) {
            dr drVar2 = aVar.g.get(i14);
            long elapsedRealtime = (SystemClock.elapsedRealtime() - drVar2.e) / 1000;
            elapsedRealtime = (elapsedRealtime > 32767 || elapsedRealtime < 0) ? 32767L : 32767L;
            if (drVar2 instanceof dt) {
                dt dtVar2 = (dt) drVar2;
                cpVar = this.a;
                i3 = dtVar2.j;
                i4 = dtVar2.k;
            } else if (drVar2 instanceof du) {
                du duVar2 = (du) drVar2;
                cpVar = this.a;
                i3 = duVar2.j;
                i4 = duVar2.k;
            } else {
                if (drVar2 instanceof ds) {
                    ds dsVar2 = (ds) drVar2;
                    i = dg.a(this.a, dsVar2.j, dsVar2.k, dsVar2.l, (short) elapsedRealtime);
                    i2 = 2;
                } else if (drVar2 instanceof dv) {
                    dv dvVar2 = (dv) drVar2;
                    cpVar = this.a;
                    i3 = dvVar2.j;
                    i4 = dvVar2.k;
                } else {
                    i = 0;
                    i2 = 0;
                }
                iArr2[i14] = da.a(this.a, (byte) i2, i);
            }
            i = dh.a(cpVar, i3, i4, (short) elapsedRealtime);
            i2 = 1;
            iArr2[i14] = da.a(this.a, (byte) i2, i);
        }
        return cz.a(this.a, a, aVar.a, a2, cz.b(this.a, iArr2));
    }

    private int a(dx dxVar) {
        long j = dxVar.k;
        int i = (int) dxVar.i;
        int i2 = (int) dxVar.g;
        short s = (short) dxVar.h;
        byte b = dxVar.l;
        return dd.a(this.a, dxVar.c, j, (int) (dxVar.e * 1000000.0d), (int) (dxVar.d * 1000000.0d), (int) dxVar.f, i, i2, s, b);
    }

    private static void a(List<dr> list) {
        int i;
        int i2;
        if (list == null || list.size() == 0) {
            return;
        }
        for (dr drVar : list) {
            if (drVar instanceof dt) {
                dt dtVar = (dt) drVar;
                i = dtVar.j;
                i2 = dtVar.k;
            } else if (drVar instanceof du) {
                du duVar = (du) drVar;
                i = duVar.j;
                i2 = duVar.k;
            } else if (drVar instanceof dv) {
                dv dvVar = (dv) drVar;
                i = dvVar.j;
                i2 = dvVar.k;
            } else if (drVar instanceof ds) {
                ds dsVar = (ds) drVar;
                i = dsVar.k;
                i2 = dsVar.l;
            }
            drVar.g = dn.a(dn.a(i, i2));
        }
    }

    private static void b(List<dy> list) {
        for (dy dyVar : list) {
            dyVar.g = dn.b(dyVar.a);
        }
    }

    public final byte[] a(dx dxVar, cr.a aVar, long j, List<dy> list) {
        super.a();
        try {
            int a = a(dxVar);
            int i = -1;
            int a2 = (aVar == null || aVar.f == null || aVar.f.size() <= 0) ? -1 : a(aVar);
            if (list != null && list.size() > 0) {
                i = a(j, list);
            }
            cw.a(this.a);
            cw.a(this.a, a);
            if (a2 > 0) {
                cw.c(this.a, a2);
            }
            if (i > 0) {
                cw.b(this.a, i);
            }
            this.a.c(cw.b(this.a));
            return this.a.c();
        } catch (Throwable th) {
            eb.a(th);
            return null;
        }
    }
}