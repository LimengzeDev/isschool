package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class dp {

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class a extends e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f298a;

        /* renamed from: b  reason: collision with other field name */
        private boolean f299b;
        private boolean d;
        private boolean e;
        private int a = 0;

        /* renamed from: c  reason: collision with other field name */
        private boolean f300c = false;
        private int b = 0;
        private boolean f = false;

        /* renamed from: a  reason: collision with other field name */
        private List<String> f297a = Collections.emptyList();
        private int c = -1;

        public int c() {
            return this.a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m242a() {
            return this.f298a;
        }

        public a a(int i) {
            this.f298a = true;
            this.a = i;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m243b() {
            return this.f300c;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m244c() {
            return this.f299b;
        }

        public a a(boolean z) {
            this.f299b = true;
            this.f300c = z;
            return this;
        }

        public int d() {
            return this.b;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m245d() {
            return this.d;
        }

        public a b(int i) {
            this.d = true;
            this.b = i;
            return this;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m246e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        public a b(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public List<String> m241a() {
            return this.f297a;
        }

        public int e() {
            return this.f297a.size();
        }

        public a a(String str) {
            Objects.requireNonNull(str);
            if (this.f297a.isEmpty()) {
                this.f297a = new ArrayList();
            }
            this.f297a.add(str);
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(c cVar) {
            if (m242a()) {
                cVar.m177b(1, c());
            }
            if (m244c()) {
                cVar.m169a(2, m243b());
            }
            if (m245d()) {
                cVar.m164a(3, d());
            }
            if (f()) {
                cVar.m169a(4, m246e());
            }
            for (String str : m241a()) {
                cVar.m168a(5, str);
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.c < 0) {
                b();
            }
            return this.c;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int i = 0;
            int b = m242a() ? c.b(1, c()) + 0 : 0;
            if (m244c()) {
                b += c.a(2, m243b());
            }
            if (m245d()) {
                b += c.a(3, d());
            }
            if (f()) {
                b += c.a(4, m246e());
            }
            for (String str : m241a()) {
                i += c.a(str);
            }
            int size = b + i + (m241a().size() * 1);
            this.c = size;
            return size;
        }

        @Override // com.xiaomi.push.e
        public a a(b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 8) {
                    a(bVar.c());
                } else if (m128a == 16) {
                    a(bVar.m134a());
                } else if (m128a == 24) {
                    b(bVar.m137b());
                } else if (m128a == 32) {
                    b(bVar.m134a());
                } else if (m128a != 42) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    a(bVar.m131a());
                }
            }
        }

        public static a a(byte[] bArr) {
            return (a) new a().a(bArr);
        }

        public static a b(b bVar) {
            return new a().a(bVar);
        }
    }
}