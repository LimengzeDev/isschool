package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class hp implements hr<hp, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f842a;

    /* renamed from: a  reason: collision with other field name */
    public gv f843a;

    /* renamed from: a  reason: collision with other field name */
    public String f844a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f845a = new BitSet(1);

    /* renamed from: b  reason: collision with other field name */
    public String f846b;

    /* renamed from: c  reason: collision with other field name */
    public String f847c;

    /* renamed from: d  reason: collision with other field name */
    public String f848d;

    /* renamed from: e  reason: collision with other field name */
    public String f849e;

    /* renamed from: f  reason: collision with other field name */
    public String f850f;

    /* renamed from: g  reason: collision with other field name */
    public String f851g;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f841a = new ig("XmPushActionUnSubscriptionResult");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 8);
    private static final hy h = new hy("", (byte) 11, 9);
    private static final hy i = new hy("", (byte) 11, 10);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m557a() {
        return this.f844a != null;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m559b() {
        return this.f843a != null;
    }

    public String a() {
        return this.f846b;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m560c() {
        return this.f846b != null;
    }

    public boolean d() {
        return this.f847c != null;
    }

    public boolean e() {
        return this.f845a.get(0);
    }

    public void a(boolean z) {
        this.f845a.set(0, z);
    }

    public boolean f() {
        return this.f848d != null;
    }

    public String b() {
        return this.f849e;
    }

    public boolean g() {
        return this.f849e != null;
    }

    public boolean h() {
        return this.f850f != null;
    }

    public String c() {
        return this.f851g;
    }

    public boolean i() {
        return this.f851g != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hp)) {
            return m558a((hp) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m558a(hp hpVar) {
        if (hpVar == null) {
            return false;
        }
        boolean m557a = m557a();
        boolean m557a2 = hpVar.m557a();
        if ((m557a || m557a2) && !(m557a && m557a2 && this.f844a.equals(hpVar.f844a))) {
            return false;
        }
        boolean m559b = m559b();
        boolean m559b2 = hpVar.m559b();
        if ((m559b || m559b2) && !(m559b && m559b2 && this.f843a.m472a(hpVar.f843a))) {
            return false;
        }
        boolean m560c = m560c();
        boolean m560c2 = hpVar.m560c();
        if ((m560c || m560c2) && !(m560c && m560c2 && this.f846b.equals(hpVar.f846b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hpVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f847c.equals(hpVar.f847c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hpVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f842a == hpVar.f842a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hpVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f848d.equals(hpVar.f848d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hpVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f849e.equals(hpVar.f849e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hpVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f850f.equals(hpVar.f850f))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hpVar.i();
        if (i2 || i3) {
            return i2 && i3 && this.f851g.equals(hpVar.f851g);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hp hpVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!getClass().equals(hpVar.getClass())) {
            return getClass().getName().compareTo(hpVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m557a()).compareTo(Boolean.valueOf(hpVar.m557a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m557a() || (a10 = hs.a(this.f844a, hpVar.f844a)) == 0) {
            int compareTo2 = Boolean.valueOf(m559b()).compareTo(Boolean.valueOf(hpVar.m559b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m559b() || (a9 = hs.a(this.f843a, hpVar.f843a)) == 0) {
                int compareTo3 = Boolean.valueOf(m560c()).compareTo(Boolean.valueOf(hpVar.m560c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m560c() || (a8 = hs.a(this.f846b, hpVar.f846b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hpVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a7 = hs.a(this.f847c, hpVar.f847c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hpVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a6 = hs.a(this.f842a, hpVar.f842a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hpVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a5 = hs.a(this.f848d, hpVar.f848d)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hpVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a4 = hs.a(this.f849e, hpVar.f849e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hpVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a3 = hs.a(this.f850f, hpVar.f850f)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hpVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a2 = hs.a(this.f851g, hpVar.f851g)) == 0) {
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

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                switch (mo568a.f862a) {
                    case 1:
                        if (mo568a.a == 11) {
                            this.f844a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f843a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f846b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f847c = ibVar.mo573a();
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
                            this.f842a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f848d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f849e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 11) {
                            this.f850f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 11) {
                            this.f851g = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                }
                ibVar.g();
            } else {
                ibVar.f();
                m556a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m556a();
        ibVar.a(f841a);
        if (this.f844a != null && m557a()) {
            ibVar.a(a);
            ibVar.a(this.f844a);
            ibVar.b();
        }
        if (this.f843a != null && m559b()) {
            ibVar.a(b);
            this.f843a.b(ibVar);
            ibVar.b();
        }
        if (this.f846b != null) {
            ibVar.a(c);
            ibVar.a(this.f846b);
            ibVar.b();
        }
        if (this.f847c != null && d()) {
            ibVar.a(d);
            ibVar.a(this.f847c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f842a);
            ibVar.b();
        }
        if (this.f848d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f848d);
            ibVar.b();
        }
        if (this.f849e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f849e);
            ibVar.b();
        }
        if (this.f850f != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f850f);
            ibVar.b();
        }
        if (this.f851g != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f851g);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        boolean z2 = false;
        if (m557a()) {
            sb.append("debug:");
            String str = this.f844a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m559b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f843a;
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
        String str2 = this.f846b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f847c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f842a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f848d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f849e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f850f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f851g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m556a() {
        if (this.f846b != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }
}