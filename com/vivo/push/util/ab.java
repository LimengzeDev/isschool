package com.vivo.push.util;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsCache.java */
public final class ab implements e {
    private ContentResolver a;

    @Override // com.vivo.push.util.e
    public final boolean a(Context context) {
        if (m.b()) {
            this.a = context.getContentResolver();
            return true;
        }
        return false;
    }

    @Override // com.vivo.push.util.e
    public final String a(String str, String str2) {
        try {
            return Settings.System.getString(this.a, str);
        } catch (Exception e) {
            e.printStackTrace();
            t.b("SettingsCache", "getString error by ".concat(String.valueOf(str)));
            return str2;
        }
    }
}