package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class gw implements hr<gw, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public int f617a;

    /* renamed from: a  reason: collision with other field name */
    public long f618a;

    /* renamed from: a  reason: collision with other field name */
    public gv f619a;

    /* renamed from: a  reason: collision with other field name */
    public hj f620a;

    /* renamed from: a  reason: collision with other field name */
    public String f621a;

    /* renamed from: a  reason: collision with other field name */
    public Map<String, String> f623a;

    /* renamed from: a  reason: collision with other field name */
    public short f624a;

    /* renamed from: b  reason: collision with other field name */
    public String f626b;

    /* renamed from: b  reason: collision with other field name */
    public short f627b;

    /* renamed from: c  reason: collision with other field name */
    public String f628c;

    /* renamed from: d  reason: collision with other field name */
    public String f629d;

    /* renamed from: e  reason: collision with other field name */
    public String f630e;

    /* renamed from: f  reason: collision with other field name */
    public String f631f;

    /* renamed from: g  reason: collision with other field name */
    public String f632g;

    /* renamed from: h  reason: collision with other field name */
    public String f633h;

    /* renamed from: i  reason: collision with other field name */
    public String f634i;

    /* renamed from: j  reason: collision with other field name */
    public String f635j;

    /* renamed from: k  reason: collision with other field name */
    public String f636k;

    /* renamed from: l  reason: collision with other field name */
    public String f637l;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f616a = new ig("XmPushActionAckMessage");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 12, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 2, 11);
    private static final hy l = new hy("", (byte) 11, 12);
    private static final hy m = new hy("", (byte) 11, 13);
    private static final hy n = new hy("", (byte) 11, 14);
    private static final hy o = new hy("", (byte) 6, 15);
    private static final hy p = new hy("", (byte) 6, 16);
    private static final hy q = new hy("", (byte) 11, 20);
    private static final hy r = new hy("", (byte) 11, 21);
    private static final hy s = new hy("", (byte) 8, 22);
    private static final hy t = new hy("", (byte) 13, 23);

    /* renamed from: a  reason: collision with other field name */
    private BitSet f622a = new BitSet(5);

    /* renamed from: a  reason: collision with other field name */
    public boolean f625a = false;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m473a() {
        return this.f621a != null;
    }

    public boolean b() {
        return this.f619a != null;
    }

    public gw a(String str) {
        this.f626b = str;
        return this;
    }

    public boolean c() {
        return this.f626b != null;
    }

    public gw b(String str) {
        this.f628c = str;
        return this;
    }

    public boolean d() {
        return this.f628c != null;
    }

    public gw a(long j2) {
        this.f618a = j2;
        a(true);
        return this;
    }

    public boolean e() {
        return this.f622a.get(0);
    }

    public void a(boolean z) {
        this.f622a.set(0, z);
    }

    public gw c(String str) {
        this.f629d = str;
        return this;
    }

    public boolean f() {
        return this.f629d != null;
    }

    public gw d(String str) {
        this.f630e = str;
        return this;
    }

    public boolean g() {
        return this.f630e != null;
    }

    public boolean h() {
        return this.f620a != null;
    }

    public boolean i() {
        return this.f631f != null;
    }

    public boolean j() {
        return this.f632g != null;
    }

    public boolean k() {
        return this.f622a.get(1);
    }

    public void b(boolean z) {
        this.f622a.set(1, z);
    }

    public boolean l() {
        return this.f633h != null;
    }

    public boolean m() {
        return this.f634i != null;
    }

    public boolean n() {
        return this.f635j != null;
    }

    public gw a(short s2) {
        this.f624a = s2;
        c(true);
        return this;
    }

    public boolean o() {
        return this.f622a.get(2);
    }

    public void c(boolean z) {
        this.f622a.set(2, z);
    }

    public boolean p() {
        return this.f622a.get(3);
    }

    public void d(boolean z) {
        this.f622a.set(3, z);
    }

    public boolean q() {
        return this.f636k != null;
    }

    public boolean r() {
        return this.f637l != null;
    }

    public boolean s() {
        return this.f622a.get(4);
    }

    public void e(boolean z) {
        this.f622a.set(4, z);
    }

    public boolean t() {
        return this.f623a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gw)) {
            return m474a((gw) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m474a(gw gwVar) {
        if (gwVar == null) {
            return false;
        }
        boolean m473a = m473a();
        boolean m473a2 = gwVar.m473a();
        if ((m473a || m473a2) && !(m473a && m473a2 && this.f621a.equals(gwVar.f621a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = gwVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f619a.m472a(gwVar.f619a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = gwVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f626b.equals(gwVar.f626b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = gwVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f628c.equals(gwVar.f628c))) || this.f618a != gwVar.f618a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gwVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f629d.equals(gwVar.f629d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gwVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f630e.equals(gwVar.f630e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gwVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f620a.m536a(gwVar.f620a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gwVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f631f.equals(gwVar.f631f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gwVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f632g.equals(gwVar.f632g))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = gwVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f625a == gwVar.f625a)) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = gwVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f633h.equals(gwVar.f633h))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = gwVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f634i.equals(gwVar.f634i))) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = gwVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f635j.equals(gwVar.f635j))) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = gwVar.o();
        if ((o2 || o3) && !(o2 && o3 && this.f624a == gwVar.f624a)) {
            return false;
        }
        boolean p2 = p();
        boolean p3 = gwVar.p();
        if ((p2 || p3) && !(p2 && p3 && this.f627b == gwVar.f627b)) {
            return false;
        }
        boolean q2 = q();
        boolean q3 = gwVar.q();
        if ((q2 || q3) && !(q2 && q3 && this.f636k.equals(gwVar.f636k))) {
            return false;
        }
        boolean r2 = r();
        boolean r3 = gwVar.r();
        if ((r2 || r3) && !(r2 && r3 && this.f637l.equals(gwVar.f637l))) {
            return false;
        }
        boolean s2 = s();
        boolean s3 = gwVar.s();
        if ((s2 || s3) && !(s2 && s3 && this.f617a == gwVar.f617a)) {
            return false;
        }
        boolean t2 = t();
        boolean t3 = gwVar.t();
        if (t2 || t3) {
            return t2 && t3 && this.f623a.equals(gwVar.f623a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gw gwVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        int a11;
        int a12;
        int a13;
        int a14;
        int a15;
        int a16;
        int a17;
        int a18;
        int a19;
        int a20;
        int a21;
        if (!getClass().equals(gwVar.getClass())) {
            return getClass().getName().compareTo(gwVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m473a()).compareTo(Boolean.valueOf(gwVar.m473a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m473a() || (a21 = hs.a(this.f621a, gwVar.f621a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gwVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a20 = hs.a(this.f619a, gwVar.f619a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gwVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a19 = hs.a(this.f626b, gwVar.f626b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gwVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a18 = hs.a(this.f628c, gwVar.f628c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gwVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a17 = hs.a(this.f618a, gwVar.f618a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gwVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a16 = hs.a(this.f629d, gwVar.f629d)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gwVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a15 = hs.a(this.f630e, gwVar.f630e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gwVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a14 = hs.a(this.f620a, gwVar.f620a)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gwVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a13 = hs.a(this.f631f, gwVar.f631f)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gwVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a12 = hs.a(this.f632g, gwVar.f632g)) == 0) {
                                                int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gwVar.k()));
                                                if (compareTo11 != 0) {
                                                    return compareTo11;
                                                }
                                                if (!k() || (a11 = hs.a(this.f625a, gwVar.f625a)) == 0) {
                                                    int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(gwVar.l()));
                                                    if (compareTo12 != 0) {
                                                        return compareTo12;
                                                    }
                                                    if (!l() || (a10 = hs.a(this.f633h, gwVar.f633h)) == 0) {
                                                        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(gwVar.m()));
                                                        if (compareTo13 != 0) {
                                                            return compareTo13;
                                                        }
                                                        if (!m() || (a9 = hs.a(this.f634i, gwVar.f634i)) == 0) {
                                                            int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(gwVar.n()));
                                                            if (compareTo14 != 0) {
                                                                return compareTo14;
                                                            }
                                                            if (!n() || (a8 = hs.a(this.f635j, gwVar.f635j)) == 0) {
                                                                int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(gwVar.o()));
                                                                if (compareTo15 != 0) {
                                                                    return compareTo15;
                                                                }
                                                                if (!o() || (a7 = hs.a(this.f624a, gwVar.f624a)) == 0) {
                                                                    int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(gwVar.p()));
                                                                    if (compareTo16 != 0) {
                                                                        return compareTo16;
                                                                    }
                                                                    if (!p() || (a6 = hs.a(this.f627b, gwVar.f627b)) == 0) {
                                                                        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(gwVar.q()));
                                                                        if (compareTo17 != 0) {
                                                                            return compareTo17;
                                                                        }
                                                                        if (!q() || (a5 = hs.a(this.f636k, gwVar.f636k)) == 0) {
                                                                            int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(gwVar.r()));
                                                                            if (compareTo18 != 0) {
                                                                                return compareTo18;
                                                                            }
                                                                            if (!r() || (a4 = hs.a(this.f637l, gwVar.f637l)) == 0) {
                                                                                int compareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(gwVar.s()));
                                                                                if (compareTo19 != 0) {
                                                                                    return compareTo19;
                                                                                }
                                                                                if (!s() || (a3 = hs.a(this.f617a, gwVar.f617a)) == 0) {
                                                                                    int compareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(gwVar.t()));
                                                                                    if (compareTo20 != 0) {
                                                                                        return compareTo20;
                                                                                    }
                                                                                    if (!t() || (a2 = hs.a(this.f623a, gwVar.f623a)) == 0) {
                                                                                        return 0;
                                                                                    }
                                                                                    return a2;
                                                                                }
                                                                                return a3;
                                                                            }
                                                                            return a4;
                                                                        }
                                                                        return a5;
                                                                    }
                                                                    return a6;
                                                                }
                                                                return a7;
                                                            }
                                                            return a8;
                                                        }
                                                        return a9;
                                                    }
                                                    return a10;
                                                }
                                                return a11;
                                            }
                                            return a12;
                                        }
                                        return a13;
                                    }
                                    return a14;
                                }
                                return a15;
                            }
                            return a16;
                        }
                        return a17;
                    }
                    return a18;
                }
                return a19;
            }
            return a20;
        }
        return a21;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                switch (mo568a.f862a) {
                    case 1:
                        if (mo568a.a == 11) {
                            this.f621a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f619a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f626b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f628c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 10) {
                            this.f618a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 11) {
                            this.f629d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f630e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 12) {
                            hj hjVar = new hj();
                            this.f620a = hjVar;
                            hjVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 11) {
                            this.f631f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 11) {
                            this.f632g = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                        if (mo568a.a == 2) {
                            this.f625a = ibVar.mo578a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 12:
                        if (mo568a.a == 11) {
                            this.f633h = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 13:
                        if (mo568a.a == 11) {
                            this.f634i = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 14:
                        if (mo568a.a == 11) {
                            this.f635j = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 15:
                        if (mo568a.a == 6) {
                            this.f624a = ibVar.mo575a();
                            c(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 16:
                        if (mo568a.a == 6) {
                            this.f627b = ibVar.mo575a();
                            d(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 17:
                    case 18:
                    case 19:
                    default:
                        ie.a(ibVar, mo568a.a);
                        break;
                    case 20:
                        if (mo568a.a == 11) {
                            this.f636k = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 21:
                        if (mo568a.a == 11) {
                            this.f637l = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 22:
                        if (mo568a.a == 8) {
                            this.f617a = ibVar.mo566a();
                            e(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 23:
                        if (mo568a.a == 13) {
                            ia mo570a = ibVar.mo570a();
                            this.f623a = new HashMap(mo570a.f866a * 2);
                            for (int i2 = 0; i2 < mo570a.f866a; i2++) {
                                this.f623a.put(ibVar.mo573a(), ibVar.mo573a());
                            }
                            ibVar.h();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                }
                ibVar.g();
            } else {
                ibVar.f();
                if (!e()) {
                    throw new ic("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
                }
                a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f616a);
        if (this.f621a != null && m473a()) {
            ibVar.a(a);
            ibVar.a(this.f621a);
            ibVar.b();
        }
        if (this.f619a != null && b()) {
            ibVar.a(b);
            this.f619a.b(ibVar);
            ibVar.b();
        }
        if (this.f626b != null) {
            ibVar.a(c);
            ibVar.a(this.f626b);
            ibVar.b();
        }
        if (this.f628c != null) {
            ibVar.a(d);
            ibVar.a(this.f628c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f618a);
        ibVar.b();
        if (this.f629d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f629d);
            ibVar.b();
        }
        if (this.f630e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f630e);
            ibVar.b();
        }
        if (this.f620a != null && h()) {
            ibVar.a(h);
            this.f620a.b(ibVar);
            ibVar.b();
        }
        if (this.f631f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f631f);
            ibVar.b();
        }
        if (this.f632g != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f632g);
            ibVar.b();
        }
        if (k()) {
            ibVar.a(k);
            ibVar.a(this.f625a);
            ibVar.b();
        }
        if (this.f633h != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f633h);
            ibVar.b();
        }
        if (this.f634i != null && m()) {
            ibVar.a(m);
            ibVar.a(this.f634i);
            ibVar.b();
        }
        if (this.f635j != null && n()) {
            ibVar.a(n);
            ibVar.a(this.f635j);
            ibVar.b();
        }
        if (o()) {
            ibVar.a(o);
            ibVar.a(this.f624a);
            ibVar.b();
        }
        if (p()) {
            ibVar.a(p);
            ibVar.a(this.f627b);
            ibVar.b();
        }
        if (this.f636k != null && q()) {
            ibVar.a(q);
            ibVar.a(this.f636k);
            ibVar.b();
        }
        if (this.f637l != null && r()) {
            ibVar.a(r);
            ibVar.a(this.f637l);
            ibVar.b();
        }
        if (s()) {
            ibVar.a(s);
            ibVar.mo577a(this.f617a);
            ibVar.b();
        }
        if (this.f623a != null && t()) {
            ibVar.a(t);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f623a.size()));
            for (Map.Entry<String, String> entry : this.f623a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        boolean z2 = false;
        if (m473a()) {
            sb.append("debug:");
            String str = this.f621a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f619a;
            if (gvVar == null) {
                sb.append("null");
            } else {
                sb.append(gvVar);
            }
        } else {
            z2 = z;
        }
        if (!z2) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f626b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f628c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f618a);
        if (f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f629d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f630e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("request:");
            hj hjVar = this.f620a;
            if (hjVar == null) {
                sb.append("null");
            } else {
                sb.append(hjVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f631f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f632g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f625a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f633h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.f634i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f635j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.f624a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.f627b);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f636k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f637l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f617a);
        }
        if (t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f623a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f626b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f628c != null) {
        } else {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
    }
}