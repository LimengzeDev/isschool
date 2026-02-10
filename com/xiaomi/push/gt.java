package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class gt implements hr<gt, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public int f592a;

    /* renamed from: a  reason: collision with other field name */
    public long f593a;

    /* renamed from: a  reason: collision with other field name */
    public String f594a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f595a;

    /* renamed from: a  reason: collision with other field name */
    public Map<String, String> f596a;

    /* renamed from: a  reason: collision with other field name */
    public boolean f597a;

    /* renamed from: b  reason: collision with other field name */
    public int f598b;

    /* renamed from: b  reason: collision with other field name */
    public String f599b;

    /* renamed from: b  reason: collision with other field name */
    public Map<String, String> f600b;

    /* renamed from: c  reason: collision with other field name */
    public int f601c;

    /* renamed from: c  reason: collision with other field name */
    public String f602c;

    /* renamed from: c  reason: collision with other field name */
    public Map<String, String> f603c;

    /* renamed from: d  reason: collision with other field name */
    public String f604d;

    /* renamed from: e  reason: collision with other field name */
    public String f605e;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f591a = new ig("PushMetaInfo");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 10, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 8, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 8, 8);
    private static final hy i = new hy("", (byte) 8, 9);
    private static final hy j = new hy("", (byte) 13, 10);
    private static final hy k = new hy("", (byte) 13, 11);
    private static final hy l = new hy("", (byte) 2, 12);
    private static final hy m = new hy("", (byte) 13, 13);

    public int hashCode() {
        return 0;
    }

    public gt() {
        this.f595a = new BitSet(5);
        this.f597a = false;
    }

    public gt(gt gtVar) {
        BitSet bitSet = new BitSet(5);
        this.f595a = bitSet;
        bitSet.clear();
        this.f595a.or(gtVar.f595a);
        if (gtVar.m463a()) {
            this.f594a = gtVar.f594a;
        }
        this.f593a = gtVar.f593a;
        if (gtVar.m469c()) {
            this.f599b = gtVar.f599b;
        }
        if (gtVar.m470d()) {
            this.f602c = gtVar.f602c;
        }
        if (gtVar.e()) {
            this.f604d = gtVar.f604d;
        }
        this.f592a = gtVar.f592a;
        if (gtVar.g()) {
            this.f605e = gtVar.f605e;
        }
        this.f598b = gtVar.f598b;
        this.f601c = gtVar.f601c;
        if (gtVar.j()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, String> entry : gtVar.f596a.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            this.f596a = hashMap;
        }
        if (gtVar.k()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry<String, String> entry2 : gtVar.f600b.entrySet()) {
                hashMap2.put(entry2.getKey(), entry2.getValue());
            }
            this.f600b = hashMap2;
        }
        this.f597a = gtVar.f597a;
        if (gtVar.n()) {
            HashMap hashMap3 = new HashMap();
            for (Map.Entry<String, String> entry3 : gtVar.f603c.entrySet()) {
                hashMap3.put(entry3.getKey(), entry3.getValue());
            }
            this.f603c = hashMap3;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public gt m459a() {
        return new gt(this);
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m460a() {
        return this.f594a;
    }

    public gt a(String str) {
        this.f594a = str;
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m463a() {
        return this.f594a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m458a() {
        return this.f593a;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m467b() {
        return this.f595a.get(0);
    }

    public void a(boolean z) {
        this.f595a.set(0, z);
    }

    /* renamed from: b  reason: collision with other method in class */
    public String m465b() {
        return this.f599b;
    }

    public gt b(String str) {
        this.f599b = str;
        return this;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m469c() {
        return this.f599b != null;
    }

    /* renamed from: c  reason: collision with other method in class */
    public String m468c() {
        return this.f602c;
    }

    public gt c(String str) {
        this.f602c = str;
        return this;
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m470d() {
        return this.f602c != null;
    }

    public String d() {
        return this.f604d;
    }

    public gt d(String str) {
        this.f604d = str;
        return this;
    }

    public boolean e() {
        return this.f604d != null;
    }

    public int a() {
        return this.f592a;
    }

    public gt a(int i2) {
        this.f592a = i2;
        b(true);
        return this;
    }

    public boolean f() {
        return this.f595a.get(1);
    }

    public void b(boolean z) {
        this.f595a.set(1, z);
    }

    public boolean g() {
        return this.f605e != null;
    }

    public int b() {
        return this.f598b;
    }

    public gt b(int i2) {
        this.f598b = i2;
        c(true);
        return this;
    }

    public boolean h() {
        return this.f595a.get(2);
    }

    public void c(boolean z) {
        this.f595a.set(2, z);
    }

    public int c() {
        return this.f601c;
    }

    public gt c(int i2) {
        this.f601c = i2;
        d(true);
        return this;
    }

    public boolean i() {
        return this.f595a.get(3);
    }

    public void d(boolean z) {
        this.f595a.set(3, z);
    }

    public void a(String str, String str2) {
        if (this.f596a == null) {
            this.f596a = new HashMap();
        }
        this.f596a.put(str, str2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public Map<String, String> m461a() {
        return this.f596a;
    }

    public gt a(Map<String, String> map) {
        this.f596a = map;
        return this;
    }

    public boolean j() {
        return this.f596a != null;
    }

    public void b(String str, String str2) {
        if (this.f600b == null) {
            this.f600b = new HashMap();
        }
        this.f600b.put(str, str2);
    }

    /* renamed from: b  reason: collision with other method in class */
    public Map<String, String> m466b() {
        return this.f600b;
    }

    public boolean k() {
        return this.f600b != null;
    }

    public boolean l() {
        return this.f597a;
    }

    public boolean m() {
        return this.f595a.get(4);
    }

    public void e(boolean z) {
        this.f595a.set(4, z);
    }

    public boolean n() {
        return this.f603c != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gt)) {
            return m464a((gt) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m464a(gt gtVar) {
        if (gtVar == null) {
            return false;
        }
        boolean m463a = m463a();
        boolean m463a2 = gtVar.m463a();
        if (((m463a || m463a2) && !(m463a && m463a2 && this.f594a.equals(gtVar.f594a))) || this.f593a != gtVar.f593a) {
            return false;
        }
        boolean m469c = m469c();
        boolean m469c2 = gtVar.m469c();
        if ((m469c || m469c2) && !(m469c && m469c2 && this.f599b.equals(gtVar.f599b))) {
            return false;
        }
        boolean m470d = m470d();
        boolean m470d2 = gtVar.m470d();
        if ((m470d || m470d2) && !(m470d && m470d2 && this.f602c.equals(gtVar.f602c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = gtVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f604d.equals(gtVar.f604d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gtVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f592a == gtVar.f592a)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gtVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f605e.equals(gtVar.f605e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gtVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f598b == gtVar.f598b)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gtVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f601c == gtVar.f601c)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gtVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f596a.equals(gtVar.f596a))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = gtVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f600b.equals(gtVar.f600b))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = gtVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f597a == gtVar.f597a)) {
            return false;
        }
        boolean n = n();
        boolean n2 = gtVar.n();
        if (n || n2) {
            return n && n2 && this.f603c.equals(gtVar.f603c);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gt gtVar) {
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
        if (!getClass().equals(gtVar.getClass())) {
            return getClass().getName().compareTo(gtVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m463a()).compareTo(Boolean.valueOf(gtVar.m463a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m463a() || (a14 = hs.a(this.f594a, gtVar.f594a)) == 0) {
            int compareTo2 = Boolean.valueOf(m467b()).compareTo(Boolean.valueOf(gtVar.m467b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!m467b() || (a13 = hs.a(this.f593a, gtVar.f593a)) == 0) {
                int compareTo3 = Boolean.valueOf(m469c()).compareTo(Boolean.valueOf(gtVar.m469c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!m469c() || (a12 = hs.a(this.f599b, gtVar.f599b)) == 0) {
                    int compareTo4 = Boolean.valueOf(m470d()).compareTo(Boolean.valueOf(gtVar.m470d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!m470d() || (a11 = hs.a(this.f602c, gtVar.f602c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gtVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a10 = hs.a(this.f604d, gtVar.f604d)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gtVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a9 = hs.a(this.f592a, gtVar.f592a)) == 0) {
                                int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gtVar.g()));
                                if (compareTo7 != 0) {
                                    return compareTo7;
                                }
                                if (!g() || (a8 = hs.a(this.f605e, gtVar.f605e)) == 0) {
                                    int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gtVar.h()));
                                    if (compareTo8 != 0) {
                                        return compareTo8;
                                    }
                                    if (!h() || (a7 = hs.a(this.f598b, gtVar.f598b)) == 0) {
                                        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gtVar.i()));
                                        if (compareTo9 != 0) {
                                            return compareTo9;
                                        }
                                        if (!i() || (a6 = hs.a(this.f601c, gtVar.f601c)) == 0) {
                                            int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gtVar.j()));
                                            if (compareTo10 != 0) {
                                                return compareTo10;
                                            }
                                            if (!j() || (a5 = hs.a(this.f596a, gtVar.f596a)) == 0) {
                                                int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gtVar.k()));
                                                if (compareTo11 != 0) {
                                                    return compareTo11;
                                                }
                                                if (!k() || (a4 = hs.a(this.f600b, gtVar.f600b)) == 0) {
                                                    int compareTo12 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(gtVar.m()));
                                                    if (compareTo12 != 0) {
                                                        return compareTo12;
                                                    }
                                                    if (!m() || (a3 = hs.a(this.f597a, gtVar.f597a)) == 0) {
                                                        int compareTo13 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(gtVar.n()));
                                                        if (compareTo13 != 0) {
                                                            return compareTo13;
                                                        }
                                                        if (!n() || (a2 = hs.a(this.f603c, gtVar.f603c)) == 0) {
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

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                int i2 = 0;
                switch (mo568a.f862a) {
                    case 1:
                        if (mo568a.a == 11) {
                            this.f594a = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 2:
                        if (mo568a.a == 10) {
                            this.f593a = ibVar.mo567a();
                            a(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 3:
                        if (mo568a.a == 11) {
                            this.f599b = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 4:
                        if (mo568a.a == 11) {
                            this.f602c = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 5:
                        if (mo568a.a == 11) {
                            this.f604d = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 6:
                        if (mo568a.a == 8) {
                            this.f592a = ibVar.mo566a();
                            b(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 7:
                        if (mo568a.a == 11) {
                            this.f605e = ibVar.mo573a();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 8:
                        if (mo568a.a == 8) {
                            this.f598b = ibVar.mo566a();
                            c(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 9:
                        if (mo568a.a == 8) {
                            this.f601c = ibVar.mo566a();
                            d(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 10:
                        if (mo568a.a == 13) {
                            ia mo570a = ibVar.mo570a();
                            this.f596a = new HashMap(mo570a.f866a * 2);
                            while (i2 < mo570a.f866a) {
                                this.f596a.put(ibVar.mo573a(), ibVar.mo573a());
                                i2++;
                            }
                            ibVar.h();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 11:
                        if (mo568a.a == 13) {
                            ia mo570a2 = ibVar.mo570a();
                            this.f600b = new HashMap(mo570a2.f866a * 2);
                            while (i2 < mo570a2.f866a) {
                                this.f600b.put(ibVar.mo573a(), ibVar.mo573a());
                                i2++;
                            }
                            ibVar.h();
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 12:
                        if (mo568a.a == 2) {
                            this.f597a = ibVar.mo578a();
                            e(true);
                            break;
                        } else {
                            ie.a(ibVar, mo568a.a);
                            break;
                        }
                    case 13:
                        if (mo568a.a == 13) {
                            ia mo570a3 = ibVar.mo570a();
                            this.f603c = new HashMap(mo570a3.f866a * 2);
                            while (i2 < mo570a3.f866a) {
                                this.f603c.put(ibVar.mo573a(), ibVar.mo573a());
                                i2++;
                            }
                            ibVar.h();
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
                if (!m467b()) {
                    throw new ic("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
                }
                m462a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m462a();
        ibVar.a(f591a);
        if (this.f594a != null) {
            ibVar.a(a);
            ibVar.a(this.f594a);
            ibVar.b();
        }
        ibVar.a(b);
        ibVar.a(this.f593a);
        ibVar.b();
        if (this.f599b != null && m469c()) {
            ibVar.a(c);
            ibVar.a(this.f599b);
            ibVar.b();
        }
        if (this.f602c != null && m470d()) {
            ibVar.a(d);
            ibVar.a(this.f602c);
            ibVar.b();
        }
        if (this.f604d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f604d);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.mo577a(this.f592a);
            ibVar.b();
        }
        if (this.f605e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f605e);
            ibVar.b();
        }
        if (h()) {
            ibVar.a(h);
            ibVar.mo577a(this.f598b);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.mo577a(this.f601c);
            ibVar.b();
        }
        if (this.f596a != null && j()) {
            ibVar.a(j);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f596a.size()));
            for (Map.Entry<String, String> entry : this.f596a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f600b != null && k()) {
            ibVar.a(k);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f600b.size()));
            for (Map.Entry<String, String> entry2 : this.f600b.entrySet()) {
                ibVar.a(entry2.getKey());
                ibVar.a(entry2.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (m()) {
            ibVar.a(l);
            ibVar.a(this.f597a);
            ibVar.b();
        }
        if (this.f603c != null && n()) {
            ibVar.a(m);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f603c.size()));
            for (Map.Entry<String, String> entry3 : this.f603c.entrySet()) {
                ibVar.a(entry3.getKey());
                ibVar.a(entry3.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f594a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(com.xiaomi.push.service.aj.a(str));
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f593a);
        if (m469c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f599b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m470d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f602c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f604d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f592a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f605e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f598b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f601c);
        }
        if (j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f596a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f600b;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f597a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f603c;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m462a() {
        if (this.f594a != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }
}