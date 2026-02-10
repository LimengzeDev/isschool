package com.amap.api.mapcore2d;

/* compiled from: LogJsonDataStrategy.java */
public class fl extends fo {
    private StringBuilder a;
    private boolean b;

    public fl() {
        this.a = new StringBuilder();
        this.b = true;
    }

    public fl(fo foVar) {
        super(foVar);
        this.a = new StringBuilder();
        this.b = true;
    }

    @Override // com.amap.api.mapcore2d.fo
    protected byte[] a(byte[] bArr) {
        byte[] a = db.a(this.a.toString());
        c(a);
        this.b = true;
        StringBuilder sb = this.a;
        sb.delete(0, sb.length());
        return a;
    }

    @Override // com.amap.api.mapcore2d.fo
    public void b(byte[] bArr) {
        String a = db.a(bArr);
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