package com.mob.commons.a;

import android.text.TextUtils;
import com.mob.commons.ab;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public class o extends c {
    private volatile long c;
    private volatile AtomicInteger d;

    public o() {
        super(com.mob.commons.l.a("002?hi(i"), 0L, com.mob.commons.l.a("004.hiNiThkfl"), 300L, a(com.mob.commons.l.a("002?hi(i"), (Long) 0L));
        this.c = 0L;
        this.d = new AtomicInteger(0);
    }

    @Override // com.mob.commons.a.c
    protected void c() {
        com.mob.tools.utils.k.a().a(getClass().getName(), new k.a() { // from class: com.mob.commons.a.o.1
            @Override // com.mob.tools.utils.k.a
            public void a() {
                if (o.this.e()) {
                    try {
                        long currentTimeMillis = System.currentTimeMillis() - o.this.c;
                        long intValue = ((Integer) com.mob.commons.b.a("wsct", 300)).intValue() * 1000;
                        if (currentTimeMillis >= intValue) {
                            o.this.m();
                        } else if (o.this.d.get() == 0) {
                            o.this.d.getAndSet(1);
                            o oVar = new o();
                            oVar.a((Object) true).a(true);
                            d.a().a(oVar, (intValue - currentTimeMillis) / 1000, 0);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                    }
                }
            }
        });
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        if (this.b != null && (this.b instanceof Boolean) && ((Boolean) this.b).booleanValue()) {
            this.d.set(0);
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.c = System.currentTimeMillis();
        v.a(new com.mob.tools.utils.e<ArrayList<HashMap<String, Object>>>() { // from class: com.mob.commons.a.o.2
            @Override // com.mob.tools.utils.e
            public void a(ArrayList<HashMap<String, Object>> arrayList) {
                if (arrayList != null) {
                    try {
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<HashMap<String, Object>> it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object obj = it.next().get(com.mob.commons.l.a("005Xhlgngngghn"));
                            if (obj != null) {
                                arrayList2.add(String.valueOf(obj));
                            }
                        }
                        Collections.sort(arrayList2);
                        String MD5 = Data.MD5(TextUtils.join("", arrayList2));
                        String b = ab.a().b(ab.j, (String) null);
                        long currentTimeMillis = System.currentTimeMillis();
                        long b2 = ab.a().b(ab.k, 0L);
                        long intValue = ((Integer) o.this.a(com.mob.commons.l.a("005-hi=iTgl*fl"), (String) 7200)).intValue() * 1000;
                        if (b == null || !b.equals(MD5) || currentTimeMillis - intValue >= b2) {
                            o.this.a(0L, "WLMT", (Object) arrayList, true);
                            ab.a().a(ab.j, MD5);
                            ab.a().a(ab.k, currentTimeMillis);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().w(th);
                    }
                }
            }
        });
    }
}