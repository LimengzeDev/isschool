package cn.jiguang.ao;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import java.util.Locale;

public class h {
    private static h e = new h();
    private String a;
    private String b;
    private String c;
    private String d;

    private h() {
    }

    public static h a() {
        return e;
    }

    public String a(Context context) {
        if (cn.jiguang.ar.a.a().f(2009)) {
            if (TextUtils.isEmpty(this.a)) {
                String str = (String) cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.b());
                this.a = str;
                if (TextUtils.isEmpty(str)) {
                    if (cn.jiguang.ar.a.a().e(2009)) {
                        this.a = String.format(Locale.ENGLISH, Build.MODEL, new Object[0]);
                        cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.b().a(this.a));
                        return this.a;
                    }
                    return "";
                }
                return this.a;
            }
            return this.a;
        }
        return "";
    }

    public void a(Context context, String str) {
        this.b = str;
        cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.e().a(str));
    }

    public String b(Context context) {
        if (cn.jiguang.ar.a.a().f(2008)) {
            if (TextUtils.isEmpty(this.c)) {
                String str = (String) cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.c());
                this.c = str;
                if (TextUtils.isEmpty(str)) {
                    if (cn.jiguang.ar.a.a().e(2008)) {
                        this.c = String.format(Locale.ENGLISH, Build.MANUFACTURER, new Object[0]);
                        cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.c().a(this.c));
                        return this.c;
                    }
                    return "";
                }
                return this.c;
            }
            return this.c;
        }
        return "";
    }

    public String c(Context context) {
        if (cn.jiguang.ar.a.a().f(2011)) {
            if (TextUtils.isEmpty(this.b)) {
                String str = (String) cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.e());
                this.b = str;
                if (TextUtils.isEmpty(str)) {
                    if (cn.jiguang.ar.a.a().e(2011)) {
                        this.b = Integer.toString(Build.VERSION.SDK_INT);
                        cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.e().a(this.b));
                        return this.b;
                    }
                    return "";
                }
                return this.b;
            }
            return this.b;
        }
        return "";
    }

    public String d(Context context) {
        if (cn.jiguang.ar.a.a().f(PointerIconCompat.TYPE_ZOOM_OUT)) {
            if (TextUtils.isEmpty(this.d)) {
                String str = (String) cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.d());
                this.d = str;
                if (TextUtils.isEmpty(str)) {
                    if (cn.jiguang.ar.a.a().e(PointerIconCompat.TYPE_ZOOM_OUT)) {
                        this.d = cn.jiguang.bb.e.a(context);
                        cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.d().a(this.d));
                        return this.d;
                    }
                    return "";
                }
                return this.d;
            }
            return this.d;
        }
        return "";
    }
}