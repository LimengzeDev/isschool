package cn.jiguang.k;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import cn.jiguang.ah.d;
import com.alipay.sdk.packet.e;
import java.lang.reflect.Method;

public class b {
    private static Context a = null;
    private static boolean b = false;
    private static b c;
    private static a d;
    private static Object e = new Object();
    private static HandlerThread f;
    private static Handler g;
    private static String h;
    private static String i;
    private static String j;
    private static String k;

    private b() {
    }

    public static b a(Context context) {
        if (c == null) {
            c = new b();
            a = context;
            f();
            d = new a(a);
            a();
        }
        return c;
    }

    public static void a() {
        Context context = null;
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
            method.setAccessible(true);
            context = (Context) method.invoke(null, new Object[0]);
        } catch (Exception e2) {
            cn.jiguang.w.a.f("MeizuIdManager", "ActivityThread:currentApplication --> " + e2.toString());
        }
        if (context != null) {
            PackageManager packageManager = context.getPackageManager();
            String f2 = d.f("rIjLIWp9yd1+l2BByOWYjPjGCBlvF2tDounrABnhodw=");
            if (packageManager != null && packageManager.resolveContentProvider(f2, 0) != null) {
                try {
                    Cursor query = context.getContentResolver().query(Uri.parse(d.f("SyfFpc71r1BITMlIo0m1Vt2cR3sdiPGnMd0WMSsF4yU8+J95KN/jHVtZShu2ONYO")), null, null, new String[]{"supported"}, null);
                    if (query != null) {
                        query.moveToFirst();
                        int columnIndex = query.getColumnIndex("value");
                        if (columnIndex >= 0) {
                            b = "0".equals(query.getString(columnIndex));
                        } else {
                            b = false;
                        }
                        query.close();
                    }
                } catch (Throwable unused) {
                    cn.jiguang.w.a.b("MeizuIdManager", "mz not support");
                }
                cn.jiguang.w.a.b("MeizuIdManager", "check meizu supported:" + b);
            }
        }
        b = false;
        cn.jiguang.w.a.b("MeizuIdManager", "check meizu supported:" + b);
    }

    private void b(int i2) {
        String str;
        Message obtainMessage = g.obtainMessage();
        obtainMessage.what = 11;
        Bundle bundle = new Bundle();
        if (i2 == 0) {
            str = "ggTIEepvzybHoO4C7/s5eQ==";
        } else if (i2 != 1) {
            if (i2 == 2) {
                str = "bRmfYSLDPlLJ9XQro1+/dQ==";
            }
            obtainMessage.setData(bundle);
            g.sendMessage(obtainMessage);
        } else {
            str = "QlAKJNz4iTmDadRoCSAs4A==";
        }
        bundle.putString(e.p, d.f(str));
        obtainMessage.setData(bundle);
        g.sendMessage(obtainMessage);
    }

    private static void f() {
        HandlerThread handlerThread = new HandlerThread("jg_mzdb_thread");
        f = handlerThread;
        handlerThread.start();
        g = new Handler(f.getLooper()) { // from class: cn.jiguang.k.b.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 11) {
                    cn.jiguang.w.a.b("MeizuIdManager", "message type valid");
                    return;
                }
                try {
                    String unused = b.h = b.d.a(message.getData().getString(e.p));
                } catch (Throwable th) {
                    String unused2 = b.h = "";
                    cn.jiguang.w.a.b("MeizuIdManager", "getID exception, " + th.getMessage());
                }
                synchronized (b.e) {
                    b.e.notify();
                }
            }
        };
    }

    public void a(int i2) {
        String str;
        String str2;
        synchronized (e) {
            b(i2);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                e.wait(2000L);
            } catch (InterruptedException e2) {
                cn.jiguang.w.a.f("MeizuIdManager", "lock wait err: " + e2.getMessage());
            }
            if (SystemClock.uptimeMillis() - uptimeMillis >= 2000) {
                str = "MeizuIdManager";
                str2 = "query timeout";
            } else if (i2 == 0) {
                i = h;
                h = null;
                str = "MeizuIdManager";
                str2 = "query aaid: " + i;
            } else if (i2 == 1) {
                String str3 = h;
                if (str3 == null) {
                    str = "MeizuIdManager";
                    str2 = "get ids-va failed";
                } else {
                    j = str3;
                    h = null;
                    str = "MeizuIdManager";
                    str2 = "query aaid: " + j;
                }
            } else if (i2 == 2) {
                String str4 = h;
                if (str4 == null) {
                    str = "MeizuIdManager";
                    str2 = "get ids-aa failed";
                } else {
                    k = str4;
                    h = null;
                    str = "MeizuIdManager";
                    str2 = "query aaid: " + k;
                }
            }
            cn.jiguang.w.a.b(str, str2);
        }
    }

    public boolean b() {
        return b;
    }

    public String c() {
        if (b()) {
            String str = i;
            if (str != null) {
                return str;
            }
            a(0);
            return i;
        }
        return null;
    }
}