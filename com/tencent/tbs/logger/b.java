package com.tencent.tbs.logger;

import android.util.Log;

public class b implements f {
    static final int b = 2048;
    private int a;

    public b() {
        this(2048);
    }

    public b(int i) {
        this.a = i;
    }

    static int a(String str, int i, int i2) {
        if (i2 == str.length() || str.charAt(i2) == '\n') {
            return i2;
        }
        for (int i3 = i2 - 1; i < i3; i3--) {
            if (str.charAt(i3) == '\n') {
                return i3 + 1;
            }
        }
        return i2;
    }

    @Override // com.tencent.tbs.logger.f
    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        if (dVar.d.length() <= this.a) {
            Log.println(dVar.b.a(), dVar.c, dVar.d);
            return;
        }
        int length = dVar.d.length();
        int i = 0;
        while (i < length) {
            int a = a(dVar.d, i, Math.min(this.a + i, length));
            Log.println(dVar.b.a(), dVar.c, dVar.d.substring(i, a));
            i = a;
        }
    }

    @Override // com.tencent.tbs.logger.f
    public void close() {
    }
}