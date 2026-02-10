package com.mob.commons.a;

import java.util.HashMap;

public class j extends c {
    private static com.mob.commons.k c;

    public j() {
        super("p", 0L, null, 0L, 0L);
        a(0);
    }

    @Override // com.mob.commons.a.c
    protected void c() {
        m();
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        if (g()) {
            return;
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(com.mob.commons.m.a("004gHca$hd"), "PVMT");
        hashMap.put(com.mob.commons.m.a("008Vba_bgdg,bgbd8d"), this.b);
        if (!com.mob.commons.j.a().a.get()) {
            hashMap.putAll(com.mob.commons.j.a().c());
            com.mob.commons.j.a().a.compareAndSet(false, true);
        }
        com.mob.commons.c.a().a(System.currentTimeMillis(), hashMap);
    }

    private static synchronized boolean m() {
        synchronized (j.class) {
            if (c == null) {
                c = new com.mob.commons.k() { // from class: com.mob.commons.a.j.1
                    @Override // com.mob.commons.k
                    public void a(boolean z, boolean z2, long j) {
                        if (z) {
                            j jVar = new j();
                            jVar.b(false).a(Long.valueOf(System.currentTimeMillis())).a(true);
                            d.a().a(jVar, 0L, 0);
                        }
                    }
                };
                com.mob.commons.l.a().a(c);
                return true;
            }
            return false;
        }
    }
}