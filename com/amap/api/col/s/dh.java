package com.amap.api.col.s;

import android.content.Context;

/* compiled from: OfflineLocEntity.java */
public final class dh {
    private Context a;
    private bt b;
    private String c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final byte[] a() {
        return bu.a(a(this.a, this.b, this.c));
    }

    private static String a(Context context, bt btVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(btVar.d());
            sb.append("\",\"product\":\"");
            sb.append(btVar.b());
            sb.append("\",\"nt\":\"");
            sb.append(bm.d(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }
}