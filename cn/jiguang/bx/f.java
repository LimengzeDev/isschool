package cn.jiguang.bx;

public class f extends Exception {
    public final int a;

    public f(int i, String str) {
        super(str);
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "JException(" + this.a + "):" + getLocalizedMessage();
    }
}