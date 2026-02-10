package com.mob.commons;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class s {
    private static s a;
    private HashMap<String, Object> b;

    private s() {
        HashMap<String, Object> c = c();
        this.b = c;
        if (c == null) {
            this.b = new HashMap<>();
        }
        ArrayList<MobProduct> b = aa.b();
        if (b == null || b.isEmpty()) {
            return;
        }
        Iterator<MobProduct> it = b.iterator();
        while (it.hasNext()) {
            MobProduct next = it.next();
            if (!this.b.containsKey(next.getProductTag())) {
                this.b.put(next.getProductTag(), 0);
            }
        }
    }

    public static s a() {
        if (a == null) {
            synchronized (s.class) {
                if (a == null) {
                    a = new s();
                }
            }
        }
        return a;
    }

    public void a(MobProduct mobProduct, int i) {
        if (mobProduct != null) {
            this.b.put(mobProduct.getProductTag(), Integer.valueOf(i));
            a(this.b);
        }
    }

    public HashMap<String, Object> b() {
        return this.b;
    }

    private HashMap<String, Object> c() {
        try {
            return ab.a().g();
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a(HashMap<String, Object> hashMap) {
        try {
            ab.a().b(hashMap);
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        return v.a(str, 99);
    }
}