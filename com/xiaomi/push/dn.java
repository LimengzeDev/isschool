package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.mipush.sdk.Constants;

public class dn extends dm {
    @Override // com.xiaomi.push.af.a
    /* renamed from: a */
    public String mo149a() {
        return "23";
    }

    public dn(Context context, int i) {
        super(context, i);
    }

    @Override // com.xiaomi.push.dm
    public String b() {
        return "ram:" + i.m579a() + Constants.ACCEPT_TIME_SEPARATOR_SP + "rom:" + i.m584b() + "|ramOriginal:" + i.c() + Constants.ACCEPT_TIME_SEPARATOR_SP + "romOriginal:" + i.d();
    }

    @Override // com.xiaomi.push.dm
    public gi a() {
        return gi.Storage;
    }
}