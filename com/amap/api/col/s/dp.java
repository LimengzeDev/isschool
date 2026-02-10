package com.amap.api.col.s;

/* compiled from: LogJsonDataStrategy.java */
public final class dp extends ds {
    private StringBuilder a;
    private boolean b;

    public dp() {
        this.a = new StringBuilder();
        this.b = true;
    }

    public dp(ds dsVar) {
        super(dsVar);
        this.a = new StringBuilder();
        this.b = true;
    }

    @Override // com.amap.api.col.s.ds
    protected final byte[] a(byte[] bArr) {
        byte[] a = bu.a(this.a.toString());
        this.d = a;
        this.b = true;
        StringBuilder sb = this.a;
        sb.delete(0, sb.length());
        return a;
    }

    @Override // com.amap.api.col.s.ds
    public final void b(byte[] bArr) {
        String a = bu.a(bArr);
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