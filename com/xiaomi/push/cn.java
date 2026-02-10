package com.xiaomi.push;

import android.content.Context;

public class cn implements fg, fl {
    private Context a;

    @Override // com.xiaomi.push.fl
    /* renamed from: a */
    public boolean mo206a(fp fpVar) {
        return true;
    }

    public cn(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.fg
    public void a(fp fpVar) {
        cu.a(this.a);
    }

    @Override // com.xiaomi.push.fg
    public void a(es esVar) {
        if (esVar != null && esVar.a() == 0 && "PING".equals(esVar.m356a())) {
            cu.c(this.a);
        } else {
            cu.a(this.a);
        }
    }
}