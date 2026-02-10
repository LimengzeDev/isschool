package cn.jiguang.cd;

public final class c extends RuntimeException {
    private final cn.jiguang.ce.b a;
    private final Throwable b;
    private final Thread c;
    private final boolean d;

    public c(cn.jiguang.ce.b bVar, Throwable th, Thread thread) {
        this(bVar, th, thread, false);
    }

    public c(cn.jiguang.ce.b bVar, Throwable th, Thread thread, boolean z) {
        this.a = bVar;
        this.b = th;
        this.c = thread;
        this.d = z;
    }

    public cn.jiguang.ce.b a() {
        return this.a;
    }

    public Throwable b() {
        return this.b;
    }

    public Thread c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}