package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.amap.api.maps2d.model.TileProvider;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LayerPropertys.java */
public class an extends ao {
    av a;
    private String r = "LayerPropertys";
    public String b = "";
    public int c = 19;
    public int d = 3;
    public boolean e = true;
    private boolean s = false;
    public boolean f = false;
    public boolean g = false;
    public boolean h = true;
    public long i = 0;
    public cb j = null;
    TileProvider k = null;
    public int l = -1;
    public String m = "";
    ba n = null;
    u o = null;
    bn<bs> p = null;

    public an(av avVar) {
        this.a = avVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.s = z;
        if (z) {
            this.q.d();
            return;
        }
        this.n.c();
        this.q.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.s;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof an) {
            return this.b.equals(((an) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.l;
    }

    public String toString() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Canvas canvas) {
        try {
            bn<bs> bnVar = this.p;
            if (bnVar == null) {
                return;
            }
            Iterator<bs> it = bnVar.iterator();
            while (it.hasNext()) {
                bs next = it.next();
                if (next != null && next.h >= 0) {
                    Bitmap a = this.n.a(next.h);
                    PointF a2 = this.a.a(next.b, next.c);
                    if (a != null && a2 != null) {
                        canvas.drawBitmap(a, (Rect) null, new RectF(a2.x, a2.y, a2.x + this.a.a, a2.y + this.a.a), (Paint) null);
                    }
                }
            }
        } catch (Throwable th) {
            cm.a(th, this.r, "drawLayer");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        this.q.e();
        this.o.a((ba) null);
        this.n.c();
        this.p.clear();
    }
}