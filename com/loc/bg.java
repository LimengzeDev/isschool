package com.loc;

import android.os.SystemClock;
import android.text.TextUtils;
import com.loc.bl;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

/* compiled from: BaseNetManager.java */
public final class bg {
    public static int a = 0;
    public static String b = "";
    public static HashMap<String, String> c;
    public static HashMap<String, String> d;
    public static HashMap<String, String> e;
    private static bg f;

    /* compiled from: BaseNetManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface a {
        URLConnection a();
    }

    public bg() {
        m.e();
    }

    private static int a(bl blVar, long j) {
        try {
            d(blVar);
            long j2 = 0;
            if (j != 0) {
                j2 = SystemClock.elapsedRealtime() - j;
            }
            int n = blVar.n();
            if (blVar.p() != bl.a.FIX && blVar.p() != bl.a.SINGLE) {
                long j3 = n;
                if (j2 < j3) {
                    long j4 = j3 - j2;
                    if (j4 >= 1000) {
                        return (int) j4;
                    }
                }
                return Math.min(1000, blVar.n());
            }
            return n;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static bg a() {
        if (f == null) {
            f = new bg();
        }
        return f;
    }

    public static bm a(bl blVar) throws k {
        return a(blVar, blVar.s());
    }

    private static bm a(bl blVar, bl.b bVar, int i) throws k {
        try {
            d(blVar);
            blVar.a(bVar);
            blVar.c(i);
            return new bj().a(blVar);
        } catch (k e2) {
            throw e2;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new k("未知的错误");
        }
    }

    @Deprecated
    private static bm a(bl blVar, boolean z) throws k {
        d(blVar);
        blVar.a(z ? bl.c.HTTPS : bl.c.HTTP);
        bm bmVar = null;
        long j = 0;
        boolean z2 = false;
        if (b(blVar)) {
            boolean c2 = c(blVar);
            try {
                j = SystemClock.elapsedRealtime();
                bmVar = a(blVar, b(blVar, c2), d(blVar, c2));
            } catch (k e2) {
                if (e2.f() == 21 && blVar.p() == bl.a.INTERRUPT_IO) {
                    throw e2;
                }
                if (!c2) {
                    throw e2;
                }
                z2 = true;
            }
        }
        if (bmVar == null || bmVar.a == null || bmVar.a.length <= 0) {
            try {
                return a(blVar, c(blVar, z2), a(blVar, j));
            } catch (k e3) {
                throw e3;
            }
        }
        return bmVar;
    }

    private static bl.b b(bl blVar, boolean z) {
        if (blVar.p() == bl.a.FIX) {
            return bl.b.FIX_NONDEGRADE;
        }
        if (blVar.p() != bl.a.SINGLE && z) {
            return bl.b.FIRST_NONDEGRADE;
        }
        return bl.b.NEVER_GRADE;
    }

    private static boolean b(bl blVar) throws k {
        d(blVar);
        try {
            String c2 = blVar.c();
            if (TextUtils.isEmpty(c2)) {
                return false;
            }
            String host = new URL(c2).getHost();
            if (!TextUtils.isEmpty(blVar.g())) {
                host = blVar.g();
            }
            return m.d(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    private static bl.b c(bl blVar, boolean z) {
        return blVar.p() == bl.a.FIX ? z ? bl.b.FIX_DEGRADE_BYERROR : bl.b.FIX_DEGRADE_ONLY : z ? bl.b.DEGRADE_BYERROR : bl.b.DEGRADE_ONLY;
    }

    private static boolean c(bl blVar) throws k {
        d(blVar);
        if (b(blVar)) {
            if (blVar.b().equals(blVar.c()) || blVar.p() == bl.a.SINGLE) {
                return false;
            }
            return m.h;
        }
        return true;
    }

    private static int d(bl blVar, boolean z) {
        try {
            d(blVar);
            int n = blVar.n();
            int i = m.e;
            if (blVar.p() != bl.a.FIX) {
                if (blVar.p() != bl.a.SINGLE && n >= i && z) {
                    return i;
                }
            }
            return n;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    private static void d(bl blVar) throws k {
        if (blVar == null) {
            throw new k("requeust is null");
        }
        if (blVar.b() == null || "".equals(blVar.b())) {
            throw new k("request url is empty");
        }
    }
}