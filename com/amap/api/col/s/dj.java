package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;

/* compiled from: StatisticsEntity.java */
public final class dj {
    private Context a;
    private String b;
    private String c;
    private String d;
    private String e;

    private static byte[] a(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public dj(Context context, String str, String str2, String str3) throws bh {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new bh("无效的参数 - IllegalArgumentException");
        }
        this.a = context.getApplicationContext();
        this.c = str;
        this.d = str2;
        this.b = str3;
    }

    public final void a(String str) throws bh {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new bh("无效的参数 - IllegalArgumentException");
        }
        this.e = str;
    }

    private byte[] b(String str) {
        byte[] a;
        if (!TextUtils.isEmpty(str) && (a = bu.a(this.e)) != null) {
            return bu.a(a.length);
        }
        return new byte[]{0, 0};
    }

    public final byte[] a() {
        int i = 0;
        byte[] bArr = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    bu.a(byteArrayOutputStream2, this.c);
                    bu.a(byteArrayOutputStream2, this.d);
                    bu.a(byteArrayOutputStream2, this.b);
                    bu.a(byteArrayOutputStream2, String.valueOf(bm.n(this.a)));
                    try {
                        i = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(a(i));
                    byteArrayOutputStream2.write(b(this.e));
                    byteArrayOutputStream2.write(bu.a(this.e));
                    bArr = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        cj.c(th, "se", "tds");
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return bArr;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return bArr;
    }
}