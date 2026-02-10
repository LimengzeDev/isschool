package com.amap.api.mapcore2d;

/* compiled from: ThreadTask.java */
public abstract class fx implements Runnable {
    a d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadTask.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        void a(fx fxVar);

        void b(fx fxVar);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        try {
            a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.a(this);
            }
            if (Thread.interrupted()) {
                return;
            }
            a();
            if (Thread.interrupted() || (aVar = this.d) == null) {
                return;
            }
            aVar.b(this);
        } catch (Throwable th) {
            Cdo.c(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }
}