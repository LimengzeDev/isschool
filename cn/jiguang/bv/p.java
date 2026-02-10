package cn.jiguang.bv;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.company.NetSDK.CtrlType;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class p {
    private final int a;
    private final ThreadPoolExecutor b;
    private final Handler c;
    private final cn.jiguang.bv.a<Object> e;
    private Object g;
    private final AtomicBoolean d = new AtomicBoolean(true);
    private volatile long f = 0;
    private CountDownLatch h = new CountDownLatch(1);

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static class a extends Handler {
        private final ExecutorService a;

        a(ExecutorService executorService) {
            super(p.c());
            this.a = executorService;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                if (this.a.isShutdown()) {
                    cn.jiguang.bq.d.i("Step", "executor is shutdown");
                } else {
                    this.a.submit((Callable) message.obj);
                }
            } catch (Throwable th) {
                cn.jiguang.bq.d.l("Step", "handleMessage e:" + th);
            }
        }
    }

    public p(int i, int i2, cn.jiguang.bv.a<Object> aVar, String str) {
        this.a = i2;
        this.e = aVar;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new cn.jiguang.cm.c(str)) { // from class: cn.jiguang.bv.p.1
            /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
                if (r1.a.c.hasMessages(com.company.NetSDK.CtrlType.SDK_CTRL_LOAD_STORAGE) == false) goto L9;
             */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
            @Override // java.util.concurrent.ThreadPoolExecutor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            protected void afterExecute(Runnable runnable, Throwable th) {
                boolean z;
                try {
                    if (getActiveCount() <= 1 && getQueue().isEmpty()) {
                    }
                    z = false;
                } catch (Throwable unused) {
                }
                if (z) {
                    return;
                }
                try {
                    p.this.d.set(true);
                    p.this.h.countDown();
                    return;
                } catch (Throwable unused2) {
                    return;
                }
                z = true;
                if (z) {
                }
            }
        };
        this.b = threadPoolExecutor;
        this.c = new a(threadPoolExecutor);
    }

    private synchronized long b(long j) {
        long j2 = this.f + j;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (j2 < uptimeMillis) {
            this.f = uptimeMillis;
            return -1L;
        }
        this.f = j2;
        return j2;
    }

    static /* synthetic */ Looper c() {
        return d();
    }

    private static Looper d() {
        HandlerThread handlerThread = new HandlerThread("jg_step_thread") { // from class: cn.jiguang.bv.p.2
            @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        };
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        return looper == null ? Looper.getMainLooper() : looper;
    }

    public synchronized Object a(long j) {
        if (a()) {
            return this.g;
        } else if (this.d.get()) {
            return null;
        } else {
            try {
                if (j != -1) {
                    this.h.await(j, TimeUnit.MILLISECONDS);
                } else {
                    this.h.await();
                }
            } catch (InterruptedException unused) {
            }
            if (this.h.getCount() == 0) {
                this.h = new CountDownLatch(1);
            }
            return this.g;
        }
    }

    public void a(Object obj) {
        if (a() || obj == null) {
            return;
        }
        this.g = obj;
        this.h.countDown();
        cn.jiguang.bv.a<Object> aVar = this.e;
        if (aVar != null) {
            aVar.a(obj);
        }
        a(true);
        cn.jiguang.bq.d.c("Step", "done!");
    }

    public void a(Callable<?> callable) {
        try {
            long b = b(this.a);
            if (b < 0) {
                this.b.submit(callable);
            } else {
                Message obtain = Message.obtain();
                obtain.what = CtrlType.SDK_CTRL_LOAD_STORAGE;
                obtain.obj = callable;
                this.c.sendMessageAtTime(obtain, b);
            }
            this.d.set(false);
        } catch (Throwable unused) {
        }
    }

    public void a(boolean z) {
        this.c.removeMessages(CtrlType.SDK_CTRL_LOAD_STORAGE);
        if (!this.b.isShutdown()) {
            if (z) {
                this.b.shutdownNow();
            } else {
                this.b.shutdown();
            }
        }
        try {
            this.c.getLooper().quit();
        } catch (Throwable unused) {
        }
        cn.jiguang.bq.d.c("Step", "StepParallelScheduler stop !");
    }

    public boolean a() {
        return this.g != null;
    }

    public void b() {
        try {
            ThreadPoolExecutor threadPoolExecutor = this.b;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.getQueue().clear();
                this.c.removeMessages(CtrlType.SDK_CTRL_LOAD_STORAGE);
            }
        } catch (Throwable th) {
            Log.w("Step", "clean executor e:" + th);
        }
    }
}