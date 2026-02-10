package com.xiaomi.push;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

public final class c {
    private final int a;

    /* renamed from: a  reason: collision with other field name */
    private final OutputStream f207a;

    /* renamed from: a  reason: collision with other field name */
    private final byte[] f208a;
    private int b;

    public static int a(boolean z) {
        return 1;
    }

    public static int c(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int d(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    private c(byte[] bArr, int i, int i2) {
        this.f207a = null;
        this.f208a = bArr;
        this.b = i;
        this.a = i + i2;
    }

    private c(OutputStream outputStream, byte[] bArr) {
        this.f207a = outputStream;
        this.f208a = bArr;
        this.b = 0;
        this.a = bArr.length;
    }

    public static c a(OutputStream outputStream) {
        return a(outputStream, 4096);
    }

    public static c a(OutputStream outputStream, int i) {
        return new c(outputStream, new byte[i]);
    }

    public static c a(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m165a(int i, long j) {
        c(i, 0);
        m170a(j);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m178b(int i, long j) {
        c(i, 0);
        m179b(j);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m164a(int i, int i2) {
        c(i, 0);
        m163a(i2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m169a(int i, boolean z) {
        c(i, 0);
        m174a(z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m168a(int i, String str) {
        c(i, 2);
        m173a(str);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m167a(int i, e eVar) {
        c(i, 2);
        m172a(eVar);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m166a(int i, com.xiaomi.push.a aVar) {
        c(i, 2);
        m171a(aVar);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m177b(int i, int i2) {
        c(i, 0);
        m176b(i2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m170a(long j) {
        m181c(j);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m179b(long j) {
        m181c(j);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m163a(int i) {
        if (i >= 0) {
            m182d(i);
        } else {
            m181c(i);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m174a(boolean z) {
        m180c(z ? 1 : 0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m173a(String str) {
        byte[] bytes = str.getBytes("UTF-8");
        m182d(bytes.length);
        a(bytes);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m172a(e eVar) {
        m182d(eVar.a());
        eVar.a(this);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m171a(com.xiaomi.push.a aVar) {
        byte[] m93a = aVar.m93a();
        m182d(m93a.length);
        a(m93a);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m176b(int i) {
        m182d(i);
    }

    public static int a(int i, long j) {
        return c(i) + a(j);
    }

    public static int b(int i, long j) {
        return c(i) + b(j);
    }

    public static int a(int i, int i2) {
        return c(i) + a(i2);
    }

    public static int a(int i, boolean z) {
        return c(i) + a(z);
    }

    public static int a(int i, String str) {
        return c(i) + a(str);
    }

    public static int a(int i, e eVar) {
        return c(i) + a(eVar);
    }

    public static int a(int i, com.xiaomi.push.a aVar) {
        return c(i) + a(aVar);
    }

    public static int b(int i, int i2) {
        return c(i) + b(i2);
    }

    public static int a(long j) {
        return c(j);
    }

    public static int b(long j) {
        return c(j);
    }

    public static int a(int i) {
        if (i >= 0) {
            return d(i);
        }
        return 10;
    }

    public static int a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    public static int a(e eVar) {
        int b = eVar.b();
        return d(b) + b;
    }

    public static int a(com.xiaomi.push.a aVar) {
        return d(aVar.a()) + aVar.a();
    }

    public static int b(int i) {
        return d(i);
    }

    private void c() {
        OutputStream outputStream = this.f207a;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f208a, 0, this.b);
        this.b = 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m162a() {
        if (this.f207a != null) {
            c();
        }
    }

    public int a() {
        if (this.f207a == null) {
            return this.a - this.b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    public void b() {
        if (a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a extends IOException {
        a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public void a(byte b) {
        if (this.b == this.a) {
            c();
        }
        byte[] bArr = this.f208a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = b;
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m180c(int i) {
        a((byte) i);
    }

    public void a(byte[] bArr) {
        m175a(bArr, 0, bArr.length);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m175a(byte[] bArr, int i, int i2) {
        int i3 = this.a;
        int i4 = this.b;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f208a, i4, i2);
            this.b += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f208a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.b = this.a;
        c();
        if (i7 <= this.a) {
            System.arraycopy(bArr, i6, this.f208a, 0, i7);
            this.b = i7;
            return;
        }
        this.f207a.write(bArr, i6, i7);
    }

    public void c(int i, int i2) {
        m182d(f.a(i, i2));
    }

    public static int c(int i) {
        return d(f.a(i, 0));
    }

    /* renamed from: d  reason: collision with other method in class */
    public void m182d(int i) {
        while ((i & (-128)) != 0) {
            m180c((i & 127) | 128);
            i >>>= 7;
        }
        m180c(i);
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m181c(long j) {
        while (((-128) & j) != 0) {
            m180c((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m180c((int) j);
    }
}