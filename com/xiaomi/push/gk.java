package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class gk implements hr<gk, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f532a;

    /* renamed from: a  reason: collision with other field name */
    public String f533a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f534a = new BitSet(3);

    /* renamed from: a  reason: collision with other field name */
    public Map<String, String> f535a;

    /* renamed from: a  reason: collision with other field name */
    public boolean f536a;

    /* renamed from: b  reason: collision with other field name */
    public long f537b;

    /* renamed from: b  reason: collision with other field name */
    public String f538b;

    /* renamed from: c  reason: collision with other field name */
    public String f539c;

    /* renamed from: d  reason: collision with other field name */
    public String f540d;

    /* renamed from: e  reason: collision with other field name */
    public String f541e;

    /* renamed from: f  reason: collision with other field name */
    public String f542f;

    /* renamed from: g  reason: collision with other field name */
    public String f543g;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f531a = new ig("ClientUploadDataItem");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 11, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 10, 4);
    private static final hy e = new hy("", (byte) 10, 5);
    private static final hy f = new hy("", (byte) 2, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 13, 10);
    private static final hy k = new hy("", (byte) 11, 11);

    /* renamed from: a  reason: collision with other method in class */
    public void m430a() {
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m428a() {
        return this.f533a;
    }

    public gk a(String str) {
        this.f533a = str;
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m432a() {
        return this.f533a != null;
    }

    public gk b(String str) {
        this.f538b = str;
        return this;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m434b() {
        return this.f538b != null;
    }

    public String b() {
        return this.f539c;
    }

    public gk c(String str) {
        this.f539c = str;
        return this;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m435c() {
        return this.f539c != null;
    }

    public gk a(long j2) {
        this.f532a = j2;
        m431a(true);
        return this;
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m436d() {
        return this.f534a.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m431a(boolean z) {
        this.f534a.set(0, z);
    }

    public long a() {
        return this.f537b;
    }

    public gk b(long j2) {
        this.f537b = j2;
        b(true);
        return this;
    }

    /* renamed from: e  reason: collision with other method in class */
    public boolean m437e() {
        return this.f534a.get(1);
    }

    public void b(boolean z) {
        this.f534a.set(1, z);
    }

    public gk a(boolean z) {
        this.f536a = z;
        c(true);
        return this;
    }

    public boolean f() {
        return this.f534a.get(2);
    }

    public void c(boolean z) {
        this.f534a.set(2, z);
    }

    public gk d(String str) {
        this.f540d = str;
        return this;
    }

    public boolean g() {
        return this.f540d != null;
    }

    public String c() {
        return this.f541e;
    }

    public gk e(String str) {
        this.f541e = str;
        return this;
    }

    public boolean h() {
        return this.f541e != null;
    }

    public String d() {
        return this.f542f;
    }

    public gk f(String str) {
        this.f542f = str;
        return this;
    }

    public boolean i() {
        return this.f542f != null;
    }

    public void a(String str, String str2) {
        if (this.f535a == null) {
            this.f535a = new HashMap();
        }
        this.f535a.put(str, str2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public Map<String, String> m429a() {
        return this.f535a;
    }

    public gk a(Map<String, String> map) {
        this.f535a = map;
        return this;
    }

    public boolean j() {
        return this.f535a != null;
    }

    public String e() {
        return this.f543g;
    }

    public gk g(String str) {
        this.f543g = str;
        return this;
    }

    public boolean k() {
        return this.f543g != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gk)) {
            return m433a((gk) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m433a(gk gkVar) {
        if (gkVar == null) {
            return false;
        }
        boolean m432a = m432a();
        boolean m432a2 = gkVar.m432a();
        if ((m432a || m432a2) && !(m432a && m432a2 && this.f533a.equals(gkVar.f533a))) {
            return false;
        }
        boolean m434b = m434b();
        boolean m434b2 = gkVar.m434b();
        if ((m434b || m434b2) && !(m434b && m434b2 && this.f538b.equals(gkVar.f538b))) {
            return false;
        }
        boolean m435c = m435c();
        boolean m435c2 = gkVar.m435c();
        if ((m435c || m435c2) && !(m435c && m435c2 && this.f539c.equals(gkVar.f539c))) {
            return false;
        }
        boolean m436d = m436d();
        boolean m436d2 = gkVar.m436d();
        if ((m436d || m436d2) && !(m436d && m436d2 && this.f532a == gkVar.f532a)) {
            return false;
        }
        boolean m437e = m437e();
        boolean m437e2 = gkVar.m437e();
        if ((m437e || m437e2) && !(m437e && m437e2 && this.f537b == gkVar.f537b)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gkVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f536a == gkVar.f536a)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gkVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f540d.equals(gkVar.f540d))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gkVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f541e.equals(gkVar.f541e))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gkVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f542f.equals(gkVar.f542f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gkVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f535a.equals(gkVar.f535a))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = gkVar.k();
        if (k2 || k3) {
            return k2 && k3 && this.f543g.equals(gkVar.f543g);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gk gkVar) {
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
        if (!getClass().equals(gkVar.getClass())) {
            return getClass().getName().compareTo(gkVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m432a()).compareTo(Boolean.valueOf(gkVar.m432a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m432a() || (a12 = hs.a(this.f533a, gkVar.f533a)) == 0) {
            int compareTo2 = Boolean.valueOf(m434b()).compareTo(Boolean.valueOf(gkVar.m434b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m434b() || (a11 = hs.a(this.f538b, gkVar.f538b)) == 0) {
                int compareTo3 = Boolean.valueOf(m435c()).compareTo(Boolean.valueOf(gkVar.m435c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m435c() || (a10 = hs.a(this.f539c, gkVar.f539c)) == 0) {
                    int compareTo4 = Boolean.valueOf(m436d()).compareTo(Boolean.valueOf(gkVar.m436d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!m436d() || (a9 = hs.a(this.f532a, gkVar.f532a)) == 0) {
                        int compareTo5 = Boolean.valueOf(m437e()).compareTo(Boolean.valueOf(gkVar.m437e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!m437e() || (a8 = hs.a(this.f537b, gkVar.f537b)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gkVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a7 = hs.a(this.f536a, gkVar.f536a)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gkVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a6 = hs.a(this.f540d, gkVar.f540d)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gkVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a5 = hs.a(this.f541e, gkVar.f541e)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gkVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a4 = hs.a(this.f542f, gkVar.f542f)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gkVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a3 = hs.a(this.f535a, gkVar.f535a)) == 0) {
                                                int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gkVar.k()));
                                                if (compareTo11 != 0) {
                                                    return compareTo11;
                                                }
                                                if (!k() || (a2 = hs.a(this.f543g, gkVar.f543g)) == 0) {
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

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                switch (mo568a.f862a) {
                    case 1:
                        if (mo568a.a == 11) {
                            this.f533a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 11) {
                            this.f538b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f539c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 10) {
                            this.f532a = ibVar.mo567a();
                            m431a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 10) {
                            this.f537b = ibVar.mo567a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 2) {
                            this.f536a = ibVar.mo578a();
                            c(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f540d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f541e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 11) {
                            this.f542f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 13) {
                            ia mo570a = ibVar.mo570a();
                            this.f535a = new HashMap(mo570a.f866a * 2);
                            for (int i2 = 0; i2 < mo570a.f866a; i2++) {
                                this.f535a.put(ibVar.mo573a(), ibVar.mo573a());
                            }
                            ibVar.h();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                        if (mo568a.a == 11) {
                            this.f543g = ibVar.mo573a();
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
                m430a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m430a();
        ibVar.a(f531a);
        if (this.f533a != null && m432a()) {
            ibVar.a(a);
            ibVar.a(this.f533a);
            ibVar.b();
        }
        if (this.f538b != null && m434b()) {
            ibVar.a(b);
            ibVar.a(this.f538b);
            ibVar.b();
        }
        if (this.f539c != null && m435c()) {
            ibVar.a(c);
            ibVar.a(this.f539c);
            ibVar.b();
        }
        if (m436d()) {
            ibVar.a(d);
            ibVar.a(this.f532a);
            ibVar.b();
        }
        if (m437e()) {
            ibVar.a(e);
            ibVar.a(this.f537b);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.a(this.f536a);
            ibVar.b();
        }
        if (this.f540d != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f540d);
            ibVar.b();
        }
        if (this.f541e != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f541e);
            ibVar.b();
        }
        if (this.f542f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f542f);
            ibVar.b();
        }
        if (this.f535a != null && j()) {
            ibVar.a(j);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f535a.size()));
            for (Map.Entry<String, String> entry : this.f535a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f543g != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f543g);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        boolean z2 = false;
        if (m432a()) {
            sb.append("channel:");
            String str = this.f533a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m434b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f538b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        }
        if (m435c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f539c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        }
        if (m436d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f532a);
            z = false;
        }
        if (m437e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f537b);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f536a);
            z = false;
        }
        if (g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f540d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f541e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
            z = false;
        }
        if (i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f542f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
            z = false;
        }
        if (j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f535a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        } else {
            z2 = z;
        }
        if (k()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f543g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}