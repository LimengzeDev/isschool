package com.amap.api.col.s;

import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.s.dd;
import com.amap.api.maps2d.AMapException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

/* compiled from: BaseNetManager.java */
public class cx {
    public static int a = 0;
    public static String b = "";
    public static HashMap<String, String> c;
    public static HashMap<String, String> d;
    public static HashMap<String, String> e;
    private static cx f;

    /* compiled from: BaseNetManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        URLConnection a();
    }

    public cx() {
        bj.d();
    }

    public static cx a() {
        if (f == null) {
            f = new cx();
        }
        return f;
    }

    @Deprecated
    private static de d(dd ddVar, boolean z) throws bh {
        d(ddVar);
        ddVar.a(z ? dd.c.HTTPS : dd.c.HTTP);
        de deVar = null;
        long j = 0;
        boolean z2 = false;
        if (b(ddVar)) {
            boolean c2 = c(ddVar);
            try {
                j = SystemClock.elapsedRealtime();
                deVar = a(ddVar, a(ddVar, c2), c(ddVar, c2));
            } catch (bh e2) {
                if (e2.f() == 21 && ddVar.o() == dd.a.INTERRUPT_IO) {
                    throw e2;
                }
                if (!c2) {
                    throw e2;
                }
                z2 = true;
            }
        }
        if (deVar == null || deVar.a == null || deVar.a.length <= 0) {
            try {
                return a(ddVar, b(ddVar, z2), a(ddVar, j));
            } catch (bh e3) {
                throw e3;
            }
        }
        return deVar;
    }

    public static de a(dd ddVar) throws bh {
        return d(ddVar, ddVar.r());
    }

    private static de a(dd ddVar, dd.b bVar, int i) throws bh {
        try {
            d(ddVar);
            ddVar.a(bVar);
            ddVar.c(i);
            return new da().b(ddVar);
        } catch (bh e2) {
            throw e2;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new bh(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static dd.b a(dd ddVar, boolean z) {
        if (ddVar.o() == dd.a.FIX) {
            return dd.b.FIX_NONDEGRADE;
        }
        if (ddVar.o() == dd.a.SINGLE) {
            return dd.b.NEVER_GRADE;
        }
        return z ? dd.b.FIRST_NONDEGRADE : dd.b.NEVER_GRADE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static dd.b b(dd ddVar, boolean z) {
        return ddVar.o() == dd.a.FIX ? z ? dd.b.FIX_DEGRADE_BYERROR : dd.b.FIX_DEGRADE_ONLY : z ? dd.b.DEGRADE_BYERROR : dd.b.DEGRADE_ONLY;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean b(dd ddVar) throws bh {
        d(ddVar);
        try {
            String a2 = ddVar.a();
            if (TextUtils.isEmpty(a2)) {
                return false;
            }
            String host = new URL(a2).getHost();
            if (!TextUtils.isEmpty(ddVar.i())) {
                host = ddVar.i();
            }
            return bj.d(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean c(dd ddVar) throws bh {
        d(ddVar);
        if (b(ddVar)) {
            if (ddVar.h().equals(ddVar.a()) || ddVar.o() == dd.a.SINGLE) {
                return false;
            }
            return bj.h;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int c(dd ddVar, boolean z) {
        try {
            d(ddVar);
            int m = ddVar.m();
            int i = bj.e;
            if (ddVar.o() != dd.a.FIX) {
                if (ddVar.o() != dd.a.SINGLE && m >= i && z) {
                    return i;
                }
            }
            return m;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int a(dd ddVar, long j) {
        try {
            d(ddVar);
            long j2 = 0;
            if (j != 0) {
                j2 = SystemClock.elapsedRealtime() - j;
            }
            int m = ddVar.m();
            if (ddVar.o() != dd.a.FIX && ddVar.o() != dd.a.SINGLE) {
                long j3 = m;
                if (j2 < j3) {
                    long j4 = j3 - j2;
                    if (j4 >= 1000) {
                        return (int) j4;
                    }
                }
                return Math.min(1000, ddVar.m());
            }
            return m;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void d(dd ddVar) throws bh {
        if (ddVar == null) {
            throw new bh("requeust is null");
        }
        if (ddVar.h() == null || "".equals(ddVar.h())) {
            throw new bh("request url is empty");
        }
    }
}