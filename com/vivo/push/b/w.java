package com.vivo.push.b;

/* compiled from: PushModeCommand.java */
public final class w extends com.vivo.push.v {
    private int a;

    @Override // com.vivo.push.v
    public final boolean c() {
        return true;
    }

    @Override // com.vivo.push.v
    public final String toString() {
        return "PushModeCommand";
    }

    public w() {
        super(2011);
        this.a = 0;
    }

    public final int d() {
        return this.a;
    }

    @Override // com.vivo.push.v
    protected final void c(com.vivo.push.d dVar) {
        dVar.a("com.bbk.push.ikey.MODE_TYPE", this.a);
    }

    @Override // com.vivo.push.v
    protected final void d(com.vivo.push.d dVar) {
        this.a = dVar.b("com.bbk.push.ikey.MODE_TYPE", 0);
    }
}