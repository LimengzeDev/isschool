package com.amap.api.col.s;

import java.lang.Thread;

/* compiled from: BasicLogHandler.java */
public class cg {
    protected static cg a;
    protected Thread.UncaughtExceptionHandler b;
    protected boolean c = true;

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(bt btVar, String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(bt btVar, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Throwable th, int i, String str, String str2) {
    }

    public static void a(Throwable th, String str, String str2) {
        cg cgVar = a;
        if (cgVar != null) {
            cgVar.a(th, 1, str, str2);
        }
    }
}