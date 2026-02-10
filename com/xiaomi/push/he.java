package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class he implements hr<he, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public List<gp> f693a;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f692a = new ig("XmPushActionNormalConfig");
    private static final hy a = new hy("", (byte) 15, 1);

    public int hashCode() {
        return 0;
    }

    public List<gp> a() {
        return this.f693a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m507a() {
        return this.f693a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof he)) {
            return m508a((he) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m508a(he heVar) {
        if (heVar == null) {
            return false;
        }
        boolean m507a = m507a();
        boolean m507a2 = heVar.m507a();
        if (m507a || m507a2) {
            return m507a && m507a2 && this.f693a.equals(heVar.f693a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(he heVar) {
        int a2;
        if (!getClass().equals(heVar.getClass())) {
            return getClass().getName().compareTo(heVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m507a()).compareTo(Boolean.valueOf(heVar.m507a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m507a() || (a2 = hs.a(this.f693a, heVar.f693a)) == 0) {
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
                        this.f693a = new ArrayList(mo569a.f863a);
                        for (int i = 0; i < mo569a.f863a; i++) {
                            gp gpVar = new gp();
                            gpVar.a(ibVar);
                            this.f693a.add(gpVar);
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
                m506a();
                return;
            }
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m506a();
        ibVar.a(f692a);
        if (this.f693a != null) {
            ibVar.a(a);
            ibVar.a(new hz((byte) 12, this.f693a.size()));
            for (gp gpVar : this.f693a) {
                gpVar.b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<gp> list = this.f693a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m506a() {
        if (this.f693a != null) {
            return;
        }
        throw new ic("Required field 'normalConfigs' was not present! Struct: " + toString());
    }
}