package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class hb implements hr<hb, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f669a;

    /* renamed from: a  reason: collision with other field name */
    public gv f670a;

    /* renamed from: a  reason: collision with other field name */
    public String f671a;

    /* renamed from: a  reason: collision with other field name */
    public List<String> f673a;

    /* renamed from: b  reason: collision with other field name */
    public String f675b;

    /* renamed from: c  reason: collision with other field name */
    public String f676c;

    /* renamed from: d  reason: collision with other field name */
    public String f677d;

    /* renamed from: e  reason: collision with other field name */
    public String f678e;

    /* renamed from: f  reason: collision with other field name */
    public String f679f;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f668a = new ig("XmPushActionCommandResult");
    private static final hy a = new hy("", (byte) 12, 2);
    private static final hy b = new hy("", (byte) 11, 3);
    private static final hy c = new hy("", (byte) 11, 4);
    private static final hy d = new hy("", (byte) 11, 5);
    private static final hy e = new hy("", (byte) 10, 7);
    private static final hy f = new hy("", (byte) 11, 8);
    private static final hy g = new hy("", (byte) 11, 9);
    private static final hy h = new hy("", (byte) 15, 10);
    private static final hy i = new hy("", (byte) 11, 12);
    private static final hy j = new hy("", (byte) 2, 13);

    /* renamed from: a  reason: collision with other field name */
    private BitSet f672a = new BitSet(2);

    /* renamed from: a  reason: collision with other field name */
    public boolean f674a = true;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m490a() {
        return this.f670a != null;
    }

    public String a() {
        return this.f671a;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m492b() {
        return this.f671a != null;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m493c() {
        return this.f675b != null;
    }

    public String b() {
        return this.f676c;
    }

    public boolean d() {
        return this.f676c != null;
    }

    public boolean e() {
        return this.f672a.get(0);
    }

    public void a(boolean z) {
        this.f672a.set(0, z);
    }

    public boolean f() {
        return this.f677d != null;
    }

    public boolean g() {
        return this.f678e != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public List<String> m488a() {
        return this.f673a;
    }

    public boolean h() {
        return this.f673a != null;
    }

    public String c() {
        return this.f679f;
    }

    public boolean i() {
        return this.f679f != null;
    }

    public boolean j() {
        return this.f672a.get(1);
    }

    public void b(boolean z) {
        this.f672a.set(1, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hb)) {
            return m491a((hb) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m491a(hb hbVar) {
        if (hbVar == null) {
            return false;
        }
        boolean m490a = m490a();
        boolean m490a2 = hbVar.m490a();
        if ((m490a || m490a2) && !(m490a && m490a2 && this.f670a.m472a(hbVar.f670a))) {
            return false;
        }
        boolean m492b = m492b();
        boolean m492b2 = hbVar.m492b();
        if ((m492b || m492b2) && !(m492b && m492b2 && this.f671a.equals(hbVar.f671a))) {
            return false;
        }
        boolean m493c = m493c();
        boolean m493c2 = hbVar.m493c();
        if ((m493c || m493c2) && !(m493c && m493c2 && this.f675b.equals(hbVar.f675b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hbVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f676c.equals(hbVar.f676c))) || this.f669a != hbVar.f669a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hbVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f677d.equals(hbVar.f677d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hbVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f678e.equals(hbVar.f678e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hbVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f673a.equals(hbVar.f673a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hbVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f679f.equals(hbVar.f679f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hbVar.j();
        if (j2 || j3) {
            return j2 && j3 && this.f674a == hbVar.f674a;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hb hbVar) {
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
        if (!getClass().equals(hbVar.getClass())) {
            return getClass().getName().compareTo(hbVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m490a()).compareTo(Boolean.valueOf(hbVar.m490a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m490a() || (a11 = hs.a(this.f670a, hbVar.f670a)) == 0) {
            int compareTo2 = Boolean.valueOf(m492b()).compareTo(Boolean.valueOf(hbVar.m492b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m492b() || (a10 = hs.a(this.f671a, hbVar.f671a)) == 0) {
                int compareTo3 = Boolean.valueOf(m493c()).compareTo(Boolean.valueOf(hbVar.m493c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m493c() || (a9 = hs.a(this.f675b, hbVar.f675b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hbVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a8 = hs.a(this.f676c, hbVar.f676c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hbVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a7 = hs.a(this.f669a, hbVar.f669a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hbVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a6 = hs.a(this.f677d, hbVar.f677d)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hbVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a5 = hs.a(this.f678e, hbVar.f678e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hbVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a4 = hs.a(this.f673a, hbVar.f673a)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hbVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a3 = hs.a(this.f679f, hbVar.f679f)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hbVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a2 = hs.a(this.f674a, hbVar.f674a)) == 0) {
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

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                switch (mo568a.f862a) {
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f670a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f671a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f675b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f676c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                    case 11:
                    default:
                        ie.a(ibVar, mo568a.a);
                        break;
                    case 7:
                        if (mo568a.a == 10) {
                            this.f669a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f677d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 11) {
                            this.f678e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 15) {
                            hz mo569a = ibVar.mo569a();
                            this.f673a = new ArrayList(mo569a.f863a);
                            for (int i2 = 0; i2 < mo569a.f863a; i2++) {
                                this.f673a.add(ibVar.mo573a());
                            }
                            ibVar.i();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 12:
                        if (mo568a.a == 11) {
                            this.f679f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 13:
                        if (mo568a.a == 2) {
                            this.f674a = ibVar.mo578a();
                            b(true);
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
                m489a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m489a();
        ibVar.a(f668a);
        if (this.f670a != null && m490a()) {
            ibVar.a(a);
            this.f670a.b(ibVar);
            ibVar.b();
        }
        if (this.f671a != null) {
            ibVar.a(b);
            ibVar.a(this.f671a);
            ibVar.b();
        }
        if (this.f675b != null) {
            ibVar.a(c);
            ibVar.a(this.f675b);
            ibVar.b();
        }
        if (this.f676c != null) {
            ibVar.a(d);
            ibVar.a(this.f676c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f669a);
        ibVar.b();
        if (this.f677d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f677d);
            ibVar.b();
        }
        if (this.f678e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f678e);
            ibVar.b();
        }
        if (this.f673a != null && h()) {
            ibVar.a(h);
            ibVar.a(new hz((byte) 11, this.f673a.size()));
            for (String str : this.f673a) {
                ibVar.a(str);
            }
            ibVar.e();
            ibVar.b();
        }
        if (this.f679f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f679f);
            ibVar.b();
        }
        if (j()) {
            ibVar.a(j);
            ibVar.a(this.f674a);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m490a()) {
            sb.append("target:");
            gv gvVar = this.f670a;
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
        String str = this.f671a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f675b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f676c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f669a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f677d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f678e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f673a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f679f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f674a);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m489a() {
        if (this.f671a == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f675b == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f676c != null) {
        } else {
            throw new ic("Required field 'cmdName' was not present! Struct: " + toString());
        }
    }
}