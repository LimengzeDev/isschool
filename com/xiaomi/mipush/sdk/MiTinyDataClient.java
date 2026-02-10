package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.push.gg;
import com.xiaomi.push.gk;
import com.xiaomi.push.gt;
import com.xiaomi.push.hf;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.az;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class MiTinyDataClient {
    public static final String PENDING_REASON_APPID = "com.xiaomi.xmpushsdk.tinydataPending.appId";
    public static final String PENDING_REASON_CHANNEL = "com.xiaomi.xmpushsdk.tinydataPending.channel";
    public static final String PENDING_REASON_INIT = "com.xiaomi.xmpushsdk.tinydataPending.init";

    public static void init(Context context, String str) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("context is null, MiTinyDataClient.init(Context, String) failed.");
            return;
        }
        a.a().m33a(context);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("channel is null or empty, MiTinyDataClient.init(Context, String) failed.");
        } else {
            a.a().a(str);
        }
    }

    public static boolean upload(String str, String str2, long j, String str3) {
        gk gkVar = new gk();
        gkVar.d(str);
        gkVar.c(str2);
        gkVar.a(j);
        gkVar.b(str3);
        return a.a().m35a(gkVar);
    }

    public static boolean upload(Context context, String str, String str2, long j, String str3) {
        gk gkVar = new gk();
        gkVar.d(str);
        gkVar.c(str2);
        gkVar.a(j);
        gkVar.b(str3);
        gkVar.a(true);
        gkVar.a("push_sdk_channel");
        return upload(context, gkVar);
    }

    public static boolean upload(Context context, gk gkVar) {
        com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.upload " + gkVar.d());
        if (!a.a().m34a()) {
            a.a().m33a(context);
        }
        return a.a().m35a(gkVar);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        private static volatile a a;

        /* renamed from: a  reason: collision with other field name */
        private Context f50a;

        /* renamed from: a  reason: collision with other field name */
        private Boolean f52a;

        /* renamed from: a  reason: collision with other field name */
        private String f53a;

        /* renamed from: a  reason: collision with other field name */
        private C0081a f51a = new C0081a();

        /* renamed from: a  reason: collision with other field name */
        private final ArrayList<gk> f54a = new ArrayList<>();

        public static a a() {
            if (a == null) {
                synchronized (a.class) {
                    if (a == null) {
                        a = new a();
                    }
                }
            }
            return a;
        }

        /* renamed from: a  reason: collision with other method in class */
        public void m33a(Context context) {
            if (context == null) {
                com.xiaomi.channel.commonutils.logger.b.m14a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f50a = context;
            this.f52a = Boolean.valueOf(a(context));
            b(MiTinyDataClient.PENDING_REASON_INIT);
        }

        public synchronized void a(String str) {
            if (TextUtils.isEmpty(str)) {
                com.xiaomi.channel.commonutils.logger.b.m14a("channel is null, MiTinyDataClientImp.setChannel(String) failed.");
                return;
            }
            this.f53a = str;
            b(MiTinyDataClient.PENDING_REASON_CHANNEL);
        }

        public void b(String str) {
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f54a) {
                arrayList.addAll(this.f54a);
                this.f54a.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m35a((gk) it.next());
            }
        }

        private boolean a(Context context) {
            if (u.a(context).m86a()) {
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
                    if (packageInfo == null) {
                        return false;
                    }
                    return packageInfo.versionCode >= 108;
                } catch (Exception unused) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m34a() {
            return this.f50a != null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x00a3, code lost:
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Pending " + r6.b() + " reason is " + com.xiaomi.mipush.sdk.MiTinyDataClient.PENDING_REASON_CHANNEL);
         */
        /* renamed from: a  reason: collision with other method in class */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean m35a(gk gkVar) {
            boolean z = false;
            if (gkVar == null) {
                return false;
            }
            if (az.a(gkVar, true)) {
                return false;
            }
            boolean z2 = TextUtils.isEmpty(gkVar.m428a()) && TextUtils.isEmpty(this.f53a);
            boolean z3 = !m34a();
            Context context = this.f50a;
            z = (context == null || b(context)) ? true : true;
            if (!z3 && !z2 && !z) {
                com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item immediately." + gkVar.d());
                if (TextUtils.isEmpty(gkVar.d())) {
                    gkVar.f(aj.a());
                }
                if (TextUtils.isEmpty(gkVar.m428a())) {
                    gkVar.a(this.f53a);
                }
                if (TextUtils.isEmpty(gkVar.c())) {
                    gkVar.e(this.f50a.getPackageName());
                }
                if (gkVar.a() <= 0) {
                    gkVar.b(System.currentTimeMillis());
                }
                return b(gkVar);
            }
            if (z3) {
                com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Pending " + gkVar.b() + " reason is " + MiTinyDataClient.PENDING_REASON_INIT);
            } else if (z) {
                com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Pending " + gkVar.b() + " reason is " + MiTinyDataClient.PENDING_REASON_APPID);
            }
            a(gkVar);
            return true;
        }

        private boolean b(Context context) {
            return b.m41a(context).m42a() == null && !a(this.f50a);
        }

        private void a(gk gkVar) {
            synchronized (this.f54a) {
                if (!this.f54a.contains(gkVar)) {
                    this.f54a.add(gkVar);
                    if (this.f54a.size() > 100) {
                        this.f54a.remove(0);
                    }
                }
            }
        }

        private boolean b(gk gkVar) {
            if (az.a(gkVar, false)) {
                return false;
            }
            if (this.f52a.booleanValue()) {
                com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + gkVar.d());
                u.a(this.f50a).a(gkVar);
                return true;
            }
            this.f51a.a(gkVar);
            return true;
        }

        /* renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a$a  reason: collision with other inner class name */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public class C0081a {

            /* renamed from: a  reason: collision with other field name */
            private ScheduledFuture<?> f57a;

            /* renamed from: a  reason: collision with other field name */
            private ScheduledThreadPoolExecutor f58a = new ScheduledThreadPoolExecutor(1);

            /* renamed from: a  reason: collision with other field name */
            public final ArrayList<gk> f56a = new ArrayList<>();

            /* renamed from: a  reason: collision with other field name */
            private final Runnable f55a = new Runnable() { // from class: com.xiaomi.mipush.sdk.MiTinyDataClient.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C0081a.this.f56a.size() != 0) {
                        C0081a.this.b();
                    } else if (C0081a.this.f57a != null) {
                        C0081a.this.f57a.cancel(false);
                        C0081a.this.f57a = null;
                    }
                }
            };

            public C0081a() {
            }

            public void a(final gk gkVar) {
                this.f58a.execute(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiTinyDataClient.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C0081a.this.f56a.add(gkVar);
                        C0081a.this.a();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a() {
                if (this.f57a == null) {
                    this.f57a = this.f58a.scheduleAtFixedRate(this.f55a, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b() {
                gk remove = this.f56a.remove(0);
                for (hf hfVar : az.a(Arrays.asList(remove), a.this.f50a.getPackageName(), b.m41a(a.this.f50a).m42a(), 30720)) {
                    com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + remove.d());
                    u.a(a.this.f50a).a((u) hfVar, gg.Notification, true, (gt) null);
                }
            }
        }
    }
}