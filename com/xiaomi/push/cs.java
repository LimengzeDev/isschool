package com.xiaomi.push;

import android.content.Context;

public class cs implements fe {
    private Context a;

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar) {
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, Exception exc) {
    }

    public cs(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, int i, Exception exc) {
        co.a(this.a, fbVar.mo380a(), i);
    }

    @Override // com.xiaomi.push.fe
    public void b(fb fbVar) {
        co.m207a(this.a);
    }
}