package com.tencent.tbs.one.impl.c.a;

import com.tencent.smtt.sdk.WebView;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;

public final class a implements Closeable {
    boolean a;
    private final RandomAccessFile b;
    private final File c;
    private final byte[] d = new byte[8];

    public a(File file) {
        this.c = file;
        this.b = new RandomAccessFile(file, "r");
    }

    public final int a(byte[] bArr) {
        return this.b.read(bArr);
    }

    public final int a(char[] cArr) {
        byte[] bArr = new byte[cArr.length];
        int read = this.b.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    public final short a() {
        short readShort = this.b.readShort();
        if (this.a) {
            return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
        }
        return readShort;
    }

    public final void a(long j) {
        this.b.seek(j);
    }

    public final int b() {
        int readInt = this.b.readInt();
        if (this.a) {
            return ((readInt & WebView.NIGHT_MODE_COLOR) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
        }
        return readInt;
    }

    public final long c() {
        if (this.a) {
            this.b.readFully(this.d, 0, 8);
            byte[] bArr = this.d;
            return (bArr[0] & 255) | (bArr[7] << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
        }
        return this.b.readLong();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        com.tencent.tbs.one.impl.a.d.a(this.b);
    }
}