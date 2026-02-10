package com.vivo.push;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BasePushClient.java */
public final class c implements Runnable {
    final /* synthetic */ IPushActionListener a;
    final /* synthetic */ a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar, IPushActionListener iPushActionListener) {
        this.b = aVar;
        this.a = iPushActionListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int a = com.vivo.push.restructure.a.a().h().a();
        IPushActionListener iPushActionListener = this.a;
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(a);
        }
    }
}