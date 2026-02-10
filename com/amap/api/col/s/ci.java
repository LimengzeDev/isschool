package com.amap.api.col.s;

import com.amap.api.col.s.dd;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LogUpdateRequest.java */
public final class ci extends bp {
    private byte[] a;
    private String b;

    @Override // com.amap.api.col.s.dd
    public final boolean b_() {
        return false;
    }

    @Override // com.amap.api.col.s.dd
    public final Map<String, String> e() {
        return null;
    }

    public ci(byte[] bArr, String str) {
        this.b = "1";
        this.a = (byte[]) bArr.clone();
        this.b = str;
        a(dd.a.SINGLE);
        a(dd.c.HTTP);
    }

    @Override // com.amap.api.col.s.dd
    public final Map<String, String> f() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/zip");
        hashMap.put("Content-Length", String.valueOf(this.a.length));
        return hashMap;
    }

    @Override // com.amap.api.col.s.dd
    public final String h() {
        String c = bu.c(cd.b);
        byte[] a = bu.a(cd.a);
        byte[] bArr = new byte[a.length + 50];
        System.arraycopy(this.a, 0, bArr, 0, 50);
        System.arraycopy(a, 0, bArr, 50, a.length);
        return String.format(c, "1", this.b, "1", "open", bq.a(bArr));
    }

    @Override // com.amap.api.col.s.dd
    public final byte[] g() {
        return this.a;
    }
}