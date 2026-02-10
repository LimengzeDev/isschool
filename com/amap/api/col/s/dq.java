package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import java.io.ByteArrayOutputStream;

/* compiled from: StatisticsHeaderDataStrategy.java */
public final class dq extends ds {
    public static int a = 13;
    public static int b = 6;
    private Context e;

    public dq(Context context, ds dsVar) {
        super(dsVar);
        this.e = context;
    }

    @Override // com.amap.api.col.s.ds
    protected final byte[] a(byte[] bArr) {
        byte[] a2 = a(this.e);
        byte[] bArr2 = new byte[a2.length + bArr.length];
        System.arraycopy(a2, 0, bArr2, 0, a2.length);
        System.arraycopy(bArr, 0, bArr2, a2.length, bArr.length);
        return bArr2;
    }

    private static byte[] a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[0];
        try {
            bu.a(byteArrayOutputStream, "1.2." + a + "." + b);
            bu.a(byteArrayOutputStream, "Android");
            bu.a(byteArrayOutputStream, bm.r(context));
            bu.a(byteArrayOutputStream, bm.k(context));
            bu.a(byteArrayOutputStream, bm.h(context));
            bu.a(byteArrayOutputStream, Build.MANUFACTURER);
            bu.a(byteArrayOutputStream, Build.MODEL);
            bu.a(byteArrayOutputStream, Build.DEVICE);
            bu.a(byteArrayOutputStream, bm.t(context));
            bu.a(byteArrayOutputStream, bi.c(context));
            bu.a(byteArrayOutputStream, bi.d(context));
            bu.a(byteArrayOutputStream, bi.f(context));
            byteArrayOutputStream.write(new byte[]{0});
            bArr = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return bArr;
    }
}