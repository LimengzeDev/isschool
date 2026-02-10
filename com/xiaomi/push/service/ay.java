package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;

public final class ay implements aa {
    private static volatile ay a;

    /* renamed from: a  reason: collision with other field name */
    private long f984a;

    /* renamed from: a  reason: collision with other field name */
    Context f985a;

    /* renamed from: a  reason: collision with other field name */
    private SharedPreferences f986a;

    /* renamed from: a  reason: collision with other field name */
    private volatile boolean f988a = false;

    /* renamed from: a  reason: collision with other field name */
    private ConcurrentHashMap<String, a> f987a = new ConcurrentHashMap<>();

    public static ay a(Context context) {
        if (a == null) {
            synchronized (ay.class) {
                if (a == null) {
                    a = new ay(context);
                }
            }
        }
        return a;
    }

    private ay(Context context) {
        this.f985a = context.getApplicationContext();
        this.f986a = context.getSharedPreferences("sync", 0);
    }

    @Override // com.xiaomi.push.service.aa
    /* renamed from: a  reason: collision with other method in class */
    public void mo679a() {
        if (this.f988a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f984a < 3600000) {
            return;
        }
        this.f984a = currentTimeMillis;
        this.f988a = true;
        com.xiaomi.push.af.a(this.f985a).a(new Runnable() { // from class: com.xiaomi.push.service.ay.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    for (a aVar : ay.this.f987a.values()) {
                        aVar.run();
                    }
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("Sync job exception :" + e.getMessage());
                }
                ay.this.f988a = false;
            }
        }, (int) (Math.random() * 10.0d));
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class a implements Runnable {
        long a;

        /* renamed from: a  reason: collision with other field name */
        String f989a;

        abstract void a(ay ayVar);

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str, long j) {
            this.f989a = str;
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ay.a != null) {
                Context context = ay.a.f985a;
                if (com.xiaomi.push.av.c(context)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferences = ay.a.f986a;
                    if (currentTimeMillis - sharedPreferences.getLong(":ts-" + this.f989a, 0L) > this.a || com.xiaomi.push.ac.a(context)) {
                        SharedPreferences.Editor edit = ay.a.f986a.edit();
                        com.xiaomi.push.p.a(edit.putLong(":ts-" + this.f989a, System.currentTimeMillis()));
                        a(ay.a);
                    }
                }
            }
        }
    }

    public String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f986a;
        return sharedPreferences.getString(str + Constants.COLON_SEPARATOR + str2, "");
    }

    public void a(String str, String str2, String str3) {
        SharedPreferences.Editor edit = a.f986a.edit();
        com.xiaomi.push.p.a(edit.putString(str + Constants.COLON_SEPARATOR + str2, str3));
    }

    public void a(a aVar) {
        if (this.f987a.putIfAbsent(aVar.f989a, aVar) == null) {
            com.xiaomi.push.af.a(this.f985a).a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }
}