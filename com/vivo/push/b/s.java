package com.vivo.push.b;

/* compiled from: OnReceiveCommand.java */
public class s extends com.vivo.push.v {
    private String a;
    private int b;

    @Override // com.vivo.push.v
    public String toString() {
        return "OnReceiveCommand";
    }

    public s(int i) {
        super(i);
        this.a = null;
        this.b = 0;
    }

    public final String h() {
        return this.a;
    }

    public final int i() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.v
    public void c(com.vivo.push.d dVar) {
        dVar.a("req_id", this.a);
        dVar.a("status_msg_code", this.b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.v
    public void d(com.vivo.push.d dVar) {
        this.a = dVar.a("req_id");
        this.b = dVar.b("status_msg_code", this.b);
    }
}