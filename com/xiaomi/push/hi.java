package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class hi implements hr<hi, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f765a;

    /* renamed from: a  reason: collision with other field name */
    public gv f766a;

    /* renamed from: a  reason: collision with other field name */
    public String f767a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f768a = new BitSet(1);

    /* renamed from: b  reason: collision with other field name */
    public String f769b;

    /* renamed from: c  reason: collision with other field name */
    public String f770c;

    /* renamed from: d  reason: collision with other field name */
    public String f771d;

    /* renamed from: e  reason: collision with other field name */
    public String f772e;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f764a = new ig("XmPushActionSendFeedbackResult");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 8);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m531a() {
        return this.f767a != null;
    }

    public boolean b() {
        return this.f766a != null;
    }

    public boolean c() {
        return this.f769b != null;
    }

    public boolean d() {
        return this.f770c != null;
    }

    public boolean e() {
        return this.f768a.get(0);
    }

    public void a(boolean z) {
        this.f768a.set(0, z);
    }

    public boolean f() {
        return this.f771d != null;
    }

    public boolean g() {
        return this.f772e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hi)) {
            return m532a((hi) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m532a(hi hiVar) {
        if (hiVar == null) {
            return false;
        }
        boolean m531a = m531a();
        boolean m531a2 = hiVar.m531a();
        if ((m531a || m531a2) && !(m531a && m531a2 && this.f767a.equals(hiVar.f767a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hiVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f766a.m472a(hiVar.f766a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hiVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f769b.equals(hiVar.f769b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hiVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f770c.equals(hiVar.f770c))) || this.f765a != hiVar.f765a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hiVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f771d.equals(hiVar.f771d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hiVar.g();
        if (g2 || g3) {
            return g2 && g3 && this.f772e.equals(hiVar.f772e);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hi hiVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(hiVar.getClass())) {
            return getClass().getName().compareTo(hiVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m531a()).compareTo(Boolean.valueOf(hiVar.m531a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m531a() || (a8 = hs.a(this.f767a, hiVar.f767a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hiVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a7 = hs.a(this.f766a, hiVar.f766a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hiVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a6 = hs.a(this.f769b, hiVar.f769b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hiVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a5 = hs.a(this.f770c, hiVar.f770c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hiVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a4 = hs.a(this.f765a, hiVar.f765a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hiVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a3 = hs.a(this.f771d, hiVar.f771d)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hiVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a2 = hs.a(this.f772e, hiVar.f772e)) == 0) {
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
                        if (mo568a.a == 11) {
                            this.f767a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f766a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f769b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f770c = ibVar.mo573a();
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
                            this.f765a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f771d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f772e = ibVar.mo573a();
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
                a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f764a);
        if (this.f767a != null && m531a()) {
            ibVar.a(a);
            ibVar.a(this.f767a);
            ibVar.b();
        }
        if (this.f766a != null && b()) {
            ibVar.a(b);
            this.f766a.b(ibVar);
            ibVar.b();
        }
        if (this.f769b != null) {
            ibVar.a(c);
            ibVar.a(this.f769b);
            ibVar.b();
        }
        if (this.f770c != null) {
            ibVar.a(d);
            ibVar.a(this.f770c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f765a);
        ibVar.b();
        if (this.f771d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f771d);
            ibVar.b();
        }
        if (this.f772e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f772e);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        boolean z2 = false;
        if (m531a()) {
            sb.append("debug:");
            String str = this.f767a;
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
            gv gvVar = this.f766a;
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
        String str2 = this.f769b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f770c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f765a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f771d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f772e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f769b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f770c != null) {
        } else {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
    }
}