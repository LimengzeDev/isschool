package com.amap.api.col.s;

import java.io.File;

/* compiled from: FileNumUpdateStrategy.java */
public final class du extends dy {
    private int a;
    private String b;

    public du(String str, dy dyVar) {
        super(dyVar);
        this.a = 30;
        this.b = str;
    }

    @Override // com.amap.api.col.s.dy
    protected final boolean a() {
        return a(this.b) >= this.a;
    }

    private static int a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            cj.c(th, "fus", "gfn");
            return 0;
        }
    }
}