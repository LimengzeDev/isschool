package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

public class gv implements hr<gv, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with other field name */
    public String f610a;

    /* renamed from: d  reason: collision with other field name */
    public String f615d;

    /* renamed from: a  reason: collision with other field name */
    private static final ig f608a = new ig("Target");
    private static final hy a = new hy("", (byte) 10, 1);
    private static final hy b = new hy("", (byte) 11, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 2, 5);
    private static final hy f = new hy("", (byte) 11, 7);

    /* renamed from: a  reason: collision with other field name */
    private BitSet f611a = new BitSet(2);

    /* renamed from: a  reason: collision with other field name */
    public long f609a = 5;

    /* renamed from: b  reason: collision with other field name */
    public String f613b = "xiaomi.com";

    /* renamed from: c  reason: collision with other field name */
    public String f614c = "";

    /* renamed from: a  reason: collision with other field name */
    public boolean f612a = false;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m471a() {
        return this.f611a.get(0);
    }

    public void a(boolean z) {
        this.f611a.set(0, z);
    }

    public boolean b() {
        return this.f610a != null;
    }

    public boolean c() {
        return this.f613b != null;
    }

    public boolean d() {
        return this.f614c != null;
    }

    public boolean e() {
        return this.f611a.get(1);
    }

    public void b(boolean z) {
        this.f611a.set(1, z);
    }

    public boolean f() {
        return this.f615d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gv)) {
            return m472a((gv) obj);
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m472a(gv gvVar) {
        if (gvVar != null && this.f609a == gvVar.f609a) {
            boolean b2 = b();
            boolean b3 = gvVar.b();
            if ((b2 || b3) && !(b2 && b3 && this.f610a.equals(gvVar.f610a))) {
                return false;
            }
            boolean c2 = c();
            boolean c3 = gvVar.c();
            if ((c2 || c3) && !(c2 && c3 && this.f613b.equals(gvVar.f613b))) {
                return false;
            }
            boolean d2 = d();
            boolean d3 = gvVar.d();
            if ((d2 || d3) && !(d2 && d3 && this.f614c.equals(gvVar.f614c))) {
                return false;
            }
            boolean e2 = e();
            boolean e3 = gvVar.e();
            if ((e2 || e3) && !(e2 && e3 && this.f612a == gvVar.f612a)) {
                return false;
            }
            boolean f2 = f();
            boolean f3 = gvVar.f();
            if (f2 || f3) {
                return f2 && f3 && this.f615d.equals(gvVar.f615d);
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(gv gvVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        if (!getClass().equals(gvVar.getClass())) {
            return getClass().getName().compareTo(gvVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m471a()).compareTo(Boolean.valueOf(gvVar.m471a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m471a() || (a7 = hs.a(this.f609a, gvVar.f609a)) == 0) {
            int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gvVar.b()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            if (!b() || (a6 = hs.a(this.f610a, gvVar.f610a)) == 0) {
                int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gvVar.c()));
                if (compareTo3 != 0) {
                    return compareTo3;
                }
                if (!c() || (a5 = hs.a(this.f613b, gvVar.f613b)) == 0) {
                    int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gvVar.d()));
                    if (compareTo4 != 0) {
                        return compareTo4;
                    }
                    if (!d() || (a4 = hs.a(this.f614c, gvVar.f614c)) == 0) {
                        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gvVar.e()));
                        if (compareTo5 != 0) {
                            return compareTo5;
                        }
                        if (!e() || (a3 = hs.a(this.f612a, gvVar.f612a)) == 0) {
                            int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gvVar.f()));
                            if (compareTo6 != 0) {
                                return compareTo6;
                            }
                            if (!f() || (a2 = hs.a(this.f615d, gvVar.f615d)) == 0) {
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
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 5) {
                                if (s == 7) {
                                    if (mo568a.a == 11) {
                                        this.f615d = ibVar.mo573a();
                                    } else {
                                        ie.a(ibVar, mo568a.a);
                                    }
                                } else {
                                    ie.a(ibVar, mo568a.a);
                                }
                            } else if (mo568a.a == 2) {
                                this.f612a = ibVar.mo578a();
                                b(true);
                            } else {
                                ie.a(ibVar, mo568a.a);
                            }
                        } else if (mo568a.a == 11) {
                            this.f614c = ibVar.mo573a();
                        } else {
                            ie.a(ibVar, mo568a.a);
                        }
                    } else if (mo568a.a == 11) {
                        this.f613b = ibVar.mo573a();
                    } else {
                        ie.a(ibVar, mo568a.a);
                    }
                } else if (mo568a.a == 11) {
                    this.f610a = ibVar.mo573a();
                } else {
                    ie.a(ibVar, mo568a.a);
                }
            } else if (mo568a.a == 10) {
                this.f609a = ibVar.mo567a();
                a(true);
            } else {
                ie.a(ibVar, mo568a.a);
            }
            ibVar.g();
        }
        ibVar.f();
        if (!m471a()) {
            throw new ic("Required field 'channelId' was not found in serialized data! Struct: " + toString());
        }
        a();
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f608a);
        ibVar.a(a);
        ibVar.a(this.f609a);
        ibVar.b();
        if (this.f610a != null) {
            ibVar.a(b);
            ibVar.a(this.f610a);
            ibVar.b();
        }
        if (this.f613b != null && c()) {
            ibVar.a(c);
            ibVar.a(this.f613b);
            ibVar.b();
        }
        if (this.f614c != null && d()) {
            ibVar.a(d);
            ibVar.a(this.f614c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f612a);
            ibVar.b();
        }
        if (this.f615d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f615d);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo576a();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f609a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f610a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f613b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f614c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f612a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f615d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f610a != null) {
            return;
        }
        throw new ic("Required field 'userId' was not present! Struct: " + toString());
    }
}