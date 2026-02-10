package com.vivo.push.b;

/* compiled from: OnUndoMsgReceiveCommand.java */
public final class u extends v {
    private long a;
    private int b;

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final String toString() {
        return "OnUndoMsgCommand";
    }

    public u() {
        super(20);
        this.a = -1L;
    }

    public final long d() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("undo_msg_v1", this.a);
        dVar.a("undo_msg_type_v1", this.b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.b("undo_msg_v1", this.a);
        this.b = dVar.b("undo_msg_type_v1", 0);
    }

    public final String e() {
        long j = this.a;
        if (j != -1) {
            return String.valueOf(j);
        }
        return null;
    }
}