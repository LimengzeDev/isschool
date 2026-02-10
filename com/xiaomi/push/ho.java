package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ho implements hr<ho, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public gv f833a;

    /* renamed from: a  reason: collision with other field name */
    public String f834a;

    /* renamed from: a  reason: collision with other field name */
    public List<String> f835a;

    /* renamed from: b  reason: collision with other field name */
    public String f836b;

    /* renamed from: c  reason: collision with other field name */
    public String f837c;

    /* renamed from: d  reason: collision with other field name */
    public String f838d;

    /* renamed from: e  reason: collision with other field name */
    public String f839e;

    /* renamed from: f  reason: collision with other field name */
    public String f840f;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f832a = new ig("XmPushActionUnSubscription");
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
    public boolean m554a() {
        return this.f834a != null;
    }

    public boolean b() {
        return this.f833a != null;
    }

    public ho a(String str) {
        this.f836b = str;
        return this;
    }

    public boolean c() {
        return this.f836b != null;
    }

    public ho b(String str) {
        this.f837c = str;
        return this;
    }

    public boolean d() {
        return this.f837c != null;
    }

    public ho c(String str) {
        this.f838d = str;
        return this;
    }

    public boolean e() {
        return this.f838d != null;
    }

    public ho d(String str) {
        this.f839e = str;
        return this;
    }

    public boolean f() {
        return this.f839e != null;
    }

    public ho e(String str) {
        this.f840f = str;
        return this;
    }

    public boolean g() {
        return this.f840f != null;
    }

    public boolean h() {
        return this.f835a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ho)) {
            return m555a((ho) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m555a(ho hoVar) {
        if (hoVar == null) {
            return false;
        }
        boolean m554a = m554a();
        boolean m554a2 = hoVar.m554a();
        if ((m554a || m554a2) && !(m554a && m554a2 && this.f834a.equals(hoVar.f834a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hoVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f833a.m472a(hoVar.f833a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hoVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f836b.equals(hoVar.f836b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hoVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f837c.equals(hoVar.f837c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hoVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f838d.equals(hoVar.f838d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hoVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f839e.equals(hoVar.f839e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hoVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f840f.equals(hoVar.f840f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hoVar.h();
        if (h2 || h3) {
            return h2 && h3 && this.f835a.equals(hoVar.f835a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(ho hoVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(hoVar.getClass())) {
            return getClass().getName().compareTo(hoVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m554a()).compareTo(Boolean.valueOf(hoVar.m554a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m554a() || (a9 = hs.a(this.f834a, hoVar.f834a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hoVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a8 = hs.a(this.f833a, hoVar.f833a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hoVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a7 = hs.a(this.f836b, hoVar.f836b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hoVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a6 = hs.a(this.f837c, hoVar.f837c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hoVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a5 = hs.a(this.f838d, hoVar.f838d)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hoVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a4 = hs.a(this.f839e, hoVar.f839e)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hoVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a3 = hs.a(this.f840f, hoVar.f840f)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hoVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a2 = hs.a(this.f835a, hoVar.f835a)) == 0) {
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
                            this.f834a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f833a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f836b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f837c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f838d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 11) {
                            this.f839e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f840f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 15) {
                            hz mo569a = ibVar.mo569a();
                            this.f835a = new ArrayList(mo569a.f863a);
                            for (int i = 0; i < mo569a.f863a; i++) {
                                this.f835a.add(ibVar.mo573a());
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
        ibVar.a(f832a);
        if (this.f834a != null && m554a()) {
            ibVar.a(a);
            ibVar.a(this.f834a);
            ibVar.b();
        }
        if (this.f833a != null && b()) {
            ibVar.a(b);
            this.f833a.b(ibVar);
            ibVar.b();
        }
        if (this.f836b != null) {
            ibVar.a(c);
            ibVar.a(this.f836b);
            ibVar.b();
        }
        if (this.f837c != null) {
            ibVar.a(d);
            ibVar.a(this.f837c);
            ibVar.b();
        }
        if (this.f838d != null) {
            ibVar.a(e);
            ibVar.a(this.f838d);
            ibVar.b();
        }
        if (this.f839e != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f839e);
            ibVar.b();
        }
        if (this.f840f != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f840f);
            ibVar.b();
        }
        if (this.f835a != null && h()) {
            ibVar.a(h);
            ibVar.a(new hz((byte) 11, this.f835a.size()));
            for (String str : this.f835a) {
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
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        boolean z2 = false;
        if (m554a()) {
            sb.append("debug:");
            String str = this.f834a;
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
            gv gvVar = this.f833a;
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
        String str2 = this.f836b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f837c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f838d;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f839e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f840f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f835a;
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
        if (this.f836b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f837c == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f838d != null) {
        } else {
            throw new ic("Required field 'topic' was not present! Struct: " + toString());
        }
    }
}