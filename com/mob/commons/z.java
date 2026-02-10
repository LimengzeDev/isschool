package com.mob.commons;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class z {
    public static final String a = "M-" + com.mob.commons.a.l.a("002=glil");
    public static final String b = "M-" + com.mob.commons.a.l.a("003Jhmgfil");
    public static final ThreadPoolExecutor c = new ThreadPoolExecutor(2, Math.max(2, 5), 60, TimeUnit.SECONDS, new SynchronousQueue(), new b(0), new a());
    public static final ThreadPoolExecutor d = new ThreadPoolExecutor(1, 1, 120, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(1));
    public static final ExecutorService e = Executors.newCachedThreadPool(new b(2));
    public static final ExecutorService f = Executors.newCachedThreadPool(new b(3));
    public static final ExecutorService g = Executors.newCachedThreadPool(new b(4));

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class b implements ThreadFactory {
        private static final AtomicInteger a = new AtomicInteger(1);
        private final ThreadGroup b;
        private final AtomicInteger c = new AtomicInteger(1);
        private final String d;

        b(int i) {
            SecurityManager securityManager = System.getSecurityManager();
            this.b = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            if (TextUtils.isEmpty("M-")) {
                this.d = com.mob.commons.a.l.a("005kEelelJh>il") + a.getAndIncrement() + com.mob.commons.a.l.a("008Mil'ji-ek8ge4edil");
                return;
            }
            this.d = z.b + i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + a.getAndIncrement() + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.b;
            Thread thread = new Thread(threadGroup, runnable, this.d + this.c.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            try {
                com.mob.commons.a.l.a().d(500L, runnable);
            } catch (Throwable unused) {
            }
        }
    }
}