package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class hn implements hr<hn, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f822a;

    /* renamed from: a  reason: collision with other field name */
    public gv f823a;

    /* renamed from: a  reason: collision with other field name */
    public String f824a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f825a = new BitSet(3);

    /* renamed from: b  reason: collision with other field name */
    public long f826b;

    /* renamed from: b  reason: collision with other field name */
    public String f827b;

    /* renamed from: c  reason: collision with other field name */
    public long f828c;

    /* renamed from: c  reason: collision with other field name */
    public String f829c;

    /* renamed from: d  reason: collision with other field name */
    public String f830d;

    /* renamed from: e  reason: collision with other field name */
    public String f831e;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f821a = new ig("XmPushActionUnRegistrationResult");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 8);
    private static final hy h = new hy("", (byte) 10, 9);
    private static final hy i = new hy("", (byte) 10, 10);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m552a() {
        return this.f824a != null;
    }

    public boolean b() {
        return this.f823a != null;
    }

    public boolean c() {
        return this.f827b != null;
    }

    public boolean d() {
        return this.f829c != null;
    }

    public boolean e() {
        return this.f825a.get(0);
    }

    public void a(boolean z) {
        this.f825a.set(0, z);
    }

    public boolean f() {
        return this.f830d != null;
    }

    public String a() {
        return this.f831e;
    }

    public boolean g() {
        return this.f831e != null;
    }

    public boolean h() {
        return this.f825a.get(1);
    }

    public void b(boolean z) {
        this.f825a.set(1, z);
    }

    public boolean i() {
        return this.f825a.get(2);
    }

    public void c(boolean z) {
        this.f825a.set(2, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hn)) {
            return m553a((hn) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m553a(hn hnVar) {
        if (hnVar == null) {
            return false;
        }
        boolean m552a = m552a();
        boolean m552a2 = hnVar.m552a();
        if ((m552a || m552a2) && !(m552a && m552a2 && this.f824a.equals(hnVar.f824a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hnVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f823a.m472a(hnVar.f823a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hnVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f827b.equals(hnVar.f827b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hnVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f829c.equals(hnVar.f829c))) || this.f822a != hnVar.f822a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hnVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f830d.equals(hnVar.f830d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hnVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f831e.equals(hnVar.f831e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hnVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f826b == hnVar.f826b)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hnVar.i();
        if (i2 || i3) {
            return i2 && i3 && this.f828c == hnVar.f828c;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hn hnVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!getClass().equals(hnVar.getClass())) {
            return getClass().getName().compareTo(hnVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m552a()).compareTo(Boolean.valueOf(hnVar.m552a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m552a() || (a10 = hs.a(this.f824a, hnVar.f824a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hnVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a9 = hs.a(this.f823a, hnVar.f823a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hnVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a8 = hs.a(this.f827b, hnVar.f827b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hnVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a7 = hs.a(this.f829c, hnVar.f829c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hnVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a6 = hs.a(this.f822a, hnVar.f822a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hnVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a5 = hs.a(this.f830d, hnVar.f830d)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hnVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a4 = hs.a(this.f831e, hnVar.f831e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hnVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a3 = hs.a(this.f826b, hnVar.f826b)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hnVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a2 = hs.a(this.f828c, hnVar.f828c)) == 0) {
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
                            this.f824a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f823a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f827b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f829c = ibVar.mo573a();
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
                            this.f822a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f830d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f831e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 10) {
                            this.f826b = ibVar.mo567a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 10) {
                            this.f828c = ibVar.mo567a();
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
                if (!e()) {
                    throw new ic("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
                }
                m551a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m551a();
        ibVar.a(f821a);
        if (this.f824a != null && m552a()) {
            ibVar.a(a);
            ibVar.a(this.f824a);
            ibVar.b();
        }
        if (this.f823a != null && b()) {
            ibVar.a(b);
            this.f823a.b(ibVar);
            ibVar.b();
        }
        if (this.f827b != null) {
            ibVar.a(c);
            ibVar.a(this.f827b);
            ibVar.b();
        }
        if (this.f829c != null) {
            ibVar.a(d);
            ibVar.a(this.f829c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f822a);
        ibVar.b();
        if (this.f830d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f830d);
            ibVar.b();
        }
        if (this.f831e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f831e);
            ibVar.b();
        }
        if (h()) {
            ibVar.a(h);
            ibVar.a(this.f826b);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.a(this.f828c);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        boolean z2 = false;
        if (m552a()) {
            sb.append("debug:");
            String str = this.f824a;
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
            gv gvVar = this.f823a;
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
        String str2 = this.f827b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f829c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f822a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f830d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f831e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f826b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f828c);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m551a() {
        if (this.f827b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f829c != null) {
        } else {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
    }
}