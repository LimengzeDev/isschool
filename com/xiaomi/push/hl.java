package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class hl implements hr<hl, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f797a;

    /* renamed from: a  reason: collision with other field name */
    public gv f798a;

    /* renamed from: a  reason: collision with other field name */
    public String f799a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f800a = new BitSet(1);

    /* renamed from: b  reason: collision with other field name */
    public String f801b;

    /* renamed from: c  reason: collision with other field name */
    public String f802c;

    /* renamed from: d  reason: collision with other field name */
    public String f803d;

    /* renamed from: e  reason: collision with other field name */
    public String f804e;

    /* renamed from: f  reason: collision with other field name */
    public String f805f;

    /* renamed from: g  reason: collision with other field name */
    public String f806g;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f796a = new ig("XmPushActionSubscriptionResult");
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
    public boolean m545a() {
        return this.f799a != null;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m547b() {
        return this.f798a != null;
    }

    public String a() {
        return this.f801b;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m548c() {
        return this.f801b != null;
    }

    public boolean d() {
        return this.f802c != null;
    }

    public boolean e() {
        return this.f800a.get(0);
    }

    public void a(boolean z) {
        this.f800a.set(0, z);
    }

    public boolean f() {
        return this.f803d != null;
    }

    public String b() {
        return this.f804e;
    }

    public boolean g() {
        return this.f804e != null;
    }

    public boolean h() {
        return this.f805f != null;
    }

    public String c() {
        return this.f806g;
    }

    public boolean i() {
        return this.f806g != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hl)) {
            return m546a((hl) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m546a(hl hlVar) {
        if (hlVar == null) {
            return false;
        }
        boolean m545a = m545a();
        boolean m545a2 = hlVar.m545a();
        if ((m545a || m545a2) && !(m545a && m545a2 && this.f799a.equals(hlVar.f799a))) {
            return false;
        }
        boolean m547b = m547b();
        boolean m547b2 = hlVar.m547b();
        if ((m547b || m547b2) && !(m547b && m547b2 && this.f798a.m472a(hlVar.f798a))) {
            return false;
        }
        boolean m548c = m548c();
        boolean m548c2 = hlVar.m548c();
        if ((m548c || m548c2) && !(m548c && m548c2 && this.f801b.equals(hlVar.f801b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hlVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f802c.equals(hlVar.f802c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hlVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f797a == hlVar.f797a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hlVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f803d.equals(hlVar.f803d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hlVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f804e.equals(hlVar.f804e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hlVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f805f.equals(hlVar.f805f))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hlVar.i();
        if (i2 || i3) {
            return i2 && i3 && this.f806g.equals(hlVar.f806g);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hl hlVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!getClass().equals(hlVar.getClass())) {
            return getClass().getName().compareTo(hlVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m545a()).compareTo(Boolean.valueOf(hlVar.m545a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m545a() || (a10 = hs.a(this.f799a, hlVar.f799a)) == 0) {
            int compareTo2 = Boolean.valueOf(m547b()).compareTo(Boolean.valueOf(hlVar.m547b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m547b() || (a9 = hs.a(this.f798a, hlVar.f798a)) == 0) {
                int compareTo3 = Boolean.valueOf(m548c()).compareTo(Boolean.valueOf(hlVar.m548c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m548c() || (a8 = hs.a(this.f801b, hlVar.f801b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hlVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a7 = hs.a(this.f802c, hlVar.f802c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hlVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a6 = hs.a(this.f797a, hlVar.f797a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hlVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a5 = hs.a(this.f803d, hlVar.f803d)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hlVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a4 = hs.a(this.f804e, hlVar.f804e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hlVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a3 = hs.a(this.f805f, hlVar.f805f)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hlVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a2 = hs.a(this.f806g, hlVar.f806g)) == 0) {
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
                            this.f799a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f798a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f801b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f802c = ibVar.mo573a();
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
                            this.f797a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f803d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f804e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 11) {
                            this.f805f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 11) {
                            this.f806g = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                }
                ibVar.g();
            } else {
                ibVar.f();
                m544a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m544a();
        ibVar.a(f796a);
        if (this.f799a != null && m545a()) {
            ibVar.a(a);
            ibVar.a(this.f799a);
            ibVar.b();
        }
        if (this.f798a != null && m547b()) {
            ibVar.a(b);
            this.f798a.b(ibVar);
            ibVar.b();
        }
        if (this.f801b != null) {
            ibVar.a(c);
            ibVar.a(this.f801b);
            ibVar.b();
        }
        if (this.f802c != null && d()) {
            ibVar.a(d);
            ibVar.a(this.f802c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f797a);
            ibVar.b();
        }
        if (this.f803d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f803d);
            ibVar.b();
        }
        if (this.f804e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f804e);
            ibVar.b();
        }
        if (this.f805f != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f805f);
            ibVar.b();
        }
        if (this.f806g != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f806g);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        boolean z2 = false;
        if (m545a()) {
            sb.append("debug:");
            String str = this.f799a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m547b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f798a;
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
        String str2 = this.f801b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f802c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f797a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f803d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f804e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f805f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f806g;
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
    public void m544a() {
        if (this.f801b != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }
}