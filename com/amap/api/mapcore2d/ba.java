package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MemoryTileManager.java */
public class ba {
    protected final a[] a;
    protected final int b;
    protected final int c;
    protected final a[] d;
    private boolean e;
    private long f;
    private an g;
    private Paint h = null;
    private Path i = null;

    public ba(int i, int i2, boolean z, long j, an anVar) {
        this.b = i;
        this.c = i2;
        this.g = anVar;
        this.e = z;
        this.f = j * 1000000;
        if (i > 0) {
            this.a = new a[i];
            this.d = new a[i2];
            return;
        }
        this.a = null;
        this.d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(String str) {
        if (str != null && !str.equals("")) {
            for (int i = 0; i < this.b; i++) {
                a[] aVarArr = this.a;
                if (aVarArr[i] != null && aVarArr[i].b != null && this.a[i].b.equals(str)) {
                    if (this.a[i].c) {
                        if (this.e && d() - this.a[i].f > this.f) {
                            this.a[i].c = false;
                            return -1;
                        } else if (this.a[i].a == null) {
                            return -1;
                        } else {
                            this.a[i].d = d();
                            return i;
                        }
                    }
                    return -1;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Bitmap a(int i) {
        if (i < 0 || i >= this.b) {
            return null;
        }
        a[] aVarArr = this.a;
        if (aVarArr[i] == null) {
            return null;
        }
        return aVarArr[i].a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097 A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002e, B:28:0x003a, B:29:0x0049, B:31:0x0051, B:47:0x0097, B:48:0x00b8, B:50:0x00c0, B:54:0x00ca, B:56:0x00d0, B:58:0x00e8, B:35:0x0066, B:42:0x0080), top: B:68:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d0 A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:11:0x0010, B:18:0x001d, B:22:0x0023, B:24:0x0028, B:26:0x002e, B:28:0x003a, B:29:0x0049, B:31:0x0051, B:47:0x0097, B:48:0x00b8, B:50:0x00c0, B:54:0x00ca, B:56:0x00d0, B:58:0x00e8, B:35:0x0066, B:42:0x0080), top: B:68:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int a(byte[] bArr, byte[] bArr2, boolean z, List<bx> list, String str) {
        int i;
        a[] aVarArr;
        int i2 = -1;
        if (bArr == null && bArr2 == null && list == null) {
            return -1;
        }
        try {
            i = b();
            if (i < 0) {
                try {
                    i = a();
                } catch (Throwable th) {
                    th = th;
                    i2 = i;
                    cm.a(th, "BitmapManager", "setBitmapData");
                    i = i2;
                    return i;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (i < 0) {
            return -1;
        }
        a[] aVarArr2 = this.a;
        if (aVarArr2 == null) {
            return -1;
        }
        if (aVarArr2[i] != null && aVarArr2[i].a != null && !this.a[i].a.isRecycled()) {
            this.a[i].a.recycle();
            this.a[i].a = null;
        }
        if (this.a[i].g != null) {
            this.a[i].g.clear();
            this.a[i].g = null;
        }
        if (z && bArr != null) {
            this.a[i].a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        } else {
            if (bArr2 != null) {
                this.a[i].a = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
            }
            if (list != null) {
                this.a[i].a = Bitmap.createBitmap(this.g.a.a, this.g.a.a, Bitmap.Config.ARGB_4444);
                a(this.a[i].a, list);
            }
            if (this.a[i].a == null || this.a[i].g != null) {
                aVarArr = this.a;
                if (aVarArr[i] != null) {
                    aVarArr[i].c = true;
                    this.a[i].b = str;
                    this.a[i].d = d();
                    if (this.e) {
                        this.a[i].f = d();
                    }
                }
                return i;
            }
            return -1;
        }
        if (list != null) {
        }
        if (this.a[i].a == null) {
        }
        aVarArr = this.a;
        if (aVarArr[i] != null) {
        }
        return i;
    }

    private long d() {
        return System.nanoTime();
    }

    protected int a() {
        for (int i = 0; i < this.c; i++) {
            this.d[i] = null;
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            a aVar = this.a[i2];
            int i3 = 0;
            while (true) {
                if (i3 < this.c) {
                    a[] aVarArr = this.d;
                    if (aVarArr[i3] == null) {
                        aVarArr[i3] = aVar;
                        break;
                    }
                    if (aVarArr[i3].d > aVar.d) {
                        a[] aVarArr2 = this.d;
                        a aVar2 = aVarArr2[i3];
                        aVarArr2[i3] = aVar;
                        aVar = aVar2;
                    }
                    i3++;
                }
            }
        }
        int i4 = -1;
        for (int i5 = 0; i5 < this.c; i5++) {
            a[] aVarArr3 = this.d;
            if (aVarArr3[i5] != null) {
                aVarArr3[i5].c = false;
                if (i4 < 0) {
                    i4 = this.d[i5].e;
                }
            }
        }
        return i4;
    }

    protected int b() {
        int i = -1;
        for (int i2 = 0; i2 < this.b; i2++) {
            a[] aVarArr = this.a;
            if (aVarArr[i2] == null) {
                aVarArr[i2] = new a();
                this.a[i2].e = i2;
                return i2;
            }
            if (!aVarArr[i2].c && i < 0) {
                i = i2;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        for (int i = 0; i < this.b; i++) {
            a[] aVarArr = this.a;
            if (aVarArr[i] != null) {
                if (aVarArr[i].a != null && !this.a[i].a.isRecycled()) {
                    this.a[i].a.recycle();
                }
                this.a[i].a = null;
            }
        }
    }

    private void a(Bitmap bitmap, final List<bx> list) {
        j jVar = new j() { // from class: com.amap.api.mapcore2d.ba.1
            @Override // com.amap.api.mapcore2d.j
            public void a(Canvas canvas) {
                if (ba.this.h == null) {
                    ba.this.h = new Paint();
                    ba.this.h.setStyle(Paint.Style.STROKE);
                    ba.this.h.setDither(true);
                    ba.this.h.setAntiAlias(true);
                    ba.this.h.setStrokeJoin(Paint.Join.ROUND);
                    ba.this.h.setStrokeCap(Paint.Cap.ROUND);
                }
                if (ba.this.i == null) {
                    ba.this.i = new Path();
                }
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bx bxVar = (bx) list.get(i);
                    if (bxVar != null) {
                        ba.this.h.setStrokeWidth(3.0f);
                        int b = bxVar.b();
                        if (b == 1) {
                            ba.this.h.setColor(SupportMenu.CATEGORY_MASK);
                        } else if (b == 2) {
                            ba.this.h.setColor(InputDeviceCompat.SOURCE_ANY);
                        } else if (b == 3) {
                            ba.this.h.setColor(-16711936);
                        }
                        List<PointF> a2 = bxVar.a();
                        int size2 = a2.size();
                        boolean z = true;
                        for (int i2 = 0; i2 < size2; i2++) {
                            PointF pointF = a2.get(i2);
                            if (pointF != null) {
                                if (z) {
                                    ba.this.i.moveTo(pointF.x, pointF.y);
                                    z = false;
                                } else {
                                    ba.this.i.lineTo(pointF.x, pointF.y);
                                }
                            }
                        }
                        canvas.drawPath(ba.this.i, ba.this.h);
                        ba.this.i.reset();
                    }
                }
            }
        };
        i iVar = new i(null);
        iVar.a(bitmap);
        iVar.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MemoryTileManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a {
        Bitmap a = null;
        String b = "";
        boolean c = false;
        long d = 0;
        int e = -1;
        long f = 0;
        List<bx> g = null;

        public a() {
        }
    }
}