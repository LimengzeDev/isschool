package com.xiaomi.push;

import com.xiaomi.push.hx;

public class hu {
    private final ib a;

    /* renamed from: a  reason: collision with other field name */
    private final ik f852a;

    public hu() {
        this(new hx.a());
    }

    public hu(id idVar) {
        ik ikVar = new ik();
        this.f852a = ikVar;
        this.a = idVar.a(ikVar);
    }

    public void a(hr hrVar, byte[] bArr) {
        try {
            this.f852a.a(bArr);
            hrVar.a(this.a);
        } finally {
            this.a.k();
        }
    }
}