package com.mob.mgs.impl;

import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.tools.utils.DH;

public class b {
    /* JADX WARN: Type inference failed for: r0v2, types: [com.mob.mgs.impl.b$1] */
    public static void a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            new h() { // from class: com.mob.mgs.impl.b.1
                @Override // com.mob.tools.utils.j
                protected void a() throws Throwable {
                    boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
                    e a = e.a();
                    a.a("mgs init, main p: " + isInMainProcess);
                    if (isInMainProcess && !MobSDK.isForb()) {
                        f.a().b();
                        c.a().b();
                    }
                }
            }.start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.mob.mgs.impl.b$2] */
    public static void a(final boolean z, final boolean z2) {
        new h() { // from class: com.mob.mgs.impl.b.2
            @Override // com.mob.tools.utils.j
            protected void a() throws Throwable {
                d.a(z, z2);
                i.b(z);
                String f = f.a().f();
                String a = com.mob.mcl.b.a.a();
                e a2 = e.a();
                a2.a("[setDS] save buff DId: " + f + ", GId: " + a);
                i.a(f);
                i.b(a);
            }
        }.start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.mob.mgs.impl.b$3] */
    public static void a(final boolean z) {
        new h() { // from class: com.mob.mgs.impl.b.3
            @Override // com.mob.tools.utils.j
            protected void a() throws Throwable {
                Boolean b = i.b();
                if (b == null) {
                    b.a(z, false);
                    return;
                }
                String f = f.a().f();
                String c = i.c();
                String a = com.mob.mcl.b.a.a();
                String d = i.d();
                e a2 = e.a();
                a2.a("[setDS] currDId: " + f + ", buffDId: " + c);
                e a3 = e.a();
                a3.a("[setDS] currGId: " + a + ", buffGId: " + d);
                if (!c.equals(f) || !d.equals(a)) {
                    b.a(z, true);
                }
                if (z != b.booleanValue()) {
                    b.a(z, false);
                }
            }
        }.start();
        i.a(z);
    }

    public static boolean b() {
        Boolean c = c();
        if (c == null) {
            c = true;
        }
        return c.booleanValue();
    }

    private static Boolean c() {
        Boolean a = i.a();
        Boolean b = i.b();
        if (a != null && (b == null || a != b)) {
            a(a.booleanValue(), false);
        }
        return a;
    }
}