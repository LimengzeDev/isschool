package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class gj implements hr<gj, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public List<gk> f530a;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f529a = new ig("ClientUploadData");
    private static final hy a = new hy("", (byte) 15, 1);

    public int hashCode() {
        return 0;
    }

    public int a() {
        List<gk> list = this.f530a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void a(gk gkVar) {
        if (this.f530a == null) {
            this.f530a = new ArrayList();
        }
        this.f530a.add(gkVar);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m426a() {
        return this.f530a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gj)) {
            return m427a((gj) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m427a(gj gjVar) {
        if (gjVar == null) {
            return false;
        }
        boolean m426a = m426a();
        boolean m426a2 = gjVar.m426a();
        if (m426a || m426a2) {
            return m426a && m426a2 && this.f530a.equals(gjVar.f530a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gj gjVar) {
        int a2;
        if (!getClass().equals(gjVar.getClass())) {
            return getClass().getName().compareTo(gjVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m426a()).compareTo(Boolean.valueOf(gjVar.m426a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m426a() || (a2 = hs.a(this.f530a, gjVar.f530a)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo572a();
        while (true) {
            hy mo568a = ibVar.mo568a();
            if (mo568a.a != 0) {
                if (mo568a.f862a == 1) {
                    if (mo568a.a == 15) {
                        hz mo569a = ibVar.mo569a();
                        this.f530a = new ArrayList(mo569a.f863a);
                        for (int i = 0; i < mo569a.f863a; i++) {
                            gk gkVar = new gk();
                            gkVar.a(ibVar);
                            this.f530a.add(gkVar);
                        }
                        ibVar.i();
                    } else {
                        ie.a(ibVar, mo568a.a);
                    }
                } else {
                    ie.a(ibVar, mo568a.a);
                }
                ibVar.g();
            } else {
                ibVar.f();
                m425a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m425a();
        ibVar.a(f529a);
        if (this.f530a != null) {
            ibVar.a(a);
            ibVar.a(new hz((byte) 12, this.f530a.size()));
            for (gk gkVar : this.f530a) {
                gkVar.b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(");
        sb.append("uploadDataItems:");
        List<gk> list = this.f530a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m425a() {
        if (this.f530a != null) {
            return;
        }
        throw new ic("Required field 'uploadDataItems' was not present! Struct: " + toString());
    }
}