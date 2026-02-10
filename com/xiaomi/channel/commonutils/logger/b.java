package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.push.j;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class b {
    private static int a = 2;

    /* renamed from: a  reason: collision with other field name */
    private static Context f23a = null;

    /* renamed from: a  reason: collision with other field name */
    private static boolean f29a = false;

    /* renamed from: b  reason: collision with other field name */
    private static boolean f30b = false;

    /* renamed from: a  reason: collision with other field name */
    private static String f26a = "XMPush-" + Process.myPid();

    /* renamed from: a  reason: collision with other field name */
    private static LoggerInterface f24a = new a();

    /* renamed from: a  reason: collision with other field name */
    private static final HashMap<Integer, Long> f27a = new HashMap<>();
    private static final HashMap<Integer, String> b = new HashMap<>();

    /* renamed from: a  reason: collision with other field name */
    private static final Integer f25a = -1;

    /* renamed from: a  reason: collision with other field name */
    private static AtomicInteger f28a = new AtomicInteger(1);

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m17a() {
        return false;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class a implements LoggerInterface {
        private String a = b.f26a;

        a() {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void setTag(String str) {
            this.a = str;
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str) {
            Log.v(this.a, str);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str, Throwable th) {
            Log.v(this.a, str, th);
        }
    }

    public static void a(LoggerInterface loggerInterface) {
        f24a = loggerInterface;
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m18a(int i) {
        return i >= a || m17a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m14a(String str) {
        if (m18a(2)) {
            a(2, m13a(str));
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m15a(String str, String str2) {
        if (m18a(2)) {
            a(2, b(str, str2));
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m16a(String str, Object... objArr) {
        if (m18a(2)) {
            a(2, a(str, objArr));
        }
    }

    public static void b(String str) {
        if (m18a(0)) {
            a(0, m13a(str));
        }
    }

    public static void c(String str) {
        if (m18a(0)) {
            a(1, m13a(str));
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public static void m19b(String str, String str2) {
        if (m18a(1)) {
            a(1, b(str, str2));
        }
    }

    public static void b(String str, Object... objArr) {
        if (m18a(1)) {
            a(1, a(str, objArr));
        }
    }

    public static void a(String str, Throwable th) {
        if (m18a(4)) {
            a(4, m13a(str), th);
        }
    }

    public static void a(Throwable th) {
        if (m18a(4)) {
            a(4, th);
        }
    }

    public static void d(String str) {
        if (m18a(4)) {
            a(4, m13a(str));
        }
    }

    public static void c(String str, String str2) {
        if (m18a(4)) {
            a(4, b(str, str2));
        }
    }

    public static Integer a(String str) {
        if (a <= 1) {
            Integer valueOf = Integer.valueOf(f28a.incrementAndGet());
            f27a.put(valueOf, Long.valueOf(System.currentTimeMillis()));
            b.put(valueOf, str);
            LoggerInterface loggerInterface = f24a;
            loggerInterface.log(str + " starts");
            return valueOf;
        }
        return f25a;
    }

    public static void a(Integer num) {
        if (a <= 1) {
            HashMap<Integer, Long> hashMap = f27a;
            if (hashMap.containsKey(num)) {
                long currentTimeMillis = System.currentTimeMillis() - hashMap.remove(num).longValue();
                LoggerInterface loggerInterface = f24a;
                loggerInterface.log(b.remove(num) + " ends in " + currentTimeMillis + " ms");
            }
        }
    }

    public static void a(int i, String str) {
        if (i >= a) {
            f24a.log(str);
        } else if (m17a()) {
            Log.d("MyLog", "-->log(" + i + "): " + str);
        }
    }

    public static void a(int i, Throwable th) {
        if (i >= a) {
            f24a.log("", th);
        } else if (m17a()) {
            Log.w("MyLog", "-->log(" + i + "): ", th);
        }
    }

    public static void a(int i, String str, Throwable th) {
        if (i >= a) {
            f24a.log(str, th);
        } else if (m17a()) {
            Log.w("MyLog", "-->log(" + i + "): " + str, th);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private static String m13a(String str) {
        return b() + str;
    }

    private static String b(String str, String str2) {
        return b() + a(str, str2);
    }

    private static String a(String str, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("[Tid:");
        sb.append(Thread.currentThread().getId());
        sb.append("] ");
        sb.append("[");
        sb.append(str);
        sb.append("] ");
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                sb.append(obj);
            }
        }
        return sb.toString();
    }

    public static String a(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    private static String b() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    public static void a(int i) {
        if (i < 0 || i > 5) {
            a(2, "set log level as " + i);
        }
        a = i;
    }

    public static int a() {
        return a;
    }

    public static void a(Context context) {
        f23a = context;
        if (j.m591a(context)) {
            f29a = true;
        }
        if (j.m590a()) {
            f30b = true;
        }
    }

    public static void e(String str) {
        if (f29a) {
            m14a(str);
            return;
        }
        Log.w(f26a, m13a(str));
        if (f30b) {
            return;
        }
        m14a(str);
    }

    public static void d(String str, String str2) {
        if (f29a) {
            m15a(str, str2);
            return;
        }
        Log.w(f26a, b(str, str2));
        if (f30b) {
            return;
        }
        m15a(str, str2);
    }
}