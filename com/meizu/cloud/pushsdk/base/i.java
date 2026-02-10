package com.meizu.cloud.pushsdk.base;

public class i<T> {
    private T a;
    private T b;

    /* JADX INFO: Access modifiers changed from: protected */
    public i(T t) {
        if (t == null) {
            throw new RuntimeException("proxy must be has a default implementation");
        }
        this.b = t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T c() {
        T t = this.a;
        return t != null ? t : this.b;
    }
}