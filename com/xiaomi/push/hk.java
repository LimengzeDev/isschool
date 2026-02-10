package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class hk implements hr<hk, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public gv f788a;

    /* renamed from: a  reason: collision with other field name */
    public String f789a;

    /* renamed from: a  reason: collision with other field name */
    public List<String> f790a;

    /* renamed from: b  reason: collision with other field name */
    public String f791b;

    /* renamed from: c  reason: collision with other field name */
    public String f792c;

    /* renamed from: d  reason: collision with other field name */
    public String f793d;

    /* renamed from: e  reason: collision with other field name */
    public String f794e;

    /* renamed from: f  reason: collision with other field name */
    public String f795f;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f787a = new ig("XmPushActionSubscription");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 15, 8);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m542a() {
        return this.f789a != null;
    }

    public boolean b() {
        return this.f788a != null;
    }

    public hk a(String str) {
        this.f791b = str;
        return this;
    }

    public boolean c() {
        return this.f791b != null;
    }

    public hk b(String str) {
        this.f792c = str;
        return this;
    }

    public boolean d() {
        return this.f792c != null;
    }

    public hk c(String str) {
        this.f793d = str;
        return this;
    }

    public boolean e() {
        return this.f793d != null;
    }

    public hk d(String str) {
        this.f794e = str;
        return this;
    }

    public boolean f() {
        return this.f794e != null;
    }

    public hk e(String str) {
        this.f795f = str;
        return this;
    }

    public boolean g() {
        return this.f795f != null;
    }

    public boolean h() {
        return this.f790a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hk)) {
            return m543a((hk) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m543a(hk hkVar) {
        if (hkVar == null) {
            return false;
        }
        boolean m542a = m542a();
        boolean m542a2 = hkVar.m542a();
        if ((m542a || m542a2) && !(m542a && m542a2 && this.f789a.equals(hkVar.f789a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hkVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f788a.m472a(hkVar.f788a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hkVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f791b.equals(hkVar.f791b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hkVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f792c.equals(hkVar.f792c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hkVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f793d.equals(hkVar.f793d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hkVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f794e.equals(hkVar.f794e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hkVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f795f.equals(hkVar.f795f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hkVar.h();
        if (h2 || h3) {
            return h2 && h3 && this.f790a.equals(hkVar.f790a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hk hkVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(hkVar.getClass())) {
            return getClass().getName().compareTo(hkVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m542a()).compareTo(Boolean.valueOf(hkVar.m542a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m542a() || (a9 = hs.a(this.f789a, hkVar.f789a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hkVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a8 = hs.a(this.f788a, hkVar.f788a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hkVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a7 = hs.a(this.f791b, hkVar.f791b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hkVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a6 = hs.a(this.f792c, hkVar.f792c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hkVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a5 = hs.a(this.f793d, hkVar.f793d)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hkVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a4 = hs.a(this.f794e, hkVar.f794e)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hkVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a3 = hs.a(this.f795f, hkVar.f795f)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hkVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a2 = hs.a(this.f790a, hkVar.f790a)) == 0) {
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

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                switch (mo568a.f862a) {
                    case 1:
                        if (mo568a.a == 11) {
                            this.f789a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f788a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f791b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f792c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f793d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 11) {
                            this.f794e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f795f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 15) {
                            hz mo569a = ibVar.mo569a();
                            this.f790a = new ArrayList(mo569a.f863a);
                            for (int i = 0; i < mo569a.f863a; i++) {
                                this.f790a.add(ibVar.mo573a());
                            }
                            ibVar.i();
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
        ibVar.a(f787a);
        if (this.f789a != null && m542a()) {
            ibVar.a(a);
            ibVar.a(this.f789a);
            ibVar.b();
        }
        if (this.f788a != null && b()) {
            ibVar.a(b);
            this.f788a.b(ibVar);
            ibVar.b();
        }
        if (this.f791b != null) {
            ibVar.a(c);
            ibVar.a(this.f791b);
            ibVar.b();
        }
        if (this.f792c != null) {
            ibVar.a(d);
            ibVar.a(this.f792c);
            ibVar.b();
        }
        if (this.f793d != null) {
            ibVar.a(e);
            ibVar.a(this.f793d);
            ibVar.b();
        }
        if (this.f794e != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f794e);
            ibVar.b();
        }
        if (this.f795f != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f795f);
            ibVar.b();
        }
        if (this.f790a != null && h()) {
            ibVar.a(h);
            ibVar.a(new hz((byte) 11, this.f790a.size()));
            for (String str : this.f790a) {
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
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        boolean z2 = false;
        if (m542a()) {
            sb.append("debug:");
            String str = this.f789a;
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
            gv gvVar = this.f788a;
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
        String str2 = this.f791b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f792c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f793d;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f794e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f795f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f790a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f791b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f792c == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f793d != null) {
        } else {
            throw new ic("Required field 'topic' was not present! Struct: " + toString());
        }
    }
}