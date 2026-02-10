package com.xiaomi.push;

import com.xiaomi.push.hx;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class ih extends hx {
    private static int b = 10000;
    private static int c = 10000;
    private static int d = 10000;
    private static int e = 10485760;
    private static int f = 104857600;

    public ih(il ilVar, boolean z, boolean z2) {
        super(ilVar, z, z2);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a extends hx.a {
        public a() {
            super(false, true);
        }

        public a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }

        @Override // com.xiaomi.push.hx.a, com.xiaomi.push.id
        public ib a(il ilVar) {
            ih ihVar = new ih(ilVar, this.f860a, this.b);
            if (this.a != 0) {
                ihVar.b(this.a);
            }
            return ihVar;
        }
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public ia mo570a() {
        byte a2 = mo569a();
        byte a3 = mo569a();
        int a4 = mo569a();
        if (a4 > b) {
            throw new ic(3, "Thrift map size " + a4 + " out of range!");
        }
        return new ia(a2, a3, a4);
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public hz mo569a() {
        byte a2 = mo569a();
        int a3 = mo569a();
        if (a3 > c) {
            throw new ic(3, "Thrift list size " + a3 + " out of range!");
        }
        return new hz(a2, a3);
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public Cif mo571a() {
        byte a2 = mo569a();
        int a3 = mo569a();
        if (a3 > d) {
            throw new ic(3, "Thrift set size " + a3 + " out of range!");
        }
        return new Cif(a2, a3);
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public String mo573a() {
        int a2 = mo569a();
        if (a2 > e) {
            throw new ic(3, "Thrift string size " + a2 + " out of range!");
        } else if (this.a.b() >= a2) {
            try {
                String str = new String(this.a.a(), this.a.a_(), a2, "UTF-8");
                this.a.a(a2);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new hv("JVM DOES NOT SUPPORT UTF-8");
            }
        } else {
            return a(a2);
        }
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public ByteBuffer mo574a() {
        int a2 = mo569a();
        if (a2 > f) {
            throw new ic(3, "Thrift binary size " + a2 + " out of range!");
        }
        c(a2);
        if (this.a.b() >= a2) {
            ByteBuffer wrap = ByteBuffer.wrap(this.a.a(), this.a.a_(), a2);
            this.a.a(a2);
            return wrap;
        }
        byte[] bArr = new byte[a2];
        this.a.b(bArr, 0, a2);
        return ByteBuffer.wrap(bArr);
    }
}