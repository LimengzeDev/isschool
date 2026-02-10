package com.loc;

import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.net.HttpHeaders;
import com.loc.bl;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LogUpdateRequest.java */
public final class am extends r {
    private byte[] a;
    private String b;

    public am(byte[] bArr, String str) {
        this.b = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        this.a = (byte[]) bArr.clone();
        this.b = str;
        a(bl.a.SINGLE);
        a(bl.c.HTTP);
    }

    @Override // com.loc.bl
    public final Map<String, String> a() {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpHeaders.CONTENT_TYPE, "application/zip");
        hashMap.put(HttpHeaders.CONTENT_LENGTH, String.valueOf(this.a.length));
        return hashMap;
    }

    @Override // com.loc.bl
    public final String b() {
        String c = x.c(ag.b);
        byte[] a = x.a(ag.a);
        byte[] bArr = new byte[a.length + 50];
        System.arraycopy(this.a, 0, bArr, 0, 50);
        System.arraycopy(a, 0, bArr, 50, a.length);
        return String.format(c, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, this.b, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, TtmlNode.TEXT_EMPHASIS_MARK_OPEN, s.a(bArr));
    }

    @Override // com.loc.bl
    public final boolean c_() {
        return false;
    }

    @Override // com.loc.bl
    public final Map<String, String> d() {
        return null;
    }

    @Override // com.loc.bl
    public final byte[] e() {
        return this.a;
    }
}