package com.amap.api.col.s;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.amap.api.col.s.dd;
import com.amap.api.maps2d.AMapException;

/* compiled from: NetManger.java */
public final class dc extends cx {
    private static dc f;
    private Handler g;

    public static dc b() {
        return c();
    }

    private static synchronized dc c() {
        dc dcVar;
        synchronized (dc.class) {
            try {
                if (f == null) {
                    f = new dc();
                }
                dcVar = f;
            }
        }
        return dcVar;
    }

    private dc() {
        try {
            if (Looper.myLooper() == null) {
                this.g = new a(Looper.getMainLooper(), (byte) 0);
            } else {
                this.g = new a();
            }
        } catch (Throwable th) {
            cj.c(th, "NetManger", "NetManger1");
            th.printStackTrace();
        }
    }

    @Deprecated
    private static de d(dd ddVar, boolean z) throws bh {
        d(ddVar);
        ddVar.a(z ? dd.c.HTTPS : dd.c.HTTP);
        de deVar = null;
        long j = 0;
        boolean z2 = false;
        if (b(ddVar)) {
            boolean c = c(ddVar);
            try {
                j = SystemClock.elapsedRealtime();
                deVar = a(ddVar, a(ddVar, c), c(ddVar, c));
            } catch (bh e) {
                if (e.f() == 21 && ddVar.o() == dd.a.INTERRUPT_IO) {
                    throw e;
                }
                if (!c) {
                    throw e;
                }
                z2 = true;
            }
        }
        if (deVar == null || deVar.a == null || deVar.a.length <= 0) {
            try {
                return a(ddVar, b(ddVar, z2), a(ddVar, j));
            } catch (bh e2) {
                throw e2;
            }
        }
        return deVar;
    }

    public static de e(dd ddVar) throws bh {
        return d(ddVar, ddVar.r());
    }

    private static de a(dd ddVar, dd.b bVar, int i) throws bh {
        try {
            d(ddVar);
            ddVar.a(bVar);
            ddVar.c(i);
            return new da().a(ddVar);
        } catch (bh e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new bh(AMapException.ERROR_UNKNOWN);
        }
    }

    /* compiled from: NetManger.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static class a extends Handler {
        /* synthetic */ a(Looper looper, byte b) {
            this(looper);
        }

        private a(Looper looper) {
            super(looper);
        }

        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == 0) {
                    Object obj = message.obj;
                } else if (i != 1) {
                } else {
                    Object obj2 = message.obj;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}