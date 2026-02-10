package com.amap.api.col.s;

import android.content.Context;
import android.os.Looper;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SDKLogHandler.java */
public final class cj extends cg implements Thread.UncaughtExceptionHandler {
    private static WeakReference<Context> f;
    private Context d;
    private static Set<Integer> e = Collections.synchronizedSet(new HashSet());
    private static final ThreadFactory g = new ThreadFactory() { // from class: com.amap.api.col.s.cj.2
        private final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pama#" + this.a.getAndIncrement()) { // from class: com.amap.api.col.s.cj.2.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        super.run();
                    } catch (Throwable unused) {
                    }
                }
            };
        }
    };

    public static synchronized cj a(Context context, bt btVar) throws bh {
        synchronized (cj.class) {
            try {
                if (btVar == null) {
                    throw new bh("sdk info is null");
                }
                if (btVar.b() == null || "".equals(btVar.b())) {
                    throw new bh("sdk name is invalid");
                }
                if (!e.add(Integer.valueOf(btVar.hashCode()))) {
                    return (cj) cg.a;
                }
                if (cg.a == null) {
                    cg.a = new cj(context);
                } else {
                    cg.a.c = false;
                }
                cg.a.a(btVar, cg.a.c);
                return (cj) cg.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amap.api.col.s.cg
    protected final void a(bt btVar, String str, String str2) {
        ck.a(btVar, this.d, str2, str);
    }

    @Override // com.amap.api.col.s.cg
    protected final void a(Throwable th, int i, String str, String str2) {
        ck.a(this.d, th, i, str, str2);
    }

    @Override // com.amap.api.col.s.cg
    protected final void a() {
        ch.a(this.d);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        a(th, 0, null, null);
        if (this.b != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(this.b);
            } catch (Throwable unused) {
            }
            this.b.uncaughtException(thread, th);
        }
    }

    @Override // com.amap.api.col.s.cg
    protected final void a(final bt btVar, final boolean z) {
        try {
            eb.a().b(new ec() { // from class: com.amap.api.col.s.cj.1
                @Override // com.amap.api.col.s.ec
                public final void a() {
                    try {
                        synchronized (Looper.getMainLooper()) {
                            ch.a(btVar);
                        }
                        if (z) {
                            ck.a(cj.this.d);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void b(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            a(th, 1, str, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private cj(Context context) {
        this.d = context;
        try {
            this.b = Thread.getDefaultUncaughtExceptionHandler();
            if (this.b == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
                return;
            }
            String obj = this.b.toString();
            if (!obj.startsWith("com.amap.apis.utils.core.dynamiccore") && (obj.indexOf("com.amap.api") != -1 || obj.indexOf("com.loc") != -1)) {
                this.c = false;
                return;
            }
            Thread.setDefaultUncaughtExceptionHandler(this);
            this.c = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b() {
        WeakReference<Context> weakReference = f;
        if (weakReference != null && weakReference.get() != null) {
            ch.a(f.get());
        } else if (cg.a != null) {
            cg.a.a();
        }
    }

    public static void c(Throwable th, String str, String str2) {
        try {
            if (cg.a != null) {
                cg.a.a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(bt btVar, String str, String str2, String str3, String str4) {
        a(btVar, str, str2, str3, "", str4);
    }

    public static void a(bt btVar, String str, String str2, String str3, String str4, String str5) {
        try {
            if (cg.a != null) {
                cg.a.a(btVar, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(bt btVar, String str, String str2) {
        try {
            if (cg.a != null) {
                cg.a.a(btVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(bt btVar, String str, bh bhVar) {
        a(btVar, str, bhVar.c(), bhVar.d(), bhVar.e(), bhVar.b());
    }

    public static synchronized cj c() {
        cj cjVar;
        synchronized (cj.class) {
            cjVar = (cj) cg.a;
        }
        return cjVar;
    }
}