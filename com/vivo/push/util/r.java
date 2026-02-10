package com.vivo.push.util;

import android.content.Context;
import android.os.Process;
import android.util.Log;

/* compiled from: LogController.java */
public final class r implements s {
    private static final String a = "(" + Process.myPid() + ")";

    @Override // com.vivo.push.util.s
    public final int a(String str, String str2) {
        String concat = "VivoPush.Client.".concat(String.valueOf(str));
        return Log.e(concat, a + str2);
    }

    @Override // com.vivo.push.util.s
    public final int a(String str, Throwable th) {
        return Log.e("VivoPush.Client.".concat(String.valueOf(str)), Log.getStackTraceString(th));
    }

    @Override // com.vivo.push.util.s
    public final int a(String str, String str2, Throwable th) {
        String concat = "VivoPush.Client.".concat(String.valueOf(str));
        return Log.e(concat, a + str2, th);
    }

    @Override // com.vivo.push.util.s
    public final int b(String str, String str2) {
        String concat = "VivoPush.Client.".concat(String.valueOf(str));
        return Log.w(concat, a + str2);
    }

    @Override // com.vivo.push.util.s
    public final int c(String str, String str2) {
        String concat = "VivoPush.Client.".concat(String.valueOf(str));
        return Log.d(concat, a + str2);
    }

    @Override // com.vivo.push.util.s
    public final int d(String str, String str2) {
        if (t.a()) {
            String concat = "VivoPush.Client.".concat(String.valueOf(str));
            return Log.i(concat, a + str2);
        }
        return -1;
    }

    @Override // com.vivo.push.util.s
    public final int b(String str, String str2, Throwable th) {
        if (t.a()) {
            String concat = "VivoPush.Client.".concat(String.valueOf(str));
            return Log.i(concat, a + str2, th);
        }
        return -1;
    }

    @Override // com.vivo.push.util.s
    public final int e(String str, String str2) {
        if (t.a()) {
            String concat = "VivoPush.Client.".concat(String.valueOf(str));
            return Log.v(concat, a + str2);
        }
        return -1;
    }

    @Override // com.vivo.push.util.s
    public final void a(Context context, String str) {
        if (a()) {
            a(context, str, 0);
        }
    }

    @Override // com.vivo.push.util.s
    public final void b(Context context, String str) {
        if (a()) {
            a(context, str, 1);
        }
    }

    @Override // com.vivo.push.util.s
    public final void c(Context context, String str) {
        if (a()) {
            a(context, str, 2);
        }
    }

    private void a(Context context, String str, int i) {
        com.vivo.push.b.n nVar = new com.vivo.push.b.n();
        nVar.b(str);
        nVar.a(i);
        if (i > 0) {
            d("LogController", str);
        }
        nVar.g();
        com.vivo.push.a.a.a(context, nVar, context.getPackageName());
    }

    private static boolean a() {
        t.a();
        return com.vivo.push.h.a.a().b();
    }
}