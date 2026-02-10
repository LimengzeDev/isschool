package com.vivo.push.b;

import com.neutral.netsdk.DeviceType;

/* compiled from: OnDispatcherReceiveCommand.java */
public final class l extends s {
    private int a;
    private int b;

    public l() {
        super(DeviceType.DS_76XXH_ST);
        this.a = -1;
        this.b = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("key_dispatch_environment", this.a);
        dVar.a("key_dispatch_area", this.b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.b("key_dispatch_environment", 1);
        this.b = dVar.b("key_dispatch_area", 1);
    }

    public final int d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }
}