package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

public class hc implements hr<hc, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public gg f681a;

    /* renamed from: a  reason: collision with other field name */
    public gt f682a;

    /* renamed from: a  reason: collision with other field name */
    public gv f683a;

    /* renamed from: a  reason: collision with other field name */
    public String f684a;

    /* renamed from: a  reason: collision with other field name */
    public ByteBuffer f685a;

    /* renamed from: b  reason: collision with other field name */
    public String f688b;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f680a = new ig("XmPushActionContainer");
    private static final hy a = new hy("", (byte) 8, 1);
    private static final hy b = new hy("", (byte) 2, 2);
    private static final hy c = new hy("", (byte) 2, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 12, 7);
    private static final hy h = new hy("", (byte) 12, 8);

    /* renamed from: a  reason: collision with other field name */
    private BitSet f686a = new BitSet(2);

    /* renamed from: a  reason: collision with other field name */
    public boolean f687a = true;

    /* renamed from: b  reason: collision with other field name */
    public boolean f689b = true;

    public int hashCode() {
        return 0;
    }

    public gg a() {
        return this.f681a;
    }

    public hc a(gg ggVar) {
        this.f681a = ggVar;
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m498a() {
        return this.f681a != null;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m502b() {
        return this.f687a;
    }

    public hc a(boolean z) {
        this.f687a = z;
        m497a(true);
        return this;
    }

    public boolean c() {
        return this.f686a.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m497a(boolean z) {
        this.f686a.set(0, z);
    }

    public hc b(boolean z) {
        this.f689b = z;
        m501b(true);
        return this;
    }

    public boolean d() {
        return this.f686a.get(1);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m501b(boolean z) {
        this.f686a.set(1, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m500a() {
        a(hs.a(this.f685a));
        return this.f685a.array();
    }

    public hc a(ByteBuffer byteBuffer) {
        this.f685a = byteBuffer;
        return this;
    }

    public boolean e() {
        return this.f685a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m495a() {
        return this.f684a;
    }

    public hc a(String str) {
        this.f684a = str;
        return this;
    }

    public boolean f() {
        return this.f684a != null;
    }

    public String b() {
        return this.f688b;
    }

    public hc b(String str) {
        this.f688b = str;
        return this;
    }

    public boolean g() {
        return this.f688b != null;
    }

    public hc a(gv gvVar) {
        this.f683a = gvVar;
        return this;
    }

    public boolean h() {
        return this.f683a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public gt m494a() {
        return this.f682a;
    }

    public hc a(gt gtVar) {
        this.f682a = gtVar;
        return this;
    }

    public boolean i() {
        return this.f682a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hc)) {
            return m499a((hc) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m499a(hc hcVar) {
        if (hcVar == null) {
            return false;
        }
        boolean m498a = m498a();
        boolean m498a2 = hcVar.m498a();
        if (((!m498a && !m498a2) || (m498a && m498a2 && this.f681a.equals(hcVar.f681a))) && this.f687a == hcVar.f687a && this.f689b == hcVar.f689b) {
            boolean e2 = e();
            boolean e3 = hcVar.e();
            if ((e2 || e3) && !(e2 && e3 && this.f685a.equals(hcVar.f685a))) {
                return false;
            }
            boolean f2 = f();
            boolean f3 = hcVar.f();
            if ((f2 || f3) && !(f2 && f3 && this.f684a.equals(hcVar.f684a))) {
                return false;
            }
            boolean g2 = g();
            boolean g3 = hcVar.g();
            if ((g2 || g3) && !(g2 && g3 && this.f688b.equals(hcVar.f688b))) {
                return false;
            }
            boolean h2 = h();
            boolean h3 = hcVar.h();
            if ((h2 || h3) && !(h2 && h3 && this.f683a.m472a(hcVar.f683a))) {
                return false;
            }
            boolean i = i();
            boolean i2 = hcVar.i();
            if (i || i2) {
                return i && i2 && this.f682a.m464a(hcVar.f682a);
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hc hcVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(hcVar.getClass())) {
            return getClass().getName().compareTo(hcVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m498a()).compareTo(Boolean.valueOf(hcVar.m498a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m498a() || (a9 = hs.a(this.f681a, hcVar.f681a)) == 0) {
            int compareTo2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hcVar.c()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!c() || (a8 = hs.a(this.f687a, hcVar.f687a)) == 0) {
                int compareTo3 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hcVar.d()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!d() || (a7 = hs.a(this.f689b, hcVar.f689b)) == 0) {
                    int compareTo4 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hcVar.e()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!e() || (a6 = hs.a(this.f685a, hcVar.f685a)) == 0) {
                        int compareTo5 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hcVar.f()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!f() || (a5 = hs.a(this.f684a, hcVar.f684a)) == 0) {
                            int compareTo6 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hcVar.g()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!g() || (a4 = hs.a(this.f688b, hcVar.f688b)) == 0) {
                                int compareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hcVar.h()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!h() || (a3 = hs.a(this.f683a, hcVar.f683a)) == 0) {
                                    int compareTo8 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hcVar.i()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!i() || (a2 = hs.a(this.f682a, hcVar.f682a)) == 0) {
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
                        if (mo568a.a == 8) {
                            this.f681a = gg.a(ibVar.mo566a());
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 2) {
                            this.f687a = ibVar.mo578a();
                            m497a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 2) {
                            this.f689b = ibVar.mo578a();
                            m501b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f685a = ibVar.mo574a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f684a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 11) {
                            this.f688b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 12) {
                            gv gvVar = new gv();
                            this.f683a = gvVar;
                            gvVar.a(ibVar);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 12) {
                            gt gtVar = new gt();
                            this.f682a = gtVar;
                            gtVar.a(ibVar);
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
                if (!c()) {
                    throw new ic("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                } else if (!d()) {
                    throw new ic("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
                } else {
                    m496a();
                    return;
                }
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m496a();
        ibVar.a(f680a);
        if (this.f681a != null) {
            ibVar.a(a);
            ibVar.mo577a(this.f681a.a());
            ibVar.b();
        }
        ibVar.a(b);
        ibVar.a(this.f687a);
        ibVar.b();
        ibVar.a(c);
        ibVar.a(this.f689b);
        ibVar.b();
        if (this.f685a != null) {
            ibVar.a(d);
            ibVar.a(this.f685a);
            ibVar.b();
        }
        if (this.f684a != null && f()) {
            ibVar.a(e);
            ibVar.a(this.f684a);
            ibVar.b();
        }
        if (this.f688b != null && g()) {
            ibVar.a(f);
            ibVar.a(this.f688b);
            ibVar.b();
        }
        if (this.f683a != null) {
            ibVar.a(g);
            this.f683a.b(ibVar);
            ibVar.b();
        }
        if (this.f682a != null && i()) {
            ibVar.a(h);
            this.f682a.b(ibVar);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        gg ggVar = this.f681a;
        if (ggVar == null) {
            sb.append("null");
        } else {
            sb.append(ggVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f687a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f689b);
        if (f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f684a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f688b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        gv gvVar = this.f683a;
        if (gvVar == null) {
            sb.append("null");
        } else {
            sb.append(gvVar);
        }
        if (i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            gt gtVar = this.f682a;
            if (gtVar == null) {
                sb.append("null");
            } else {
                sb.append(gtVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m496a() {
        if (this.f681a == null) {
            throw new ic("Required field 'action' was not present! Struct: " + toString());
        } else if (this.f685a == null) {
            throw new ic("Required field 'pushAction' was not present! Struct: " + toString());
        } else if (this.f683a != null) {
        } else {
            throw new ic("Required field 'target' was not present! Struct: " + toString());
        }
    }
}