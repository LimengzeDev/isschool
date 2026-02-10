package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PoiHandler.java */
public abstract class w<T, V> extends b<T, V> {
    public w(Context context, T t) {
        super(context, t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean c(String str) {
        return str == null || str.equals("") || str.equals("[]");
    }
}