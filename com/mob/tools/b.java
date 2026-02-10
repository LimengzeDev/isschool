package com.mob.tools;

import com.mob.commons.C0112r;
import java.lang.Thread;

public class b implements Thread.UncaughtExceptionHandler {
    private static Thread.UncaughtExceptionHandler a = null;
    private static volatile boolean b = false;
    private static volatile boolean c = false;

    public static synchronized void a() {
        synchronized (b.class) {
            if (!b && C0112r.h && !c) {
                c = true;
                a = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new b());
            }
        }
    }

    private b() {
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            MobLog.getInstance().d("UE handled, processing...", new Object[0]);
            MobLog.getInstance().crash(th);
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = a;
            if (uncaughtExceptionHandler2 == null || (uncaughtExceptionHandler2 instanceof b)) {
            }
        } catch (Throwable th2) {
            try {
                MobLog.getInstance().d(th2);
                if (uncaughtExceptionHandler == null) {
                    return;
                }
            } finally {
                uncaughtExceptionHandler = a;
                if (uncaughtExceptionHandler != null && !(uncaughtExceptionHandler instanceof b)) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            }
        }
    }
}