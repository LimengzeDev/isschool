package com.amap.api.mapcore2d;

import com.amap.api.maps2d.AMapException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

/* compiled from: BaseNetManager.java */
public class er {
    public static int a = 0;
    public static String b = "";
    private static er c;

    /* compiled from: BaseNetManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        URLConnection a(Proxy proxy, URL url);
    }

    public static er a() {
        if (c == null) {
            c = new er();
        }
        return c;
    }

    public byte[] a(ew ewVar) throws cp {
        try {
            ey a2 = a(ewVar, true);
            if (a2 != null) {
                return a2.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        }
    }

    public byte[] b(ew ewVar) throws cp {
        try {
            ey a2 = a(ewVar, false);
            if (a2 != null) {
                return a2.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            dl.a(th, "bm", "msp");
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(ew ewVar) throws cp {
        if (ewVar == null) {
            throw new cp("requeust is null");
        }
        if (ewVar.h() == null || "".equals(ewVar.h())) {
            throw new cp("request url is empty");
        }
    }

    public ey a(ew ewVar, boolean z) throws cp {
        try {
            c(ewVar);
            return new eu(ewVar.c, ewVar.d, ewVar.e == null ? null : ewVar.e, z).a(ewVar.l(), ewVar.n(), ewVar.m(), ewVar.f(), ewVar.p(), ewVar.o());
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }
}