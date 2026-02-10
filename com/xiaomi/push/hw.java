package com.xiaomi.push;

import com.xiaomi.push.hx;
import java.io.ByteArrayOutputStream;

public class hw {
    private ib a;

    /* renamed from: a  reason: collision with other field name */
    private final ii f853a;

    /* renamed from: a  reason: collision with other field name */
    private final ByteArrayOutputStream f854a;

    public hw() {
        this(new hx.a());
    }

    public hw(id idVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f854a = byteArrayOutputStream;
        ii iiVar = new ii(byteArrayOutputStream);
        this.f853a = iiVar;
        this.a = idVar.a(iiVar);
    }

    public byte[] a(hr hrVar) {
        this.f854a.reset();
        hrVar.b(this.a);
        return this.f854a.toByteArray();
    }
}