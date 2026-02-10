package com.amap.api.col.s;

import android.content.Context;

/* compiled from: WiFiUplateStrategy.java */
public final class dz extends dy {
    private Context a;
    private boolean b = false;

    public dz(Context context) {
        this.a = context;
    }

    @Override // com.amap.api.col.s.dy
    protected final boolean a() {
        return bm.n(this.a) == 1 || this.b;
    }
}