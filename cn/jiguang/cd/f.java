package cn.jiguang.cd;

import android.os.Handler;
import android.os.Looper;

final class f implements e {
    private final Handler a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f() {
        this(Looper.getMainLooper());
    }

    f(Looper looper) {
        this.a = new Handler(looper);
    }

    @Override // cn.jiguang.cd.e
    public Thread a() {
        return this.a.getLooper().getThread();
    }

    @Override // cn.jiguang.cd.e
    public void a(Runnable runnable) {
        this.a.post(runnable);
    }
}