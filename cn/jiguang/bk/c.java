package cn.jiguang.bk;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

public class c {
    private static boolean a = false;
    private static boolean b = false;
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = false;
    private static boolean f = false;
    private static boolean g = false;
    private static boolean h = false;
    private static boolean i = false;
    private static boolean j = false;
    private static boolean k = false;
    private static volatile c l;
    private static final Object m = new Object();
    private static AtomicInteger n = new AtomicInteger(0);

    private c() {
        a = h();
        b = i();
        c = j();
        d = k();
        e = l();
        f = n();
        g = m();
        h = o();
        i = p();
        j = q();
        k = r();
    }

    public static c a() {
        if (l == null) {
            l = new c();
        }
        return l;
    }

    public static boolean b() {
        return (!f || a || b || c || d || e || h || i || j || k) ? false : true;
    }

    private static boolean h() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 1) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p jpush init");
            return a;
        }
        i2 = n.addAndGet(1);
        try {
            Class.forName("cn.jpush.android.api.JPushInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJpushSDK:" + e.getMessage());
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJpushSDK:" + z + ", mPluginInitState: " + i2);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJpushSDK:" + z + ", mPluginInitState: " + i2);
        return z;
    }

    private static boolean i() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 2) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p jmessage init");
            return b;
        }
        int i3 = n.addAndGet(2);
        try {
            Class.forName("cn.jpush.im.android.api.JMessageClient");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJMessageSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJMessageSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJMessageSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean j() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 4) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p janalytics init");
            return c;
        }
        int i3 = n.addAndGet(4);
        try {
            Class.forName("cn.jiguang.analytics.android.api.JAnalyticsInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJanalyticsSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJanalyticsSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJanalyticsSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean k() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 8) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p jshare init");
            return d;
        }
        int i3 = n.addAndGet(8);
        try {
            Class.forName("cn.jiguang.share.android.api.JShareInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJshareSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJshareSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJshareSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean l() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 16) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p ad init");
            return e;
        }
        int i3 = n.addAndGet(16);
        try {
            Class.forName("cn.jiguang.union.ads.base.api.JAdApi");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginAdSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginAdSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginAdSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean m() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 32) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p jcommon init");
            return g;
        }
        int i3 = n.addAndGet(32);
        try {
            Class.forName("cn.jiguang.common.api.JCommonInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJCommonSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJCommonSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJCommonSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean n() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 64) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p jverification init");
            return f;
        }
        int i3 = n.addAndGet(64);
        try {
            Class.forName("cn.jiguang.verifysdk.api.JVerificationInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJVerificationSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJVerificationSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJVerificationSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean o() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 128) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p jmlink init");
            return h;
        }
        int i3 = n.addAndGet(128);
        try {
            Class.forName("cn.jiguang.jmlinksdk.core.JMlinkInterfaceImpl");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJMLinkSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJMLinkSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJMLinkSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean p() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 256) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p junion init");
            return i;
        }
        int i3 = n.addAndGet(256);
        try {
            Class.forName("cn.jiguang.junion.JUnionInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJUnionSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJUnionSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJUnionSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean q() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 512) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p jportrait init");
            return j;
        }
        int i3 = n.addAndGet(256);
        try {
            Class.forName("cn.jiguang.portrait.api.JPortraitInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJUnionSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJUnionSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJUnionSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    private static boolean r() {
        int i2;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i2 = 0;
        }
        if ((n.intValue() & 2048) != 0) {
            cn.jiguang.bq.d.c("JClientsHelper", "p joperate init");
            return j;
        }
        int i3 = n.addAndGet(2048);
        try {
            Class.forName("cn.jiguang.joperate.api.JOperateInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            i2 = i3;
            e = e3;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJOperateSDK:" + e.getMessage());
            i3 = i2;
            cn.jiguang.bq.d.a("JClientsHelper", "isPluginJOperateSDK:" + z + ", pluginState: " + i3);
            return z;
        }
        cn.jiguang.bq.d.a("JClientsHelper", "isPluginJOperateSDK:" + z + ", pluginState: " + i3);
        return z;
    }

    public boolean a(Context context) {
        boolean z = b || a || e;
        cn.jiguang.bq.d.c("JClientsHelper", "isNeedKeepTcpConnect:" + z);
        return z;
    }

    public boolean c() {
        return b;
    }

    public boolean d() {
        return a;
    }

    public boolean e() {
        return e;
    }

    public boolean f() {
        return f;
    }

    public boolean g() {
        return k;
    }
}