package com.xiaomi.push;

public class ij extends il {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private ht f869a;

    public ij(int i) {
        this.f869a = new ht(i);
    }

    @Override // com.xiaomi.push.il
    public int a(byte[] bArr, int i, int i2) {
        byte[] m564a = this.f869a.m564a();
        if (i2 > this.f869a.a() - this.a) {
            i2 = this.f869a.a() - this.a;
        }
        if (i2 > 0) {
            System.arraycopy(m564a, this.a, bArr, i, i2);
            this.a += i2;
        }
        return i2;
    }

    @Override // com.xiaomi.push.il
    /* renamed from: a */
    public void mo586a(byte[] bArr, int i, int i2) {
        this.f869a.write(bArr, i, i2);
    }

    public int a() {
        return this.f869a.size();
    }
}