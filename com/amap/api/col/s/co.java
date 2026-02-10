package com.amap.api.col.s;

/* compiled from: ADDNumEncryptProcessor.java */
public final class co extends cq {
    co() {
    }

    public co(cq cqVar) {
        super(cqVar);
    }

    @Override // com.amap.api.col.s.cq
    protected final byte[] a(byte[] bArr) {
        return bu.a(bu.a(bArr) + "||1");
    }
}