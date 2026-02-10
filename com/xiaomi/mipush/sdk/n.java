package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
public class n {
    int a = 0;

    /* renamed from: a  reason: collision with other field name */
    String f91a = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return !TextUtils.isEmpty(nVar.f91a) && nVar.f91a.equals(this.f91a);
    }
}