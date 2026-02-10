package cn.jiguang.ah;

import java.lang.Thread;

public abstract class e implements Runnable {
    private Thread.UncaughtExceptionHandler a = new Thread.UncaughtExceptionHandler() { // from class: cn.jiguang.ah.e.1
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            cn.jiguang.s.b.a(thread, th);
            StringBuilder sb = new StringBuilder();
            sb.append("name: ");
            sb.append(e.this.d);
            sb.append("thread id: ");
            sb.append(thread != null ? thread.getName() : "");
            sb.append("-");
            sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
            sb.append("\n e:");
            sb.append(th);
            cn.jiguang.w.a.h("JCommonRunnable", sb.toString());
        }
    };
    protected String d;

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.a);
        a();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }
}