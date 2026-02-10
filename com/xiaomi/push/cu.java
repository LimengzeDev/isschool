package com.xiaomi.push;

import android.content.Context;

public class cu {
    private static cm a;

    /* renamed from: a  reason: collision with other field name */
    private static cn f249a;

    public static void a(Context context, fb fbVar) {
        if (m219b(context)) {
            if (a == null) {
                a = new cm(context);
            }
            if (f249a == null) {
                f249a = new cn(context);
            }
            cm cmVar = a;
            fbVar.a(cmVar, cmVar);
            cn cnVar = f249a;
            fbVar.b(cnVar, cnVar);
            a("startStats");
        }
    }

    public static void b(Context context, fb fbVar) {
        cm cmVar = a;
        if (cmVar != null) {
            fbVar.a(cmVar);
            a = null;
        }
        cn cnVar = f249a;
        if (cnVar != null) {
            fbVar.b(cnVar);
            f249a = null;
        }
        a("stopStats");
    }

    /* renamed from: b  reason: collision with other method in class */
    private static boolean m219b(Context context) {
        return cl.a(context);
    }

    public static void a(Context context) {
        a("onSendMsg");
        if (m219b(context)) {
            cx.a(context, System.currentTimeMillis(), m218a(context));
        }
    }

    public static void b(Context context) {
        a("onReceiveMsg");
        if (m219b(context)) {
            cx.b(context, System.currentTimeMillis(), m218a(context));
        }
    }

    public static void c(Context context) {
        a("onPing");
        if (m219b(context)) {
            cx.c(context, System.currentTimeMillis(), m218a(context));
        }
    }

    public static void d(Context context) {
        a("onPong");
        if (m219b(context)) {
            cx.d(context, System.currentTimeMillis(), m218a(context));
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m218a(Context context) {
        return i.m585b(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
        cl.a("Push-PowerStats", str);
    }
}