package com.vivo.push.d;

import com.vivo.push.util.t;

/* compiled from: SyncProfileInfoImpl.java */
final class i implements com.vivo.push.restructure.request.c<com.vivo.push.d.a.b> {
    final /* synthetic */ h a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(h hVar) {
        this.a = hVar;
    }

    @Override // com.vivo.push.restructure.request.c
    public final /* synthetic */ void a(com.vivo.push.d.a.b bVar) {
        com.vivo.push.d.a.b bVar2 = bVar;
        if (this.a.a != null) {
            t.b("query success");
            this.a.a.onSuccess(bVar2.a());
        }
    }

    @Override // com.vivo.push.restructure.request.c
    public final void a(int i) {
        if (this.a.a != null) {
            t.b("query err : ".concat(String.valueOf(i)));
            this.a.a.onError(i);
        }
    }
}