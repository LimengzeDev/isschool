package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class go implements hr<go, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public long f551a;

    /* renamed from: a  reason: collision with other field name */
    public gi f552a;

    /* renamed from: a  reason: collision with other field name */
    public String f553a;

    /* renamed from: a  reason: collision with other field name */
    private BitSet f554a = new BitSet(1);

    /* renamed from: a  reason: collision with other field name */
    private static final ig f550a = new ig("DataCollectionItem");
    private static final hy a = new hy("", (byte) 10, 1);
    private static final hy b = new hy("", (byte) 8, 2);
    private static final hy c = new hy("", (byte) 11, 3);

    public int hashCode() {
        return 0;
    }

    public go a(long j) {
        this.f551a = j;
        a(true);
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m439a() {
        return this.f554a.get(0);
    }

    public void a(boolean z) {
        this.f554a.set(0, z);
    }

    public go a(gi giVar) {
        this.f552a = giVar;
        return this;
    }

    public boolean b() {
        return this.f552a != null;
    }

    public String a() {
        return this.f553a;
    }

    public go a(String str) {
        this.f553a = str;
        return this;
    }

    public boolean c() {
        return this.f553a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof go)) {
            return m440a((go) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m440a(go goVar) {
        if (goVar != null && this.f551a == goVar.f551a) {
            boolean b2 = b();
            boolean b3 = goVar.b();
            if ((b2 || b3) && !(b2 && b3 && this.f552a.equals(goVar.f552a))) {
                return false;
            }
            boolean c2 = c();
            boolean c3 = goVar.c();
            if (c2 || c3) {
                return c2 && c3 && this.f553a.equals(goVar.f553a);
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(go goVar) {
        int a2;
        int a3;
        int a4;
        if (!getClass().equals(goVar.getClass())) {
            return getClass().getName().compareTo(goVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m439a()).compareTo(Boolean.valueOf(goVar.m439a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m439a() || (a4 = hs.a(this.f551a, goVar.f551a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(goVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a3 = hs.a(this.f552a, goVar.f552a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(goVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a2 = hs.a(this.f553a, goVar.f553a)) == 0) {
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
                        if (mo568a.a == 11) {
                            this.f553a = ibVar.mo573a();
                        } else {
                            ie.a(ibVar, mo568a.a);
                        }
                    } else {
                        ie.a(ibVar, mo568a.a);
                    }
                } else if (mo568a.a == 8) {
                    this.f552a = gi.a(ibVar.mo566a());
                } else {
                    ie.a(ibVar, mo568a.a);
                }
            } else if (mo568a.a == 10) {
                this.f551a = ibVar.mo567a();
                a(true);
            } else {
                ie.a(ibVar, mo568a.a);
            }
            ibVar.g();
        }
        ibVar.f();
        if (!m439a()) {
            throw new ic("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
        }
        m438a();
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m438a();
        ibVar.a(f550a);
        ibVar.a(a);
        ibVar.a(this.f551a);
        ibVar.b();
        if (this.f552a != null) {
            ibVar.a(b);
            ibVar.mo577a(this.f552a.a());
            ibVar.b();
        }
        if (this.f553a != null) {
            ibVar.a(c);
            ibVar.a(this.f553a);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(");
        sb.append("collectedAt:");
        sb.append(this.f551a);
        sb.append(", ");
        sb.append("collectionType:");
        gi giVar = this.f552a;
        if (giVar == null) {
            sb.append("null");
        } else {
            sb.append(giVar);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f553a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m438a() {
        if (this.f552a == null) {
            throw new ic("Required field 'collectionType' was not present! Struct: " + toString());
        } else if (this.f553a != null) {
        } else {
            throw new ic("Required field 'content' was not present! Struct: " + toString());
        }
    }
}