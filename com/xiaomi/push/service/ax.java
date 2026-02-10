package com.xiaomi.push.service;

import android.content.SharedPreferences;
import android.util.Base64;
import com.xiaomi.push.ag;
import com.xiaomi.push.cj;
import com.xiaomi.push.dp;
import com.xiaomi.push.dq;
import com.xiaomi.push.fz;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;

public class ax {
    private static ax a = new ax();

    /* renamed from: a  reason: collision with other field name */
    private static String f979a;

    /* renamed from: a  reason: collision with other field name */
    private ag.b f980a;

    /* renamed from: a  reason: collision with other field name */
    private dp.a f981a;

    /* renamed from: a  reason: collision with other field name */
    private List<a> f982a = new ArrayList();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class a {
        public void a(dp.a aVar) {
        }

        public void a(dq.b bVar) {
        }
    }

    public static ax a() {
        return a;
    }

    private ax() {
    }

    public synchronized void a(a aVar) {
        this.f982a.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m677a() {
        this.f982a.clear();
    }

    private void b() {
        if (this.f981a == null) {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public int m675a() {
        b();
        dp.a aVar = this.f981a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public dp.a m676a() {
        b();
        return this.f981a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(dq.b bVar) {
        a[] aVarArr;
        if (bVar.m266d() && bVar.d() > m675a()) {
            c();
        }
        synchronized (this) {
            List<a> list = this.f982a;
            aVarArr = (a[]) list.toArray(new a[list.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.a(bVar);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized String m672a() {
        String str;
        synchronized (ax.class) {
            if (f979a == null) {
                SharedPreferences sharedPreferences = com.xiaomi.push.s.m603a().getSharedPreferences("XMPushServiceConfig", 0);
                String string = sharedPreferences.getString("DeviceUUID", null);
                f979a = string;
                if (string == null) {
                    String a2 = com.xiaomi.push.i.a(com.xiaomi.push.s.m603a(), false);
                    f979a = a2;
                    if (a2 != null) {
                        sharedPreferences.edit().putString("DeviceUUID", f979a).commit();
                    }
                }
            }
            str = f979a;
        }
        return str;
    }

    private void c() {
        if (this.f980a != null) {
            return;
        }
        ag.b bVar = new ag.b() { // from class: com.xiaomi.push.service.ax.1

            /* renamed from: a  reason: collision with other field name */
            boolean f983a = false;

            @Override // com.xiaomi.push.ag.b
            public void b() {
                try {
                    dp.a a2 = dp.a.a(Base64.decode(cj.a(com.xiaomi.push.s.m603a(), "https://resolver.msg.xiaomi.net/psc/?t=a", (List<com.xiaomi.push.au>) null), 10));
                    if (a2 != null) {
                        ax.this.f981a = a2;
                        this.f983a = true;
                        ax.this.e();
                    }
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("fetch config failure: " + e.getMessage());
                }
            }

            @Override // com.xiaomi.push.ag.b
            /* renamed from: c */
            public void mo231c() {
                a[] aVarArr;
                ax.this.f980a = null;
                if (this.f983a) {
                    synchronized (ax.this) {
                        aVarArr = (a[]) ax.this.f982a.toArray(new a[ax.this.f982a.size()]);
                    }
                    for (a aVar : aVarArr) {
                        aVar.a(ax.this.f981a);
                    }
                }
            }
        };
        this.f980a = bVar;
        fz.a(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Exception e;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(com.xiaomi.push.s.m603a().openFileInput("XMCloudCfg"));
                try {
                    this.f981a = dp.a.b(com.xiaomi.push.b.a(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    com.xiaomi.channel.commonutils.logger.b.m14a("load config failure: " + e.getMessage());
                    com.xiaomi.push.x.a((Closeable) bufferedInputStream);
                    if (this.f981a != null) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                com.xiaomi.push.x.a((Closeable) bufferedInputStream);
                throw th;
            }
        } catch (Exception e3) {
            bufferedInputStream = null;
            e = e3;
        } catch (Throwable th3) {
            bufferedInputStream = null;
            th = th3;
            com.xiaomi.push.x.a((Closeable) bufferedInputStream);
            throw th;
        }
        com.xiaomi.push.x.a((Closeable) bufferedInputStream);
        if (this.f981a != null) {
            this.f981a = new dp.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            if (this.f981a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(com.xiaomi.push.s.m603a().openFileOutput("XMCloudCfg", 0));
                com.xiaomi.push.c a2 = com.xiaomi.push.c.a(bufferedOutputStream);
                this.f981a.a(a2);
                a2.m162a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("save config failure: " + e.getMessage());
        }
    }
}