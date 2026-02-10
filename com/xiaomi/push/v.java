package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;

public abstract class v implements Runnable {
    private Context a;

    /* renamed from: a  reason: collision with other field name */
    private File f1070a;

    /* renamed from: a  reason: collision with other field name */
    private Runnable f1071a;

    protected abstract void a(Context context);

    private v(Context context, File file) {
        this.a = context;
        this.f1070a = file;
    }

    public static void a(Context context, File file, final Runnable runnable) {
        new v(context, file) { // from class: com.xiaomi.push.v.1
            @Override // com.xiaomi.push.v
            protected void a(Context context2) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }.run();
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = null;
        try {
            try {
                if (this.f1070a == null) {
                    this.f1070a = new File(this.a.getFilesDir(), "default_locker");
                }
                uVar = u.a(this.a, this.f1070a);
                Runnable runnable = this.f1071a;
                if (runnable != null) {
                    runnable.run();
                }
                a(this.a);
                if (uVar == null) {
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
                if (uVar == null) {
                    return;
                }
            }
            uVar.a();
        } catch (Throwable th) {
            if (uVar != null) {
                uVar.a();
            }
            throw th;
        }
    }
}