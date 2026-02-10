package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
public class an {
    static int a;

    public static aj a(Context context) {
        if (j.m590a()) {
            a = 1;
            return new am(context);
        } else if (ai.a(context)) {
            a = 2;
            return new ai(context);
        } else if (ap.a(context)) {
            a = 4;
            return new ap(context);
        } else if (ar.a(context)) {
            a = 5;
            return new ar(context);
        } else if (al.a(context)) {
            a = 3;
            return new ak(context);
        } else {
            a = 0;
            return new aq();
        }
    }
}