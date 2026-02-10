package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WaterMarkerView.java */
public class cd extends View {
    private Bitmap a;
    private Bitmap b;
    private Bitmap c;
    private Bitmap d;
    private Paint e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private float q;
    private float r;
    private boolean s;

    public int a() {
        return this.i;
    }

    public void b() {
        try {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.a = null;
            this.b = null;
            Bitmap bitmap3 = this.c;
            if (bitmap3 != null) {
                bitmap3.recycle();
                this.c = null;
            }
            Bitmap bitmap4 = this.d;
            if (bitmap4 != null) {
                bitmap4.recycle();
                this.d = null;
            }
            this.e = null;
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "destory");
            th.printStackTrace();
        }
    }

    public cd(Context context, y yVar) {
        super(context);
        InputStream inputStream;
        this.e = new Paint();
        this.f = false;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 10;
        this.k = 0;
        this.l = 0;
        this.m = 10;
        this.n = 8;
        this.o = 0;
        this.p = false;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = true;
        AssetManager assets = context.getResources().getAssets();
        InputStream inputStream2 = null;
        try {
            try {
                InputStream open = assets.open("ap2d.data");
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(open);
                    this.c = decodeStream;
                    this.a = cm.a(decodeStream, q.a);
                    open.close();
                    inputStream2 = assets.open("ap12d.data");
                    Bitmap decodeStream2 = BitmapFactory.decodeStream(inputStream2);
                    this.d = decodeStream2;
                    this.b = cm.a(decodeStream2, q.a);
                    inputStream2.close();
                    this.h = this.b.getWidth();
                    this.g = this.b.getHeight();
                    this.e.setAntiAlias(true);
                    this.e.setColor(ViewCompat.MEASURED_STATE_MASK);
                    this.e.setStyle(Paint.Style.STROKE);
                    if (open != null) {
                        try {
                            open.close();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStream2;
                    inputStream2 = open;
                    try {
                        Cdo.c(th, "WaterMarkerView", "create");
                        th.printStackTrace();
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return;
                    } catch (Throwable th4) {
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Throwable th5) {
                                th5.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th6) {
                                th6.printStackTrace();
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th7) {
                th7.printStackTrace();
                return;
            }
        } catch (Throwable th8) {
            th = th8;
            inputStream = null;
        }
        if (inputStream2 != null) {
            inputStream2.close();
        }
    }

    public Bitmap c() {
        if (this.f) {
            return this.b;
        }
        return this.a;
    }

    public void a(boolean z) {
        try {
            this.f = z;
            if (z) {
                this.e.setColor(-1);
            } else {
                this.e.setColor(ViewCompat.MEASURED_STATE_MASK);
            }
            invalidate();
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "changeBitmap");
            th.printStackTrace();
        }
    }

    public Point d() {
        return new Point(this.j, this.k - 2);
    }

    public void a(int i) {
        this.l = 0;
        this.i = i;
        e();
    }

    public void b(int i) {
        this.l = 1;
        this.n = i;
        e();
    }

    public void c(int i) {
        this.l = 1;
        this.m = i;
        e();
    }

    public void e() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        f();
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        try {
            if (getWidth() == 0 || getHeight() == 0 || this.b == null) {
                return;
            }
            if (!this.p) {
                f();
                this.p = true;
            }
            canvas.drawBitmap(c(), this.j, this.k, this.e);
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "onDraw");
            th.printStackTrace();
        }
    }

    private void f() {
        int i = this.l;
        if (i == 0) {
            h();
        } else if (i == 2) {
            g();
        }
        this.j = this.m;
        int height = (getHeight() - this.n) - this.g;
        this.k = height;
        if (this.j < 0) {
            this.j = 0;
        }
        if (height < 0) {
            this.k = 0;
        }
    }

    private void g() {
        if (this.s) {
            this.m = (int) (getWidth() * this.q);
        } else {
            this.m = (int) ((getWidth() * this.q) - this.h);
        }
        this.n = (int) (getHeight() * this.r);
    }

    private void h() {
        int i = this.i;
        if (i == 1) {
            this.m = (getWidth() - this.h) / 2;
        } else if (i == 2) {
            this.m = (getWidth() - this.h) - 10;
        } else {
            this.m = 10;
        }
        this.n = 8;
    }

    public void a(int i, int i2, int i3, int i4) {
        int i5 = this.h / 2;
        int i6 = this.g / 2;
        int i7 = i3 - i5;
        if (i > i7) {
            i = i7;
        }
        if (i < i5) {
            i = i5;
        }
        if (i2 < i6) {
            i2 = i6;
        }
        int i8 = i4 - i6;
        if (i2 > i8) {
            i2 = i8;
        }
        c(i - i5);
        b((i4 - i2) - i6);
    }
}