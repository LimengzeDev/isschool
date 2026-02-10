package com.amap.api.mapcore2d;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CameraAnimator.java */
public class k {
    private static float I = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static final float[] J = new float[101];
    private static final float[] K = new float[101];
    private static float O;
    private static float P;
    private float A;
    private float B;
    private boolean C;
    private Interpolator D;
    private boolean E;
    private float F;
    private int G;
    private float H;
    private float L;
    private final float M;
    private float N;
    private int a;
    private int b;
    private int c;
    private float d;
    private float e;
    private float f;
    private int g;
    private int h;
    private float i;
    private float j;
    private float k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private float r;
    private float s;
    private float t;
    private long u;
    private long v;
    private float w;
    private float x;
    private float y;
    private float z;

    static {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i = 0; i < 100; i++) {
            float f13 = i / 100.0f;
            float f14 = 1.0f;
            while (true) {
                f = 2.0f;
                f2 = ((f14 - f11) / 2.0f) + f11;
                f3 = 3.0f;
                f4 = 1.0f - f2;
                f5 = f2 * 3.0f * f4;
                f6 = f2 * f2 * f2;
                float f15 = (((f4 * 0.175f) + (f2 * 0.35000002f)) * f5) + f6;
                if (Math.abs(f15 - f13) < 1.0E-5d) {
                    break;
                } else if (f15 > f13) {
                    f14 = f2;
                } else {
                    f11 = f2;
                }
            }
            J[i] = (f5 * ((f4 * 0.5f) + f2)) + f6;
            float f16 = 1.0f;
            while (true) {
                f7 = ((f16 - f12) / f) + f12;
                f8 = 1.0f - f7;
                f9 = f7 * f3 * f8;
                f10 = f7 * f7 * f7;
                float f17 = (((f8 * 0.5f) + f7) * f9) + f10;
                if (Math.abs(f17 - f13) < 1.0E-5d) {
                    break;
                }
                if (f17 > f13) {
                    f16 = f7;
                } else {
                    f12 = f7;
                }
                f = 2.0f;
                f3 = 3.0f;
            }
            K[i] = (f9 * ((f8 * 0.175f) + (f7 * 0.35000002f))) + f10;
        }
        float[] fArr = J;
        K[100] = 1.0f;
        fArr[100] = 1.0f;
        O = 8.0f;
        P = 1.0f;
        P = 1.0f / a(1.0f);
    }

    public k(Context context) {
        this(context, null);
    }

    private k(Context context, Interpolator interpolator) {
        this(context, interpolator, context.getApplicationInfo().targetSdkVersion >= 11);
    }

    private k(Context context, Interpolator interpolator, boolean z) {
        this.H = ViewConfiguration.getScrollFriction();
        this.C = true;
        this.D = interpolator;
        this.M = context.getResources().getDisplayMetrics().density * 160.0f;
        this.L = b(ViewConfiguration.getScrollFriction());
        this.E = z;
        this.N = b(0.84f);
    }

    private float b(float f) {
        return this.M * 386.0878f * f;
    }

    public final boolean a() {
        return this.C;
    }

    public final void a(boolean z) {
        this.C = z;
    }

    public final int b() {
        return this.p;
    }

    public final int c() {
        return this.q;
    }

    public final float d() {
        return this.r;
    }

    public final float e() {
        return this.s;
    }

    public final float f() {
        return this.t;
    }

    public boolean g() {
        float interpolation;
        if (this.C) {
            return false;
        }
        int currentAnimationTimeMillis = (int) (AnimationUtils.currentAnimationTimeMillis() - this.u);
        long j = this.v;
        if (currentAnimationTimeMillis < j) {
            int i = this.a;
            if (i == 1) {
                float f = currentAnimationTimeMillis / ((float) j);
                int i2 = (int) (f * 100.0f);
                float f2 = 1.0f;
                float f3 = 0.0f;
                if (i2 < 100) {
                    float f4 = i2 / 100.0f;
                    int i3 = i2 + 1;
                    float[] fArr = J;
                    float f5 = fArr[i2];
                    f3 = (fArr[i3] - f5) / ((i3 / 100.0f) - f4);
                    f2 = f5 + ((f - f4) * f3);
                }
                this.F = ((f3 * this.G) / ((float) j)) * 1000.0f;
                int i4 = this.b;
                int round = i4 + Math.round((this.g - i4) * f2);
                this.p = round;
                int min = Math.min(round, this.m);
                this.p = min;
                this.p = Math.max(min, this.l);
                int i5 = this.c;
                int round2 = i5 + Math.round(f2 * (this.h - i5));
                this.q = round2;
                int min2 = Math.min(round2, this.o);
                this.q = min2;
                int max = Math.max(min2, this.n);
                this.q = max;
                if (this.p == this.g && max == this.h) {
                    this.C = true;
                }
            } else if (i == 2) {
                float f6 = currentAnimationTimeMillis * this.w;
                Interpolator interpolator = this.D;
                if (interpolator == null) {
                    interpolation = a(f6);
                } else {
                    interpolation = interpolator.getInterpolation(f6);
                }
                this.p = this.b + Math.round(this.x * interpolation);
                this.q = this.c + Math.round(this.y * interpolation);
                this.r = this.d + (this.z * interpolation);
                this.s = this.e + (this.A * interpolation);
                this.t = this.f + (interpolation * this.B);
            }
        } else {
            this.p = this.g;
            this.q = this.h;
            this.r = this.i;
            this.s = this.j;
            this.t = this.k;
            this.C = true;
        }
        return true;
    }

    static float a(float f) {
        float exp;
        float f2 = f * O;
        if (f2 < 1.0f) {
            exp = f2 - (1.0f - ((float) Math.exp(-f2)));
        } else {
            exp = ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
        }
        return exp * P;
    }

    public final int h() {
        return this.a;
    }
}