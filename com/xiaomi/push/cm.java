package com.xiaomi.push;

import android.content.Context;

public class cm implements fg, fl {
    private Context a;

    @Override // com.xiaomi.push.fl
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo206a(fp fpVar) {
        return true;
    }

    public cm(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.fg
    public void a(fp fpVar) {
        cu.b(this.a);
    }

    @Override // com.xiaomi.push.fg
    public void a(es esVar) {
        if (esVar != null && esVar.a() == 0 && "PING".equals(esVar.m356a())) {
            cu.d(this.a);
        } else {
            cu.b(this.a);
        }
    }
}