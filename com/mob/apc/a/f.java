package com.mob.apc.a;

import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;

public class f {
    private static f a = new f();

    private f() {
    }

    public static f a() {
        return a;
    }

    public void a(Throwable th) {
        MobLog.getInstance().d(th, "%s", "[MC][APC]");
    }

    public void a(String str, Object... objArr) {
        NLog mobLog = MobLog.getInstance();
        mobLog.d("[MC][APC]" + String.format(str, objArr), new Object[0]);
    }

    public void b(String str, Object... objArr) {
        NLog mobLog = MobLog.getInstance();
        mobLog.i("[MC][APC]" + String.format(str, objArr));
    }
}