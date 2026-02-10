package com.mob.mgs.impl;

import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;

public class e {
    private static e a = new e();

    private e() {
    }

    public static e a() {
        return a;
    }

    public void a(String str) {
        NLog mobLog = MobLog.getInstance();
        mobLog.d("[MC][MGS]" + str, new Object[0]);
    }

    public void b(String str) {
        NLog mobLog = MobLog.getInstance();
        mobLog.d("[MC][MGS]" + str, new Object[0]);
    }

    public void a(Throwable th) {
        MobLog.getInstance().d(th, "[MC][MGS]", new Object[0]);
    }

    public void a(String str, Throwable th) {
        NLog mobLog = MobLog.getInstance();
        mobLog.d(th, "[MC][MGS] " + str, new Object[0]);
    }

    public void b(Throwable th) {
        MobLog.getInstance().e(th, "[MC][MGS]", new Object[0]);
    }
}