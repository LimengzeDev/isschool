package com.xiaomi.push;

public final class ik extends il {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private byte[] f870a;
    private int b;

    public void a(byte[] bArr) {
        b(bArr, 0, bArr.length);
    }

    public void b(byte[] bArr, int i, int i2) {
        this.f870a = bArr;
        this.a = i;
        this.b = i + i2;
    }

    @Override // com.xiaomi.push.il
    public int a(byte[] bArr, int i, int i2) {
        int b = b();
        if (i2 > b) {
            i2 = b;
        }
        if (i2 > 0) {
            System.arraycopy(this.f870a, this.a, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.il
    /* renamed from: a */
    public void mo586a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.il
    public byte[] a() {
        return this.f870a;
    }

    @Override // com.xiaomi.push.il
    public int a_() {
        return this.a;
    }

    @Override // com.xiaomi.push.il
    public int b() {
        return this.b - this.a;
    }

    @Override // com.xiaomi.push.il
    public void a(int i) {
        this.a += i;
    }
}