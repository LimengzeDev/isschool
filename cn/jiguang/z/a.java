package cn.jiguang.z;

public class a {
    private String a;
    private String b;
    private int c;
    private long d;

    public a a(int i) {
        this.c = i;
        return this;
    }

    public a a(long j) {
        this.d = j;
        return this;
    }

    public a a(String str) {
        this.a = str;
        return this;
    }

    public String a() {
        return this.a;
    }

    public a b(String str) {
        this.b = str;
        return this;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public String toString() {
        return "JCollectResultInfo{\ncollectType='" + this.a + "'\ncollectChildType='" + this.b + "'\n, collectResultCode=" + this.c + "\n, collectMillTime=" + this.d + "\n}";
    }
}