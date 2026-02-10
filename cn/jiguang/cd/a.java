package cn.jiguang.cd;

import android.content.Context;
import android.os.Debug;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
public final class a extends Thread {
    private final boolean a;
    private final InterfaceC0018a b;
    private final e c;
    private final long d;
    private final AtomicLong e;
    private final AtomicBoolean f;
    private final Context g;
    private final cn.jiguang.cm.b h;

    /* renamed from: cn.jiguang.cd.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface InterfaceC0018a {
        void a(cn.jiguang.ce.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(long j, boolean z, InterfaceC0018a interfaceC0018a, Context context) {
        this(j, z, interfaceC0018a, new f(), context);
    }

    a(long j, boolean z, InterfaceC0018a interfaceC0018a, e eVar, Context context) {
        this.e = new AtomicLong(0L);
        this.f = new AtomicBoolean(false);
        this.h = new cn.jiguang.cm.b() { // from class: cn.jiguang.cd.a.1
            @Override // cn.jiguang.cm.b
            public void a() {
                a.this.e.set(0L);
                a.this.f.set(false);
            }
        };
        this.a = z;
        this.b = interfaceC0018a;
        this.d = j;
        this.c = eVar;
        this.g = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("jg_anr_watchdog");
        long j = this.d;
        while (!isInterrupted()) {
            boolean z = this.e.get() == 0;
            this.e.addAndGet(j);
            if (z) {
                this.c.a(this.h);
            }
            try {
                Thread.sleep(j);
                if (this.e.get() != 0 && !this.f.get()) {
                    if (this.a || !(Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        cn.jiguang.bq.d.i("ANRWatchDog", "Raising ANR");
                        this.b.a(new cn.jiguang.ce.a("Application Not Responding for at least " + this.d + " ms.", this.c.a()));
                        j = this.d;
                    } else {
                        cn.jiguang.bq.d.i("ANRWatchDog", "An ANR was detected but ignored because the debugger is connected.");
                    }
                    this.f.set(true);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                cn.jiguang.bq.d.i("ANRWatchDog", String.format("Interrupted: %s", e.getMessage()));
                return;
            }
        }
    }
}