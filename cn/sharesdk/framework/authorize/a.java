package cn.sharesdk.framework.authorize;

import android.app.Activity;

/* compiled from: AuthorizeParams.java */
public class a {
    private static volatile a a;
    private Activity b;
    private boolean c;

    public boolean a() {
        return this.c;
    }

    public void a(boolean z) {
        this.c = z;
    }

    public Activity b() {
        return this.b;
    }

    public void a(Activity activity) {
        this.b = activity;
    }

    public static a c() {
        synchronized (a.class) {
            if (a == null) {
                synchronized (a.class) {
                    if (a == null) {
                        a = new a();
                    }
                }
            }
        }
        return a;
    }
}