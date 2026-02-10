package com.vivo.push.b;

import com.xiaomi.mipush.sdk.Constants;

/* compiled from: StopServiceCommand.java */
public final class y extends com.vivo.push.v {
    private String a;

    @Override // com.vivo.push.v
    public final String toString() {
        return "StopServiceCommand";
    }

    public y(String str) {
        super(2008);
        this.a = str;
    }

    public y() {
        super(2008);
    }

    @Override // com.vivo.push.v
    protected final void c(com.vivo.push.d dVar) {
        dVar.a(Constants.PACKAGE_NAME, this.a);
    }

    @Override // com.vivo.push.v
    protected final void d(com.vivo.push.d dVar) {
        this.a = dVar.a(Constants.PACKAGE_NAME);
    }
}