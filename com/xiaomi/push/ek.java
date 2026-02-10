package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class ek implements hr<ek, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public byte f393a;

    /* renamed from: a  reason: collision with other field name */
    public int f394a;

    /* renamed from: a  reason: collision with other field name */
    public String f395a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f396a = new BitSet(6);

    /* renamed from: b  reason: collision with other field name */
    public int f397b;

    /* renamed from: b  reason: collision with other field name */
    public String f398b;

    /* renamed from: c  reason: collision with other field name */
    public int f399c;

    /* renamed from: c  reason: collision with other field name */
    public String f400c;

    /* renamed from: d  reason: collision with other field name */
    public int f401d;

    /* renamed from: d  reason: collision with other field name */
    public String f402d;

    /* renamed from: e  reason: collision with other field name */
    public int f403e;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f392a = new ig("StatsEvent");
    private static final hy a = new hy("", (byte) 3, 1);
    private static final hy b = new hy("", (byte) 8, 2);
    private static final hy c = new hy("", (byte) 8, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 8, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 8, 9);
    private static final hy j = new hy("", (byte) 8, 10);

    public int hashCode() {
        return 0;
    }

    public ek a(byte b2) {
        this.f393a = b2;
        a(true);
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m341a() {
        return this.f396a.get(0);
    }

    public void a(boolean z) {
        this.f396a.set(0, z);
    }

    public ek a(int i2) {
        this.f394a = i2;
        b(true);
        return this;
    }

    public boolean b() {
        return this.f396a.get(1);
    }

    public void b(boolean z) {
        this.f396a.set(1, z);
    }

    public ek b(int i2) {
        this.f397b = i2;
        c(true);
        return this;
    }

    public boolean c() {
        return this.f396a.get(2);
    }

    public void c(boolean z) {
        this.f396a.set(2, z);
    }

    public ek a(String str) {
        this.f395a = str;
        return this;
    }

    public boolean d() {
        return this.f395a != null;
    }

    public ek b(String str) {
        this.f398b = str;
        return this;
    }

    public boolean e() {
        return this.f398b != null;
    }

    public ek c(int i2) {
        this.f399c = i2;
        d(true);
        return this;
    }

    public boolean f() {
        return this.f396a.get(3);
    }

    public void d(boolean z) {
        this.f396a.set(3, z);
    }

    public ek c(String str) {
        this.f400c = str;
        return this;
    }

    public boolean g() {
        return this.f400c != null;
    }

    public ek d(String str) {
        this.f402d = str;
        return this;
    }

    public boolean h() {
        return this.f402d != null;
    }

    public ek d(int i2) {
        this.f401d = i2;
        e(true);
        return this;
    }

    public boolean i() {
        return this.f396a.get(4);
    }

    public void e(boolean z) {
        this.f396a.set(4, z);
    }

    public boolean j() {
        return this.f396a.get(5);
    }

    public void f(boolean z) {
        this.f396a.set(5, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ek)) {
            return m342a((ek) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m342a(ek ekVar) {
        if (ekVar != null && this.f393a == ekVar.f393a && this.f394a == ekVar.f394a && this.f397b == ekVar.f397b) {
            boolean d2 = d();
            boolean d3 = ekVar.d();
            if ((d2 || d3) && !(d2 && d3 && this.f395a.equals(ekVar.f395a))) {
                return false;
            }
            boolean e2 = e();
            boolean e3 = ekVar.e();
            if ((e2 || e3) && !(e2 && e3 && this.f398b.equals(ekVar.f398b))) {
                return false;
            }
            boolean f2 = f();
            boolean f3 = ekVar.f();
            if ((f2 || f3) && !(f2 && f3 && this.f399c == ekVar.f399c)) {
                return false;
            }
            boolean g2 = g();
            boolean g3 = ekVar.g();
            if ((g2 || g3) && !(g2 && g3 && this.f400c.equals(ekVar.f400c))) {
                return false;
            }
            boolean h2 = h();
            boolean h3 = ekVar.h();
            if ((h2 || h3) && !(h2 && h3 && this.f402d.equals(ekVar.f402d))) {
                return false;
            }
            boolean i2 = i();
            boolean i3 = ekVar.i();
            if ((i2 || i3) && !(i2 && i3 && this.f401d == ekVar.f401d)) {
                return false;
            }
            boolean j2 = j();
            boolean j3 = ekVar.j();
            if (j2 || j3) {
                return j2 && j3 && this.f403e == ekVar.f403e;
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(ek ekVar) {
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
        if (!getClass().equals(ekVar.getClass())) {
            return getClass().getName().compareTo(ekVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m341a()).compareTo(Boolean.valueOf(ekVar.m341a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m341a() || (a11 = hs.a(this.f393a, ekVar.f393a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ekVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a10 = hs.a(this.f394a, ekVar.f394a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ekVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a9 = hs.a(this.f397b, ekVar.f397b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ekVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a8 = hs.a(this.f395a, ekVar.f395a)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ekVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a7 = hs.a(this.f398b, ekVar.f398b)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ekVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a6 = hs.a(this.f399c, ekVar.f399c)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ekVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a5 = hs.a(this.f400c, ekVar.f400c)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ekVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a4 = hs.a(this.f402d, ekVar.f402d)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ekVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a3 = hs.a(this.f401d, ekVar.f401d)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ekVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a2 = hs.a(this.f403e, ekVar.f403e)) == 0) {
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
                    case 1:
                        if (mo568a.a == 3) {
                            this.f393a = ibVar.a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 8) {
                            this.f394a = ibVar.mo566a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 8) {
                            this.f397b = ibVar.mo566a();
                            c(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f395a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f398b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 8) {
                            this.f399c = ibVar.mo566a();
                            d(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f400c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f402d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 8) {
                            this.f401d = ibVar.mo566a();
                            e(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 8) {
                            this.f403e = ibVar.mo566a();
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
                if (!m341a()) {
                    throw new ic("Required field 'chid' was not found in serialized data! Struct: " + toString());
                } else if (!b()) {
                    throw new ic("Required field 'type' was not found in serialized data! Struct: " + toString());
                } else if (!c()) {
                    throw new ic("Required field 'value' was not found in serialized data! Struct: " + toString());
                } else {
                    a();
                    return;
                }
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f392a);
        ibVar.a(a);
        ibVar.a(this.f393a);
        ibVar.b();
        ibVar.a(b);
        ibVar.mo577a(this.f394a);
        ibVar.b();
        ibVar.a(c);
        ibVar.mo577a(this.f397b);
        ibVar.b();
        if (this.f395a != null) {
            ibVar.a(d);
            ibVar.a(this.f395a);
            ibVar.b();
        }
        if (this.f398b != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f398b);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.mo577a(this.f399c);
            ibVar.b();
        }
        if (this.f400c != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f400c);
            ibVar.b();
        }
        if (this.f402d != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f402d);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.mo577a(this.f401d);
            ibVar.b();
        }
        if (j()) {
            ibVar.a(j);
            ibVar.mo577a(this.f403e);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(");
        sb.append("chid:");
        sb.append((int) this.f393a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f394a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f397b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f395a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f398b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f399c);
        }
        if (g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f400c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f402d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f401d);
        }
        if (j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f403e);
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f395a != null) {
            return;
        }
        throw new ic("Required field 'connpt' was not present! Struct: " + toString());
    }
}