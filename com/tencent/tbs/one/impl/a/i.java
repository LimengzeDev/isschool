package com.tencent.tbs.one.impl.a;

import java.io.OutputStream;

public final class i extends OutputStream {
    private OutputStream[] a;

    public i(OutputStream[] outputStreamArr) {
        this.a = outputStreamArr;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (OutputStream outputStream : this.a) {
            outputStream.close();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        for (OutputStream outputStream : this.a) {
            outputStream.flush();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        for (OutputStream outputStream : this.a) {
            outputStream.write(i);
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        for (OutputStream outputStream : this.a) {
            outputStream.write(bArr);
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        for (OutputStream outputStream : this.a) {
            outputStream.write(bArr, i, i2);
        }
    }
}