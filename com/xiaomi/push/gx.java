package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class gx implements hr<gx, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public gv f640a;

    /* renamed from: a  reason: collision with other field name */
    public String f641a;

    /* renamed from: a  reason: collision with other field name */
    public Map<String, String> f643a;

    /* renamed from: b  reason: collision with other field name */
    public String f644b;

    /* renamed from: c  reason: collision with other field name */
    public String f645c;

    /* renamed from: d  reason: collision with other field name */
    public String f646d;

    /* renamed from: e  reason: collision with other field name */
    public String f647e;

    /* renamed from: f  reason: collision with other field name */
    public String f648f;

    /* renamed from: g  reason: collision with other field name */
    public String f649g;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f638a = new ig("XmPushActionAckNotification");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 10, 7);
    private static final hy g = new hy("", (byte) 11, 8);
    private static final hy h = new hy("", (byte) 13, 9);
    private static final hy i = new hy("", (byte) 11, 10);
    private static final hy j = new hy("", (byte) 11, 11);

    /* renamed from: a  reason: collision with other field name */
    private BitSet f642a = new BitSet(1);

    /* renamed from: a  reason: collision with other field name */
    public long f639a = 0;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m477a() {
        return this.f641a != null;
    }

    public gx a(gv gvVar) {
        this.f640a = gvVar;
        return this;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m479b() {
        return this.f640a != null;
    }

    public String a() {
        return this.f644b;
    }

    public gx a(String str) {
        this.f644b = str;
        return this;
    }

    public boolean c() {
        return this.f644b != null;
    }

    public gx b(String str) {
        this.f645c = str;
        return this;
    }

    public boolean d() {
        return this.f645c != null;
    }

    public String b() {
        return this.f646d;
    }

    public gx c(String str) {
        this.f646d = str;
        return this;
    }

    public boolean e() {
        return this.f646d != null;
    }

    public gx a(long j2) {
        this.f639a = j2;
        a(true);
        return this;
    }

    public boolean f() {
        return this.f642a.get(0);
    }

    public void a(boolean z) {
        this.f642a.set(0, z);
    }

    public gx d(String str) {
        this.f647e = str;
        return this;
    }

    public boolean g() {
        return this.f647e != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Map<String, String> m475a() {
        return this.f643a;
    }

    public boolean h() {
        return this.f643a != null;
    }

    public gx e(String str) {
        this.f648f = str;
        return this;
    }

    public boolean i() {
        return this.f648f != null;
    }

    public boolean j() {
        return this.f649g != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gx)) {
            return m478a((gx) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m478a(gx gxVar) {
        if (gxVar == null) {
            return false;
        }
        boolean m477a = m477a();
        boolean m477a2 = gxVar.m477a();
        if ((m477a || m477a2) && !(m477a && m477a2 && this.f641a.equals(gxVar.f641a))) {
            return false;
        }
        boolean m479b = m479b();
        boolean m479b2 = gxVar.m479b();
        if ((m479b || m479b2) && !(m479b && m479b2 && this.f640a.m472a(gxVar.f640a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = gxVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f644b.equals(gxVar.f644b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = gxVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f645c.equals(gxVar.f645c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = gxVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f646d.equals(gxVar.f646d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gxVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f639a == gxVar.f639a)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gxVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f647e.equals(gxVar.f647e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gxVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f643a.equals(gxVar.f643a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gxVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f648f.equals(gxVar.f648f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gxVar.j();
        if (j2 || j3) {
            return j2 && j3 && this.f649g.equals(gxVar.f649g);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gx gxVar) {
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
        if (!getClass().equals(gxVar.getClass())) {
            return getClass().getName().compareTo(gxVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m477a()).compareTo(Boolean.valueOf(gxVar.m477a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m477a() || (a11 = hs.a(this.f641a, gxVar.f641a)) == 0) {
            int compareTo2 = Boolean.valueOf(m479b()).compareTo(Boolean.valueOf(gxVar.m479b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m479b() || (a10 = hs.a(this.f640a, gxVar.f640a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gxVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a9 = hs.a(this.f644b, gxVar.f644b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gxVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a8 = hs.a(this.f645c, gxVar.f645c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gxVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a7 = hs.a(this.f646d, gxVar.f646d)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gxVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a6 = hs.a(this.f639a, gxVar.f639a)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gxVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a5 = hs.a(this.f647e, gxVar.f647e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gxVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a4 = hs.a(this.f643a, gxVar.f643a)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gxVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a3 = hs.a(this.f648f, gxVar.f648f)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gxVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a2 = hs.a(this.f649g, gxVar.f649g)) == 0) {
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
                        if (mo568a.a == 11) {
                            this.f641a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f640a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f644b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f645c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f646d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                    default:
                        ie.a(ibVar, mo568a.a);
                        break;
                    case 7:
                        if (mo568a.a == 10) {
                            this.f639a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 11) {
                            this.f647e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 13) {
                            ia mo570a = ibVar.mo570a();
                            this.f643a = new HashMap(mo570a.f866a * 2);
                            for (int i2 = 0; i2 < mo570a.f866a; i2++) {
                                this.f643a.put(ibVar.mo573a(), ibVar.mo573a());
                            }
                            ibVar.h();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 11) {
                            this.f648f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                        if (mo568a.a == 11) {
                            this.f649g = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                }
                ibVar.g();
            } else {
                ibVar.f();
                m476a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m476a();
        ibVar.a(f638a);
        if (this.f641a != null && m477a()) {
            ibVar.a(a);
            ibVar.a(this.f641a);
            ibVar.b();
        }
        if (this.f640a != null && m479b()) {
            ibVar.a(b);
            this.f640a.b(ibVar);
            ibVar.b();
        }
        if (this.f644b != null) {
            ibVar.a(c);
            ibVar.a(this.f644b);
            ibVar.b();
        }
        if (this.f645c != null && d()) {
            ibVar.a(d);
            ibVar.a(this.f645c);
            ibVar.b();
        }
        if (this.f646d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f646d);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.a(this.f639a);
            ibVar.b();
        }
        if (this.f647e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f647e);
            ibVar.b();
        }
        if (this.f643a != null && h()) {
            ibVar.a(h);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f643a.size()));
            for (Map.Entry<String, String> entry : this.f643a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f648f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f648f);
            ibVar.b();
        }
        if (this.f649g != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f649g);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        boolean z2 = false;
        if (m477a()) {
            sb.append("debug:");
            String str = this.f641a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m479b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f640a;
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
        String str2 = this.f644b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f645c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f646d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f639a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f647e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f643a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f648f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f649g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m476a() {
        if (this.f644b != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }
}