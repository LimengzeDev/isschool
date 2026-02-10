package cn.jiguang.ai;

public class a<T> {
    String a;
    String b;
    T c;
    boolean d;
    boolean e;

    public a(String str, String str2, T t) {
        this.a = str;
        this.b = str2;
        if (t == null) {
            throw new IllegalArgumentException("default value can not be null");
        }
        this.c = t;
    }

    public static a<Long> a() {
        return new a("cn.jiguang.sdk.user.profile", "key_rid_time", 0L).k();
    }

    public static a<String> b() {
        return new a<>("cn.jiguang.sdk.device", "di_ml", "");
    }

    public static a<String> c() {
        return new a<>("cn.jiguang.sdk.device", "di_mft", "");
    }

    public static a<String> d() {
        return new a<>("cn.jiguang.sdk.device", "di_rm", "");
    }

    public static a<String> e() {
        return new a<>("cn.jiguang.sdk.device", "di_ov", "");
    }

    private a<T> k() {
        this.d = true;
        return this;
    }

    public a<T> a(T t) {
        this.c = t;
        return this;
    }

    public String f() {
        return this.a;
    }

    public String g() {
        return this.b;
    }

    public T h() {
        return this.c;
    }

    public boolean i() {
        return this.d;
    }

    public boolean j() {
        return this.e;
    }
}