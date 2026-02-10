package com.xiaomi.mipush.sdk;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.av;
import com.xiaomi.push.ax;
import com.xiaomi.push.bb;
import com.xiaomi.push.ct;
import com.xiaomi.push.du;
import com.xiaomi.push.gg;
import com.xiaomi.push.gh;
import com.xiaomi.push.gk;
import com.xiaomi.push.gl;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hg;
import com.xiaomi.push.hm;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.an;
import com.xiaomi.push.service.ap;
import com.xiaomi.push.service.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class u {
    private static u a = null;

    /* renamed from: a  reason: collision with other field name */
    private static final ArrayList<a> f99a = new ArrayList<>();
    private static boolean b = false;

    /* renamed from: a  reason: collision with other field name */
    private long f100a;

    /* renamed from: a  reason: collision with other field name */
    private Context f101a;

    /* renamed from: a  reason: collision with other field name */
    private Handler f103a;

    /* renamed from: a  reason: collision with other field name */
    private Messenger f104a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f108a;

    /* renamed from: a  reason: collision with other field name */
    private List<Message> f107a = new ArrayList();
    private boolean c = false;

    /* renamed from: b  reason: collision with other field name */
    private String f109b = null;

    /* renamed from: a  reason: collision with other field name */
    private Intent f102a = null;

    /* renamed from: a  reason: collision with other field name */
    private Integer f105a = null;

    /* renamed from: a  reason: collision with other field name */
    private String f106a = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a<T extends hr<T, ?>> {
        gg a;

        /* renamed from: a  reason: collision with other field name */
        T f110a;

        /* renamed from: a  reason: collision with other field name */
        boolean f111a;

        a() {
        }
    }

    public static synchronized u a(Context context) {
        u uVar;
        synchronized (u.class) {
            if (a == null) {
                a = new u(context);
            }
            uVar = a;
        }
        return uVar;
    }

    private u(Context context) {
        this.f108a = false;
        this.f103a = null;
        this.f101a = context.getApplicationContext();
        this.f108a = m79c();
        b = m80d();
        this.f103a = new Handler(Looper.getMainLooper()) { // from class: com.xiaomi.mipush.sdk.u.1
            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                if (message.what != 19) {
                    return;
                }
                String str = (String) message.obj;
                int i = message.arg1;
                synchronized (p.class) {
                    if (p.a(u.this.f101a).m71a(str)) {
                        if (p.a(u.this.f101a).a(str) >= 10) {
                            p.a(u.this.f101a).c(str);
                        } else {
                            String string = message.getData() != null ? message.getData().getString("third_sync_reason") : "";
                            if (v.DISABLE_PUSH.ordinal() == i && "syncing".equals(p.a(u.this.f101a).a(v.DISABLE_PUSH))) {
                                u.this.a(str, v.DISABLE_PUSH, true, (HashMap<String, String>) null);
                            } else if (v.ENABLE_PUSH.ordinal() == i && "syncing".equals(p.a(u.this.f101a).a(v.ENABLE_PUSH))) {
                                u.this.a(str, v.ENABLE_PUSH, true, (HashMap<String, String>) null);
                            } else if (v.UPLOAD_HUAWEI_TOKEN.ordinal() == i && "syncing".equals(p.a(u.this.f101a).a(v.UPLOAD_HUAWEI_TOKEN))) {
                                HashMap<String, String> m60a = f.m60a(u.this.f101a, d.ASSEMBLE_PUSH_HUAWEI);
                                m60a.put("third_sync_reason", string);
                                u.this.a(str, v.UPLOAD_HUAWEI_TOKEN, false, m60a);
                            } else if (v.UPLOAD_FCM_TOKEN.ordinal() == i && "syncing".equals(p.a(u.this.f101a).a(v.UPLOAD_FCM_TOKEN))) {
                                u.this.a(str, v.UPLOAD_FCM_TOKEN, false, f.m60a(u.this.f101a, d.ASSEMBLE_PUSH_FCM));
                            } else if (v.UPLOAD_COS_TOKEN.ordinal() == i && "syncing".equals(p.a(u.this.f101a).a(v.UPLOAD_COS_TOKEN))) {
                                HashMap<String, String> m60a2 = f.m60a(u.this.f101a, d.ASSEMBLE_PUSH_COS);
                                m60a2.put("third_sync_reason", string);
                                u.this.a(str, v.UPLOAD_COS_TOKEN, false, m60a2);
                            } else if (v.UPLOAD_FTOS_TOKEN.ordinal() == i && "syncing".equals(p.a(u.this.f101a).a(v.UPLOAD_FTOS_TOKEN))) {
                                HashMap<String, String> m60a3 = f.m60a(u.this.f101a, d.ASSEMBLE_PUSH_FTOS);
                                m60a3.put("third_sync_reason", string);
                                u.this.a(str, v.UPLOAD_FTOS_TOKEN, false, m60a3);
                            }
                            p.a(u.this.f101a).b(str);
                        }
                    }
                }
            }
        };
        if (com.xiaomi.push.j.m591a(context)) {
            com.xiaomi.push.service.g.a(new g.b() { // from class: com.xiaomi.mipush.sdk.u.2
            });
        }
        Intent b2 = b();
        if (b2 != null) {
            b(b2);
        }
    }

    private synchronized void c(int i) {
        this.f101a.getSharedPreferences("mipush_extra", 0).edit().putInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, i).commit();
    }

    private synchronized int a() {
        return this.f101a.getSharedPreferences("mipush_extra", 0).getInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, -1);
    }

    private void g() {
        this.f100a = SystemClock.elapsedRealtime();
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m82a() {
        return this.f100a;
    }

    public final void a(hg hgVar, boolean z) {
        du.a(this.f101a.getApplicationContext()).a(this.f101a.getPackageName(), "E100003", hgVar.a(), 6001, null);
        this.f102a = null;
        b.m41a(this.f101a).f74a = hgVar.a();
        Intent m74a = m74a();
        byte[] a2 = hq.a(r.a(this.f101a, hgVar, gg.Registration));
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("register fail, because msgBytes is null.");
            return;
        }
        m74a.setAction("com.xiaomi.mipush.REGISTER_APP");
        m74a.putExtra("mipush_app_id", b.m41a(this.f101a).m42a());
        m74a.putExtra("mipush_payload", a2);
        m74a.putExtra("mipush_session", this.f106a);
        m74a.putExtra("mipush_env_chanage", z);
        m74a.putExtra("mipush_env_type", b.m41a(this.f101a).a());
        if (av.m117a(this.f101a) && m89b()) {
            g();
            c(m74a);
            return;
        }
        this.f102a = m74a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m83a() {
        b(m74a());
    }

    public final void a(hm hmVar) {
        byte[] a2 = hq.a(r.a(this.f101a, hmVar, gg.UnRegistration));
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent m74a = m74a();
        m74a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        m74a.putExtra("mipush_app_id", b.m41a(this.f101a).m42a());
        m74a.putExtra("mipush_payload", a2);
        c(m74a);
    }

    /* renamed from: b  reason: collision with other method in class */
    public final void m88b() {
        Intent m74a = m74a();
        m74a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        c(m74a);
    }

    public final void a(boolean z) {
        a(z, (String) null);
    }

    public final void a(boolean z, String str) {
        if (z) {
            p.a(this.f101a).a(v.DISABLE_PUSH, "syncing");
            p.a(this.f101a).a(v.ENABLE_PUSH, "");
            a(str, v.DISABLE_PUSH, true, (HashMap<String, String>) null);
            return;
        }
        p.a(this.f101a).a(v.ENABLE_PUSH, "syncing");
        p.a(this.f101a).a(v.DISABLE_PUSH, "");
        a(str, v.ENABLE_PUSH, true, (HashMap<String, String>) null);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m84a(Context context) {
        if (com.xiaomi.push.j.m590a()) {
            return;
        }
        q a2 = h.a(context);
        if (q.HUAWEI.equals(a2)) {
            a((String) null, v.UPLOAD_HUAWEI_TOKEN, d.ASSEMBLE_PUSH_HUAWEI, "update");
        }
        if (q.OPPO.equals(a2)) {
            a((String) null, v.UPLOAD_COS_TOKEN, d.ASSEMBLE_PUSH_COS, "update");
        }
        if (q.VIVO.equals(a2)) {
            a((String) null, v.UPLOAD_FTOS_TOKEN, d.ASSEMBLE_PUSH_FTOS, "update");
        }
    }

    public final void a(String str, v vVar, d dVar, String str2) {
        p.a(this.f101a).a(vVar, "syncing");
        HashMap<String, String> m60a = f.m60a(this.f101a, dVar);
        m60a.put("third_sync_reason", str2);
        a(str, vVar, false, m60a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, String str) {
        Intent m74a = m74a();
        m74a.setAction("com.xiaomi.mipush.thirdparty");
        m74a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        m74a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        b(m74a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, v vVar, boolean z, HashMap<String, String> hashMap) {
        hf hfVar;
        if (b.m41a(this.f101a).m48b() && av.m117a(this.f101a)) {
            hf hfVar2 = new hf();
            hfVar2.a(true);
            Intent m74a = m74a();
            if (TextUtils.isEmpty(str)) {
                str = aj.a();
                hfVar2.a(str);
                hfVar = z ? new hf(str, true) : null;
                synchronized (p.class) {
                    p.a(this.f101a).m70a(str);
                }
            } else {
                hfVar2.a(str);
                hfVar = z ? new hf(str, true) : null;
            }
            switch (AnonymousClass5.a[vVar.ordinal()]) {
                case 1:
                    hfVar2.c(gq.DisablePushMessage.f561a);
                    hfVar.c(gq.DisablePushMessage.f561a);
                    if (hashMap != null) {
                        hfVar2.a(hashMap);
                        hfVar.a(hashMap);
                    }
                    m74a.setAction("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE");
                    break;
                case 2:
                    hfVar2.c(gq.EnablePushMessage.f561a);
                    hfVar.c(gq.EnablePushMessage.f561a);
                    if (hashMap != null) {
                        hfVar2.a(hashMap);
                        hfVar.a(hashMap);
                    }
                    m74a.setAction("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE");
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    hfVar2.c(gq.ThirdPartyRegUpdate.f561a);
                    if (hashMap != null) {
                        hfVar2.a(hashMap);
                        break;
                    }
                    break;
            }
            com.xiaomi.channel.commonutils.logger.b.e("type:" + vVar + ", " + str);
            hfVar2.b(b.m41a(this.f101a).m42a());
            hfVar2.d(this.f101a.getPackageName());
            a((u) hfVar2, gg.Notification, false, (gt) null);
            if (z) {
                hfVar.b(b.m41a(this.f101a).m42a());
                hfVar.d(this.f101a.getPackageName());
                byte[] a2 = hq.a(r.a(this.f101a, hfVar, gg.Notification, false, this.f101a.getPackageName(), b.m41a(this.f101a).m42a()));
                if (a2 != null) {
                    ct.a(this.f101a.getPackageName(), this.f101a, hfVar, gg.Notification, a2.length);
                    m74a.putExtra("mipush_payload", a2);
                    m74a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    m74a.putExtra("mipush_app_id", b.m41a(this.f101a).m42a());
                    m74a.putExtra("mipush_app_token", b.m41a(this.f101a).b());
                    c(m74a);
                }
            }
            Message obtain = Message.obtain();
            obtain.what = 19;
            int ordinal = vVar.ordinal();
            obtain.obj = str;
            obtain.arg1 = ordinal;
            if (hashMap != null && hashMap.get("third_sync_reason") != null) {
                Bundle bundle = new Bundle();
                bundle.putString("third_sync_reason", hashMap.get("third_sync_reason"));
                obtain.setData(bundle);
            }
            this.f103a.sendMessageDelayed(obtain, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.u$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v.values().length];
            a = iArr;
            try {
                iArr[v.DISABLE_PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v.ENABLE_PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[v.UPLOAD_HUAWEI_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[v.UPLOAD_FCM_TOKEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[v.UPLOAD_COS_TOKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[v.UPLOAD_FTOS_TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, gt gtVar) {
        a((u) t, ggVar, !ggVar.equals(gg.Registration), gtVar);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, gt gtVar, boolean z2) {
        a(t, ggVar, z, true, gtVar, z2);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, gt gtVar) {
        a(t, ggVar, z, true, gtVar, true);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3) {
        a(t, ggVar, z, z2, gtVar, z3, this.f101a.getPackageName(), b.m41a(this.f101a).m42a());
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3, String str, String str2) {
        a(t, ggVar, z, z2, gtVar, z3, str, str2, true);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3, String str, String str2, boolean z4) {
        a(t, ggVar, z, z2, gtVar, z3, str, str2, z4, true);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3, String str, String str2, boolean z4, boolean z5) {
        a(t, ggVar, z, z2, gtVar, z3, str, str2, z4, z5, "com.xiaomi.mipush.SEND_MESSAGE");
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3, String str, String str2, boolean z4, boolean z5, String str3) {
        hc b2;
        if (z5 && !b.m41a(this.f101a).m50c()) {
            if (z2) {
                a((u) t, ggVar, z);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m14a("drop the message before initialization.");
                return;
            }
        }
        if (z4) {
            b2 = r.a(this.f101a, t, ggVar, z, str, str2);
        } else {
            b2 = r.b(this.f101a, t, ggVar, z, str, str2);
        }
        if (gtVar != null) {
            b2.a(gtVar);
        }
        byte[] a2 = hq.a(b2);
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("send message fail, because msgBytes is null.");
            return;
        }
        ct.a(this.f101a.getPackageName(), this.f101a, t, ggVar, a2.length);
        Intent m74a = m74a();
        m74a.setAction(str3);
        m74a.putExtra("mipush_payload", a2);
        m74a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
        c(m74a);
    }

    public final void a(gk gkVar) {
        Intent m74a = m74a();
        byte[] a2 = hq.a(gkVar);
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        m74a.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        m74a.putExtra("mipush_payload", a2);
        b(m74a);
    }

    /* renamed from: c  reason: collision with other method in class */
    private boolean m79c() {
        try {
            PackageInfo packageInfo = this.f101a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private Intent m74a() {
        if (m86a() && !"com.xiaomi.xmsf".equals(this.f101a.getPackageName())) {
            return d();
        }
        return e();
    }

    private Intent b() {
        if (!"com.xiaomi.xmsf".equals(this.f101a.getPackageName())) {
            return c();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel xmsf create own channel");
        return e();
    }

    private Intent c() {
        if (m86a()) {
            com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start miui china channel");
            return d();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start  own channel");
        return e();
    }

    private Intent d() {
        Intent intent = new Intent();
        String packageName = this.f101a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m77a());
        intent.putExtra("mipush_app_package", packageName);
        h();
        return intent;
    }

    private Intent e() {
        Intent intent = new Intent();
        String packageName = this.f101a.getPackageName();
        i();
        intent.setComponent(new ComponentName(this.f101a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* renamed from: a  reason: collision with other method in class */
    private String m77a() {
        String str = this.f109b;
        if (str != null) {
            return str;
        }
        try {
            if (this.f101a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106) {
                this.f109b = "com.xiaomi.push.service.XMPushService";
                return "com.xiaomi.push.service.XMPushService";
            }
        } catch (Exception unused) {
        }
        this.f109b = "com.xiaomi.xmsf.push.service.XMPushService";
        return "com.xiaomi.xmsf.push.service.XMPushService";
    }

    private void h() {
        try {
            PackageManager packageManager = this.f101a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f101a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    private void i() {
        try {
            PackageManager packageManager = this.f101a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f101a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m86a() {
        return this.f108a && 1 == b.m41a(this.f101a).a();
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m90c() {
        if (this.f102a != null) {
            g();
            c(this.f102a);
            this.f102a = null;
        }
    }

    public <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z) {
        a aVar = new a();
        aVar.f110a = t;
        aVar.a = ggVar;
        aVar.f111a = z;
        ArrayList<a> arrayList = f99a;
        synchronized (arrayList) {
            arrayList.add(aVar);
            if (arrayList.size() > 10) {
                arrayList.remove(0);
            }
        }
    }

    /* renamed from: d  reason: collision with other method in class */
    public void m91d() {
        ArrayList<a> arrayList = f99a;
        synchronized (arrayList) {
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                a next = it.next();
                a(next.f110a, next.a, next.f111a, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f99a.clear();
        }
    }

    public void a(int i) {
        a(i, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, int i2) {
        Intent m74a = m74a();
        m74a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        m74a.putExtra(an.G, this.f101a.getPackageName());
        m74a.putExtra(an.H, i);
        m74a.putExtra(an.I, i2);
        c(m74a);
    }

    /* renamed from: d  reason: collision with other method in class */
    private boolean m80d() {
        if (m86a()) {
            try {
                return this.f101a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    public void a(String str, String str2) {
        Intent m74a = m74a();
        m74a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        m74a.putExtra(an.G, this.f101a.getPackageName());
        m74a.putExtra(an.M, str);
        m74a.putExtra(an.N, str2);
        c(m74a);
    }

    /* renamed from: e  reason: collision with other method in class */
    public void m92e() {
        Intent m74a = m74a();
        m74a.setAction("com.xiaomi.mipush.CLEAR_HEADSUPNOTIFICATION");
        Application application = (Application) ax.a("android.app.ActivityThread", "currentApplication", new Object[0]);
        String packageName = (application == null || application.getApplicationContext() == null) ? null : application.getApplicationContext().getPackageName();
        String packageName2 = this.f101a.getPackageName();
        if (TextUtils.isEmpty(packageName) || packageName.equals(packageName2)) {
            packageName = packageName2;
        } else {
            com.xiaomi.channel.commonutils.logger.b.m14a("application package name: " + packageName + ", not equals context package name: " + packageName2);
        }
        m74a.putExtra(an.G, packageName);
        c(m74a);
    }

    public void b(int i) {
        Intent m74a = m74a();
        m74a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        m74a.putExtra(an.G, this.f101a.getPackageName());
        m74a.putExtra(an.J, i);
        String str = an.L;
        m74a.putExtra(str, bb.b(this.f101a.getPackageName() + i));
        c(m74a);
    }

    public void f() {
        Intent m74a = m74a();
        m74a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        m74a.putExtra(an.G, this.f101a.getPackageName());
        m74a.putExtra(an.L, bb.b(this.f101a.getPackageName()));
        c(m74a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public void m85a(Intent intent) {
        intent.fillIn(m74a(), 24);
        c(intent);
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m89b() {
        if (m86a() && m81e()) {
            if (this.f105a == null) {
                Integer valueOf = Integer.valueOf(ap.a(this.f101a).a());
                this.f105a = valueOf;
                if (valueOf.intValue() == 0) {
                    this.f101a.getContentResolver().registerContentObserver(ap.a(this.f101a).m667a(), false, new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.xiaomi.mipush.sdk.u.3
                        @Override // android.database.ContentObserver
                        public void onChange(boolean z) {
                            u uVar = u.this;
                            uVar.f105a = Integer.valueOf(ap.a(uVar.f101a).a());
                            if (u.this.f105a.intValue() != 0) {
                                u.this.f101a.getContentResolver().unregisterContentObserver(this);
                                if (av.m117a(u.this.f101a)) {
                                    u.this.m90c();
                                }
                            }
                        }
                    });
                }
            }
            return this.f105a.intValue() != 0;
        }
        return true;
    }

    /* renamed from: e  reason: collision with other method in class */
    private boolean m81e() {
        String packageName = this.f101a.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f101a.getApplicationInfo().flags & 1) != 0;
    }

    private void b(Intent intent) {
        try {
            if (!com.xiaomi.push.j.m590a() && Build.VERSION.SDK_INT >= 26) {
                d(intent);
            } else {
                this.f101a.startService(intent);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private void c(Intent intent) {
        int a2 = ah.a(this.f101a).a(gl.ServiceBootMode.a(), gh.START.a());
        int a3 = a();
        boolean z = a2 == gh.BIND.a() && b;
        int a4 = (z ? gh.BIND : gh.START).a();
        if (a4 != a3) {
            m87a(a4);
        }
        if (z) {
            d(intent);
        } else {
            b(intent);
        }
    }

    private synchronized void d(Intent intent) {
        if (this.c) {
            Message a2 = a(intent);
            if (this.f107a.size() >= 50) {
                this.f107a.remove(0);
            }
            this.f107a.add(a2);
            return;
        }
        if (this.f104a == null) {
            this.f101a.bindService(intent, new ServiceConnection() { // from class: com.xiaomi.mipush.sdk.u.4
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    synchronized (u.this) {
                        u.this.f104a = new Messenger(iBinder);
                        u.this.c = false;
                        for (Message message : u.this.f107a) {
                            try {
                                u.this.f104a.send(message);
                            } catch (RemoteException e) {
                                com.xiaomi.channel.commonutils.logger.b.a(e);
                            }
                        }
                        u.this.f107a.clear();
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    u.this.f104a = null;
                    u.this.c = false;
                }
            }, 1);
            this.c = true;
            this.f107a.clear();
            this.f107a.add(a(intent));
        } else {
            try {
                this.f104a.send(a(intent));
            } catch (RemoteException unused) {
                this.f104a = null;
                this.c = false;
            }
        }
    }

    private Message a(Intent intent) {
        Message obtain = Message.obtain();
        obtain.what = 17;
        obtain.obj = intent;
        return obtain;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m87a(int i) {
        if (b.m41a(this.f101a).m48b()) {
            c(i);
            hf hfVar = new hf();
            hfVar.a(aj.a());
            hfVar.b(b.m41a(this.f101a).m42a());
            hfVar.d(this.f101a.getPackageName());
            hfVar.c(gq.ClientABTest.f561a);
            hfVar.f700a = new HashMap();
            Map<String, String> map = hfVar.f700a;
            map.put("boot_mode", i + "");
            a(this.f101a).a((u) hfVar, gg.Notification, false, (gt) null);
            return true;
        }
        return false;
    }
}