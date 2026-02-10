package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class hx extends ib {
    private static final ig a = new ig();

    /* renamed from: a  reason: collision with other field name */
    protected int f855a;

    /* renamed from: a  reason: collision with other field name */
    protected boolean f856a;

    /* renamed from: a  reason: collision with other field name */
    private byte[] f857a;
    protected boolean b;

    /* renamed from: b  reason: collision with other field name */
    private byte[] f858b;
    protected boolean c;

    /* renamed from: c  reason: collision with other field name */
    private byte[] f859c;
    private byte[] d;
    private byte[] e;
    private byte[] f;
    private byte[] g;
    private byte[] h;

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public void mo576a() {
    }

    @Override // com.xiaomi.push.ib
    public void a(ig igVar) {
    }

    @Override // com.xiaomi.push.ib
    public void b() {
    }

    @Override // com.xiaomi.push.ib
    public void d() {
    }

    @Override // com.xiaomi.push.ib
    public void e() {
    }

    @Override // com.xiaomi.push.ib
    public void f() {
    }

    @Override // com.xiaomi.push.ib
    public void g() {
    }

    @Override // com.xiaomi.push.ib
    public void h() {
    }

    @Override // com.xiaomi.push.ib
    public void i() {
    }

    @Override // com.xiaomi.push.ib
    public void j() {
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a implements id {
        protected int a;

        /* renamed from: a  reason: collision with other field name */
        protected boolean f860a;
        protected boolean b;

        public a() {
            this(false, true);
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f860a = z;
            this.b = z2;
            this.a = i;
        }

        @Override // com.xiaomi.push.id
        public ib a(il ilVar) {
            hx hxVar = new hx(ilVar, this.f860a, this.b);
            int i = this.a;
            if (i != 0) {
                hxVar.b(i);
            }
            return hxVar;
        }
    }

    public hx(il ilVar, boolean z, boolean z2) {
        super(ilVar);
        this.c = false;
        this.f857a = new byte[1];
        this.f858b = new byte[2];
        this.f859c = new byte[4];
        this.d = new byte[8];
        this.e = new byte[1];
        this.f = new byte[2];
        this.g = new byte[4];
        this.h = new byte[8];
        this.f856a = z;
        this.b = z2;
    }

    @Override // com.xiaomi.push.ib
    public void a(hy hyVar) {
        a(hyVar.a);
        a(hyVar.f862a);
    }

    @Override // com.xiaomi.push.ib
    public void c() {
        a((byte) 0);
    }

    @Override // com.xiaomi.push.ib
    public void a(ia iaVar) {
        a(iaVar.a);
        a(iaVar.b);
        mo577a(iaVar.f866a);
    }

    @Override // com.xiaomi.push.ib
    public void a(hz hzVar) {
        a(hzVar.a);
        mo577a(hzVar.f863a);
    }

    @Override // com.xiaomi.push.ib
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.ib
    public void a(byte b) {
        this.f857a[0] = b;
        this.a.mo586a(this.f857a, 0, 1);
    }

    @Override // com.xiaomi.push.ib
    public void a(short s) {
        byte[] bArr = this.f858b;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.a.mo586a(this.f858b, 0, 2);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public void mo577a(int i) {
        byte[] bArr = this.f859c;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.a.mo586a(this.f859c, 0, 4);
    }

    @Override // com.xiaomi.push.ib
    public void a(long j) {
        byte[] bArr = this.d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.a.mo586a(this.d, 0, 8);
    }

    @Override // com.xiaomi.push.ib
    public void a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo577a(bytes.length);
            this.a.mo586a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new hv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.ib
    public void a(ByteBuffer byteBuffer) {
        int limit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo577a(limit);
        this.a.mo586a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public ig mo572a() {
        return a;
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public hy mo568a() {
        byte a2 = a();
        return new hy("", a2, a2 == 0 ? (short) 0 : mo575a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public ia mo570a() {
        return new ia(a(), a(), mo566a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public hz mo569a() {
        return new hz(a(), mo566a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public Cif mo571a() {
        return new Cif(a(), mo566a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo578a() {
        return a() == 1;
    }

    @Override // com.xiaomi.push.ib
    public byte a() {
        if (this.a.b() >= 1) {
            byte b = this.a.a()[this.a.a_()];
            this.a.a(1);
            return b;
        }
        a(this.e, 0, 1);
        return this.e[0];
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public short mo575a() {
        byte[] bArr = this.f;
        int i = 0;
        if (this.a.b() >= 2) {
            bArr = this.a.a();
            i = this.a.a_();
            this.a.a(2);
        } else {
            a(this.f, 0, 2);
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public int mo566a() {
        byte[] bArr = this.g;
        int i = 0;
        if (this.a.b() >= 4) {
            bArr = this.a.a();
            i = this.a.a_();
            this.a.a(4);
        } else {
            a(this.g, 0, 4);
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public long mo567a() {
        byte[] bArr = this.h;
        int i = 0;
        if (this.a.b() >= 8) {
            bArr = this.a.a();
            i = this.a.a_();
            this.a.a(8);
        } else {
            a(this.h, 0, 8);
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public double mo565a() {
        return Double.longBitsToDouble(mo567a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public String mo573a() {
        int mo566a = mo566a();
        if (this.a.b() >= mo566a) {
            try {
                String str = new String(this.a.a(), this.a.a_(), mo566a, "UTF-8");
                this.a.a(mo566a);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new hv("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return a(mo566a);
    }

    public String a(int i) {
        try {
            c(i);
            byte[] bArr = new byte[i];
            this.a.b(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new hv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a  reason: collision with other method in class */
    public ByteBuffer mo574a() {
        int mo566a = mo566a();
        c(mo566a);
        if (this.a.b() >= mo566a) {
            ByteBuffer wrap = ByteBuffer.wrap(this.a.a(), this.a.a_(), mo566a);
            this.a.a(mo566a);
            return wrap;
        }
        byte[] bArr = new byte[mo566a];
        this.a.b(bArr, 0, mo566a);
        return ByteBuffer.wrap(bArr);
    }

    private int a(byte[] bArr, int i, int i2) {
        c(i2);
        return this.a.b(bArr, i, i2);
    }

    public void b(int i) {
        this.f855a = i;
        this.c = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(int i) {
        if (i < 0) {
            throw new hv("Negative length: " + i);
        } else if (this.c) {
            int i2 = this.f855a - i;
            this.f855a = i2;
            if (i2 >= 0) {
                return;
            }
            throw new hv("Message length exceeded: " + i);
        }
    }
}