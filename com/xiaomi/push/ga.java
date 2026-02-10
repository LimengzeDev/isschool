package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.ag;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ga {

    /* renamed from: a  reason: collision with other field name */
    private static ag f509a = new ag(true);
    private static volatile int a = -1;

    /* renamed from: a  reason: collision with other field name */
    private static long f508a = System.currentTimeMillis();

    /* renamed from: a  reason: collision with other field name */
    private static final Object f511a = new Object();

    /* renamed from: a  reason: collision with other field name */
    private static List<a> f513a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a  reason: collision with other field name */
    private static String f512a = "";

    /* renamed from: a  reason: collision with other field name */
    private static com.xiaomi.push.providers.a f510a = null;

    /* renamed from: a  reason: collision with other method in class */
    public static void m421a(Context context) {
        a = b(context);
    }

    public static int a(Context context) {
        if (a == -1) {
            a = b(context);
        }
        return a;
    }

    private static int b(Context context) {
        aw m110a = av.m110a();
        if (m110a == null) {
            return -1;
        }
        return m110a.a();
    }

    /* renamed from: a  reason: collision with other method in class */
    private static synchronized String m419a(Context context) {
        synchronized (ga.class) {
            if (TextUtils.isEmpty(f512a)) {
                return "";
            }
            return f512a;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized void m422a(String str) {
        synchronized (ga.class) {
            if (!j.m597d() && !TextUtils.isEmpty(str)) {
                f512a = str;
            }
        }
    }

    public static void a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        a(context, str, a(a(context), j, z, j2, z2), z, j2);
    }

    private static void a(final Context context, String str, long j, boolean z, long j2) {
        int a2;
        boolean isEmpty;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (a2 = a(context))) {
            return;
        }
        synchronized (f511a) {
            isEmpty = f513a.isEmpty();
            a(new a(str, j2, a2, z ? 1 : 0, a2 == 0 ? m419a(context) : "", j));
        }
        if (isEmpty) {
            f509a.a(new ag.b() { // from class: com.xiaomi.push.ga.1
                @Override // com.xiaomi.push.ag.b
                public void b() {
                    ArrayList arrayList;
                    synchronized (ga.f511a) {
                        arrayList = new ArrayList(ga.f513a);
                        ga.f513a.clear();
                    }
                    ga.b(context, arrayList);
                }
            }, 5000L);
        }
    }

    private static long a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f508a;
            f508a = j2;
            if (j2 - j3 > 30000 && j > ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) {
                return j * 2;
            }
        }
        return (j * (i == 0 ? 13 : 11)) / 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, List<a> list) {
        try {
            synchronized (com.xiaomi.push.providers.a.f881a) {
                SQLiteDatabase writableDatabase = m418a(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                for (a aVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(Constants.PACKAGE_NAME, aVar.f515a);
                    contentValues.put("message_ts", Long.valueOf(aVar.f514a));
                    contentValues.put("network_type", Integer.valueOf(aVar.a));
                    contentValues.put("bytes", Long.valueOf(aVar.f516b));
                    contentValues.put("rcv", Integer.valueOf(aVar.b));
                    contentValues.put("imsi", aVar.f517b);
                    writableDatabase.insert("traffic", null, contentValues);
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private static com.xiaomi.push.providers.a m418a(Context context) {
        com.xiaomi.push.providers.a aVar = f510a;
        if (aVar != null) {
            return aVar;
        }
        com.xiaomi.push.providers.a aVar2 = new com.xiaomi.push.providers.a(context);
        f510a = aVar2;
        return aVar2;
    }

    public static int a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    private static void a(a aVar) {
        for (a aVar2 : f513a) {
            if (aVar2.a(aVar)) {
                aVar2.f516b += aVar.f516b;
                return;
            }
        }
        f513a.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        public int a;

        /* renamed from: a  reason: collision with other field name */
        public long f514a;

        /* renamed from: a  reason: collision with other field name */
        public String f515a;
        public int b;

        /* renamed from: b  reason: collision with other field name */
        public long f516b;

        /* renamed from: b  reason: collision with other field name */
        public String f517b;

        public a(String str, long j, int i, int i2, String str2, long j2) {
            this.f515a = str;
            this.f514a = j;
            this.a = i;
            this.b = i2;
            this.f517b = str2;
            this.f516b = j2;
        }

        public boolean a(a aVar) {
            return TextUtils.equals(aVar.f515a, this.f515a) && TextUtils.equals(aVar.f517b, this.f517b) && aVar.a == this.a && aVar.b == this.b && Math.abs(aVar.f514a - this.f514a) <= 5000;
        }
    }
}