package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;

/* compiled from: StatisticsEntity.java */
public class ff {
    private Context a;
    private String b;
    private String c;
    private String d;
    private String e;

    public byte[] a(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public ff(Context context, String str, String str2, String str3) throws cp {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new cp("无效的参数 - IllegalArgumentException");
        }
        this.a = context.getApplicationContext();
        this.c = str;
        this.d = str2;
        this.b = str3;
    }

    public void a(String str) throws cp {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new cp("无效的参数 - IllegalArgumentException");
        }
        this.e = str;
    }

    public byte[] b(String str) {
        byte[] a;
        if (!TextUtils.isEmpty(str) && (a = db.a(this.e)) != null) {
            int length = a.length;
            return new byte[]{(byte) (length / 256), (byte) (length % 256)};
        }
        return new byte[]{0, 0};
    }

    public byte[] a() {
        int i = 0;
        byte[] bArr = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    db.a(byteArrayOutputStream2, this.c);
                    db.a(byteArrayOutputStream2, this.d);
                    db.a(byteArrayOutputStream2, this.b);
                    db.a(byteArrayOutputStream2, String.valueOf(cu.r(this.a)));
                    try {
                        i = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(a(i));
                    byteArrayOutputStream2.write(b(this.e));
                    byteArrayOutputStream2.write(db.a(this.e));
                    bArr = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        Cdo.c(th, "se", "tds");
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