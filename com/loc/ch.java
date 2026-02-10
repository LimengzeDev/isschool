package com.loc;

import android.content.Context;

/* compiled from: WiFiUplateStrategy.java */
public final class ch extends cg {
    private Context a;
    private boolean b = false;

    public ch(Context context) {
        this.a = context;
    }

    @Override // com.loc.cg
    protected final boolean a() {
        return o.o(this.a) == 1 || this.b;
    }
}