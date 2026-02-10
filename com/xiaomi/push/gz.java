package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class gz implements hr<gz, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public List<go> f655a;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f654a = new ig("XmPushActionCollectData");
    private static final hy a = new hy("", (byte) 15, 1);

    public int hashCode() {
        return 0;
    }

    public gz a(List<go> list) {
        this.f655a = list;
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m482a() {
        return this.f655a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gz)) {
            return m483a((gz) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m483a(gz gzVar) {
        if (gzVar == null) {
            return false;
        }
        boolean m482a = m482a();
        boolean m482a2 = gzVar.m482a();
        if (m482a || m482a2) {
            return m482a && m482a2 && this.f655a.equals(gzVar.f655a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gz gzVar) {
        int a2;
        if (!getClass().equals(gzVar.getClass())) {
            return getClass().getName().compareTo(gzVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m482a()).compareTo(Boolean.valueOf(gzVar.m482a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m482a() || (a2 = hs.a(this.f655a, gzVar.f655a)) == 0) {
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
                        this.f655a = new ArrayList(mo569a.f863a);
                        for (int i = 0; i < mo569a.f863a; i++) {
                            go goVar = new go();
                            goVar.a(ibVar);
                            this.f655a.add(goVar);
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
                a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f654a);
        if (this.f655a != null) {
            ibVar.a(a);
            ibVar.a(new hz((byte) 12, this.f655a.size()));
            for (go goVar : this.f655a) {
                goVar.b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(");
        sb.append("dataCollectionItems:");
        List<go> list = this.f655a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f655a != null) {
            return;
        }
        throw new ic("Required field 'dataCollectionItems' was not present! Struct: " + toString());
    }
}