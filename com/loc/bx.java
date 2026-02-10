package com.loc;

/* compiled from: LogJsonDataStrategy.java */
public final class bx extends ca {
    private StringBuilder a;
    private boolean b;

    public bx() {
        this.a = new StringBuilder();
        this.b = true;
    }

    public bx(ca caVar) {
        super(caVar);
        this.a = new StringBuilder();
        this.b = true;
    }

    @Override // com.loc.ca
    protected final byte[] a(byte[] bArr) {
        byte[] a = x.a(this.a.toString());
        this.d = a;
        this.b = true;
        StringBuilder sb = this.a;
        sb.delete(0, sb.length());
        return a;
    }

    @Override // com.loc.ca
    public final void b(byte[] bArr) {
        String a = x.a(bArr);
        if (this.b) {
            this.b = false;
        } else {
            this.a.append(",");
        }
        StringBuilder sb = this.a;
        sb.append("{\"log\":\"");
        sb.append(a);
        sb.append("\"}");
    }
}