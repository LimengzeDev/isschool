package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class af {
    private static volatile af a;

    /* renamed from: a  reason: collision with other field name */
    private SharedPreferences f116a;

    /* renamed from: a  reason: collision with other field name */
    private ScheduledThreadPoolExecutor f119a = new ScheduledThreadPoolExecutor(1);

    /* renamed from: a  reason: collision with other field name */
    private Map<String, ScheduledFuture> f118a = new HashMap();

    /* renamed from: a  reason: collision with other field name */
    private Object f117a = new Object();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class a implements Runnable {
        /* renamed from: a */
        public abstract String mo149a();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class b implements Runnable {
        a a;

        void a() {
        }

        void b() {
        }

        public b(a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
            this.a.run();
            b();
        }
    }

    public static af a(Context context) {
        if (a == null) {
            synchronized (af.class) {
                if (a == null) {
                    a = new af(context);
                }
            }
        }
        return a;
    }

    private af(Context context) {
        this.f116a = context.getSharedPreferences("mipush_extra", 0);
    }

    public boolean a(a aVar, int i) {
        return a(aVar, i, 0);
    }

    public boolean a(a aVar, int i, int i2) {
        return a(aVar, i, i2, false);
    }

    public boolean a(a aVar, int i, int i2, final boolean z) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        final String a2 = a(aVar.mo149a());
        b bVar = new b(aVar) { // from class: com.xiaomi.push.af.1
            @Override // com.xiaomi.push.af.b
            void a() {
                super.a();
            }

            @Override // com.xiaomi.push.af.b
            void b() {
                if (z) {
                    return;
                }
                af.this.f116a.edit().putLong(a2, System.currentTimeMillis()).commit();
            }
        };
        if (!z) {
            long abs = Math.abs(System.currentTimeMillis() - this.f116a.getLong(a2, 0L)) / 1000;
            if (abs < i - i2) {
                i2 = (int) (i - abs);
            }
        }
        try {
            ScheduledFuture<?> scheduleAtFixedRate = this.f119a.scheduleAtFixedRate(bVar, i2, i, TimeUnit.SECONDS);
            synchronized (this.f117a) {
                this.f118a.put(aVar.mo149a(), scheduleAtFixedRate);
            }
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return true;
        }
    }

    public void a(Runnable runnable) {
        a(runnable, 0);
    }

    public void a(Runnable runnable, int i) {
        this.f119a.schedule(runnable, i, TimeUnit.SECONDS);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m96a(a aVar) {
        return b(aVar, 0);
    }

    public boolean b(a aVar, int i) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> schedule = this.f119a.schedule(new b(aVar) { // from class: com.xiaomi.push.af.2
            @Override // com.xiaomi.push.af.b
            void b() {
                synchronized (af.this.f117a) {
                    af.this.f118a.remove(this.a.mo149a());
                }
            }
        }, i, TimeUnit.SECONDS);
        synchronized (this.f117a) {
            this.f118a.put(aVar.mo149a(), schedule);
        }
        return true;
    }

    private ScheduledFuture a(a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f117a) {
            scheduledFuture = this.f118a.get(aVar.mo149a());
        }
        return scheduledFuture;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m97a(String str) {
        synchronized (this.f117a) {
            ScheduledFuture scheduledFuture = this.f118a.get(str);
            if (scheduledFuture == null) {
                return false;
            }
            this.f118a.remove(str);
            return scheduledFuture.cancel(false);
        }
    }

    private static String a(String str) {
        return "last_job_time" + str;
    }
}