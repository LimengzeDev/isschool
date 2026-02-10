package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class gs implements hr<gs, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f572a;

    /* renamed from: a  reason: collision with other field name */
    public gt f573a;

    /* renamed from: a  reason: collision with other field name */
    public gv f574a;

    /* renamed from: a  reason: collision with other field name */
    public String f575a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f576a = new BitSet(4);

    /* renamed from: a  reason: collision with other field name */
    public boolean f577a = false;

    /* renamed from: b  reason: collision with other field name */
    public long f578b;

    /* renamed from: b  reason: collision with other field name */
    public String f579b;

    /* renamed from: c  reason: collision with other field name */
    public long f580c;

    /* renamed from: c  reason: collision with other field name */
    public String f581c;

    /* renamed from: d  reason: collision with other field name */
    public String f582d;

    /* renamed from: e  reason: collision with other field name */
    public String f583e;

    /* renamed from: f  reason: collision with other field name */
    public String f584f;

    /* renamed from: g  reason: collision with other field name */
    public String f585g;

    /* renamed from: h  reason: collision with other field name */
    public String f586h;

    /* renamed from: i  reason: collision with other field name */
    public String f587i;

    /* renamed from: j  reason: collision with other field name */
    public String f588j;

    /* renamed from: k  reason: collision with other field name */
    public String f589k;

    /* renamed from: l  reason: collision with other field name */
    public String f590l;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f571a = new ig("PushMessage");
    private static final hy a = new hy("", (byte) 12, 1);
    private static final hy b = new hy("", (byte) 11, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 5);
    private static final hy f = new hy("", (byte) 10, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 11, 11);
    private static final hy l = new hy("", (byte) 12, 12);
    private static final hy m = new hy("", (byte) 11, 13);
    private static final hy n = new hy("", (byte) 2, 14);
    private static final hy o = new hy("", (byte) 11, 15);
    private static final hy p = new hy("", (byte) 10, 16);
    private static final hy q = new hy("", (byte) 11, 20);
    private static final hy r = new hy("", (byte) 11, 21);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m454a() {
        return this.f574a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m452a() {
        return this.f575a;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m456b() {
        return this.f575a != null;
    }

    public String b() {
        return this.f579b;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m457c() {
        return this.f579b != null;
    }

    public String c() {
        return this.f581c;
    }

    public boolean d() {
        return this.f581c != null;
    }

    public long a() {
        return this.f572a;
    }

    public boolean e() {
        return this.f576a.get(0);
    }

    public void a(boolean z) {
        this.f576a.set(0, z);
    }

    public boolean f() {
        return this.f576a.get(1);
    }

    public void b(boolean z) {
        this.f576a.set(1, z);
    }

    public boolean g() {
        return this.f582d != null;
    }

    public boolean h() {
        return this.f583e != null;
    }

    public boolean i() {
        return this.f584f != null;
    }

    public boolean j() {
        return this.f585g != null;
    }

    public boolean k() {
        return this.f586h != null;
    }

    public boolean l() {
        return this.f573a != null;
    }

    public boolean m() {
        return this.f587i != null;
    }

    public boolean n() {
        return this.f576a.get(2);
    }

    public void c(boolean z) {
        this.f576a.set(2, z);
    }

    public boolean o() {
        return this.f588j != null;
    }

    public boolean p() {
        return this.f576a.get(3);
    }

    public void d(boolean z) {
        this.f576a.set(3, z);
    }

    public boolean q() {
        return this.f589k != null;
    }

    public boolean r() {
        return this.f590l != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gs)) {
            return m455a((gs) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m455a(gs gsVar) {
        if (gsVar == null) {
            return false;
        }
        boolean m454a = m454a();
        boolean m454a2 = gsVar.m454a();
        if ((m454a || m454a2) && !(m454a && m454a2 && this.f574a.m472a(gsVar.f574a))) {
            return false;
        }
        boolean m456b = m456b();
        boolean m456b2 = gsVar.m456b();
        if ((m456b || m456b2) && !(m456b && m456b2 && this.f575a.equals(gsVar.f575a))) {
            return false;
        }
        boolean m457c = m457c();
        boolean m457c2 = gsVar.m457c();
        if ((m457c || m457c2) && !(m457c && m457c2 && this.f579b.equals(gsVar.f579b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = gsVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f581c.equals(gsVar.f581c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = gsVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f572a == gsVar.f572a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gsVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f578b == gsVar.f578b)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gsVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f582d.equals(gsVar.f582d))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gsVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f583e.equals(gsVar.f583e))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gsVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f584f.equals(gsVar.f584f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gsVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f585g.equals(gsVar.f585g))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = gsVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f586h.equals(gsVar.f586h))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = gsVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f573a.m464a(gsVar.f573a))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = gsVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f587i.equals(gsVar.f587i))) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = gsVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f577a == gsVar.f577a)) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = gsVar.o();
        if ((o2 || o3) && !(o2 && o3 && this.f588j.equals(gsVar.f588j))) {
            return false;
        }
        boolean p2 = p();
        boolean p3 = gsVar.p();
        if ((p2 || p3) && !(p2 && p3 && this.f580c == gsVar.f580c)) {
            return false;
        }
        boolean q2 = q();
        boolean q3 = gsVar.q();
        if ((q2 || q3) && !(q2 && q3 && this.f589k.equals(gsVar.f589k))) {
            return false;
        }
        boolean r2 = r();
        boolean r3 = gsVar.r();
        if (r2 || r3) {
            return r2 && r3 && this.f590l.equals(gsVar.f590l);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gs gsVar) {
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
        if (!getClass().equals(gsVar.getClass())) {
            return getClass().getName().compareTo(gsVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m454a()).compareTo(Boolean.valueOf(gsVar.m454a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m454a() || (a19 = hs.a(this.f574a, gsVar.f574a)) == 0) {
            int compareTo2 = Boolean.valueOf(m456b()).compareTo(Boolean.valueOf(gsVar.m456b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m456b() || (a18 = hs.a(this.f575a, gsVar.f575a)) == 0) {
                int compareTo3 = Boolean.valueOf(m457c()).compareTo(Boolean.valueOf(gsVar.m457c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m457c() || (a17 = hs.a(this.f579b, gsVar.f579b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gsVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a16 = hs.a(this.f581c, gsVar.f581c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gsVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a15 = hs.a(this.f572a, gsVar.f572a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gsVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a14 = hs.a(this.f578b, gsVar.f578b)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gsVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a13 = hs.a(this.f582d, gsVar.f582d)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gsVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a12 = hs.a(this.f583e, gsVar.f583e)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gsVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a11 = hs.a(this.f584f, gsVar.f584f)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gsVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a10 = hs.a(this.f585g, gsVar.f585g)) == 0) {
                                                int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gsVar.k()));
                                                if (compareTo11 != 0) {
                                                    return compareTo11;
                                                }
                                                if (!k() || (a9 = hs.a(this.f586h, gsVar.f586h)) == 0) {
                                                    int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(gsVar.l()));
                                                    if (compareTo12 != 0) {
                                                        return compareTo12;
                                                    }
                                                    if (!l() || (a8 = hs.a(this.f573a, gsVar.f573a)) == 0) {
                                                        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(gsVar.m()));
                                                        if (compareTo13 != 0) {
                                                            return compareTo13;
                                                        }
                                                        if (!m() || (a7 = hs.a(this.f587i, gsVar.f587i)) == 0) {
                                                            int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(gsVar.n()));
                                                            if (compareTo14 != 0) {
                                                                return compareTo14;
                                                            }
                                                            if (!n() || (a6 = hs.a(this.f577a, gsVar.f577a)) == 0) {
                                                                int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(gsVar.o()));
                                                                if (compareTo15 != 0) {
                                                                    return compareTo15;
                                                                }
                                                                if (!o() || (a5 = hs.a(this.f588j, gsVar.f588j)) == 0) {
                                                                    int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(gsVar.p()));
                                                                    if (compareTo16 != 0) {
                                                                        return compareTo16;
                                                                    }
                                                                    if (!p() || (a4 = hs.a(this.f580c, gsVar.f580c)) == 0) {
                                                                        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(gsVar.q()));
                                                                        if (compareTo17 != 0) {
                                                                            return compareTo17;
                                                                        }
                                                                        if (!q() || (a3 = hs.a(this.f589k, gsVar.f589k)) == 0) {
                                                                            int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(gsVar.r()));
                                                                            if (compareTo18 != 0) {
                                                                                return compareTo18;
                                                                            }
                                                                            if (!r() || (a2 = hs.a(this.f590l, gsVar.f590l)) == 0) {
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

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                short s = mo568a.f862a;
                if (s != 20) {
                    if (s != 21) {
                        switch (s) {
                            case 1:
                                if (mo568a.a == 12) {
                                    gv gvVar = new gv();
                                    this.f574a = gvVar;
                                    gvVar.a(ibVar);
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 2:
                                if (mo568a.a == 11) {
                                    this.f575a = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 3:
                                if (mo568a.a == 11) {
                                    this.f579b = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 4:
                                if (mo568a.a == 11) {
                                    this.f581c = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 5:
                                if (mo568a.a == 10) {
                                    this.f572a = ibVar.mo567a();
                                    a(true);
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 6:
                                if (mo568a.a == 10) {
                                    this.f578b = ibVar.mo567a();
                                    b(true);
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 7:
                                if (mo568a.a == 11) {
                                    this.f582d = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 8:
                                if (mo568a.a == 11) {
                                    this.f583e = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 9:
                                if (mo568a.a == 11) {
                                    this.f584f = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 10:
                                if (mo568a.a == 11) {
                                    this.f585g = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 11:
                                if (mo568a.a == 11) {
                                    this.f586h = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 12:
                                if (mo568a.a == 12) {
                                    gt gtVar = new gt();
                                    this.f573a = gtVar;
                                    gtVar.a(ibVar);
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 13:
                                if (mo568a.a == 11) {
                                    this.f587i = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 14:
                                if (mo568a.a == 2) {
                                    this.f577a = ibVar.mo578a();
                                    c(true);
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 15:
                                if (mo568a.a == 11) {
                                    this.f588j = ibVar.mo573a();
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            case 16:
                                if (mo568a.a == 10) {
                                    this.f580c = ibVar.mo567a();
                                    d(true);
                                    continue;
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                    break;
                                }
                            default:
                                ie.a(ibVar, mo568a.a);
                                continue;
                        }
                    } else if (mo568a.a == 11) {
                        this.f590l = ibVar.mo573a();
                    } else {
                        ie.a(ibVar, mo568a.a);
                    }
                } else if (mo568a.a == 11) {
                    this.f589k = ibVar.mo573a();
                } else {
                    ie.a(ibVar, mo568a.a);
                }
                ibVar.g();
            } else {
                ibVar.f();
                m453a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m453a();
        ibVar.a(f571a);
        if (this.f574a != null && m454a()) {
            ibVar.a(a);
            this.f574a.b(ibVar);
            ibVar.b();
        }
        if (this.f575a != null) {
            ibVar.a(b);
            ibVar.a(this.f575a);
            ibVar.b();
        }
        if (this.f579b != null) {
            ibVar.a(c);
            ibVar.a(this.f579b);
            ibVar.b();
        }
        if (this.f581c != null) {
            ibVar.a(d);
            ibVar.a(this.f581c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f572a);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.a(this.f578b);
            ibVar.b();
        }
        if (this.f582d != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f582d);
            ibVar.b();
        }
        if (this.f583e != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f583e);
            ibVar.b();
        }
        if (this.f584f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f584f);
            ibVar.b();
        }
        if (this.f585g != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f585g);
            ibVar.b();
        }
        if (this.f586h != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f586h);
            ibVar.b();
        }
        if (this.f573a != null && l()) {
            ibVar.a(l);
            this.f573a.b(ibVar);
            ibVar.b();
        }
        if (this.f587i != null && m()) {
            ibVar.a(m);
            ibVar.a(this.f587i);
            ibVar.b();
        }
        if (n()) {
            ibVar.a(n);
            ibVar.a(this.f577a);
            ibVar.b();
        }
        if (this.f588j != null && o()) {
            ibVar.a(o);
            ibVar.a(this.f588j);
            ibVar.b();
        }
        if (p()) {
            ibVar.a(p);
            ibVar.a(this.f580c);
            ibVar.b();
        }
        if (this.f589k != null && q()) {
            ibVar.a(q);
            ibVar.a(this.f589k);
            ibVar.b();
        }
        if (this.f590l != null && r()) {
            ibVar.a(r);
            ibVar.a(this.f590l);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m454a()) {
            sb.append("to:");
            gv gvVar = this.f574a;
            if (gvVar == null) {
                sb.append("null");
            } else {
                sb.append(gvVar);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f575a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f579b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f581c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f572a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f578b);
        }
        if (g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f582d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f583e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f584f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f585g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f586h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            gt gtVar = this.f573a;
            if (gtVar == null) {
                sb.append("null");
            } else {
                sb.append(gtVar);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f587i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f577a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f588j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f580c);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f589k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f590l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m453a() {
        if (this.f575a == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f579b == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f581c != null) {
        } else {
            throw new ic("Required field 'payload' was not present! Struct: " + toString());
        }
    }
}