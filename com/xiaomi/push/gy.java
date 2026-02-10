package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class gy implements hr<gy, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public int f651a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f652a = new BitSet(2);

    /* renamed from: b  reason: collision with other field name */
    public int f653b;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f650a = new ig("XmPushActionCheckClientInfo");
    private static final hy a = new hy("", (byte) 8, 1);
    private static final hy b = new hy("", (byte) 8, 2);

    public void a() {
    }

    public int hashCode() {
        return 0;
    }

    public gy a(int i) {
        this.f651a = i;
        a(true);
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m480a() {
        return this.f652a.get(0);
    }

    public void a(boolean z) {
        this.f652a.set(0, z);
    }

    public gy b(int i) {
        this.f653b = i;
        b(true);
        return this;
    }

    public boolean b() {
        return this.f652a.get(1);
    }

    public void b(boolean z) {
        this.f652a.set(1, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gy)) {
            return m481a((gy) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m481a(gy gyVar) {
        return gyVar != null && this.f651a == gyVar.f651a && this.f653b == gyVar.f653b;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gy gyVar) {
        int a2;
        int a3;
        if (!getClass().equals(gyVar.getClass())) {
            return getClass().getName().compareTo(gyVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m480a()).compareTo(Boolean.valueOf(gyVar.m480a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m480a() || (a3 = hs.a(this.f651a, gyVar.f651a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gyVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a2 = hs.a(this.f653b, gyVar.f653b)) == 0) {
                return 0;
            }
            return a2;
        }
        return a3;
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
                if (s == 2) {
                    if (mo568a.a == 8) {
                        this.f653b = ibVar.mo566a();
                        b(true);
                    } else {
                        ie.a(ibVar, mo568a.a);
                    }
                } else {
                    ie.a(ibVar, mo568a.a);
                }
            } else if (mo568a.a == 8) {
                this.f651a = ibVar.mo566a();
                a(true);
            } else {
                ie.a(ibVar, mo568a.a);
            }
            ibVar.g();
        }
        ibVar.f();
        if (!m480a()) {
            throw new ic("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
        } else if (!b()) {
            throw new ic("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
        } else {
            a();
        }
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f650a);
        ibVar.a(a);
        ibVar.mo577a(this.f651a);
        ibVar.b();
        ibVar.a(b);
        ibVar.mo577a(this.f653b);
        ibVar.b();
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f651a + ", pluginConfigVersion:" + this.f653b + ")";
    }
}