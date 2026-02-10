package com.loc;

import java.lang.Thread;

/* compiled from: BasicLogHandler.java */
public class ak {
    protected static ak a;
    protected Thread.UncaughtExceptionHandler b;
    protected boolean c = true;

    public static void a(Throwable th, String str, String str2) {
        ak akVar = a;
        if (akVar != null) {
            akVar.a(th, 1, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(w wVar, String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(w wVar, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Throwable th, int i, String str, String str2) {
    }
}