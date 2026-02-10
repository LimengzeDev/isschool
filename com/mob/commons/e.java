package com.mob.commons;

import android.content.Context;
import android.text.TextUtils;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetCommunicator;
import java.util.HashMap;
import java.util.HashSet;

public final class e {
    static volatile String a = null;
    private static volatile Boolean b = null;
    private static volatile String c = null;
    private static volatile boolean d = false;
    private static HashSet<String> e = new HashSet<>();
    private static final a f = new a();

    static /* synthetic */ a c() {
        return d();
    }

    public static boolean a() {
        return !b.a();
    }

    public static String a(Context context) {
        return com.mob.tools.b.c.a(context).d().ai();
    }

    public static String b() {
        if (a()) {
            return null;
        }
        if (TextUtils.isEmpty(a)) {
            String a2 = d().a();
            if (!TextUtils.isEmpty(a2) && TextUtils.isEmpty(a)) {
                a = a2;
            }
        }
        return a;
    }

    public static synchronized String a(MobProduct mobProduct) {
        synchronized (e.class) {
            HashMap<String, Object> b2 = b(mobProduct);
            if (b2 != null) {
                return (String) b2.get(NetCommunicator.KEY_DUID);
            }
            return null;
        }
    }

    public static synchronized HashMap<String, Object> b(final MobProduct mobProduct) {
        boolean z;
        HashMap<String, Object> hashMap;
        synchronized (e.class) {
            if (mobProduct != null) {
                aa.a(mobProduct);
                z = !e.contains(mobProduct.getProductTag());
                if (z) {
                    e.add(mobProduct.getProductTag());
                }
            } else {
                z = false;
            }
            if (TextUtils.isEmpty(a)) {
                a = d().b();
                z = true;
            }
            MobLog.getInstance().d("aut pro: " + mobProduct + ", ndReg: " + z + ", hsReged: " + d, new Object[0]);
            if (z || !d) {
                z.c.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.e.1
                    @Override // com.mob.tools.utils.i
                    protected void a() {
                        if (b.a(C0112r.b("0026cbch"))) {
                            boolean unused = e.d = true;
                            if (!b.d()) {
                                int i = 0;
                                while (i < 5) {
                                    i++;
                                    try {
                                        Thread.sleep(5000L);
                                        if (b.d()) {
                                            break;
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            if (b.d()) {
                                e.c().a(MobProduct.this, new com.mob.tools.utils.e<Void>() { // from class: com.mob.commons.e.1.1
                                    @Override // com.mob.tools.utils.e
                                    public void a(Void r1) {
                                    }
                                });
                            }
                        }
                    }
                });
            }
            if (b == null) {
                String b2 = ab.a().b("key_curr_passed_duid", (String) null);
                c = b2;
                if (!TextUtils.isEmpty(b2) && !b2.equals(a)) {
                    b = true;
                } else {
                    b = false;
                }
            }
            ab.a().a("key_curr_passed_duid", a);
            hashMap = new HashMap<>();
            hashMap.put(NetCommunicator.KEY_DUID, a);
            hashMap.put(NetCommunicator.KEY_IS_MODIFIED, Boolean.valueOf(b.booleanValue()));
            hashMap.put(NetCommunicator.KEY_DUID_PREVIOUS, c);
        }
        return hashMap;
    }

    private static a d() {
        return f;
    }
}