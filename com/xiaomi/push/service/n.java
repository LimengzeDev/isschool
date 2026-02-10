package com.xiaomi.push.service;

import android.os.SystemClock;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;

public class n {
    private static long a;
    private static long b;
    private static long c;

    /* renamed from: a  reason: collision with other field name */
    private final a f1019a;

    /* renamed from: a  reason: collision with other field name */
    private final c f1020a;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class b implements Runnable {
        protected int a;

        public b(int i) {
            this.a = i;
        }
    }

    static {
        long elapsedRealtime = SystemClock.elapsedRealtime() > 0 ? SystemClock.elapsedRealtime() : 0L;
        a = elapsedRealtime;
        b = elapsedRealtime;
    }

    static synchronized long a() {
        long j;
        synchronized (n.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = b;
            if (elapsedRealtime > j2) {
                a += elapsedRealtime - j2;
            }
            b = elapsedRealtime;
            j = a;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class d {
        int a;

        /* renamed from: a  reason: collision with other field name */
        long f1025a;

        /* renamed from: a  reason: collision with other field name */
        b f1026a;

        /* renamed from: a  reason: collision with other field name */
        final Object f1027a = new Object();

        /* renamed from: a  reason: collision with other field name */
        boolean f1028a;
        private long b;

        d() {
        }

        void a(long j) {
            synchronized (this.f1027a) {
                this.b = j;
            }
        }

        public boolean a() {
            boolean z;
            synchronized (this.f1027a) {
                z = !this.f1028a && this.f1025a > 0;
                this.f1028a = true;
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class c extends Thread {

        /* renamed from: b  reason: collision with other field name */
        private boolean f1023b;
        private boolean c;
        private volatile long a = 0;

        /* renamed from: a  reason: collision with other field name */
        private volatile boolean f1022a = false;
        private long b = 50;

        /* renamed from: a  reason: collision with other field name */
        private a f1021a = new a();

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static final class a {
            private int a;

            /* renamed from: a  reason: collision with other field name */
            private d[] f1024a;
            private int b;
            private int c;

            private a() {
                this.a = 256;
                this.f1024a = new d[256];
                this.b = 0;
                this.c = 0;
            }

            public d a() {
                return this.f1024a[0];
            }

            /* renamed from: a  reason: collision with other method in class */
            public boolean m705a() {
                return this.b == 0;
            }

            /* renamed from: a  reason: collision with other method in class */
            public void m704a(d dVar) {
                d[] dVarArr = this.f1024a;
                int length = dVarArr.length;
                int i = this.b;
                if (length == i) {
                    d[] dVarArr2 = new d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f1024a = dVarArr2;
                }
                d[] dVarArr3 = this.f1024a;
                int i2 = this.b;
                this.b = i2 + 1;
                dVarArr3[i2] = dVar;
                c();
            }

            /* renamed from: a  reason: collision with other method in class */
            public boolean m706a(int i) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    if (this.f1024a[i2].a == i) {
                        return true;
                    }
                }
                return false;
            }

            public void a(int i) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    if (this.f1024a[i2].a == i) {
                        this.f1024a[i2].a();
                    }
                }
                b();
            }

            public void a(int i, b bVar) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    if (this.f1024a[i2].f1026a == bVar) {
                        this.f1024a[i2].a();
                    }
                }
                b();
            }

            public void b(int i) {
                int i2;
                if (i < 0 || i >= (i2 = this.b)) {
                    return;
                }
                d[] dVarArr = this.f1024a;
                int i3 = i2 - 1;
                this.b = i3;
                dVarArr[i] = dVarArr[i3];
                dVarArr[i3] = null;
                c(i);
            }

            private void c() {
                int i = this.b - 1;
                int i2 = (i - 1) / 2;
                while (this.f1024a[i].f1025a < this.f1024a[i2].f1025a) {
                    d[] dVarArr = this.f1024a;
                    d dVar = dVarArr[i];
                    dVarArr[i] = dVarArr[i2];
                    dVarArr[i2] = dVar;
                    int i3 = i2;
                    i2 = (i2 - 1) / 2;
                    i = i3;
                }
            }

            private void c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.b;
                    if (i2 >= i3 || i3 <= 0) {
                        return;
                    }
                    int i4 = i2 + 1;
                    if (i4 < i3 && this.f1024a[i4].f1025a < this.f1024a[i2].f1025a) {
                        i2 = i4;
                    }
                    if (this.f1024a[i].f1025a < this.f1024a[i2].f1025a) {
                        return;
                    }
                    d[] dVarArr = this.f1024a;
                    d dVar = dVarArr[i];
                    dVarArr[i] = dVarArr[i2];
                    dVarArr[i2] = dVar;
                    int i5 = i2;
                    i2 = (i2 * 2) + 1;
                    i = i5;
                }
            }

            /* renamed from: a  reason: collision with other method in class */
            public void m703a() {
                this.f1024a = new d[this.a];
                this.b = 0;
            }

            public void b() {
                int i = 0;
                while (i < this.b) {
                    if (this.f1024a[i].f1028a) {
                        this.c++;
                        b(i);
                        i--;
                    }
                    i++;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int a(d dVar) {
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f1024a;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }
        }

        c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x0092, code lost:
            r10.a = android.os.SystemClock.uptimeMillis();
            r10.f1022a = true;
            r2.f1026a.run();
            r10.f1022a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00a3, code lost:
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a4, code lost:
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00a5, code lost:
            r10.f1023b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00a8, code lost:
            throw r1;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            while (true) {
                synchronized (this) {
                    if (this.f1023b) {
                        return;
                    }
                    if (this.f1021a.m705a()) {
                        if (this.c) {
                            return;
                        }
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    } else {
                        long a2 = n.a();
                        d a3 = this.f1021a.a();
                        synchronized (a3.f1027a) {
                            if (a3.f1028a) {
                                this.f1021a.b(0);
                            } else {
                                long j = a3.f1025a - a2;
                                if (j > 0) {
                                    long j2 = this.b;
                                    if (j > j2) {
                                        j = j2;
                                    }
                                    long j3 = j2 + 50;
                                    this.b = j3;
                                    if (j3 > 500) {
                                        this.b = 500L;
                                    }
                                    try {
                                        wait(j);
                                    } catch (InterruptedException unused2) {
                                    }
                                } else {
                                    this.b = 50L;
                                    synchronized (a3.f1027a) {
                                        int a4 = this.f1021a.a().f1025a != a3.f1025a ? this.f1021a.a(a3) : 0;
                                        if (a3.f1028a) {
                                            a aVar = this.f1021a;
                                            aVar.b(aVar.a(a3));
                                        } else {
                                            a3.a(a3.f1025a);
                                            this.f1021a.b(a4);
                                            a3.f1025a = 0L;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(d dVar) {
            this.f1021a.m704a(dVar);
            notify();
        }

        public synchronized void a() {
            this.f1023b = true;
            this.f1021a.m703a();
            notify();
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m702a() {
            return this.f1022a && SystemClock.uptimeMillis() - this.a > 600000;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class a {
        private final c a;

        a(c cVar) {
            this.a = cVar;
        }

        protected void finalize() {
            try {
                synchronized (this.a) {
                    this.a.c = true;
                    this.a.notify();
                }
            } finally {
                super.finalize();
            }
        }
    }

    private static synchronized long b() {
        long j;
        synchronized (n.class) {
            j = c;
            c = 1 + j;
        }
        return j;
    }

    public n(String str, boolean z) {
        Objects.requireNonNull(str, "name == null");
        c cVar = new c(str, z);
        this.f1020a = cVar;
        this.f1019a = new a(cVar);
    }

    public n(String str) {
        this(str, false);
    }

    public n(boolean z) {
        this("Timer-" + b(), z);
    }

    public n() {
        this(false);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m697a() {
        com.xiaomi.channel.commonutils.logger.b.m14a("quit. finalizer:" + this.f1019a);
        this.f1020a.a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m699a(int i) {
        boolean m706a;
        synchronized (this.f1020a) {
            m706a = this.f1020a.f1021a.m706a(i);
        }
        return m706a;
    }

    public void a(int i) {
        synchronized (this.f1020a) {
            this.f1020a.f1021a.a(i);
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m700b() {
        synchronized (this.f1020a) {
            this.f1020a.f1021a.m703a();
        }
    }

    public void a(int i, b bVar) {
        synchronized (this.f1020a) {
            this.f1020a.f1021a.a(i, bVar);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m698a() {
        return this.f1020a.m702a();
    }

    public void a(b bVar) {
        if (com.xiaomi.channel.commonutils.logger.b.a() < 1 && Thread.currentThread() != this.f1020a) {
            com.xiaomi.channel.commonutils.logger.b.d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        } else {
            bVar.run();
        }
    }

    public void a(b bVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("delay < 0: " + j);
        }
        b(bVar, j);
    }

    private void b(b bVar, long j) {
        synchronized (this.f1020a) {
            if (this.f1020a.f1023b) {
                throw new IllegalStateException("Timer was canceled");
            }
            long a2 = j + a();
            if (a2 < 0) {
                throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + a2);
            }
            d dVar = new d();
            dVar.a = bVar.a;
            dVar.f1026a = bVar;
            dVar.f1025a = a2;
            this.f1020a.a(dVar);
        }
    }
}