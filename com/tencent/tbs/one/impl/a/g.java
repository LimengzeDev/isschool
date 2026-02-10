package com.tencent.tbs.one.impl.a;

import android.util.Log;
import java.util.Locale;

public final class g {
    private static a a = new a((byte) 0);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a implements b {
        b a;
        boolean b;

        private a() {
            this.b = false;
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.tencent.tbs.one.impl.a.g.b
        public final void a(int i, String str) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(i, str);
            }
            if (5 == i || this.b) {
                Log.println(i, "TBSOne", str);
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface b {
        void a(int i, String str);
    }

    private static String a(String str, Throwable th, Object... objArr) {
        if (objArr != null && ((th == null && objArr.length > 0) || objArr.length > 1)) {
            str = String.format(Locale.US, str, objArr);
        }
        if (th != null) {
            return str + '\n' + Log.getStackTraceString(th);
        }
        return str;
    }

    private static Throwable a(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    public static void a(b bVar) {
        a.a = bVar;
    }

    public static void a(String str, Object... objArr) {
        try {
            a.a(4, a(str, a(objArr), objArr));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void a(boolean z) {
        a.b = z;
    }

    public static void b(String str, Object... objArr) {
        try {
            a.a(5, a(str, a(objArr), objArr));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void c(String str, Object... objArr) {
        try {
            a.a(6, a(str, a(objArr), objArr));
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}