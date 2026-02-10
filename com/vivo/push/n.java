package com.vivo.push;

import com.vivo.push.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PushClientManager.java */
public final class n implements IPushActionListener {
    final /* synthetic */ m.a a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ m d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(m mVar, m.a aVar, String str, String str2) {
        this.d = mVar;
        this.a = aVar;
        this.b = str;
        this.c = str2;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i == 0) {
            Object[] b = this.a.b();
            if (b == null || b.length == 0) {
                com.vivo.push.util.t.a("PushClientManager", "bind app result is null");
                return;
            } else {
                com.vivo.push.restructure.a.a().h().a((String) this.a.b()[0], this.b, this.c);
                return;
            }
        }
        com.vivo.push.restructure.a.a().h().a("");
    }
}