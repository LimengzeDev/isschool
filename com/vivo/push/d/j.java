package com.vivo.push.d;

import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SyncProfileInfoImpl.java */
public final class j implements com.vivo.push.restructure.request.c<com.vivo.push.d.a.b> {
    final /* synthetic */ IPushRequestCallback a;
    final /* synthetic */ int b;
    final /* synthetic */ d c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(d dVar, IPushRequestCallback iPushRequestCallback, int i) {
        this.c = dVar;
        this.a = iPushRequestCallback;
        this.b = i;
    }

    @Override // com.vivo.push.restructure.request.c
    public final void a(int i) {
        if (this.a != null) {
            t.b(this.b + " sync err : " + i);
            this.a.onError(i);
        }
    }

    @Override // com.vivo.push.restructure.request.c
    public final /* synthetic */ void a(com.vivo.push.d.a.b bVar) {
        if (this.a != null) {
            t.b(this.b + " sync success");
            this.a.onSuccess(0);
        }
    }
}