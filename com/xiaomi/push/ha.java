package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class ha implements hr<ha, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f657a;

    /* renamed from: a  reason: collision with other field name */
    public gv f658a;

    /* renamed from: a  reason: collision with other field name */
    public String f659a;

    /* renamed from: a  reason: collision with other field name */
    public List<String> f661a;

    /* renamed from: b  reason: collision with other field name */
    public String f663b;

    /* renamed from: c  reason: collision with other field name */
    public String f665c;

    /* renamed from: d  reason: collision with other field name */
    public String f666d;

    /* renamed from: e  reason: collision with other field name */
    public String f667e;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f656a = new ig("XmPushActionCommand");
    private static final hy a = new hy("", (byte) 12, 2);
    private static final hy b = new hy("", (byte) 11, 3);
    private static final hy c = new hy("", (byte) 11, 4);
    private static final hy d = new hy("", (byte) 11, 5);
    private static final hy e = new hy("", (byte) 15, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 9);
    private static final hy h = new hy("", (byte) 2, 10);
    private static final hy i = new hy("", (byte) 2, 11);
    private static final hy j = new hy("", (byte) 10, 12);

    /* renamed from: a  reason: collision with other field name */
    private BitSet f660a = new BitSet(3);

    /* renamed from: a  reason: collision with other field name */
    public boolean f662a = false;

    /* renamed from: b  reason: collision with other field name */
    public boolean f664b = true;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m486a() {
        return this.f658a != null;
    }

    public ha a(String str) {
        this.f659a = str;
        return this;
    }

    public boolean b() {
        return this.f659a != null;
    }

    public ha b(String str) {
        this.f663b = str;
        return this;
    }

    public boolean c() {
        return this.f663b != null;
    }

    public String a() {
        return this.f665c;
    }

    public ha c(String str) {
        this.f665c = str;
        return this;
    }

    public boolean d() {
        return this.f665c != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m485a(String str) {
        if (this.f661a == null) {
            this.f661a = new ArrayList();
        }
        this.f661a.add(str);
    }

    public boolean e() {
        return this.f661a != null;
    }

    public ha d(String str) {
        this.f666d = str;
        return this;
    }

    public boolean f() {
        return this.f666d != null;
    }

    public ha e(String str) {
        this.f667e = str;
        return this;
    }

    public boolean g() {
        return this.f667e != null;
    }

    public boolean h() {
        return this.f660a.get(0);
    }

    public void a(boolean z) {
        this.f660a.set(0, z);
    }

    public boolean i() {
        return this.f660a.get(1);
    }

    public void b(boolean z) {
        this.f660a.set(1, z);
    }

    public boolean j() {
        return this.f660a.get(2);
    }

    public void c(boolean z) {
        this.f660a.set(2, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ha)) {
            return m487a((ha) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m487a(ha haVar) {
        if (haVar == null) {
            return false;
        }
        boolean m486a = m486a();
        boolean m486a2 = haVar.m486a();
        if ((m486a || m486a2) && !(m486a && m486a2 && this.f658a.m472a(haVar.f658a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = haVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f659a.equals(haVar.f659a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = haVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f663b.equals(haVar.f663b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = haVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f665c.equals(haVar.f665c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = haVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f661a.equals(haVar.f661a))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = haVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f666d.equals(haVar.f666d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = haVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f667e.equals(haVar.f667e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = haVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f662a == haVar.f662a)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = haVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f664b == haVar.f664b)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = haVar.j();
        if (j2 || j3) {
            return j2 && j3 && this.f657a == haVar.f657a;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(ha haVar) {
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
        if (!getClass().equals(haVar.getClass())) {
            return getClass().getName().compareTo(haVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m486a()).compareTo(Boolean.valueOf(haVar.m486a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m486a() || (a11 = hs.a(this.f658a, haVar.f658a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(haVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a10 = hs.a(this.f659a, haVar.f659a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(haVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a9 = hs.a(this.f663b, haVar.f663b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(haVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a8 = hs.a(this.f665c, haVar.f665c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(haVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a7 = hs.a(this.f661a, haVar.f661a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(haVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a6 = hs.a(this.f666d, haVar.f666d)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(haVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a5 = hs.a(this.f667e, haVar.f667e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(haVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a4 = hs.a(this.f662a, haVar.f662a)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(haVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a3 = hs.a(this.f664b, haVar.f664b)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(haVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a2 = hs.a(this.f657a, haVar.f657a)) == 0) {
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
                            this.f658a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f659a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f663b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f665c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 15) {
                            hz mo569a = ibVar.mo569a();
                            this.f661a = new ArrayList(mo569a.f863a);
                            for (int i2 = 0; i2 < mo569a.f863a; i2++) {
                                this.f661a.add(ibVar.mo573a());
                            }
                            ibVar.i();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f666d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                    default:
                        ie.a(ibVar, mo568a.a);
                        break;
                    case 9:
                        if (mo568a.a == 11) {
                            this.f667e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 2) {
                            this.f662a = ibVar.mo578a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                        if (mo568a.a == 2) {
                            this.f664b = ibVar.mo578a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 12:
                        if (mo568a.a == 10) {
                            this.f657a = ibVar.mo567a();
                            c(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                }
                ibVar.g();
            } else {
                ibVar.f();
                m484a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m484a();
        ibVar.a(f656a);
        if (this.f658a != null && m486a()) {
            ibVar.a(a);
            this.f658a.b(ibVar);
            ibVar.b();
        }
        if (this.f659a != null) {
            ibVar.a(b);
            ibVar.a(this.f659a);
            ibVar.b();
        }
        if (this.f663b != null) {
            ibVar.a(c);
            ibVar.a(this.f663b);
            ibVar.b();
        }
        if (this.f665c != null) {
            ibVar.a(d);
            ibVar.a(this.f665c);
            ibVar.b();
        }
        if (this.f661a != null && e()) {
            ibVar.a(e);
            ibVar.a(new hz((byte) 11, this.f661a.size()));
            for (String str : this.f661a) {
                ibVar.a(str);
            }
            ibVar.e();
            ibVar.b();
        }
        if (this.f666d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f666d);
            ibVar.b();
        }
        if (this.f667e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f667e);
            ibVar.b();
        }
        if (h()) {
            ibVar.a(h);
            ibVar.a(this.f662a);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.a(this.f664b);
            ibVar.b();
        }
        if (j()) {
            ibVar.a(j);
            ibVar.a(this.f657a);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m486a()) {
            sb.append("target:");
            gv gvVar = this.f658a;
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
        String str = this.f659a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f663b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f665c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f661a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f666d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f667e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f662a);
        }
        if (i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f664b);
        }
        if (j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f657a);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m484a() {
        if (this.f659a == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f663b == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f665c != null) {
        } else {
            throw new ic("Required field 'cmdName' was not present! Struct: " + toString());
        }
    }
}