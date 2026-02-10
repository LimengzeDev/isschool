package com.mob.commons.cc;

import com.mob.commons.cc.y;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class w {
    static final HashMap<String, Class<?>> a = new HashMap<>();
    private final ArrayList<y> b;
    private final ArrayList<Object> c;

    public w(ArrayList<y> arrayList, ArrayList<Object> arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    public void a(HashMap<String, Object> hashMap, u uVar) throws Throwable {
        s sVar = new s(hashMap, uVar);
        a(sVar);
        a(0, this.b.size(), sVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
        r0.d = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int i, int i2, s sVar, List<Object> list) throws Throwable {
        String sb;
        y.a aVar = new y.a();
        aVar.a = i;
        aVar.b = sVar;
        aVar.c = list;
        aVar.f = this.b;
        aVar.g = this.c;
        while (true) {
            try {
                if (aVar.a >= i2) {
                    break;
                } else if (sVar.f()) {
                    break;
                } else {
                    this.b.get(aVar.a).a(aVar);
                    if (aVar.e) {
                        break;
                    }
                    aVar.a++;
                }
            } catch (Throwable th) {
                th = th;
                if (th instanceof v) {
                    sb = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                    th = th.getCause();
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Suba Runtime Error: ");
                    sb2.append(th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
                    sb = sb2.toString();
                }
                throw new v(sb + "\r\n\tat " + this.b.get(aVar.a).b + " (" + this.b.get(aVar.a).c + ")", th);
            }
        }
        if (aVar.d || sVar.d() <= 0 || list == null) {
            return;
        }
        try {
            list.add(sVar.a());
        } catch (Throwable unused) {
        }
    }

    private void a(s sVar) {
        sVar.a("Object", Object.class);
        sVar.a("Class", Class.class);
        sVar.a("Method", Method.class);
        sVar.a("String", String.class);
        sVar.a("Thread", Thread.class);
        sVar.a(com.mob.commons.s.a("008^gjdgPeedHffAgf"), Runnable.class);
        sVar.a(com.mob.commons.s.a("006Melecfi%if8df"), System.class);
        sVar.a("File", File.class);
        sVar.a("URL", URL.class);
        sVar.a("Double", Double.class);
        sVar.a("Float", Float.class);
        sVar.a("Long", Long.class);
        sVar.a("Integer", Integer.class);
        sVar.a(com.mob.commons.s.a("005Eel2h:dkdj5i"), Short.class);
        sVar.a("Byte", Byte.class);
        sVar.a("Number", Number.class);
        sVar.a(com.mob.commons.s.a("009TedYhd^djVdcifUdj"), Character.class);
        sVar.a("Boolean", Boolean.class);
        sVar.a(com.mob.commons.s.a("006=dcdkdgffGgf"), Double.TYPE);
        sVar.a(com.mob.commons.s.a("005+efHgXdk+di"), Float.TYPE);
        sVar.a("long", Long.TYPE);
        sVar.a(com.mob.commons.s.a("0036diFei"), Integer.TYPE);
        sVar.a("short", Short.TYPE);
        sVar.a("byte", Byte.TYPE);
        sVar.a(com.mob.commons.s.a("004chdUdj"), Character.TYPE);
        sVar.a("boolean", Boolean.TYPE);
        sVar.a("bigInt", BigInteger.class);
        sVar.a("BigInteger", BigInteger.class);
        sVar.a("bigDec", BigDecimal.class);
        sVar.a("BigDecimal", BigDecimal.class);
        sVar.a("List", List.class);
        sVar.a("Map", Map.class);
        sVar.a("Function", z.class);
        sVar.a("fun", z.class);
        sVar.a("Range", aa.class);
        sVar.a("Array", Array.class);
        sVar.a("Suba", x.class);
        sVar.a("VM", x.class);
        for (Map.Entry<String, Class<?>> entry : a.entrySet()) {
            sVar.a(entry.getKey(), entry.getValue());
        }
    }

    public ArrayList<y> a() {
        return this.b;
    }
}