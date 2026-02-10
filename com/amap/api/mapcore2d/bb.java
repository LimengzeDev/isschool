package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MultiTouchGestureDetector.java */
public abstract class bb {
    static float j = 1.0f;
    private static Method p = null;
    private static Method q = null;
    private static boolean r = false;
    private static boolean s = false;
    b a;
    int b = 0;
    Matrix c = new Matrix();
    Matrix d = new Matrix();
    PointF e = new PointF();
    PointF f = new PointF();
    PointF g = new PointF();
    float h = 1.0f;
    float i = 1.0f;
    boolean k = false;
    boolean l = false;
    boolean m = false;
    public int n = 0;
    public long o = 0;

    /* compiled from: MultiTouchGestureDetector.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface b {
        boolean a(float f, float f2);

        boolean a(float f, PointF pointF);

        boolean a(Matrix matrix);

        boolean a(PointF pointF);

        boolean b(float f, PointF pointF);
    }

    bb() {
    }

    public static a a(Context context, b bVar) {
        a aVar = new a();
        aVar.a = bVar;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(MotionEvent motionEvent) {
        if (s) {
            return;
        }
        s = true;
        try {
            p = motionEvent.getClass().getMethod("getX", Integer.TYPE);
            Method method = motionEvent.getClass().getMethod("getY", Integer.TYPE);
            q = method;
            if (p == null || method == null) {
                return;
            }
            r = true;
        } catch (Exception e) {
            cm.a(e, "MutiTouchGestureDetector", "checkSDKForMuti");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: MultiTouchGestureDetector.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a extends bb {
        float p;
        float q;
        float r;
        float s;
        long t = 0;
        int u = 0;
        int v = 0;
        private long w = 0;

        protected a() {
        }

        public boolean a(MotionEvent motionEvent, int i, int i2) {
            this.u = i;
            this.v = i2;
            bb.b(motionEvent);
            if (bb.r) {
                int action = motionEvent.getAction() & 255;
                if (action == 0) {
                    this.t = motionEvent.getEventTime();
                    this.p = motionEvent.getX();
                    this.q = motionEvent.getY();
                    this.d.set(this.c);
                    this.e.set(this.p, this.q);
                    this.b = 1;
                    return false;
                } else if (action == 1) {
                    this.o = motionEvent.getEventTime();
                    this.k = false;
                    this.b = 0;
                    return false;
                } else if (action != 2) {
                    if (action != 3) {
                        if (action == 5) {
                            this.n++;
                            if (this.n == 1) {
                                this.m = true;
                                j = 1.0f;
                                this.h = b(motionEvent);
                                if (this.h > 10.0f) {
                                    this.c.reset();
                                    this.d.reset();
                                    this.d.set(this.c);
                                    a(this.f, motionEvent);
                                    this.b = 2;
                                    this.k = true;
                                    boolean a = false | this.a.a(this.e);
                                    this.r = this.f.x;
                                    this.s = this.f.y;
                                    return a;
                                }
                                return false;
                            }
                            return false;
                        } else if (action != 6) {
                            return false;
                        }
                    }
                    this.n--;
                    if (this.n < 0) {
                        this.n = 0;
                    }
                    if (this.n == 1) {
                        this.m = true;
                        this.b = 2;
                    }
                    if (this.n == 0) {
                        a(this.f, motionEvent);
                        this.l = false;
                        this.m = false;
                        if (this.k) {
                            boolean b = this.a.b(this.i, this.f) | false;
                            this.b = 0;
                            return b;
                        }
                        return false;
                    }
                    return false;
                } else if (this.b == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.c.set(this.d);
                    this.c.postTranslate(motionEvent.getX() - this.e.x, motionEvent.getY() - this.e.y);
                    this.p = x;
                    this.q = y;
                    boolean a2 = this.a.a(this.c) | false | this.a.a(x - this.p, y - this.q);
                    if (motionEvent.getEventTime() - this.t < 30) {
                        return true;
                    }
                    return a2;
                } else if (this.b == 2) {
                    float b2 = b(motionEvent);
                    this.i = 1.0f;
                    long eventTime = motionEvent.getEventTime();
                    if (b2 <= 10.0f || Math.abs(b2 - this.h) <= 5.0f || eventTime - this.w <= 10) {
                        return false;
                    }
                    this.w = eventTime;
                    this.i = b2 / this.h;
                    j = 1.0f;
                    this.h = b2;
                    a(this.g, motionEvent);
                    this.r = this.g.x;
                    this.s = this.g.y;
                    boolean a3 = this.a.a(this.g.x - this.r, this.g.y - this.s) | false | this.a.a(this.i, this.f);
                    this.l = true;
                    return a3;
                } else {
                    return false;
                }
            }
            return false;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(8:1|(3:2|3|4)|5|6|7|8|9|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0073, code lost:
            r10 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0074, code lost:
            com.amap.api.mapcore2d.cm.a(r10, "MutiTouchGestureDetector", "distance");
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0078, code lost:
            r10 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
            com.amap.api.mapcore2d.cm.a(r10, "MutiTouchGestureDetector", "distance");
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
            r10 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x007e, code lost:
            com.amap.api.mapcore2d.cm.a(r10, "MutiTouchGestureDetector", "distance");
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private float b(MotionEvent motionEvent) {
            float f;
            float f2 = 0.0f;
            try {
                f = ((Float) bb.p.invoke(motionEvent, 0)).floatValue() - ((Float) bb.p.invoke(motionEvent, 1)).floatValue();
            } catch (IllegalAccessException e) {
                cm.a(e, "MutiTouchGestureDetector", "distance");
                f = 0.0f;
                f2 = ((Float) bb.q.invoke(motionEvent, 0)).floatValue() - ((Float) bb.q.invoke(motionEvent, 1)).floatValue();
                return (float) Math.sqrt((f * f) + (f2 * f2));
            } catch (IllegalArgumentException e2) {
                cm.a(e2, "MutiTouchGestureDetector", "distance");
                f = 0.0f;
                f2 = ((Float) bb.q.invoke(motionEvent, 0)).floatValue() - ((Float) bb.q.invoke(motionEvent, 1)).floatValue();
                return (float) Math.sqrt((f * f) + (f2 * f2));
            } catch (InvocationTargetException e3) {
                cm.a(e3, "MutiTouchGestureDetector", "distance");
                f = 0.0f;
                f2 = ((Float) bb.q.invoke(motionEvent, 0)).floatValue() - ((Float) bb.q.invoke(motionEvent, 1)).floatValue();
                return (float) Math.sqrt((f * f) + (f2 * f2));
            }
            f2 = ((Float) bb.q.invoke(motionEvent, 0)).floatValue() - ((Float) bb.q.invoke(motionEvent, 1)).floatValue();
            return (float) Math.sqrt((f * f) + (f2 * f2));
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:1|(3:2|3|4)|5|6|7|8|(1:12)|13|14|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0073, code lost:
            r11 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0074, code lost:
            com.amap.api.mapcore2d.cm.a(r11, "MutiTouchGestureDetector", "midPoint");
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a(PointF pointF, MotionEvent motionEvent) {
            float f;
            int i;
            int i2;
            float f2 = 0.0f;
            try {
                f = ((Float) bb.p.invoke(motionEvent, 0)).floatValue() + ((Float) bb.p.invoke(motionEvent, 1)).floatValue();
            } catch (IllegalAccessException e) {
                cm.a(e, "MutiTouchGestureDetector", "midPoint");
                f = 0.0f;
                f2 = ((Float) bb.q.invoke(motionEvent, 0)).floatValue() + ((Float) bb.q.invoke(motionEvent, 1)).floatValue();
                i = this.u;
                if (i != 0) {
                    f = i;
                    f2 = i2;
                }
                pointF.set(f / 2.0f, f2 / 2.0f);
            } catch (IllegalArgumentException e2) {
                cm.a(e2, "MutiTouchGestureDetector", "midPoint");
                f = 0.0f;
                f2 = ((Float) bb.q.invoke(motionEvent, 0)).floatValue() + ((Float) bb.q.invoke(motionEvent, 1)).floatValue();
                i = this.u;
                if (i != 0) {
                }
                pointF.set(f / 2.0f, f2 / 2.0f);
            } catch (InvocationTargetException e3) {
                cm.a(e3, "MutiTouchGestureDetector", "midPoint");
                f = 0.0f;
                f2 = ((Float) bb.q.invoke(motionEvent, 0)).floatValue() + ((Float) bb.q.invoke(motionEvent, 1)).floatValue();
                i = this.u;
                if (i != 0) {
                }
                pointF.set(f / 2.0f, f2 / 2.0f);
            }
            f2 = ((Float) bb.q.invoke(motionEvent, 0)).floatValue() + ((Float) bb.q.invoke(motionEvent, 1)).floatValue();
            i = this.u;
            if (i != 0 && (i2 = this.v) != 0) {
                f = i;
                f2 = i2;
            }
            pointF.set(f / 2.0f, f2 / 2.0f);
        }
    }
}