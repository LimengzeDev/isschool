package com.meizu.cloud.pushsdk.a;

import android.content.Context;
import com.meizu.cloud.pushsdk.a.b;
import com.meizu.cloud.pushsdk.base.f;
import com.meizu.cloud.pushsdk.c.a.c;
import java.util.Map;

public class a {
    private static final String a = "a";

    public static c a(Context context) {
        c cVar = new c();
        b c = c(context);
        Map<String, String> a2 = c.a();
        Map<String, String> b = c.b();
        Map<String, Object> c2 = c.c();
        Map<String, Object> d = c.d();
        if (a2.size() > 0) {
            cVar.a("ui", a2);
        }
        if (b.size() > 0) {
            cVar.a("di", b);
        }
        if (c2.size() > 0) {
            cVar.a("ai", c2);
        }
        if (d.size() > 0) {
            cVar.a("li", d);
        }
        return cVar;
    }

    public static void b(final Context context) {
        f.a().execute(new Runnable() { // from class: com.meizu.cloud.pushsdk.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                com.meizu.cloud.pushsdk.a.a.b.a(context).a("POST", null, a.a(context).toString());
            }
        });
    }

    private static b c(Context context) {
        return new b.a().a(context).a();
    }
}