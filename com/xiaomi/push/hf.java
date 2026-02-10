package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class hf implements hr<hf, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f695a;

    /* renamed from: a  reason: collision with other field name */
    public gv f696a;

    /* renamed from: a  reason: collision with other field name */
    public String f697a;

    /* renamed from: a  reason: collision with other field name */
    public ByteBuffer f698a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f699a;

    /* renamed from: a  reason: collision with other field name */
    public Map<String, String> f700a;

    /* renamed from: a  reason: collision with other field name */
    public boolean f701a;

    /* renamed from: b  reason: collision with other field name */
    public String f702b;

    /* renamed from: b  reason: collision with other field name */
    public boolean f703b;

    /* renamed from: c  reason: collision with other field name */
    public String f704c;

    /* renamed from: d  reason: collision with other field name */
    public String f705d;

    /* renamed from: e  reason: collision with other field name */
    public String f706e;

    /* renamed from: f  reason: collision with other field name */
    public String f707f;

    /* renamed from: g  reason: collision with other field name */
    public String f708g;

    /* renamed from: h  reason: collision with other field name */
    public String f709h;

    /* renamed from: i  reason: collision with other field name */
    public String f710i;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f694a = new ig("XmPushActionNotification");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 2, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 13, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 11, 12);
    private static final hy l = new hy("", (byte) 11, 13);
    private static final hy m = new hy("", (byte) 11, 14);
    private static final hy n = new hy("", (byte) 10, 15);
    private static final hy o = new hy("", (byte) 2, 20);

    public int hashCode() {
        return 0;
    }

    public hf() {
        this.f699a = new BitSet(3);
        this.f701a = true;
        this.f703b = false;
    }

    public hf(String str, boolean z) {
        this();
        this.f702b = str;
        this.f701a = z;
        m512a(true);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m513a() {
        return this.f697a != null;
    }

    public gv a() {
        return this.f696a;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m516b() {
        return this.f696a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m509a() {
        return this.f702b;
    }

    public hf a(String str) {
        this.f702b = str;
        return this;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m517c() {
        return this.f702b != null;
    }

    public String b() {
        return this.f704c;
    }

    public hf b(String str) {
        this.f704c = str;
        return this;
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m518d() {
        return this.f704c != null;
    }

    public String c() {
        return this.f705d;
    }

    public hf c(String str) {
        this.f705d = str;
        return this;
    }

    public boolean e() {
        return this.f705d != null;
    }

    public hf a(boolean z) {
        this.f701a = z;
        m512a(true);
        return this;
    }

    public boolean f() {
        return this.f699a.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m512a(boolean z) {
        this.f699a.set(0, z);
    }

    public boolean g() {
        return this.f706e != null;
    }

    public void a(String str, String str2) {
        if (this.f700a == null) {
            this.f700a = new HashMap();
        }
        this.f700a.put(str, str2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public Map<String, String> m510a() {
        return this.f700a;
    }

    public hf a(Map<String, String> map) {
        this.f700a = map;
        return this;
    }

    public boolean h() {
        return this.f700a != null;
    }

    public String d() {
        return this.f707f;
    }

    public hf d(String str) {
        this.f707f = str;
        return this;
    }

    public boolean i() {
        return this.f707f != null;
    }

    public boolean j() {
        return this.f708g != null;
    }

    public boolean k() {
        return this.f709h != null;
    }

    public boolean l() {
        return this.f710i != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m515a() {
        a(hs.a(this.f698a));
        return this.f698a.array();
    }

    public hf a(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
        return this;
    }

    public hf a(ByteBuffer byteBuffer) {
        this.f698a = byteBuffer;
        return this;
    }

    public boolean m() {
        return this.f698a != null;
    }

    public boolean n() {
        return this.f699a.get(1);
    }

    public void b(boolean z) {
        this.f699a.set(1, z);
    }

    public boolean o() {
        return this.f699a.get(2);
    }

    public void c(boolean z) {
        this.f699a.set(2, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hf)) {
            return m514a((hf) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m514a(hf hfVar) {
        if (hfVar == null) {
            return false;
        }
        boolean m513a = m513a();
        boolean m513a2 = hfVar.m513a();
        if ((m513a || m513a2) && !(m513a && m513a2 && this.f697a.equals(hfVar.f697a))) {
            return false;
        }
        boolean m516b = m516b();
        boolean m516b2 = hfVar.m516b();
        if ((m516b || m516b2) && !(m516b && m516b2 && this.f696a.m472a(hfVar.f696a))) {
            return false;
        }
        boolean m517c = m517c();
        boolean m517c2 = hfVar.m517c();
        if ((m517c || m517c2) && !(m517c && m517c2 && this.f702b.equals(hfVar.f702b))) {
            return false;
        }
        boolean m518d = m518d();
        boolean m518d2 = hfVar.m518d();
        if ((m518d || m518d2) && !(m518d && m518d2 && this.f704c.equals(hfVar.f704c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hfVar.e();
        if (((e2 || e3) && !(e2 && e3 && this.f705d.equals(hfVar.f705d))) || this.f701a != hfVar.f701a) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hfVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f706e.equals(hfVar.f706e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hfVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f700a.equals(hfVar.f700a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hfVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f707f.equals(hfVar.f707f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hfVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f708g.equals(hfVar.f708g))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hfVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f709h.equals(hfVar.f709h))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hfVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f710i.equals(hfVar.f710i))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = hfVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f698a.equals(hfVar.f698a))) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = hfVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f695a == hfVar.f695a)) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = hfVar.o();
        if (o2 || o3) {
            return o2 && o3 && this.f703b == hfVar.f703b;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hf hfVar) {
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
        int a14;
        int a15;
        int a16;
        if (!getClass().equals(hfVar.getClass())) {
            return getClass().getName().compareTo(hfVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m513a()).compareTo(Boolean.valueOf(hfVar.m513a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m513a() || (a16 = hs.a(this.f697a, hfVar.f697a)) == 0) {
            int compareTo2 = Boolean.valueOf(m516b()).compareTo(Boolean.valueOf(hfVar.m516b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m516b() || (a15 = hs.a(this.f696a, hfVar.f696a)) == 0) {
                int compareTo3 = Boolean.valueOf(m517c()).compareTo(Boolean.valueOf(hfVar.m517c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m517c() || (a14 = hs.a(this.f702b, hfVar.f702b)) == 0) {
                    int compareTo4 = Boolean.valueOf(m518d()).compareTo(Boolean.valueOf(hfVar.m518d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!m518d() || (a13 = hs.a(this.f704c, hfVar.f704c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hfVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a12 = hs.a(this.f705d, hfVar.f705d)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hfVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a11 = hs.a(this.f701a, hfVar.f701a)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hfVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a10 = hs.a(this.f706e, hfVar.f706e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hfVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a9 = hs.a(this.f700a, hfVar.f700a)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hfVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a8 = hs.a(this.f707f, hfVar.f707f)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hfVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a7 = hs.a(this.f708g, hfVar.f708g)) == 0) {
                                                int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hfVar.k()));
                                                if (compareTo11 != 0) {
                                                    return compareTo11;
                                                }
                                                if (!k() || (a6 = hs.a(this.f709h, hfVar.f709h)) == 0) {
                                                    int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hfVar.l()));
                                                    if (compareTo12 != 0) {
                                                        return compareTo12;
                                                    }
                                                    if (!l() || (a5 = hs.a(this.f710i, hfVar.f710i)) == 0) {
                                                        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hfVar.m()));
                                                        if (compareTo13 != 0) {
                                                            return compareTo13;
                                                        }
                                                        if (!m() || (a4 = hs.a(this.f698a, hfVar.f698a)) == 0) {
                                                            int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hfVar.n()));
                                                            if (compareTo14 != 0) {
                                                                return compareTo14;
                                                            }
                                                            if (!n() || (a3 = hs.a(this.f695a, hfVar.f695a)) == 0) {
                                                                int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hfVar.o()));
                                                                if (compareTo15 != 0) {
                                                                    return compareTo15;
                                                                }
                                                                if (!o() || (a2 = hs.a(this.f703b, hfVar.f703b)) == 0) {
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
                return a14;
            }
            return a15;
        }
        return a16;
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
                            this.f697a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f696a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f702b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f704c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f705d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 2) {
                            this.f701a = ibVar.mo578a();
                            m512a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f706e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 13) {
                            ia mo570a = ibVar.mo570a();
                            this.f700a = new HashMap(mo570a.f866a * 2);
                            for (int i2 = 0; i2 < mo570a.f866a; i2++) {
                                this.f700a.put(ibVar.mo573a(), ibVar.mo573a());
                            }
                            ibVar.h();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 11) {
                            this.f707f = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 11) {
                            this.f708g = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    default:
                        ie.a(ibVar, mo568a.a);
                        break;
                    case 12:
                        if (mo568a.a == 11) {
                            this.f709h = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 13:
                        if (mo568a.a == 11) {
                            this.f710i = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 14:
                        if (mo568a.a == 11) {
                            this.f698a = ibVar.mo574a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 15:
                        if (mo568a.a == 10) {
                            this.f695a = ibVar.mo567a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 20:
                        if (mo568a.a == 2) {
                            this.f703b = ibVar.mo578a();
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
                if (!f()) {
                    throw new ic("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
                }
                m511a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m511a();
        ibVar.a(f694a);
        if (this.f697a != null && m513a()) {
            ibVar.a(a);
            ibVar.a(this.f697a);
            ibVar.b();
        }
        if (this.f696a != null && m516b()) {
            ibVar.a(b);
            this.f696a.b(ibVar);
            ibVar.b();
        }
        if (this.f702b != null) {
            ibVar.a(c);
            ibVar.a(this.f702b);
            ibVar.b();
        }
        if (this.f704c != null && m518d()) {
            ibVar.a(d);
            ibVar.a(this.f704c);
            ibVar.b();
        }
        if (this.f705d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f705d);
            ibVar.b();
        }
        ibVar.a(f);
        ibVar.a(this.f701a);
        ibVar.b();
        if (this.f706e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f706e);
            ibVar.b();
        }
        if (this.f700a != null && h()) {
            ibVar.a(h);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f700a.size()));
            for (Map.Entry<String, String> entry : this.f700a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f707f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f707f);
            ibVar.b();
        }
        if (this.f708g != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f708g);
            ibVar.b();
        }
        if (this.f709h != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f709h);
            ibVar.b();
        }
        if (this.f710i != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f710i);
            ibVar.b();
        }
        if (this.f698a != null && m()) {
            ibVar.a(m);
            ibVar.a(this.f698a);
            ibVar.b();
        }
        if (n()) {
            ibVar.a(n);
            ibVar.a(this.f695a);
            ibVar.b();
        }
        if (o()) {
            ibVar.a(o);
            ibVar.a(this.f703b);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        boolean z2 = false;
        if (m513a()) {
            sb.append("debug:");
            String str = this.f697a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m516b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f696a;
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
        String str2 = this.f702b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (m518d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f704c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f705d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f701a);
        if (g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f706e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f700a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f707f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f708g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f709h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f710i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f698a;
            if (byteBuffer == null) {
                sb.append("null");
            } else {
                hs.a(byteBuffer, sb);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f695a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.f703b);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m511a() {
        if (this.f702b != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }
}