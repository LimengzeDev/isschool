package com.google.android.gms.internal;

import android.content.Context;

public final class zzbeb {
    private static Context zzfzp;
    private static Boolean zzfzq;

    public static synchronized boolean zzcp(Context context) {
        boolean z;
        Boolean bool;
        synchronized (zzbeb.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = zzfzp;
            if (context2 == null || (bool = zzfzq) == null || context2 != applicationContext) {
                zzfzq = null;
                if (!com.google.android.gms.common.util.zzp.isAtLeastO()) {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        zzfzq = true;
                    } catch (ClassNotFoundException unused) {
                        z = false;
                    }
                    zzfzp = applicationContext;
                    return zzfzq.booleanValue();
                }
                z = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                zzfzq = z;
                zzfzp = applicationContext;
                return zzfzq.booleanValue();
            }
            return bool.booleanValue();
        }
    }
}