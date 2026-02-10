package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class hh implements hr<hh, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public int f743a;

    /* renamed from: a  reason: collision with other field name */
    public long f744a;

    /* renamed from: a  reason: collision with other field name */
    public gv f745a;

    /* renamed from: a  reason: collision with other field name */
    public String f746a;

    /* renamed from: a  reason: collision with other field name */
    public List<String> f748a;

    /* renamed from: b  reason: collision with other field name */
    public int f750b;

    /* renamed from: b  reason: collision with other field name */
    public long f751b;

    /* renamed from: b  reason: collision with other field name */
    public String f752b;

    /* renamed from: c  reason: collision with other field name */
    public long f753c;

    /* renamed from: c  reason: collision with other field name */
    public String f754c;

    /* renamed from: d  reason: collision with other field name */
    public String f755d;

    /* renamed from: e  reason: collision with other field name */
    public String f756e;

    /* renamed from: f  reason: collision with other field name */
    public String f757f;

    /* renamed from: g  reason: collision with other field name */
    public String f758g;

    /* renamed from: h  reason: collision with other field name */
    public String f759h;

    /* renamed from: i  reason: collision with other field name */
    public String f760i;

    /* renamed from: j  reason: collision with other field name */
    public String f761j;

    /* renamed from: k  reason: collision with other field name */
    public String f762k;

    /* renamed from: l  reason: collision with other field name */
    public String f763l;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f742a = new ig("XmPushActionRegistrationResult");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 8);
    private static final hy h = new hy("", (byte) 11, 9);
    private static final hy i = new hy("", (byte) 11, 10);
    private static final hy j = new hy("", (byte) 10, 11);
    private static final hy k = new hy("", (byte) 11, 12);
    private static final hy l = new hy("", (byte) 11, 13);
    private static final hy m = new hy("", (byte) 10, 14);
    private static final hy n = new hy("", (byte) 11, 15);
    private static final hy o = new hy("", (byte) 8, 16);
    private static final hy p = new hy("", (byte) 11, 17);
    private static final hy q = new hy("", (byte) 8, 18);
    private static final hy r = new hy("", (byte) 11, 19);
    private static final hy s = new hy("", (byte) 2, 20);
    private static final hy t = new hy("", (byte) 15, 21);

    /* renamed from: a  reason: collision with other field name */
    private BitSet f747a = new BitSet(6);

    /* renamed from: a  reason: collision with other field name */
    public boolean f749a = false;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m527a() {
        return this.f746a != null;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m529b() {
        return this.f745a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m524a() {
        return this.f752b;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m530c() {
        return this.f752b != null;
    }

    public boolean d() {
        return this.f754c != null;
    }

    public long a() {
        return this.f744a;
    }

    public boolean e() {
        return this.f747a.get(0);
    }

    public void a(boolean z) {
        this.f747a.set(0, z);
    }

    public boolean f() {
        return this.f755d != null;
    }

    public boolean g() {
        return this.f756e != null;
    }

    public String b() {
        return this.f757f;
    }

    public boolean h() {
        return this.f757f != null;
    }

    public String c() {
        return this.f758g;
    }

    public boolean i() {
        return this.f758g != null;
    }

    public boolean j() {
        return this.f747a.get(1);
    }

    public void b(boolean z) {
        this.f747a.set(1, z);
    }

    public boolean k() {
        return this.f759h != null;
    }

    public boolean l() {
        return this.f760i != null;
    }

    public boolean m() {
        return this.f747a.get(2);
    }

    public void c(boolean z) {
        this.f747a.set(2, z);
    }

    public boolean n() {
        return this.f761j != null;
    }

    public boolean o() {
        return this.f747a.get(3);
    }

    public void d(boolean z) {
        this.f747a.set(3, z);
    }

    public boolean p() {
        return this.f762k != null;
    }

    public boolean q() {
        return this.f747a.get(4);
    }

    public void e(boolean z) {
        this.f747a.set(4, z);
    }

    public boolean r() {
        return this.f763l != null;
    }

    public boolean s() {
        return this.f747a.get(5);
    }

    public void f(boolean z) {
        this.f747a.set(5, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public List<String> m525a() {
        return this.f748a;
    }

    public boolean t() {
        return this.f748a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hh)) {
            return m528a((hh) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m528a(hh hhVar) {
        if (hhVar == null) {
            return false;
        }
        boolean m527a = m527a();
        boolean m527a2 = hhVar.m527a();
        if ((m527a || m527a2) && !(m527a && m527a2 && this.f746a.equals(hhVar.f746a))) {
            return false;
        }
        boolean m529b = m529b();
        boolean m529b2 = hhVar.m529b();
        if ((m529b || m529b2) && !(m529b && m529b2 && this.f745a.m472a(hhVar.f745a))) {
            return false;
        }
        boolean m530c = m530c();
        boolean m530c2 = hhVar.m530c();
        if ((m530c || m530c2) && !(m530c && m530c2 && this.f752b.equals(hhVar.f752b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hhVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f754c.equals(hhVar.f754c))) || this.f744a != hhVar.f744a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hhVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f755d.equals(hhVar.f755d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hhVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f756e.equals(hhVar.f756e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hhVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f757f.equals(hhVar.f757f))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hhVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f758g.equals(hhVar.f758g))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hhVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f751b == hhVar.f751b)) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hhVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f759h.equals(hhVar.f759h))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hhVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f760i.equals(hhVar.f760i))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = hhVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f753c == hhVar.f753c)) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = hhVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f761j.equals(hhVar.f761j))) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = hhVar.o();
        if ((o2 || o3) && !(o2 && o3 && this.f743a == hhVar.f743a)) {
            return false;
        }
        boolean p2 = p();
        boolean p3 = hhVar.p();
        if ((p2 || p3) && !(p2 && p3 && this.f762k.equals(hhVar.f762k))) {
            return false;
        }
        boolean q2 = q();
        boolean q3 = hhVar.q();
        if ((q2 || q3) && !(q2 && q3 && this.f750b == hhVar.f750b)) {
            return false;
        }
        boolean r2 = r();
        boolean r3 = hhVar.r();
        if ((r2 || r3) && !(r2 && r3 && this.f763l.equals(hhVar.f763l))) {
            return false;
        }
        boolean s2 = s();
        boolean s3 = hhVar.s();
        if ((s2 || s3) && !(s2 && s3 && this.f749a == hhVar.f749a)) {
            return false;
        }
        boolean t2 = t();
        boolean t3 = hhVar.t();
        if (t2 || t3) {
            return t2 && t3 && this.f748a.equals(hhVar.f748a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hh hhVar) {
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
        if (!getClass().equals(hhVar.getClass())) {
            return getClass().getName().compareTo(hhVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m527a()).compareTo(Boolean.valueOf(hhVar.m527a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m527a() || (a21 = hs.a(this.f746a, hhVar.f746a)) == 0) {
            int compareTo2 = Boolean.valueOf(m529b()).compareTo(Boolean.valueOf(hhVar.m529b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m529b() || (a20 = hs.a(this.f745a, hhVar.f745a)) == 0) {
                int compareTo3 = Boolean.valueOf(m530c()).compareTo(Boolean.valueOf(hhVar.m530c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m530c() || (a19 = hs.a(this.f752b, hhVar.f752b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hhVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a18 = hs.a(this.f754c, hhVar.f754c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hhVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a17 = hs.a(this.f744a, hhVar.f744a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hhVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a16 = hs.a(this.f755d, hhVar.f755d)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hhVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a15 = hs.a(this.f756e, hhVar.f756e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hhVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a14 = hs.a(this.f757f, hhVar.f757f)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hhVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a13 = hs.a(this.f758g, hhVar.f758g)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hhVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a12 = hs.a(this.f751b, hhVar.f751b)) == 0) {
                                                int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hhVar.k()));
                                                if (compareTo11 != 0) {
                                                    return compareTo11;
                                                }
                                                if (!k() || (a11 = hs.a(this.f759h, hhVar.f759h)) == 0) {
                                                    int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hhVar.l()));
                                                    if (compareTo12 != 0) {
                                                        return compareTo12;
                                                    }
                                                    if (!l() || (a10 = hs.a(this.f760i, hhVar.f760i)) == 0) {
                                                        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hhVar.m()));
                                                        if (compareTo13 != 0) {
                                                            return compareTo13;
                                                        }
                                                        if (!m() || (a9 = hs.a(this.f753c, hhVar.f753c)) == 0) {
                                                            int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hhVar.n()));
                                                            if (compareTo14 != 0) {
                                                                return compareTo14;
                                                            }
                                                            if (!n() || (a8 = hs.a(this.f761j, hhVar.f761j)) == 0) {
                                                                int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hhVar.o()));
                                                                if (compareTo15 != 0) {
                                                                    return compareTo15;
                                                                }
                                                                if (!o() || (a7 = hs.a(this.f743a, hhVar.f743a)) == 0) {
                                                                    int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(hhVar.p()));
                                                                    if (compareTo16 != 0) {
                                                                        return compareTo16;
                                                                    }
                                                                    if (!p() || (a6 = hs.a(this.f762k, hhVar.f762k)) == 0) {
                                                                        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(hhVar.q()));
                                                                        if (compareTo17 != 0) {
                                                                            return compareTo17;
                                                                        }
                                                                        if (!q() || (a5 = hs.a(this.f750b, hhVar.f750b)) == 0) {
                                                                            int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(hhVar.r()));
                                                                            if (compareTo18 != 0) {
                                                                                return compareTo18;
                                                                            }
                                                                            if (!r() || (a4 = hs.a(this.f763l, hhVar.f763l)) == 0) {
                                                                                int compareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(hhVar.s()));
                                                                                if (compareTo19 != 0) {
                                                                                    return compareTo19;
                                                                                }
                                                                                if (!s() || (a3 = hs.a(this.f749a, hhVar.f749a)) == 0) {
                                                                                    int compareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(hhVar.t()));
                                                                                    if (compareTo20 != 0) {
                                                                                        return compareTo20;
                                                                                    }
                                                                                    if (!t() || (a2 = hs.a(this.f748a, hhVar.f748a)) == 0) {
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
                            this.f746a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f745a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f752b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f754c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                    default:
                        ie.a(ibVar, mo568a.a);
                        break;
                    case 6:
                        if (mo568a.a == 10) {
                            this.f744a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f755d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f756e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 11) {
                            this.f757f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 11) {
                            this.f758g = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                        if (mo568a.a == 10) {
                            this.f751b = ibVar.mo567a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 12:
                        if (mo568a.a == 11) {
                            this.f759h = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 13:
                        if (mo568a.a == 11) {
                            this.f760i = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 14:
                        if (mo568a.a == 10) {
                            this.f753c = ibVar.mo567a();
                            c(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 15:
                        if (mo568a.a == 11) {
                            this.f761j = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 16:
                        if (mo568a.a == 8) {
                            this.f743a = ibVar.mo566a();
                            d(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 17:
                        if (mo568a.a == 11) {
                            this.f762k = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 18:
                        if (mo568a.a == 8) {
                            this.f750b = ibVar.mo566a();
                            e(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 19:
                        if (mo568a.a == 11) {
                            this.f763l = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 20:
                        if (mo568a.a == 2) {
                            this.f749a = ibVar.mo578a();
                            f(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 21:
                        if (mo568a.a == 15) {
                            hz mo569a = ibVar.mo569a();
                            this.f748a = new ArrayList(mo569a.f863a);
                            for (int i2 = 0; i2 < mo569a.f863a; i2++) {
                                this.f748a.add(ibVar.mo573a());
                            }
                            ibVar.i();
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
                    throw new ic("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
                }
                m526a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m526a();
        ibVar.a(f742a);
        if (this.f746a != null && m527a()) {
            ibVar.a(a);
            ibVar.a(this.f746a);
            ibVar.b();
        }
        if (this.f745a != null && m529b()) {
            ibVar.a(b);
            this.f745a.b(ibVar);
            ibVar.b();
        }
        if (this.f752b != null) {
            ibVar.a(c);
            ibVar.a(this.f752b);
            ibVar.b();
        }
        if (this.f754c != null) {
            ibVar.a(d);
            ibVar.a(this.f754c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f744a);
        ibVar.b();
        if (this.f755d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f755d);
            ibVar.b();
        }
        if (this.f756e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f756e);
            ibVar.b();
        }
        if (this.f757f != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f757f);
            ibVar.b();
        }
        if (this.f758g != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f758g);
            ibVar.b();
        }
        if (j()) {
            ibVar.a(j);
            ibVar.a(this.f751b);
            ibVar.b();
        }
        if (this.f759h != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f759h);
            ibVar.b();
        }
        if (this.f760i != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f760i);
            ibVar.b();
        }
        if (m()) {
            ibVar.a(m);
            ibVar.a(this.f753c);
            ibVar.b();
        }
        if (this.f761j != null && n()) {
            ibVar.a(n);
            ibVar.a(this.f761j);
            ibVar.b();
        }
        if (o()) {
            ibVar.a(o);
            ibVar.mo577a(this.f743a);
            ibVar.b();
        }
        if (this.f762k != null && p()) {
            ibVar.a(p);
            ibVar.a(this.f762k);
            ibVar.b();
        }
        if (q()) {
            ibVar.a(q);
            ibVar.mo577a(this.f750b);
            ibVar.b();
        }
        if (this.f763l != null && r()) {
            ibVar.a(r);
            ibVar.a(this.f763l);
            ibVar.b();
        }
        if (s()) {
            ibVar.a(s);
            ibVar.a(this.f749a);
            ibVar.b();
        }
        if (this.f748a != null && t()) {
            ibVar.a(t);
            ibVar.a(new hz((byte) 11, this.f748a.size()));
            for (String str : this.f748a) {
                ibVar.a(str);
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistrationResult(");
        boolean z2 = false;
        if (m527a()) {
            sb.append("debug:");
            String str = this.f746a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m529b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f745a;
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
        String str2 = this.f752b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(com.xiaomi.push.service.aj.a(str2));
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f754c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f744a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f755d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("regId:");
            String str5 = this.f756e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f758g;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("registeredAt:");
            sb.append(this.f751b);
        }
        if (k()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str7 = this.f759h;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("clientId:");
            String str8 = this.f760i;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f753c);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str9 = this.f761j;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f743a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("hybridPushEndpoint:");
            String str10 = this.f762k;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (q()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f750b);
        }
        if (r()) {
            sb.append(", ");
            sb.append("region:");
            String str11 = this.f763l;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("isHybridFrame:");
            sb.append(this.f749a);
        }
        if (t()) {
            sb.append(", ");
            sb.append("autoMarkPkgs:");
            List<String> list = this.f748a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m526a() {
        if (this.f752b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f754c != null) {
        } else {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
    }
}