package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class hm implements hr<hm, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f808a;

    /* renamed from: a  reason: collision with other field name */
    public gv f809a;

    /* renamed from: a  reason: collision with other field name */
    public String f810a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f811a = new BitSet(2);

    /* renamed from: a  reason: collision with other field name */
    public boolean f812a = true;

    /* renamed from: b  reason: collision with other field name */
    public String f813b;

    /* renamed from: c  reason: collision with other field name */
    public String f814c;

    /* renamed from: d  reason: collision with other field name */
    public String f815d;

    /* renamed from: e  reason: collision with other field name */
    public String f816e;

    /* renamed from: f  reason: collision with other field name */
    public String f817f;

    /* renamed from: g  reason: collision with other field name */
    public String f818g;

    /* renamed from: h  reason: collision with other field name */
    public String f819h;

    /* renamed from: i  reason: collision with other field name */
    public String f820i;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f807a = new ig("XmPushActionUnRegistration");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 2, 11);
    private static final hy l = new hy("", (byte) 10, 12);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m549a() {
        return this.f810a != null;
    }

    public boolean b() {
        return this.f809a != null;
    }

    public hm a(String str) {
        this.f813b = str;
        return this;
    }

    public boolean c() {
        return this.f813b != null;
    }

    public hm b(String str) {
        this.f814c = str;
        return this;
    }

    public boolean d() {
        return this.f814c != null;
    }

    public hm c(String str) {
        this.f815d = str;
        return this;
    }

    public boolean e() {
        return this.f815d != null;
    }

    public boolean f() {
        return this.f816e != null;
    }

    public hm d(String str) {
        this.f817f = str;
        return this;
    }

    public boolean g() {
        return this.f817f != null;
    }

    public hm e(String str) {
        this.f818g = str;
        return this;
    }

    public boolean h() {
        return this.f818g != null;
    }

    public boolean i() {
        return this.f819h != null;
    }

    public boolean j() {
        return this.f820i != null;
    }

    public boolean k() {
        return this.f811a.get(0);
    }

    public void a(boolean z) {
        this.f811a.set(0, z);
    }

    public boolean l() {
        return this.f811a.get(1);
    }

    public void b(boolean z) {
        this.f811a.set(1, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hm)) {
            return m550a((hm) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m550a(hm hmVar) {
        if (hmVar == null) {
            return false;
        }
        boolean m549a = m549a();
        boolean m549a2 = hmVar.m549a();
        if ((m549a || m549a2) && !(m549a && m549a2 && this.f810a.equals(hmVar.f810a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hmVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f809a.m472a(hmVar.f809a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hmVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f813b.equals(hmVar.f813b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hmVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f814c.equals(hmVar.f814c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hmVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f815d.equals(hmVar.f815d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hmVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f816e.equals(hmVar.f816e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hmVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f817f.equals(hmVar.f817f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hmVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f818g.equals(hmVar.f818g))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hmVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f819h.equals(hmVar.f819h))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hmVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f820i.equals(hmVar.f820i))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hmVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f812a == hmVar.f812a)) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hmVar.l();
        if (l2 || l3) {
            return l2 && l3 && this.f808a == hmVar.f808a;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hm hmVar) {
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
        if (!getClass().equals(hmVar.getClass())) {
            return getClass().getName().compareTo(hmVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m549a()).compareTo(Boolean.valueOf(hmVar.m549a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m549a() || (a13 = hs.a(this.f810a, hmVar.f810a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hmVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a12 = hs.a(this.f809a, hmVar.f809a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hmVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a11 = hs.a(this.f813b, hmVar.f813b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hmVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a10 = hs.a(this.f814c, hmVar.f814c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hmVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a9 = hs.a(this.f815d, hmVar.f815d)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hmVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a8 = hs.a(this.f816e, hmVar.f816e)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hmVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a7 = hs.a(this.f817f, hmVar.f817f)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hmVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a6 = hs.a(this.f818g, hmVar.f818g)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hmVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a5 = hs.a(this.f819h, hmVar.f819h)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hmVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a4 = hs.a(this.f820i, hmVar.f820i)) == 0) {
                                                int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hmVar.k()));
                                                if (compareTo11 != 0) {
                                                    return compareTo11;
                                                }
                                                if (!k() || (a3 = hs.a(this.f812a, hmVar.f812a)) == 0) {
                                                    int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hmVar.l()));
                                                    if (compareTo12 != 0) {
                                                        return compareTo12;
                                                    }
                                                    if (!l() || (a2 = hs.a(this.f808a, hmVar.f808a)) == 0) {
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

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                switch (mo568a.f862a) {
                    case 1:
                        if (mo568a.a == 11) {
                            this.f810a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f809a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f813b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f814c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f815d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 11) {
                            this.f816e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f817f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f818g = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 11) {
                            this.f819h = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 11) {
                            this.f820i = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                        if (mo568a.a == 2) {
                            this.f812a = ibVar.mo578a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 12:
                        if (mo568a.a == 10) {
                            this.f808a = ibVar.mo567a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    default:
                        ie.a(ibVar, mo568a.a);
                        break;
                }
                ibVar.g();
            } else {
                ibVar.f();
                a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f807a);
        if (this.f810a != null && m549a()) {
            ibVar.a(a);
            ibVar.a(this.f810a);
            ibVar.b();
        }
        if (this.f809a != null && b()) {
            ibVar.a(b);
            this.f809a.b(ibVar);
            ibVar.b();
        }
        if (this.f813b != null) {
            ibVar.a(c);
            ibVar.a(this.f813b);
            ibVar.b();
        }
        if (this.f814c != null) {
            ibVar.a(d);
            ibVar.a(this.f814c);
            ibVar.b();
        }
        if (this.f815d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f815d);
            ibVar.b();
        }
        if (this.f816e != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f816e);
            ibVar.b();
        }
        if (this.f817f != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f817f);
            ibVar.b();
        }
        if (this.f818g != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f818g);
            ibVar.b();
        }
        if (this.f819h != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f819h);
            ibVar.b();
        }
        if (this.f820i != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f820i);
            ibVar.b();
        }
        if (k()) {
            ibVar.a(k);
            ibVar.a(this.f812a);
            ibVar.b();
        }
        if (l()) {
            ibVar.a(l);
            ibVar.a(this.f808a);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        boolean z2 = false;
        if (m549a()) {
            sb.append("debug:");
            String str = this.f810a;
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
            gv gvVar = this.f809a;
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
        String str2 = this.f813b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f814c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("regId:");
            String str4 = this.f815d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str5 = this.f816e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f817f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("token:");
            String str7 = this.f818g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str8 = this.f819h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f820i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f812a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f808a);
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f813b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f814c != null) {
        } else {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
    }
}