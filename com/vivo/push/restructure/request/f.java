package com.vivo.push.restructure.request;

/* compiled from: RequestManager.java */
final class f implements Runnable {
    final /* synthetic */ b a;
    final /* synthetic */ e b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(e eVar, b bVar) {
        this.b = eVar;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.a;
        if (bVar == null || bVar.b() == null) {
            return;
        }
        this.a.b().a(1003);
    }
}