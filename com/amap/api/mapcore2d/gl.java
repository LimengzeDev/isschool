package com.amap.api.mapcore2d;

import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: CellAgeEstimator.java */
public final class gl {
    private HashMap<Long, gm> a = new HashMap<>();
    private long b = 0;

    private static long a(int i, int i2) {
        return (i2 & 65535) | ((i & 65535) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(gm gmVar) {
        int a;
        int b;
        long a2;
        gm gmVar2;
        if (gmVar == null || !gmVar.p) {
            return 0L;
        }
        HashMap<Long, gm> hashMap = this.a;
        int i = gmVar.k;
        if (i != 1) {
            if (i == 2) {
                a = gmVar.c();
                b = gmVar.d();
                a2 = a(a, b);
                gmVar2 = hashMap.get(Long.valueOf(a2));
                if (gmVar2 == null) {
                }
            } else if (i != 3 && i != 4) {
                a2 = 0;
                gmVar2 = hashMap.get(Long.valueOf(a2));
                if (gmVar2 == null) {
                    gmVar.m = gy.b();
                    hashMap.put(Long.valueOf(a2), gmVar);
                    return 0L;
                } else if (gmVar2.e() != gmVar.e()) {
                    gmVar.m = gy.b();
                    hashMap.put(Long.valueOf(a2), gmVar);
                    return 0L;
                } else {
                    gmVar.m = gmVar2.m;
                    hashMap.put(Long.valueOf(a2), gmVar);
                    return (gy.b() - gmVar2.m) / 1000;
                }
            }
        }
        a = gmVar.a();
        b = gmVar.b();
        a2 = a(a, b);
        gmVar2 = hashMap.get(Long.valueOf(a2));
        if (gmVar2 == null) {
        }
    }

    public final void a() {
        this.a.clear();
        this.b = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
        if (r13 != 4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0083, code lost:
        if (r12 != 4) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0065 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ArrayList<? extends gm> arrayList) {
        int a;
        int b;
        int i;
        int i2;
        gm gmVar;
        if (arrayList != null) {
            long b2 = gy.b();
            long j = this.b;
            long j2 = 0;
            if (j <= 0 || b2 - j >= JConstants.MIN) {
                HashMap<Long, gm> hashMap = this.a;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    gm gmVar2 = arrayList.get(i3);
                    if (gmVar2.p) {
                        int i4 = gmVar2.k;
                        if (i4 != 1) {
                            if (i4 == 2) {
                                i = gmVar2.h;
                                i2 = gmVar2.i;
                                j2 = a(i, i2);
                                gmVar = hashMap.get(Long.valueOf(j2));
                                if (gmVar != null) {
                                    if (gmVar.e() == gmVar2.e()) {
                                        gmVar2.m = gmVar.m;
                                    } else {
                                        gmVar2.m = b2;
                                    }
                                }
                            } else if (i4 != 3) {
                            }
                        }
                        i = gmVar2.c;
                        i2 = gmVar2.d;
                        j2 = a(i, i2);
                        gmVar = hashMap.get(Long.valueOf(j2));
                        if (gmVar != null) {
                        }
                    }
                }
                hashMap.clear();
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    gm gmVar3 = arrayList.get(i5);
                    if (gmVar3.p) {
                        int i6 = gmVar3.k;
                        if (i6 != 1) {
                            if (i6 == 2) {
                                a = gmVar3.c();
                                b = gmVar3.d();
                                j2 = a(a, b);
                                hashMap.put(Long.valueOf(j2), gmVar3);
                            } else if (i6 != 3) {
                            }
                        }
                        a = gmVar3.a();
                        b = gmVar3.b();
                        j2 = a(a, b);
                        hashMap.put(Long.valueOf(j2), gmVar3);
                    }
                }
                this.b = b2;
            }
        }
    }
}