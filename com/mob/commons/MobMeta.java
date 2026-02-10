package com.mob.commons;

import android.os.Looper;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.mob.tools.proguard.PublicMemberKeeper;

public class MobMeta implements PublicMemberKeeper {
    public static <T> T get(MobProduct mobProduct, String str, Class<T> cls, T t) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            NLog mobLog = MobLog.getInstance();
            mobLog.w("WARNING: gt mta in main: key = " + str);
        }
        Object a = C0112r.a(str, cls, mobProduct);
        if (a == null) {
            a = C0112r.a(str);
        }
        return a == null ? t : (T) a;
    }
}