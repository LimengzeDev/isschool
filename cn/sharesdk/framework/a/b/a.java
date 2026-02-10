package cn.sharesdk.framework.a.b;

/* compiled from: ApiEvent.java */
public class a extends c {
    private static int c;
    private static long d;
    public int a;
    public String b;

    @Override // cn.sharesdk.framework.a.b.c
    protected String a() {
        return "[API]";
    }

    @Override // cn.sharesdk.framework.a.b.c
    protected int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.a.b.c
    protected int c() {
        return 50;
    }

    @Override // cn.sharesdk.framework.a.b.c
    public String toString() {
        return super.toString() + '|' + this.a + '|' + this.b;
    }

    @Override // cn.sharesdk.framework.a.b.c
    protected long d() {
        return c;
    }

    @Override // cn.sharesdk.framework.a.b.c
    protected long e() {
        return d;
    }

    @Override // cn.sharesdk.framework.a.b.c
    protected void f() {
        c++;
    }

    @Override // cn.sharesdk.framework.a.b.c
    protected void a(long j) {
        d = j;
    }
}