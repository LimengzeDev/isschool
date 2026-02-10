package com.xiaomi.push;

public class im extends hv {
    protected int a;

    public im() {
        this.a = 0;
    }

    public im(int i) {
        this.a = i;
    }

    public im(int i, String str) {
        super(str);
        this.a = i;
    }

    public im(String str) {
        super(str);
        this.a = 0;
    }

    public im(int i, Throwable th) {
        super(th);
        this.a = i;
    }
}