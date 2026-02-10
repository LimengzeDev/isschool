package com.mob.tools.utils;

import android.text.TextUtils;
import com.mob.tools.MobLog;

public abstract class j extends Thread {
    protected abstract void a() throws Throwable;

    public j() {
    }

    public j(String str) {
        if (TextUtils.isEmpty("M-")) {
            return;
        }
        setName("M-" + str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            a(th);
        }
    }

    protected void a(Throwable th) {
        MobLog.getInstance().d(th);
    }
}