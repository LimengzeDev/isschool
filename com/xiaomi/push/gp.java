package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class gp implements hr<gp, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public int f556a;

    /* renamed from: a  reason: collision with other field name */
    public gm f557a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f558a = new BitSet(1);

    /* renamed from: a  reason: collision with other field name */
    public List<gr> f559a;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f555a = new ig("NormalConfig");
    private static final hy a = new hy("", (byte) 8, 1);
    private static final hy b = new hy("", (byte) 15, 2);
    private static final hy c = new hy("", (byte) 8, 3);

    public int hashCode() {
        return 0;
    }

    public int a() {
        return this.f556a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m443a() {
        return this.f558a.get(0);
    }

    public void a(boolean z) {
        this.f558a.set(0, z);
    }

    public boolean b() {
        return this.f559a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public gm m441a() {
        return this.f557a;
    }

    public boolean c() {
        return this.f557a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gp)) {
            return m444a((gp) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m444a(gp gpVar) {
        if (gpVar != null && this.f556a == gpVar.f556a) {
            boolean b2 = b();
            boolean b3 = gpVar.b();
            if ((b2 || b3) && !(b2 && b3 && this.f559a.equals(gpVar.f559a))) {
                return false;
            }
            boolean c2 = c();
            boolean c3 = gpVar.c();
            if (c2 || c3) {
                return c2 && c3 && this.f557a.equals(gpVar.f557a);
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gp gpVar) {
        int a2;
        int a3;
        int a4;
        if (!getClass().equals(gpVar.getClass())) {
            return getClass().getName().compareTo(gpVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m443a()).compareTo(Boolean.valueOf(gpVar.m443a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m443a() || (a4 = hs.a(this.f556a, gpVar.f556a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gpVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a3 = hs.a(this.f559a, gpVar.f559a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gpVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a2 = hs.a(this.f557a, gpVar.f557a)) == 0) {
                    return 0;
                }
                return a2;
            }
            return a3;
        }
        return a4;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a == 0) {
                break;
            }
            short s = mo568a.f862a;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3) {
                        if (mo568a.a == 8) {
                            this.f557a = gm.a(ibVar.mo566a());
                        } else {
                            ie.a(ibVar, mo568a.a);
                        }
                    } else {
                        ie.a(ibVar, mo568a.a);
                    }
                } else if (mo568a.a == 15) {
                    hz mo569a = ibVar.mo569a();
                    this.f559a = new ArrayList(mo569a.f863a);
                    for (int i = 0; i < mo569a.f863a; i++) {
                        gr grVar = new gr();
                        grVar.a(ibVar);
                        this.f559a.add(grVar);
                    }
                    ibVar.i();
                } else {
                    ie.a(ibVar, mo568a.a);
                }
            } else if (mo568a.a == 8) {
                this.f556a = ibVar.mo566a();
                a(true);
            } else {
                ie.a(ibVar, mo568a.a);
            }
            ibVar.g();
        }
        ibVar.f();
        if (!m443a()) {
            throw new ic("Required field 'version' was not found in serialized data! Struct: " + toString());
        }
        m442a();
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m442a();
        ibVar.a(f555a);
        ibVar.a(a);
        ibVar.mo577a(this.f556a);
        ibVar.b();
        if (this.f559a != null) {
            ibVar.a(b);
            ibVar.a(new hz((byte) 12, this.f559a.size()));
            for (gr grVar : this.f559a) {
                grVar.b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        if (this.f557a != null && c()) {
            ibVar.a(c);
            ibVar.mo577a(this.f557a.a());
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f556a);
        sb.append(", ");
        sb.append("configItems:");
        List<gr> list = this.f559a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (c()) {
            sb.append(", ");
            sb.append("type:");
            gm gmVar = this.f557a;
            if (gmVar == null) {
                sb.append("null");
            } else {
                sb.append(gmVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m442a() {
        if (this.f559a != null) {
            return;
        }
        throw new ic("Required field 'configItems' was not present! Struct: " + toString());
    }
}