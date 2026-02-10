package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class ag {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private Handler f122a;

    /* renamed from: a  reason: collision with other field name */
    private a f123a;

    /* renamed from: a  reason: collision with other field name */
    private volatile b f124a;

    /* renamed from: a  reason: collision with other field name */
    private volatile boolean f125a;
    private final boolean b;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class b {
        public void a() {
        }

        public abstract void b();

        /* renamed from: c */
        public void mo231c() {
        }
    }

    public ag() {
        this(false);
    }

    public ag(boolean z) {
        this(z, 0);
    }

    public ag(boolean z, int i) {
        this.f122a = null;
        this.f125a = false;
        this.a = 0;
        this.f122a = new Handler(Looper.getMainLooper()) { // from class: com.xiaomi.push.ag.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                b bVar = (b) message.obj;
                if (message.what == 0) {
                    bVar.a();
                } else if (message.what == 1) {
                    bVar.mo231c();
                }
                super.handleMessage(message);
            }
        };
        this.b = z;
        this.a = i;
    }

    public synchronized void a(b bVar) {
        if (this.f123a == null) {
            a aVar = new a();
            this.f123a = aVar;
            aVar.setDaemon(this.b);
            this.f125a = false;
            this.f123a.start();
        }
        this.f123a.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        this.f123a = null;
        this.f125a = true;
    }

    public void a(final b bVar, long j) {
        this.f122a.postDelayed(new Runnable() { // from class: com.xiaomi.push.ag.2
            @Override // java.lang.Runnable
            public void run() {
                ag.this.a(bVar);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class a extends Thread {

        /* renamed from: a  reason: collision with other field name */
        private final LinkedBlockingQueue<b> f127a;

        public a() {
            super("PackageProcessor");
            this.f127a = new LinkedBlockingQueue<>();
        }

        public void a(b bVar) {
            try {
                this.f127a.add(bVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void a(int i, b bVar) {
            try {
                ag.this.f122a.sendMessage(ag.this.f122a.obtainMessage(i, bVar));
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = ag.this.a > 0 ? ag.this.a : Long.MAX_VALUE;
            while (!ag.this.f125a) {
                try {
                    b poll = this.f127a.poll(j, TimeUnit.SECONDS);
                    ag.this.f124a = poll;
                    if (poll == null) {
                        if (ag.this.a > 0) {
                            ag.this.a();
                        }
                    } else {
                        a(0, poll);
                        poll.b();
                        a(1, poll);
                    }
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            }
        }
    }
}