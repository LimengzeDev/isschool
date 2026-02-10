package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ScaleView.java */
public class bk extends View {
    private String a;
    private int b;
    private b c;
    private Paint d;
    private Paint e;
    private Rect f;

    public void a() {
        this.d = null;
        this.e = null;
        this.f = null;
        this.a = null;
    }

    public bk(Context context, b bVar) {
        super(context);
        this.a = "";
        this.b = 0;
        this.c = bVar;
        this.d = new Paint();
        this.f = new Rect();
        this.d.setAntiAlias(true);
        this.d.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.d.setStrokeWidth(q.a * 2.0f);
        this.d.setStyle(Paint.Style.STROKE);
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.e.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.e.setTextSize(q.a * 20.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        int width;
        try {
            if (!this.c.c().isScaleControlsEnabled()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        if (this.a.equals("") || (i = this.b) == 0) {
            return;
        }
        try {
            if (i > this.c.getWidth() / 5) {
                i = this.c.getWidth() / 5;
            }
        } catch (Exception e2) {
            cm.a(e2, "ScaleView", "onDraw");
        }
        Point f = this.c.f();
        Paint paint = this.e;
        String str = this.a;
        paint.getTextBounds(str, 0, str.length(), this.f);
        if (f.x + i > this.c.getWidth() - 10) {
            width = (this.c.getWidth() - 10) - ((this.f.width() + i) / 2);
        } else {
            width = f.x + ((i - this.f.width()) / 2);
        }
        int height = (f.y - this.f.height()) + 5;
        canvas.drawText(this.a, width, height, this.e);
        int width2 = width - ((i - this.f.width()) / 2);
        int height2 = height + (this.f.height() - 5);
        float f2 = width2;
        float f3 = height2 - 2;
        float f4 = height2 + 2;
        canvas.drawLine(f2, f3, f2, f4, this.d);
        float f5 = height2;
        float f6 = width2 + i;
        canvas.drawLine(f2, f5, f6, f5, this.d);
        canvas.drawLine(f6, f3, f6, f4, this.d);
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(int i) {
        this.b = i;
    }
}