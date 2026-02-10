package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class hd implements hr<hd, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public List<gr> f691a;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f690a = new ig("XmPushActionCustomConfig");
    private static final hy a = new hy("", (byte) 15, 1);

    public int hashCode() {
        return 0;
    }

    public List<gr> a() {
        return this.f691a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m504a() {
        return this.f691a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hd)) {
            return m505a((hd) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m505a(hd hdVar) {
        if (hdVar == null) {
            return false;
        }
        boolean m504a = m504a();
        boolean m504a2 = hdVar.m504a();
        if (m504a || m504a2) {
            return m504a && m504a2 && this.f691a.equals(hdVar.f691a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(hd hdVar) {
        int a2;
        if (!getClass().equals(hdVar.getClass())) {
            return getClass().getName().compareTo(hdVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m504a()).compareTo(Boolean.valueOf(hdVar.m504a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m504a() || (a2 = hs.a(this.f691a, hdVar.f691a)) == 0) {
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
                        this.f691a = new ArrayList(mo569a.f863a);
                        for (int i = 0; i < mo569a.f863a; i++) {
                            gr grVar = new gr();
                            grVar.a(ibVar);
                            this.f691a.add(grVar);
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
                m503a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m503a();
        ibVar.a(f690a);
        if (this.f691a != null) {
            ibVar.a(a);
            ibVar.a(new hz((byte) 12, this.f691a.size()));
            for (gr grVar : this.f691a) {
                grVar.b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<gr> list = this.f691a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m503a() {
        if (this.f691a != null) {
            return;
        }
        throw new ic("Required field 'customConfigs' was not present! Struct: " + toString());
    }
}