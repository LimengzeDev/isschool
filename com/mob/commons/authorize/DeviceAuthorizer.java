package com.mob.commons.authorize;

import android.content.Context;
import com.mob.commons.MobProduct;
import com.mob.commons.e;
import com.mob.commons.j;
import com.mob.tools.proguard.PublicMemberKeeper;

@Deprecated
public final class DeviceAuthorizer implements PublicMemberKeeper {
    public static boolean isFor() {
        return e.a();
    }

    public static String getMString(Context context) {
        return e.a(context);
    }

    public static String authorizeForOnce() {
        return e.b();
    }

    public static boolean isClear() {
        return j.a().b();
    }

    public static synchronized String authorize(MobProduct mobProduct) {
        String a;
        synchronized (DeviceAuthorizer.class) {
            a = e.a(mobProduct);
        }
        return a;
    }
}