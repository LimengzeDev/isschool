package cn.jiguang.ce;

public final class b {
    private final transient Thread a;
    private String b;
    private Boolean c;

    public b() {
        this(null);
    }

    public b(Thread thread) {
        this.a = thread;
    }

    public String a() {
        return this.b;
    }

    public void a(Boolean bool) {
        this.c = bool;
    }

    public void a(String str) {
        this.b = str;
    }

    public Boolean b() {
        return this.c;
    }
}