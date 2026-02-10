package com.tencent.tbs.one.impl.c.a;

import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

public final class d implements Closeable {
    static final char[] a = {127, 'E', 'L', 'F', 0};
    final char[] b;
    boolean c;
    j[] d;
    l[] e;
    byte[] f;
    private final com.tencent.tbs.one.impl.c.a.a g;
    private final a h;
    private final k[] i;
    private byte[] j;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class a {
        short a;
        short b;
        int c;
        int d;
        short e;
        short f;
        short g;
        short h;
        short i;
        short j;

        abstract long a();

        abstract long b();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class b extends a {
        int k;
        int l;
        int m;

        b() {
        }

        @Override // com.tencent.tbs.one.impl.c.a.d.a
        final long a() {
            return this.m;
        }

        @Override // com.tencent.tbs.one.impl.c.a.d.a
        final long b() {
            return this.l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class c extends j {
        int a;
        int b;
        int c;
        int d;
        int e;
        int f;

        c() {
        }
    }

    /* renamed from: com.tencent.tbs.one.impl.c.a.d$d  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class C0046d extends k {
        int a;
        int b;
        int c;
        int d;
        int e;
        int f;

        C0046d() {
        }

        @Override // com.tencent.tbs.one.impl.c.a.d.k
        public final int a() {
            return this.d;
        }

        @Override // com.tencent.tbs.one.impl.c.a.d.k
        public final long b() {
            return this.c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class e extends l {
        int a;
        int b;

        e() {
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class f extends a {
        long k;
        long l;
        long m;

        f() {
        }

        @Override // com.tencent.tbs.one.impl.c.a.d.a
        final long a() {
            return this.m;
        }

        @Override // com.tencent.tbs.one.impl.c.a.d.a
        final long b() {
            return this.l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class g extends j {
        long a;
        long b;
        long c;
        long d;
        long e;
        long f;

        g() {
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class h extends k {
        long a;
        long b;
        long c;
        long d;
        long e;
        long f;

        h() {
        }

        @Override // com.tencent.tbs.one.impl.c.a.d.k
        public final int a() {
            return (int) this.d;
        }

        @Override // com.tencent.tbs.one.impl.c.a.d.k
        public final long b() {
            return this.c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class i extends l {
        long a;
        long b;

        i() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class j {
        int g;
        int h;

        j() {
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class k {
        int g;
        int h;
        int i;
        int j;

        public abstract int a();

        public abstract long b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class l {
        int c;
        char d;
        char e;
        short f;

        l() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(File file) {
        b bVar;
        char[] cArr = new char[16];
        this.b = cArr;
        com.tencent.tbs.one.impl.c.a.a aVar = new com.tencent.tbs.one.impl.c.a.a(file);
        this.g = aVar;
        aVar.a(cArr);
        if (!(cArr[0] == a[0])) {
            throw new UnknownFormatConversionException("Invalid elf magic: " + file);
        }
        aVar.a = cArr[5] == 1;
        boolean a2 = a();
        if (a2) {
            f fVar = new f();
            fVar.a = aVar.a();
            fVar.b = aVar.a();
            fVar.c = aVar.b();
            fVar.k = aVar.c();
            fVar.l = aVar.c();
            fVar.m = aVar.c();
            bVar = fVar;
        } else {
            b bVar2 = new b();
            bVar2.a = aVar.a();
            bVar2.b = aVar.a();
            bVar2.c = aVar.b();
            bVar2.k = aVar.b();
            bVar2.l = aVar.b();
            bVar2.m = aVar.b();
            bVar = bVar2;
        }
        this.h = bVar;
        a aVar2 = this.h;
        aVar2.d = aVar.b();
        aVar2.e = aVar.a();
        aVar2.f = aVar.a();
        aVar2.g = aVar.a();
        aVar2.h = aVar.a();
        aVar2.i = aVar.a();
        aVar2.j = aVar.a();
        this.i = new k[aVar2.i];
        for (int i2 = 0; i2 < aVar2.i; i2++) {
            aVar.a(aVar2.a() + (aVar2.h * i2));
            if (a2) {
                h hVar = new h();
                hVar.g = aVar.b();
                hVar.h = aVar.b();
                hVar.a = aVar.c();
                hVar.b = aVar.c();
                hVar.c = aVar.c();
                hVar.d = aVar.c();
                hVar.i = aVar.b();
                hVar.j = aVar.b();
                hVar.e = aVar.c();
                hVar.f = aVar.c();
                this.i[i2] = hVar;
            } else {
                C0046d c0046d = new C0046d();
                c0046d.g = aVar.b();
                c0046d.h = aVar.b();
                c0046d.a = aVar.b();
                c0046d.b = aVar.b();
                c0046d.c = aVar.b();
                c0046d.d = aVar.b();
                c0046d.i = aVar.b();
                c0046d.j = aVar.b();
                c0046d.e = aVar.b();
                c0046d.f = aVar.b();
                this.i[i2] = c0046d;
            }
        }
        short s = aVar2.j;
        if (s >= 0) {
            k[] kVarArr = this.i;
            if (s < kVarArr.length) {
                k kVar = kVarArr[s];
                if (kVar.h != 3) {
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar2.j));
                }
                this.j = new byte[kVar.a()];
                aVar.a(kVar.b());
                aVar.a(this.j);
                if (this.c) {
                    b();
                    return;
                }
                return;
            }
        }
        throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar2.j));
    }

    private boolean a() {
        return this.b[4] == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(File file) {
        Object th;
        RandomAccessFile randomAccessFile;
        long j2;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                j2 = randomAccessFile.readInt();
            } catch (Throwable th2) {
                th = th2;
                try {
                    com.tencent.tbs.one.impl.a.g.c("Failed to read file %s to determine if it is a elf file", file.getAbsolutePath(), th);
                    com.tencent.tbs.one.impl.a.d.a(randomAccessFile);
                    j2 = 0;
                    if (j2 != 2135247942) {
                    }
                } finally {
                    com.tencent.tbs.one.impl.a.d.a(randomAccessFile);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
        return j2 != 2135247942;
    }

    private void b() {
        k kVar;
        byte[] bArr;
        String str;
        a aVar = this.h;
        com.tencent.tbs.one.impl.c.a.a aVar2 = this.g;
        boolean a2 = a();
        k[] kVarArr = this.i;
        int length = kVarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                kVar = null;
                break;
            }
            kVar = kVarArr[i2];
            int i3 = kVar.g;
            if (i3 == 0) {
                str = "SHN_UNDEF";
            } else {
                int i4 = i3;
                while (true) {
                    bArr = this.j;
                    if (bArr[i4] == 0) {
                        break;
                    }
                    i4++;
                }
                str = new String(bArr, i3, i4 - i3);
            }
            if (".dynsym".equals(str)) {
                break;
            }
            i2++;
        }
        if (kVar != null) {
            aVar2.a(kVar.b());
            int a3 = kVar.a() / (a2 ? 24 : 16);
            this.e = new l[a3];
            char[] cArr = new char[1];
            for (int i5 = 0; i5 < a3; i5++) {
                if (a2) {
                    i iVar = new i();
                    iVar.c = aVar2.b();
                    aVar2.a(cArr);
                    iVar.d = cArr[0];
                    aVar2.a(cArr);
                    iVar.e = cArr[0];
                    iVar.a = aVar2.c();
                    iVar.b = aVar2.c();
                    iVar.f = aVar2.a();
                    this.e[i5] = iVar;
                } else {
                    e eVar = new e();
                    eVar.c = aVar2.b();
                    eVar.a = aVar2.b();
                    eVar.b = aVar2.b();
                    aVar2.a(cArr);
                    eVar.d = cArr[0];
                    aVar2.a(cArr);
                    eVar.e = cArr[0];
                    eVar.f = aVar2.a();
                    this.e[i5] = eVar;
                }
            }
            k kVar2 = this.i[kVar.i];
            aVar2.a(kVar2.b());
            byte[] bArr2 = new byte[kVar2.a()];
            this.f = bArr2;
            aVar2.a(bArr2);
        }
        this.d = new j[aVar.g];
        for (int i6 = 0; i6 < aVar.g; i6++) {
            aVar2.a(aVar.b() + (aVar.f * i6));
            if (a2) {
                g gVar = new g();
                gVar.g = aVar2.b();
                gVar.h = aVar2.b();
                gVar.a = aVar2.c();
                gVar.b = aVar2.c();
                gVar.c = aVar2.c();
                gVar.d = aVar2.c();
                gVar.e = aVar2.c();
                gVar.f = aVar2.c();
                this.d[i6] = gVar;
            } else {
                c cVar = new c();
                cVar.g = aVar2.b();
                cVar.h = aVar2.b();
                cVar.a = aVar2.b();
                cVar.b = aVar2.b();
                cVar.c = aVar2.b();
                cVar.d = aVar2.b();
                cVar.e = aVar2.b();
                cVar.f = aVar2.b();
                this.d[i6] = cVar;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.g.close();
    }
}