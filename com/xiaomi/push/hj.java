package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class hj implements hr<hj, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public gs f774a;

    /* renamed from: a  reason: collision with other field name */
    public gv f775a;

    /* renamed from: a  reason: collision with other field name */
    public String f776a;

    /* renamed from: a  reason: collision with other field name */
    public Map<String, String> f778a;

    /* renamed from: b  reason: collision with other field name */
    public String f780b;

    /* renamed from: c  reason: collision with other field name */
    public String f781c;

    /* renamed from: d  reason: collision with other field name */
    public String f782d;

    /* renamed from: e  reason: collision with other field name */
    public String f783e;

    /* renamed from: f  reason: collision with other field name */
    public String f784f;

    /* renamed from: g  reason: collision with other field name */
    public String f785g;

    /* renamed from: h  reason: collision with other field name */
    public String f786h;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f773a = new ig("XmPushActionSendMessage");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 12, 8);
    private static final hy i = new hy("", (byte) 2, 9);
    private static final hy j = new hy("", (byte) 13, 10);
    private static final hy k = new hy("", (byte) 11, 11);
    private static final hy l = new hy("", (byte) 11, 12);

    /* renamed from: a  reason: collision with other field name */
    private BitSet f777a = new BitSet(1);

    /* renamed from: a  reason: collision with other field name */
    public boolean f779a = true;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m535a() {
        return this.f776a != null;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m537b() {
        return this.f775a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m533a() {
        return this.f780b;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m538c() {
        return this.f780b != null;
    }

    public String b() {
        return this.f781c;
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m539d() {
        return this.f781c != null;
    }

    /* renamed from: e  reason: collision with other method in class */
    public boolean m540e() {
        return this.f782d != null;
    }

    public String c() {
        return this.f783e;
    }

    /* renamed from: f  reason: collision with other method in class */
    public boolean m541f() {
        return this.f783e != null;
    }

    public String d() {
        return this.f784f;
    }

    public boolean g() {
        return this.f784f != null;
    }

    public gs a() {
        return this.f774a;
    }

    public boolean h() {
        return this.f774a != null;
    }

    public boolean i() {
        return this.f777a.get(0);
    }

    public void a(boolean z) {
        this.f777a.set(0, z);
    }

    public boolean j() {
        return this.f778a != null;
    }

    public String e() {
        return this.f785g;
    }

    public boolean k() {
        return this.f785g != null;
    }

    public String f() {
        return this.f786h;
    }

    public boolean l() {
        return this.f786h != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hj)) {
            return m536a((hj) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m536a(hj hjVar) {
        if (hjVar == null) {
            return false;
        }
        boolean m535a = m535a();
        boolean m535a2 = hjVar.m535a();
        if ((m535a || m535a2) && !(m535a && m535a2 && this.f776a.equals(hjVar.f776a))) {
            return false;
        }
        boolean m537b = m537b();
        boolean m537b2 = hjVar.m537b();
        if ((m537b || m537b2) && !(m537b && m537b2 && this.f775a.m472a(hjVar.f775a))) {
            return false;
        }
        boolean m538c = m538c();
        boolean m538c2 = hjVar.m538c();
        if ((m538c || m538c2) && !(m538c && m538c2 && this.f780b.equals(hjVar.f780b))) {
            return false;
        }
        boolean m539d = m539d();
        boolean m539d2 = hjVar.m539d();
        if ((m539d || m539d2) && !(m539d && m539d2 && this.f781c.equals(hjVar.f781c))) {
            return false;
        }
        boolean m540e = m540e();
        boolean m540e2 = hjVar.m540e();
        if ((m540e || m540e2) && !(m540e && m540e2 && this.f782d.equals(hjVar.f782d))) {
            return false;
        }
        boolean m541f = m541f();
        boolean m541f2 = hjVar.m541f();
        if ((m541f || m541f2) && !(m541f && m541f2 && this.f783e.equals(hjVar.f783e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hjVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f784f.equals(hjVar.f784f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hjVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f774a.m455a(hjVar.f774a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hjVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f779a == hjVar.f779a)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hjVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f778a.equals(hjVar.f778a))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hjVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f785g.equals(hjVar.f785g))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hjVar.l();
        if (l2 || l3) {
            return l2 && l3 && this.f786h.equals(hjVar.f786h);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hj hjVar) {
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
        if (!getClass().equals(hjVar.getClass())) {
            return getClass().getName().compareTo(hjVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m535a()).compareTo(Boolean.valueOf(hjVar.m535a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m535a() || (a13 = hs.a(this.f776a, hjVar.f776a)) == 0) {
            int compareTo2 = Boolean.valueOf(m537b()).compareTo(Boolean.valueOf(hjVar.m537b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m537b() || (a12 = hs.a(this.f775a, hjVar.f775a)) == 0) {
                int compareTo3 = Boolean.valueOf(m538c()).compareTo(Boolean.valueOf(hjVar.m538c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m538c() || (a11 = hs.a(this.f780b, hjVar.f780b)) == 0) {
                    int compareTo4 = Boolean.valueOf(m539d()).compareTo(Boolean.valueOf(hjVar.m539d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!m539d() || (a10 = hs.a(this.f781c, hjVar.f781c)) == 0) {
                        int compareTo5 = Boolean.valueOf(m540e()).compareTo(Boolean.valueOf(hjVar.m540e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!m540e() || (a9 = hs.a(this.f782d, hjVar.f782d)) == 0) {
                            int compareTo6 = Boolean.valueOf(m541f()).compareTo(Boolean.valueOf(hjVar.m541f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!m541f() || (a8 = hs.a(this.f783e, hjVar.f783e)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hjVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a7 = hs.a(this.f784f, hjVar.f784f)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hjVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a6 = hs.a(this.f774a, hjVar.f774a)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hjVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a5 = hs.a(this.f779a, hjVar.f779a)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hjVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a4 = hs.a(this.f778a, hjVar.f778a)) == 0) {
                                                int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hjVar.k()));
                                                if (compareTo11 != 0) {
                                                    return compareTo11;
                                                }
                                                if (!k() || (a3 = hs.a(this.f785g, hjVar.f785g)) == 0) {
                                                    int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hjVar.l()));
                                                    if (compareTo12 != 0) {
                                                        return compareTo12;
                                                    }
                                                    if (!l() || (a2 = hs.a(this.f786h, hjVar.f786h)) == 0) {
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
                            this.f776a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f775a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f780b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f781c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f782d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 11) {
                            this.f783e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f784f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 12) {
                            gs gsVar = new gs();
                            this.f774a = gsVar;
                            gsVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 2) {
                            this.f779a = ibVar.mo578a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 13) {
                            ia mo570a = ibVar.mo570a();
                            this.f778a = new HashMap(mo570a.f866a * 2);
                            for (int i2 = 0; i2 < mo570a.f866a; i2++) {
                                this.f778a.put(ibVar.mo573a(), ibVar.mo573a());
                            }
                            ibVar.h();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                        if (mo568a.a == 11) {
                            this.f785g = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 12:
                        if (mo568a.a == 11) {
                            this.f786h = ibVar.mo573a();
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
                m534a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m534a();
        ibVar.a(f773a);
        if (this.f776a != null && m535a()) {
            ibVar.a(a);
            ibVar.a(this.f776a);
            ibVar.b();
        }
        if (this.f775a != null && m537b()) {
            ibVar.a(b);
            this.f775a.b(ibVar);
            ibVar.b();
        }
        if (this.f780b != null) {
            ibVar.a(c);
            ibVar.a(this.f780b);
            ibVar.b();
        }
        if (this.f781c != null) {
            ibVar.a(d);
            ibVar.a(this.f781c);
            ibVar.b();
        }
        if (this.f782d != null && m540e()) {
            ibVar.a(e);
            ibVar.a(this.f782d);
            ibVar.b();
        }
        if (this.f783e != null && m541f()) {
            ibVar.a(f);
            ibVar.a(this.f783e);
            ibVar.b();
        }
        if (this.f784f != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f784f);
            ibVar.b();
        }
        if (this.f774a != null && h()) {
            ibVar.a(h);
            this.f774a.b(ibVar);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.a(this.f779a);
            ibVar.b();
        }
        if (this.f778a != null && j()) {
            ibVar.a(j);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f778a.size()));
            for (Map.Entry<String, String> entry : this.f778a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f785g != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f785g);
            ibVar.b();
        }
        if (this.f786h != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f786h);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        boolean z2 = false;
        if (m535a()) {
            sb.append("debug:");
            String str = this.f776a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m537b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f775a;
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
        String str2 = this.f780b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f781c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (m540e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f782d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m541f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f783e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f784f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("message:");
            gs gsVar = this.f774a;
            if (gsVar == null) {
                sb.append("null");
            } else {
                sb.append(gsVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f779a);
        }
        if (j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f778a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f785g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.f786h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m534a() {
        if (this.f780b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f781c != null) {
        } else {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
    }
}