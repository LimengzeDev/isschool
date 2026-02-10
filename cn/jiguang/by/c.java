package cn.jiguang.by;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.f.h;
import java.util.HashMap;
import java.util.Map;

public class c {
    private static int a;
    private static c b;
    private final Map<String, Integer> c = new HashMap();

    private c() {
    }

    public static c a() {
        if (b == null) {
            synchronized (c.class) {
                if (b == null) {
                    b = new c();
                }
            }
        }
        return b;
    }

    public static void a(int i) {
        if (i > 3 || i < 0) {
            return;
        }
        a = i;
    }

    public void a(Context context, int i) {
        String c = h.c(context);
        boolean equals = "wifi".equals(c);
        String j = (equals && cn.jiguang.d.a.l(context)) ? cn.jiguang.f.a.j(context) : "";
        boolean z = !TextUtils.isEmpty(j);
        if (!equals || z) {
            this.c.put(c + j, Integer.valueOf(i));
        }
        if (z) {
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.h(j).a((cn.jiguang.g.a<Integer>) Integer.valueOf(i)));
        }
    }

    public int b(int i) {
        int i2 = a;
        if (i2 == 2 || i2 == 1) {
            return i2;
        }
        if (i != 1) {
            if (i != 2) {
                return i2;
            }
            return 2;
        }
        return 1;
    }
}