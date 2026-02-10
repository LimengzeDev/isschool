package com.amap.api.col.s;

import com.amap.api.col.s.dd;
import java.util.Map;

/* compiled from: ADIURequest.java */
public final class cw extends dd {
    private byte[] a;
    private Map<String, String> b;

    @Override // com.amap.api.col.s.dd
    public final Map<String, String> f() {
        return null;
    }

    @Override // com.amap.api.col.s.dd
    public final String h() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    public cw(byte[] bArr, Map<String, String> map) {
        this.a = bArr;
        this.b = map;
        a(dd.a.SINGLE);
        a(dd.c.HTTPS);
    }

    @Override // com.amap.api.col.s.dd
    public final Map<String, String> e() {
        return this.b;
    }

    @Override // com.amap.api.col.s.dd
    public final byte[] g() {
        return this.a;
    }
}