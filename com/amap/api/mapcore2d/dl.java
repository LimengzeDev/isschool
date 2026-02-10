package com.amap.api.mapcore2d;

import android.content.Context;
import java.lang.Thread;

/* compiled from: BasicLogHandler.java */
public class dl {
    protected static dl a;
    protected Thread.UncaughtExceptionHandler b;
    protected boolean c = true;

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Context context, da daVar, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(da daVar, String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Throwable th, int i, String str, String str2) {
    }

    public static void a(Throwable th, String str, String str2) {
        dl dlVar = a;
        if (dlVar != null) {
            dlVar.a(th, 1, str, str2);
        }
    }
}