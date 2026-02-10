package cn.jiguang.l;

import android.content.Context;
import android.net.Uri;
import cn.jiguang.ah.d;

public class b {
    private Context a;
    private Uri b;

    public b(Context context) {
        this.a = context;
        String f = d.f("k97muQEI3n3mlJTZdD9q3lC6tvCVkeY7wPOrf0wd0l4zQtrGyn5uq0enBKOySISr");
        cn.jiguang.w.a.b("NubiaOpenIDHelper", "url: " + f);
        this.b = Uri.parse(f);
    }

    public String a() {
        try {
            return a.a(this.a, this.b);
        } catch (Exception e) {
            cn.jiguang.w.a.f("NubiaOpenIDHelper", "get Ids-oa error: " + e.getMessage());
            return "";
        }
    }
}