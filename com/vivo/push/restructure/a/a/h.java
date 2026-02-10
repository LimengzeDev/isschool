package com.vivo.push.restructure.a.a;

import android.content.Context;
import com.vivo.push.util.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InitNode.java */
public final class h extends a<com.vivo.push.restructure.a.a> {
    @Override // com.vivo.push.restructure.a.a.a
    protected final /* synthetic */ int a(com.vivo.push.restructure.a.a aVar) {
        Context b = com.vivo.push.restructure.a.a().b();
        com.vivo.push.m.a().a(b);
        String c = aVar.c();
        t.d("InitNode", "PushMessageReceiver " + b.getPackageName() + " ; requestId = " + c);
        return 0;
    }

    public h(com.vivo.push.restructure.a.a aVar, i iVar) {
        super("InitNode", aVar, iVar);
    }
}