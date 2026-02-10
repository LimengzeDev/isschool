package com.amap.api.mapcore2d;

import android.text.TextUtils;
import java.net.Proxy;
import java.util.Map;

/* compiled from: Request.java */
public abstract class ew {
    int c = com.alipay.sdk.data.a.g;
    int d = com.alipay.sdk.data.a.g;
    Proxy e = null;

    public byte[] a_() {
        return null;
    }

    public abstract Map<String, String> f();

    public abstract Map<String, String> g();

    public abstract String h();

    /* JADX INFO: Access modifiers changed from: protected */
    public String m() {
        return "";
    }

    public boolean o() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String l() {
        byte[] a_ = a_();
        if (a_ == null || a_.length == 0) {
            return h();
        }
        Map<String, String> g = g();
        if (g == null) {
            return h();
        }
        String a = eu.a(g);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(h());
        stringBuffer.append("?");
        stringBuffer.append(a);
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean n() {
        return !TextUtils.isEmpty(m());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] p() {
        byte[] a_ = a_();
        if (a_ == null || a_.length == 0) {
            String a = eu.a(g());
            return !TextUtils.isEmpty(a) ? db.a(a) : a_;
        }
        return a_;
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void b(int i) {
        this.d = i;
    }

    public final void a(Proxy proxy) {
        this.e = proxy;
    }
}