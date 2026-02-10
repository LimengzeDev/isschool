package com.loc;

/* compiled from: ADDNumEncryptProcessor.java */
public final class ax extends az {
    ax() {
    }

    public ax(az azVar) {
        super(azVar);
    }

    @Override // com.loc.az
    protected final byte[] a(byte[] bArr) {
        return x.a(x.a(bArr) + "||1");
    }
}