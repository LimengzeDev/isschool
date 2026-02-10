package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class el implements hr<el, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public String f405a;

    /* renamed from: a  reason: collision with other field name */
    public List<ek> f406a;

    /* renamed from: b  reason: collision with other field name */
    public String f407b;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f404a = new ig("StatsEvents");
    private static final hy a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 11, 2);
    private static final hy c = new hy("", (byte) 15, 3);

    public int hashCode() {
        return 0;
    }

    public el() {
    }

    public el(String str, List<ek> list) {
        this();
        this.f405a = str;
        this.f406a = list;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m343a() {
        return this.f405a != null;
    }

    public el a(String str) {
        this.f407b = str;
        return this;
    }

    public boolean b() {
        return this.f407b != null;
    }

    public boolean c() {
        return this.f406a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof el)) {
            return m344a((el) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m344a(el elVar) {
        if (elVar == null) {
            return false;
        }
        boolean m343a = m343a();
        boolean m343a2 = elVar.m343a();
        if ((m343a || m343a2) && !(m343a && m343a2 && this.f405a.equals(elVar.f405a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = elVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f407b.equals(elVar.f407b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = elVar.c();
        if (c2 || c3) {
            return c2 && c3 && this.f406a.equals(elVar.f406a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(el elVar) {
        int a2;
        int a3;
        int a4;
        if (!getClass().equals(elVar.getClass())) {
            return getClass().getName().compareTo(elVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m343a()).compareTo(Boolean.valueOf(elVar.m343a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m343a() || (a4 = hs.a(this.f405a, elVar.f405a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(elVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a3 = hs.a(this.f407b, elVar.f407b)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(elVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a2 = hs.a(this.f406a, elVar.f406a)) == 0) {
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
            if (mo568a.a != 0) {
                short s = mo568a.f862a;
                if (s != 1) {
                    if (s != 2) {
                        if (s == 3) {
                            if (mo568a.a == 15) {
                                hz mo569a = ibVar.mo569a();
                                this.f406a = new ArrayList(mo569a.f863a);
                                for (int i = 0; i < mo569a.f863a; i++) {
                                    ek ekVar = new ek();
                                    ekVar.a(ibVar);
                                    this.f406a.add(ekVar);
                                }
                                ibVar.i();
                            } else {
                                ie.a(ibVar, mo568a.a);
                            }
                        } else {
                            ie.a(ibVar, mo568a.a);
                        }
                    } else if (mo568a.a == 11) {
                        this.f407b = ibVar.mo573a();
                    } else {
                        ie.a(ibVar, mo568a.a);
                    }
                } else if (mo568a.a == 11) {
                    this.f405a = ibVar.mo573a();
                } else {
                    ie.a(ibVar, mo568a.a);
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
        ibVar.a(f404a);
        if (this.f405a != null) {
            ibVar.a(a);
            ibVar.a(this.f405a);
            ibVar.b();
        }
        if (this.f407b != null && b()) {
            ibVar.a(b);
            ibVar.a(this.f407b);
            ibVar.b();
        }
        if (this.f406a != null) {
            ibVar.a(c);
            ibVar.a(new hz((byte) 12, this.f406a.size()));
            for (ek ekVar : this.f406a) {
                ekVar.b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(");
        sb.append("uuid:");
        String str = this.f405a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f407b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("events:");
        List<ek> list = this.f406a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f405a == null) {
            throw new ic("Required field 'uuid' was not present! Struct: " + toString());
        } else if (this.f406a != null) {
        } else {
            throw new ic("Required field 'events' was not present! Struct: " + toString());
        }
    }
}