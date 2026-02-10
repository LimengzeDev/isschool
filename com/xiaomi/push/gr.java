package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class gr implements hr<gr, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public int f563a;

    /* renamed from: a  reason: collision with other field name */
    public long f564a;

    /* renamed from: a  reason: collision with other field name */
    public String f565a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f566a = new BitSet(6);

    /* renamed from: a  reason: collision with other field name */
    public boolean f567a;

    /* renamed from: b  reason: collision with other field name */
    public int f568b;

    /* renamed from: b  reason: collision with other field name */
    public boolean f569b;

    /* renamed from: c  reason: collision with other field name */
    public int f570c;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f562a = new ig("OnlineConfigItem");
    private static final hy a = new hy("", (byte) 8, 1);
    private static final hy b = new hy("", (byte) 8, 2);
    private static final hy c = new hy("", (byte) 2, 3);
    private static final hy d = new hy("", (byte) 8, 4);
    private static final hy e = new hy("", (byte) 10, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 2, 7);

    /* renamed from: a  reason: collision with other method in class */
    public void m447a() {
    }

    public int hashCode() {
        return 0;
    }

    public int a() {
        return this.f563a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m448a() {
        return this.f566a.get(0);
    }

    public void a(boolean z) {
        this.f566a.set(0, z);
    }

    public int b() {
        return this.f568b;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m450b() {
        return this.f566a.get(1);
    }

    public void b(boolean z) {
        this.f566a.set(1, z);
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m451c() {
        return this.f566a.get(2);
    }

    public void c(boolean z) {
        this.f566a.set(2, z);
    }

    public int c() {
        return this.f570c;
    }

    public boolean d() {
        return this.f566a.get(3);
    }

    public void d(boolean z) {
        this.f566a.set(3, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m445a() {
        return this.f564a;
    }

    public boolean e() {
        return this.f566a.get(4);
    }

    public void e(boolean z) {
        this.f566a.set(4, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m446a() {
        return this.f565a;
    }

    public boolean f() {
        return this.f565a != null;
    }

    public boolean g() {
        return this.f569b;
    }

    public boolean h() {
        return this.f566a.get(5);
    }

    public void f(boolean z) {
        this.f566a.set(5, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gr)) {
            return m449a((gr) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m449a(gr grVar) {
        if (grVar == null) {
            return false;
        }
        boolean m448a = m448a();
        boolean m448a2 = grVar.m448a();
        if ((m448a || m448a2) && !(m448a && m448a2 && this.f563a == grVar.f563a)) {
            return false;
        }
        boolean m450b = m450b();
        boolean m450b2 = grVar.m450b();
        if ((m450b || m450b2) && !(m450b && m450b2 && this.f568b == grVar.f568b)) {
            return false;
        }
        boolean m451c = m451c();
        boolean m451c2 = grVar.m451c();
        if ((m451c || m451c2) && !(m451c && m451c2 && this.f567a == grVar.f567a)) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = grVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f570c == grVar.f570c)) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = grVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f564a == grVar.f564a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = grVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f565a.equals(grVar.f565a))) {
            return false;
        }
        boolean h = h();
        boolean h2 = grVar.h();
        if (h || h2) {
            return h && h2 && this.f569b == grVar.f569b;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gr grVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(grVar.getClass())) {
            return getClass().getName().compareTo(grVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m448a()).compareTo(Boolean.valueOf(grVar.m448a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m448a() || (a8 = hs.a(this.f563a, grVar.f563a)) == 0) {
            int compareTo2 = Boolean.valueOf(m450b()).compareTo(Boolean.valueOf(grVar.m450b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m450b() || (a7 = hs.a(this.f568b, grVar.f568b)) == 0) {
                int compareTo3 = Boolean.valueOf(m451c()).compareTo(Boolean.valueOf(grVar.m451c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m451c() || (a6 = hs.a(this.f567a, grVar.f567a)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(grVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a5 = hs.a(this.f570c, grVar.f570c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(grVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a4 = hs.a(this.f564a, grVar.f564a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(grVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a3 = hs.a(this.f565a, grVar.f565a)) == 0) {
                                int compareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(grVar.h()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!h() || (a2 = hs.a(this.f569b, grVar.f569b)) == 0) {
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

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                switch (mo568a.f862a) {
                    case 1:
                        if (mo568a.a == 8) {
                            this.f563a = ibVar.mo566a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 8) {
                            this.f568b = ibVar.mo566a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 2) {
                            this.f567a = ibVar.mo578a();
                            c(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 8) {
                            this.f570c = ibVar.mo566a();
                            d(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 10) {
                            this.f564a = ibVar.mo567a();
                            e(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 11) {
                            this.f565a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 2) {
                            this.f569b = ibVar.mo578a();
                            f(true);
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
                m447a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m447a();
        ibVar.a(f562a);
        if (m448a()) {
            ibVar.a(a);
            ibVar.mo577a(this.f563a);
            ibVar.b();
        }
        if (m450b()) {
            ibVar.a(b);
            ibVar.mo577a(this.f568b);
            ibVar.b();
        }
        if (m451c()) {
            ibVar.a(c);
            ibVar.a(this.f567a);
            ibVar.b();
        }
        if (d()) {
            ibVar.a(d);
            ibVar.mo577a(this.f570c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f564a);
            ibVar.b();
        }
        if (this.f565a != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f565a);
            ibVar.b();
        }
        if (h()) {
            ibVar.a(g);
            ibVar.a(this.f569b);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        boolean z2 = false;
        if (m448a()) {
            sb.append("key:");
            sb.append(this.f563a);
            z = false;
        } else {
            z = true;
        }
        if (m450b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f568b);
            z = false;
        }
        if (m451c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f567a);
            z = false;
        }
        if (d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f570c);
            z = false;
        }
        if (e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f564a);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f565a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        } else {
            z2 = z;
        }
        if (h()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f569b);
        }
        sb.append(")");
        return sb.toString();
    }
}