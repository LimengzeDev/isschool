package cn.jiguang.o;

import android.content.Context;

public class c {
    private String a = "";
    private Context b;

    public c(Context context) {
        this.b = context;
    }

    public String a() {
        String c = b.a(this.b).c();
        return c == null ? "" : c;
    }

    public void a(String str) {
        this.a = str;
    }
}