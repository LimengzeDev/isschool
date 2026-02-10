package com.xiaomi.push;

import java.util.Objects;

public final class dq {

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class b extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f315a;

        /* renamed from: c  reason: collision with other field name */
        private boolean f317c;

        /* renamed from: d  reason: collision with other field name */
        private boolean f318d;
        private boolean e;

        /* renamed from: b  reason: collision with other field name */
        private boolean f316b = false;
        private int a = 0;
        private int b = 0;
        private int c = 0;
        private int d = -1;

        /* renamed from: a  reason: collision with other method in class */
        public boolean m263a() {
            return this.f316b;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m264b() {
            return this.f315a;
        }

        public b a(boolean z) {
            this.f315a = true;
            this.f316b = z;
            return this;
        }

        public int c() {
            return this.a;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m265c() {
            return this.f317c;
        }

        public b a(int i) {
            this.f317c = true;
            this.a = i;
            return this;
        }

        public int d() {
            return this.b;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m266d() {
            return this.f318d;
        }

        public b b(int i) {
            this.f318d = true;
            this.b = i;
            return this;
        }

        public int e() {
            return this.c;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m267e() {
            return this.e;
        }

        public b c(int i) {
            this.e = true;
            this.c = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m264b()) {
                cVar.m169a(1, m263a());
            }
            if (m265c()) {
                cVar.m164a(3, c());
            }
            if (m266d()) {
                cVar.m164a(4, d());
            }
            if (m267e()) {
                cVar.m164a(5, e());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m264b() ? 0 + com.xiaomi.push.c.a(1, m263a()) : 0;
            if (m265c()) {
                a += com.xiaomi.push.c.a(3, c());
            }
            if (m266d()) {
                a += com.xiaomi.push.c.a(4, d());
            }
            if (m267e()) {
                a += com.xiaomi.push.c.a(5, e());
            }
            this.d = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public b a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 8) {
                    a(bVar.m134a());
                } else if (m128a == 24) {
                    a(bVar.m137b());
                } else if (m128a == 32) {
                    b(bVar.m137b());
                } else if (m128a != 40) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    c(bVar.m137b());
                }
            }
        }

        public static b a(byte[] bArr) {
            return (b) new b().a(bArr);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class a extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f303a;

        /* renamed from: b  reason: collision with other field name */
        private boolean f306b;

        /* renamed from: c  reason: collision with other field name */
        private boolean f309c;

        /* renamed from: d  reason: collision with other field name */
        private boolean f311d;

        /* renamed from: e  reason: collision with other field name */
        private boolean f313e;

        /* renamed from: f  reason: collision with other field name */
        private boolean f314f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private boolean l;
        private boolean m;
        private int a = 0;

        /* renamed from: a  reason: collision with other field name */
        private long f301a = 0;

        /* renamed from: a  reason: collision with other field name */
        private String f302a = "";

        /* renamed from: b  reason: collision with other field name */
        private String f305b = "";

        /* renamed from: c  reason: collision with other field name */
        private String f308c = "";

        /* renamed from: d  reason: collision with other field name */
        private String f310d = "";

        /* renamed from: e  reason: collision with other field name */
        private String f312e = "";
        private int b = 1;
        private int c = 0;
        private int d = 0;
        private String f = "";

        /* renamed from: b  reason: collision with other field name */
        private long f304b = 0;

        /* renamed from: c  reason: collision with other field name */
        private long f307c = 0;
        private int e = -1;

        public int c() {
            return this.a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m250a() {
            return this.f303a;
        }

        public a a(int i) {
            this.f303a = true;
            this.a = i;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public long m247a() {
            return this.f301a;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m253b() {
            return this.f306b;
        }

        public a a(long j) {
            this.f306b = true;
            this.f301a = j;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public String m249a() {
            return this.f302a;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m256c() {
            return this.f309c;
        }

        public a a(String str) {
            this.f309c = true;
            this.f302a = str;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public String m252b() {
            return this.f305b;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m258d() {
            return this.f311d;
        }

        public a b(String str) {
            this.f311d = true;
            this.f305b = str;
            return this;
        }

        /* renamed from: c  reason: collision with other method in class */
        public String m255c() {
            return this.f308c;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m260e() {
            return this.f313e;
        }

        public a c(String str) {
            this.f313e = true;
            this.f308c = str;
            return this;
        }

        /* renamed from: d  reason: collision with other method in class */
        public String m257d() {
            return this.f310d;
        }

        /* renamed from: f  reason: collision with other method in class */
        public boolean m262f() {
            return this.f314f;
        }

        public a d(String str) {
            this.f314f = true;
            this.f310d = str;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public a m248a() {
            this.f314f = false;
            this.f310d = "";
            return this;
        }

        /* renamed from: e  reason: collision with other method in class */
        public String m259e() {
            return this.f312e;
        }

        public boolean g() {
            return this.g;
        }

        public a e(String str) {
            this.g = true;
            this.f312e = str;
            return this;
        }

        public boolean h() {
            return this.h;
        }

        public int d() {
            return this.b;
        }

        public a b(int i) {
            this.h = true;
            this.b = i;
            return this;
        }

        public int e() {
            return this.c;
        }

        public boolean i() {
            return this.i;
        }

        public a c(int i) {
            this.i = true;
            this.c = i;
            return this;
        }

        public int f() {
            return this.d;
        }

        public boolean j() {
            return this.j;
        }

        public a d(int i) {
            this.j = true;
            this.d = i;
            return this;
        }

        /* renamed from: f  reason: collision with other method in class */
        public String m261f() {
            return this.f;
        }

        public boolean k() {
            return this.k;
        }

        public a f(String str) {
            this.k = true;
            this.f = str;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public long m251b() {
            return this.f304b;
        }

        public boolean l() {
            return this.l;
        }

        public a b(long j) {
            this.l = true;
            this.f304b = j;
            return this;
        }

        /* renamed from: c  reason: collision with other method in class */
        public long m254c() {
            return this.f307c;
        }

        public boolean m() {
            return this.m;
        }

        public a c(long j) {
            this.m = true;
            this.f307c = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m250a()) {
                cVar.m164a(1, c());
            }
            if (m253b()) {
                cVar.m178b(2, m247a());
            }
            if (m256c()) {
                cVar.m168a(3, m249a());
            }
            if (m258d()) {
                cVar.m168a(4, m252b());
            }
            if (m260e()) {
                cVar.m168a(5, m255c());
            }
            if (m262f()) {
                cVar.m168a(6, m257d());
            }
            if (g()) {
                cVar.m168a(7, m259e());
            }
            if (h()) {
                cVar.m164a(8, d());
            }
            if (i()) {
                cVar.m164a(9, e());
            }
            if (j()) {
                cVar.m164a(10, f());
            }
            if (k()) {
                cVar.m168a(11, m261f());
            }
            if (l()) {
                cVar.m178b(12, m251b());
            }
            if (m()) {
                cVar.m178b(13, m254c());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m250a() ? 0 + com.xiaomi.push.c.a(1, c()) : 0;
            if (m253b()) {
                a += com.xiaomi.push.c.b(2, m247a());
            }
            if (m256c()) {
                a += com.xiaomi.push.c.a(3, m249a());
            }
            if (m258d()) {
                a += com.xiaomi.push.c.a(4, m252b());
            }
            if (m260e()) {
                a += com.xiaomi.push.c.a(5, m255c());
            }
            if (m262f()) {
                a += com.xiaomi.push.c.a(6, m257d());
            }
            if (g()) {
                a += com.xiaomi.push.c.a(7, m259e());
            }
            if (h()) {
                a += com.xiaomi.push.c.a(8, d());
            }
            if (i()) {
                a += com.xiaomi.push.c.a(9, e());
            }
            if (j()) {
                a += com.xiaomi.push.c.a(10, f());
            }
            if (k()) {
                a += com.xiaomi.push.c.a(11, m261f());
            }
            if (l()) {
                a += com.xiaomi.push.c.b(12, m251b());
            }
            if (m()) {
                a += com.xiaomi.push.c.b(13, m254c());
            }
            this.e = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public a a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                switch (m128a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.m137b());
                        break;
                    case 16:
                        a(bVar.m138b());
                        break;
                    case 26:
                        a(bVar.m131a());
                        break;
                    case 34:
                        b(bVar.m131a());
                        break;
                    case 42:
                        c(bVar.m131a());
                        break;
                    case 50:
                        d(bVar.m131a());
                        break;
                    case 58:
                        e(bVar.m131a());
                        break;
                    case 64:
                        b(bVar.m137b());
                        break;
                    case 72:
                        c(bVar.m137b());
                        break;
                    case 80:
                        d(bVar.m137b());
                        break;
                    case 90:
                        f(bVar.m131a());
                        break;
                    case 96:
                        b(bVar.m138b());
                        break;
                    case 104:
                        c(bVar.m138b());
                        break;
                    default:
                        if (a(bVar, m128a)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class e extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f333a;

        /* renamed from: b  reason: collision with other field name */
        private boolean f336b;

        /* renamed from: c  reason: collision with other field name */
        private boolean f338c;

        /* renamed from: d  reason: collision with other field name */
        private boolean f340d;

        /* renamed from: e  reason: collision with other field name */
        private boolean f342e;

        /* renamed from: f  reason: collision with other field name */
        private boolean f343f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private boolean l;
        private boolean m;
        private int a = 0;

        /* renamed from: a  reason: collision with other field name */
        private String f332a = "";

        /* renamed from: b  reason: collision with other field name */
        private String f335b = "";

        /* renamed from: c  reason: collision with other field name */
        private String f337c = "";
        private int b = 0;

        /* renamed from: d  reason: collision with other field name */
        private String f339d = "";

        /* renamed from: e  reason: collision with other field name */
        private String f341e = "";
        private String f = "";

        /* renamed from: a  reason: collision with other field name */
        private b f331a = null;
        private int c = 0;

        /* renamed from: a  reason: collision with other field name */
        private com.xiaomi.push.a f330a = com.xiaomi.push.a.a;

        /* renamed from: b  reason: collision with other field name */
        private com.xiaomi.push.a f334b = com.xiaomi.push.a.a;
        private int d = 0;
        private int e = -1;

        public int c() {
            return this.a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m284a() {
            return this.f333a;
        }

        public e a(int i) {
            this.f333a = true;
            this.a = i;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public String m283a() {
            return this.f332a;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m287b() {
            return this.f336b;
        }

        public e a(String str) {
            this.f336b = true;
            this.f332a = str;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public String m286b() {
            return this.f335b;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m289c() {
            return this.f338c;
        }

        public e b(String str) {
            this.f338c = true;
            this.f335b = str;
            return this;
        }

        /* renamed from: c  reason: collision with other method in class */
        public String m288c() {
            return this.f337c;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m291d() {
            return this.f340d;
        }

        public e c(String str) {
            this.f340d = true;
            this.f337c = str;
            return this;
        }

        public int d() {
            return this.b;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m293e() {
            return this.f342e;
        }

        public e b(int i) {
            this.f342e = true;
            this.b = i;
            return this;
        }

        /* renamed from: d  reason: collision with other method in class */
        public String m290d() {
            return this.f339d;
        }

        /* renamed from: f  reason: collision with other method in class */
        public boolean m295f() {
            return this.f343f;
        }

        public e d(String str) {
            this.f343f = true;
            this.f339d = str;
            return this;
        }

        /* renamed from: e  reason: collision with other method in class */
        public String m292e() {
            return this.f341e;
        }

        public boolean g() {
            return this.g;
        }

        public e e(String str) {
            this.g = true;
            this.f341e = str;
            return this;
        }

        /* renamed from: f  reason: collision with other method in class */
        public String m294f() {
            return this.f;
        }

        public boolean h() {
            return this.h;
        }

        public e f(String str) {
            this.h = true;
            this.f = str;
            return this;
        }

        public boolean i() {
            return this.i;
        }

        /* renamed from: a  reason: collision with other method in class */
        public b m282a() {
            return this.f331a;
        }

        public e a(b bVar) {
            Objects.requireNonNull(bVar);
            this.i = true;
            this.f331a = bVar;
            return this;
        }

        public int e() {
            return this.c;
        }

        public boolean j() {
            return this.j;
        }

        public e c(int i) {
            this.j = true;
            this.c = i;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public com.xiaomi.push.a m281a() {
            return this.f330a;
        }

        public boolean k() {
            return this.k;
        }

        public e a(com.xiaomi.push.a aVar) {
            this.k = true;
            this.f330a = aVar;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public com.xiaomi.push.a m285b() {
            return this.f334b;
        }

        public boolean l() {
            return this.l;
        }

        public e b(com.xiaomi.push.a aVar) {
            this.l = true;
            this.f334b = aVar;
            return this;
        }

        public int f() {
            return this.d;
        }

        public boolean m() {
            return this.m;
        }

        public e d(int i) {
            this.m = true;
            this.d = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m284a()) {
                cVar.m177b(1, c());
            }
            if (m287b()) {
                cVar.m168a(2, m283a());
            }
            if (m289c()) {
                cVar.m168a(3, m286b());
            }
            if (m291d()) {
                cVar.m168a(4, m288c());
            }
            if (m293e()) {
                cVar.m164a(5, d());
            }
            if (m295f()) {
                cVar.m168a(6, m290d());
            }
            if (g()) {
                cVar.m168a(7, m292e());
            }
            if (h()) {
                cVar.m168a(8, m294f());
            }
            if (i()) {
                cVar.m167a(9, (com.xiaomi.push.e) m282a());
            }
            if (j()) {
                cVar.m164a(10, e());
            }
            if (k()) {
                cVar.m166a(11, m281a());
            }
            if (l()) {
                cVar.m166a(12, m285b());
            }
            if (m()) {
                cVar.m164a(13, f());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int b = m284a() ? 0 + com.xiaomi.push.c.b(1, c()) : 0;
            if (m287b()) {
                b += com.xiaomi.push.c.a(2, m283a());
            }
            if (m289c()) {
                b += com.xiaomi.push.c.a(3, m286b());
            }
            if (m291d()) {
                b += com.xiaomi.push.c.a(4, m288c());
            }
            if (m293e()) {
                b += com.xiaomi.push.c.a(5, d());
            }
            if (m295f()) {
                b += com.xiaomi.push.c.a(6, m290d());
            }
            if (g()) {
                b += com.xiaomi.push.c.a(7, m292e());
            }
            if (h()) {
                b += com.xiaomi.push.c.a(8, m294f());
            }
            if (i()) {
                b += com.xiaomi.push.c.a(9, (com.xiaomi.push.e) m282a());
            }
            if (j()) {
                b += com.xiaomi.push.c.a(10, e());
            }
            if (k()) {
                b += com.xiaomi.push.c.a(11, m281a());
            }
            if (l()) {
                b += com.xiaomi.push.c.a(12, m285b());
            }
            if (m()) {
                b += com.xiaomi.push.c.a(13, f());
            }
            this.e = b;
            return b;
        }

        @Override // com.xiaomi.push.e
        public e a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                switch (m128a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.c());
                        break;
                    case 18:
                        a(bVar.m131a());
                        break;
                    case 26:
                        b(bVar.m131a());
                        break;
                    case 34:
                        c(bVar.m131a());
                        break;
                    case 40:
                        b(bVar.m137b());
                        break;
                    case 50:
                        d(bVar.m131a());
                        break;
                    case 58:
                        e(bVar.m131a());
                        break;
                    case 66:
                        f(bVar.m131a());
                        break;
                    case 74:
                        b bVar2 = new b();
                        bVar.a(bVar2);
                        a(bVar2);
                        break;
                    case 80:
                        c(bVar.m137b());
                        break;
                    case 90:
                        a(bVar.m130a());
                        break;
                    case 98:
                        b(bVar.m130a());
                        break;
                    case 104:
                        d(bVar.m137b());
                        break;
                    default:
                        if (a(bVar, m128a)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class f extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f346a;

        /* renamed from: b  reason: collision with other field name */
        private boolean f347b;
        private boolean c;

        /* renamed from: a  reason: collision with other field name */
        private String f345a = "";
        private String b = "";

        /* renamed from: a  reason: collision with other field name */
        private b f344a = null;
        private int a = -1;

        /* renamed from: a  reason: collision with other method in class */
        public String m297a() {
            return this.f345a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m298a() {
            return this.f346a;
        }

        public f a(String str) {
            this.f346a = true;
            this.f345a = str;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public String m299b() {
            return this.b;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m300b() {
            return this.f347b;
        }

        public f b(String str) {
            this.f347b = true;
            this.b = str;
            return this;
        }

        public boolean c() {
            return this.c;
        }

        /* renamed from: a  reason: collision with other method in class */
        public b m296a() {
            return this.f344a;
        }

        public f a(b bVar) {
            Objects.requireNonNull(bVar);
            this.c = true;
            this.f344a = bVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m298a()) {
                cVar.m168a(1, m297a());
            }
            if (m300b()) {
                cVar.m168a(2, m299b());
            }
            if (c()) {
                cVar.m167a(3, (com.xiaomi.push.e) m296a());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m298a() ? 0 + com.xiaomi.push.c.a(1, m297a()) : 0;
            if (m300b()) {
                a += com.xiaomi.push.c.a(2, m299b());
            }
            if (c()) {
                a += com.xiaomi.push.c.a(3, (com.xiaomi.push.e) m296a());
            }
            this.a = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public f a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 10) {
                    a(bVar.m131a());
                } else if (m128a == 18) {
                    b(bVar.m131a());
                } else if (m128a != 26) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                }
            }
        }

        public static f a(byte[] bArr) {
            return (f) new f().a(bArr);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class h extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f353a;

        /* renamed from: b  reason: collision with other field name */
        private boolean f354b;
        private int a = 0;

        /* renamed from: a  reason: collision with other field name */
        private String f352a = "";
        private int b = -1;

        public int c() {
            return this.a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m307a() {
            return this.f353a;
        }

        public h a(int i) {
            this.f353a = true;
            this.a = i;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public String m306a() {
            return this.f352a;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m308b() {
            return this.f354b;
        }

        public h a(String str) {
            this.f354b = true;
            this.f352a = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m307a()) {
                cVar.m164a(1, c());
            }
            if (m308b()) {
                cVar.m168a(2, m306a());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.b < 0) {
                b();
            }
            return this.b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m307a() ? 0 + com.xiaomi.push.c.a(1, c()) : 0;
            if (m308b()) {
                a += com.xiaomi.push.c.a(2, m306a());
            }
            this.b = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public h a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 8) {
                    a(bVar.m137b());
                } else if (m128a != 18) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    a(bVar.m131a());
                }
            }
        }

        public static h a(byte[] bArr) {
            return (h) new h().a(bArr);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class c extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f320a;

        /* renamed from: b  reason: collision with other field name */
        private boolean f321b;

        /* renamed from: c  reason: collision with other field name */
        private boolean f322c;

        /* renamed from: d  reason: collision with other field name */
        private boolean f323d;

        /* renamed from: e  reason: collision with other field name */
        private boolean f324e;

        /* renamed from: f  reason: collision with other field name */
        private boolean f325f;

        /* renamed from: a  reason: collision with other field name */
        private String f319a = "";
        private String b = "";
        private String c = "";
        private String d = "";
        private String e = "";
        private String f = "";
        private int a = -1;

        /* renamed from: a  reason: collision with other method in class */
        public String m268a() {
            return this.f319a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m269a() {
            return this.f320a;
        }

        public c a(String str) {
            this.f320a = true;
            this.f319a = str;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public String m270b() {
            return this.b;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m271b() {
            return this.f321b;
        }

        public c b(String str) {
            this.f321b = true;
            this.b = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m272c() {
            return this.f322c;
        }

        public c c(String str) {
            this.f322c = true;
            this.c = str;
            return this;
        }

        public String d() {
            return this.d;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m273d() {
            return this.f323d;
        }

        public c d(String str) {
            this.f323d = true;
            this.d = str;
            return this;
        }

        public String e() {
            return this.e;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m274e() {
            return this.f324e;
        }

        public c e(String str) {
            this.f324e = true;
            this.e = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* renamed from: f  reason: collision with other method in class */
        public boolean m275f() {
            return this.f325f;
        }

        public c f(String str) {
            this.f325f = true;
            this.f = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m269a()) {
                cVar.m168a(1, m268a());
            }
            if (m271b()) {
                cVar.m168a(2, m270b());
            }
            if (m272c()) {
                cVar.m168a(3, c());
            }
            if (m273d()) {
                cVar.m168a(4, d());
            }
            if (m274e()) {
                cVar.m168a(5, e());
            }
            if (m275f()) {
                cVar.m168a(6, f());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m269a() ? 0 + com.xiaomi.push.c.a(1, m268a()) : 0;
            if (m271b()) {
                a += com.xiaomi.push.c.a(2, m270b());
            }
            if (m272c()) {
                a += com.xiaomi.push.c.a(3, c());
            }
            if (m273d()) {
                a += com.xiaomi.push.c.a(4, d());
            }
            if (m274e()) {
                a += com.xiaomi.push.c.a(5, e());
            }
            if (m275f()) {
                a += com.xiaomi.push.c.a(6, f());
            }
            this.a = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public c a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 10) {
                    a(bVar.m131a());
                } else if (m128a == 18) {
                    b(bVar.m131a());
                } else if (m128a == 26) {
                    c(bVar.m131a());
                } else if (m128a == 34) {
                    d(bVar.m131a());
                } else if (m128a == 42) {
                    e(bVar.m131a());
                } else if (m128a != 50) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    f(bVar.m131a());
                }
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class d extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f327a;

        /* renamed from: c  reason: collision with other field name */
        private boolean f329c;
        private boolean d;
        private boolean e;

        /* renamed from: b  reason: collision with other field name */
        private boolean f328b = false;

        /* renamed from: a  reason: collision with other field name */
        private String f326a = "";
        private String b = "";
        private String c = "";
        private int a = -1;

        /* renamed from: a  reason: collision with other method in class */
        public boolean m277a() {
            return this.f328b;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m279b() {
            return this.f327a;
        }

        public d a(boolean z) {
            this.f327a = true;
            this.f328b = z;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public String m276a() {
            return this.f326a;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m280c() {
            return this.f329c;
        }

        public d a(String str) {
            this.f329c = true;
            this.f326a = str;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public String m278b() {
            return this.b;
        }

        public boolean d() {
            return this.d;
        }

        public d b(String str) {
            this.d = true;
            this.b = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        public boolean e() {
            return this.e;
        }

        public d c(String str) {
            this.e = true;
            this.c = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m279b()) {
                cVar.m169a(1, m277a());
            }
            if (m280c()) {
                cVar.m168a(2, m276a());
            }
            if (d()) {
                cVar.m168a(3, m278b());
            }
            if (e()) {
                cVar.m168a(4, c());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m279b() ? 0 + com.xiaomi.push.c.a(1, m277a()) : 0;
            if (m280c()) {
                a += com.xiaomi.push.c.a(2, m276a());
            }
            if (d()) {
                a += com.xiaomi.push.c.a(3, m278b());
            }
            if (e()) {
                a += com.xiaomi.push.c.a(4, c());
            }
            this.a = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public d a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 8) {
                    a(bVar.m134a());
                } else if (m128a == 18) {
                    a(bVar.m131a());
                } else if (m128a == 26) {
                    b(bVar.m131a());
                } else if (m128a != 34) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    c(bVar.m131a());
                }
            }
        }

        public static d a(byte[] bArr) {
            return (d) new d().a(bArr);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class j extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f359a;
        private boolean b;

        /* renamed from: a  reason: collision with other field name */
        private com.xiaomi.push.a f357a = com.xiaomi.push.a.a;

        /* renamed from: a  reason: collision with other field name */
        private b f358a = null;
        private int a = -1;

        /* renamed from: a  reason: collision with other method in class */
        public com.xiaomi.push.a m311a() {
            return this.f357a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m313a() {
            return this.f359a;
        }

        public j a(com.xiaomi.push.a aVar) {
            this.f359a = true;
            this.f357a = aVar;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m314b() {
            return this.b;
        }

        /* renamed from: a  reason: collision with other method in class */
        public b m312a() {
            return this.f358a;
        }

        public j a(b bVar) {
            Objects.requireNonNull(bVar);
            this.b = true;
            this.f358a = bVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m313a()) {
                cVar.m166a(1, m311a());
            }
            if (m314b()) {
                cVar.m167a(2, (com.xiaomi.push.e) m312a());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m313a() ? 0 + com.xiaomi.push.c.a(1, m311a()) : 0;
            if (m314b()) {
                a += com.xiaomi.push.c.a(2, (com.xiaomi.push.e) m312a());
            }
            this.a = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public j a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 10) {
                    a(bVar.m130a());
                } else if (m128a != 18) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                }
            }
        }

        public static j a(byte[] bArr) {
            return (j) new j().a(bArr);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class g extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f349a;

        /* renamed from: b  reason: collision with other field name */
        private boolean f350b;

        /* renamed from: c  reason: collision with other field name */
        private boolean f351c;

        /* renamed from: a  reason: collision with other field name */
        private String f348a = "";
        private String b = "";
        private String c = "";
        private int a = -1;

        /* renamed from: a  reason: collision with other method in class */
        public String m301a() {
            return this.f348a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m302a() {
            return this.f349a;
        }

        public g a(String str) {
            this.f349a = true;
            this.f348a = str;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public String m303b() {
            return this.b;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m304b() {
            return this.f350b;
        }

        public g b(String str) {
            this.f350b = true;
            this.b = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m305c() {
            return this.f351c;
        }

        public g c(String str) {
            this.f351c = true;
            this.c = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m302a()) {
                cVar.m168a(1, m301a());
            }
            if (m304b()) {
                cVar.m168a(2, m303b());
            }
            if (m305c()) {
                cVar.m168a(3, c());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m302a() ? 0 + com.xiaomi.push.c.a(1, m301a()) : 0;
            if (m304b()) {
                a += com.xiaomi.push.c.a(2, m303b());
            }
            if (m305c()) {
                a += com.xiaomi.push.c.a(3, c());
            }
            this.a = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public g a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 10) {
                    a(bVar.m131a());
                } else if (m128a == 18) {
                    b(bVar.m131a());
                } else if (m128a != 26) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    c(bVar.m131a());
                }
            }
        }

        public static g a(byte[] bArr) {
            return (g) new g().a(bArr);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class k extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f362a;

        /* renamed from: b  reason: collision with other field name */
        private boolean f365b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean g;

        /* renamed from: a  reason: collision with other field name */
        private String f361a = "";

        /* renamed from: b  reason: collision with other field name */
        private String f364b = "";

        /* renamed from: a  reason: collision with other field name */
        private long f360a = 0;

        /* renamed from: b  reason: collision with other field name */
        private long f363b = 0;
        private boolean f = false;
        private int a = 0;
        private int b = -1;

        /* renamed from: a  reason: collision with other method in class */
        public String m316a() {
            return this.f361a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m317a() {
            return this.f362a;
        }

        public k a(String str) {
            this.f362a = true;
            this.f361a = str;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public String m319b() {
            return this.f364b;
        }

        /* renamed from: b  reason: collision with other method in class */
        public boolean m320b() {
            return this.f365b;
        }

        public k b(String str) {
            this.f365b = true;
            this.f364b = str;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public long m315a() {
            return this.f360a;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m321c() {
            return this.c;
        }

        public k a(long j) {
            this.c = true;
            this.f360a = j;
            return this;
        }

        /* renamed from: b  reason: collision with other method in class */
        public long m318b() {
            return this.f363b;
        }

        public boolean d() {
            return this.d;
        }

        public k b(long j) {
            this.d = true;
            this.f363b = j;
            return this;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        public k a(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        public int c() {
            return this.a;
        }

        public boolean g() {
            return this.g;
        }

        public k a(int i) {
            this.g = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m317a()) {
                cVar.m168a(1, m316a());
            }
            if (m320b()) {
                cVar.m168a(2, m319b());
            }
            if (m321c()) {
                cVar.m165a(3, m315a());
            }
            if (d()) {
                cVar.m165a(4, m318b());
            }
            if (f()) {
                cVar.m169a(5, e());
            }
            if (g()) {
                cVar.m164a(6, c());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.b < 0) {
                b();
            }
            return this.b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m317a() ? 0 + com.xiaomi.push.c.a(1, m316a()) : 0;
            if (m320b()) {
                a += com.xiaomi.push.c.a(2, m319b());
            }
            if (m321c()) {
                a += com.xiaomi.push.c.a(3, m315a());
            }
            if (d()) {
                a += com.xiaomi.push.c.a(4, m318b());
            }
            if (f()) {
                a += com.xiaomi.push.c.a(5, e());
            }
            if (g()) {
                a += com.xiaomi.push.c.a(6, c());
            }
            this.b = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public k a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a == 10) {
                    a(bVar.m131a());
                } else if (m128a == 18) {
                    b(bVar.m131a());
                } else if (m128a == 24) {
                    a(bVar.m129a());
                } else if (m128a == 32) {
                    b(bVar.m129a());
                } else if (m128a == 40) {
                    a(bVar.m134a());
                } else if (m128a != 48) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    a(bVar.m137b());
                }
            }
        }

        public static k a(byte[] bArr) {
            return (k) new k().a(bArr);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class i extends com.xiaomi.push.e {

        /* renamed from: a  reason: collision with other field name */
        private boolean f356a;

        /* renamed from: a  reason: collision with other field name */
        private com.xiaomi.push.a f355a = com.xiaomi.push.a.a;
        private int a = -1;

        /* renamed from: a  reason: collision with other method in class */
        public com.xiaomi.push.a m309a() {
            return this.f355a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m310a() {
            return this.f356a;
        }

        public i a(com.xiaomi.push.a aVar) {
            this.f356a = true;
            this.f355a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) {
            if (m310a()) {
                cVar.m166a(1, m309a());
            }
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int a = m310a() ? 0 + com.xiaomi.push.c.a(1, m309a()) : 0;
            this.a = a;
            return a;
        }

        @Override // com.xiaomi.push.e
        public i a(com.xiaomi.push.b bVar) {
            while (true) {
                int m128a = bVar.m128a();
                if (m128a == 0) {
                    return this;
                }
                if (m128a != 10) {
                    if (!a(bVar, m128a)) {
                        return this;
                    }
                } else {
                    a(bVar.m130a());
                }
            }
        }

        public static i a(byte[] bArr) {
            return (i) new i().a(bArr);
        }
    }
}