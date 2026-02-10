package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.bi;
import com.xiaomi.push.bm;
import com.xiaomi.push.ch;
import com.xiaomi.push.co;
import com.xiaomi.push.cu;
import com.xiaomi.push.cy;
import com.xiaomi.push.dc;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.ea;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import com.xiaomi.push.es;
import com.xiaomi.push.ez;
import com.xiaomi.push.fb;
import com.xiaomi.push.fc;
import com.xiaomi.push.fe;
import com.xiaomi.push.fg;
import com.xiaomi.push.fh;
import com.xiaomi.push.fj;
import com.xiaomi.push.fl;
import com.xiaomi.push.fn;
import com.xiaomi.push.fo;
import com.xiaomi.push.fp;
import com.xiaomi.push.fr;
import com.xiaomi.push.ga;
import com.xiaomi.push.gb;
import com.xiaomi.push.ge;
import com.xiaomi.push.gg;
import com.xiaomi.push.gk;
import com.xiaomi.push.gl;
import com.xiaomi.push.hc;
import com.xiaomi.push.hg;
import com.xiaomi.push.hq;
import com.xiaomi.push.hv;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.n;
import com.xiaomi.push.service.q;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.MediaPlayer.PlayM4.Player;

public class XMPushService extends Service implements fe {
    private static boolean b = false;

    /* renamed from: a  reason: collision with other field name */
    private ContentObserver f897a;

    /* renamed from: a  reason: collision with other field name */
    private ez f899a;

    /* renamed from: a  reason: collision with other field name */
    private fb f900a;

    /* renamed from: a  reason: collision with other field name */
    private fc f901a;

    /* renamed from: a  reason: collision with other field name */
    private a f903a;

    /* renamed from: a  reason: collision with other field name */
    private f f904a;

    /* renamed from: a  reason: collision with other field name */
    private k f905a;

    /* renamed from: a  reason: collision with other field name */
    private r f906a;

    /* renamed from: a  reason: collision with other field name */
    private t f907a;

    /* renamed from: a  reason: collision with other field name */
    private as f909a;

    /* renamed from: a  reason: collision with other field name */
    private com.xiaomi.push.service.h f910a;

    /* renamed from: a  reason: collision with other field name */
    private Object f913a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f916a = false;
    private int a = 0;

    /* renamed from: b  reason: collision with other field name */
    private int f917b = 0;

    /* renamed from: a  reason: collision with other field name */
    private long f896a = 0;

    /* renamed from: a  reason: collision with other field name */
    protected Class f912a = XMJobService.class;
    private int c = -1;

    /* renamed from: a  reason: collision with other field name */
    private ak f908a = null;

    /* renamed from: a  reason: collision with other field name */
    private com.xiaomi.push.service.n f911a = null;

    /* renamed from: a  reason: collision with other field name */
    Messenger f898a = null;

    /* renamed from: a  reason: collision with other field name */
    private Collection<aa> f915a = Collections.synchronizedCollection(new ArrayList());

    /* renamed from: a  reason: collision with other field name */
    private ArrayList<n> f914a = new ArrayList<>();

    /* renamed from: a  reason: collision with other field name */
    private fg f902a = new fg() { // from class: com.xiaomi.push.service.XMPushService.1
        @Override // com.xiaomi.push.fg
        public void a(fp fpVar) {
            XMPushService xMPushService = XMPushService.this;
            xMPushService.a(new m(fpVar));
        }

        @Override // com.xiaomi.push.fg
        public void a(es esVar) {
            if (com.xiaomi.push.service.e.a(esVar)) {
                at.a().a(esVar.e(), SystemClock.elapsedRealtime(), XMPushService.this.m626a());
            }
            XMPushService xMPushService = XMPushService.this;
            xMPushService.a(new d(esVar));
        }
    };

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface n {
        /* renamed from: a */
        void mo423a();
    }

    private void h() {
    }

    /* renamed from: a  reason: collision with other method in class */
    public int m626a() {
        if (this.c < 0) {
            this.c = com.xiaomi.push.g.a((Context) this, "com.xiaomi.xmsf");
        }
        return this.c;
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] split;
        super.onCreate();
        com.xiaomi.channel.commonutils.logger.b.a(getApplicationContext());
        com.xiaomi.push.s.a((Context) this);
        com.xiaomi.push.service.p m708a = com.xiaomi.push.service.q.m708a((Context) this);
        if (m708a != null) {
            com.xiaomi.push.y.a(m708a.a);
        }
        if (com.xiaomi.push.j.m591a(getApplicationContext())) {
            HandlerThread handlerThread = new HandlerThread("hb-alarm");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.f903a = new a();
            com.xiaomi.push.m.a(this, this.f903a, new IntentFilter(an.r), "com.xiaomi.xmsf.permission.MIPUSH_RECEIVE", handler, 4);
            b = true;
            handler.post(new Runnable() { // from class: com.xiaomi.push.service.XMPushService.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PackageManager packageManager = XMPushService.this.getApplicationContext().getPackageManager();
                        ComponentName componentName = new ComponentName(XMPushService.this.getApplicationContext(), "com.xiaomi.push.service.receivers.PingReceiver");
                        if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                            packageManager.setComponentEnabledSetting(componentName, 2, 1);
                        }
                    } catch (Throwable th) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("[Alarm] disable ping receiver may be failure. " + th);
                    }
                }
            });
        }
        this.f898a = new Messenger(new Handler() { // from class: com.xiaomi.push.service.XMPushService.8
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message != null) {
                    try {
                        int i2 = message.what;
                        if (i2 != 17) {
                            if (i2 == 18) {
                                Message obtain = Message.obtain((Handler) null, 0);
                                obtain.what = 18;
                                Bundle bundle = new Bundle();
                                bundle.putString("xmsf_region", com.xiaomi.push.service.b.a(XMPushService.this.getApplicationContext()).a());
                                obtain.setData(bundle);
                                message.replyTo.send(obtain);
                            }
                        } else if (message.obj != null) {
                            XMPushService.this.onStart((Intent) message.obj, 1);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        ao.a(this);
        fc fcVar = new fc(null, 5222, "xiaomi.com", null) { // from class: com.xiaomi.push.service.XMPushService.9
            @Override // com.xiaomi.push.fc
            /* renamed from: a */
            public byte[] mo388a() {
                try {
                    dq.b bVar = new dq.b();
                    bVar.a(ax.a().m675a());
                    return bVar.a();
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("getOBBString err: " + e2.toString());
                    return null;
                }
            }
        };
        this.f901a = fcVar;
        fcVar.a(true);
        this.f899a = new ez(this, this.f901a);
        this.f910a = m628a();
        ea.a(this);
        this.f899a.a(this);
        this.f908a = new ak(this);
        this.f909a = new as(this);
        new com.xiaomi.push.service.i().a();
        ep.m348a().a(this);
        this.f911a = new com.xiaomi.push.service.n("Connection Controller Thread");
        am a2 = am.a();
        a2.b();
        a2.a(new am.a() { // from class: com.xiaomi.push.service.XMPushService.10
            @Override // com.xiaomi.push.service.am.a
            public void a() {
                XMPushService.this.e();
                if (am.a().m658a() <= 0) {
                    XMPushService xMPushService = XMPushService.this;
                    xMPushService.a(new g(12, null));
                }
            }
        });
        if (k()) {
            h();
        }
        ge.a(this).a(new com.xiaomi.push.service.o(this), "UPLOADER_PUSH_CHANNEL");
        a(new gb(this));
        a(new bd(this));
        if (com.xiaomi.push.j.m591a((Context) this)) {
            a(new al());
            if (com.xiaomi.push.i.m581a()) {
                a(new n() { // from class: com.xiaomi.push.service.XMPushService.11
                    @Override // com.xiaomi.push.service.XMPushService.n
                    /* renamed from: a */
                    public void mo423a() {
                        bi.a(XMPushService.this.getApplicationContext());
                    }
                });
            }
        }
        a(new h());
        this.f915a.add(ay.a(this));
        if (m624h()) {
            this.f904a = new f();
            com.xiaomi.push.m.a(this, this.f904a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), (String) null, (Handler) null);
            this.f913a = com.xiaomi.push.av.m112a((Context) this);
        }
        if (com.xiaomi.push.j.m591a(getApplicationContext())) {
            this.f907a = new t();
            com.xiaomi.push.m.a(this, this.f907a, new IntentFilter("miui.net.wifi.DIGEST_INFORMATION_CHANGED"), "miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO", null, 2);
            k kVar = new k();
            this.f905a = kVar;
            com.xiaomi.push.m.a(this, kVar, new IntentFilter("com.xiaomi.xmsf.USE_INTELLIGENT_HB"), "com.xiaomi.xmsf.permission.INTELLIGENT_HB", null, 2);
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor != null) {
                this.f897a = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.xiaomi.push.service.XMPushService.12
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        super.onChange(z);
                        boolean m623g = XMPushService.this.m623g();
                        com.xiaomi.channel.commonutils.logger.b.m14a("SuperPowerMode:" + m623g);
                        XMPushService.this.e();
                        if (m623g) {
                            XMPushService xMPushService = XMPushService.this;
                            xMPushService.a(new g(24, null));
                            return;
                        }
                        XMPushService.this.a(true);
                    }
                };
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f897a);
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.d("register super-power-mode observer err:" + th.getMessage());
                }
            }
            int[] m619a = m619a();
            if (m619a != null) {
                this.f906a = new r();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                com.xiaomi.push.m.a(this, this.f906a, intentFilter, (String) null, (Handler) null);
                this.a = m619a[0];
                this.f917b = m619a[1];
                com.xiaomi.channel.commonutils.logger.b.m14a("falldown initialized: " + this.a + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f917b);
            }
        }
        co.a(this, this.f899a);
        cu.a(this, this.f899a);
        String str = "";
        if (m708a != null) {
            try {
                if (!TextUtils.isEmpty(m708a.f1031a) && (split = m708a.f1031a.split("@")) != null && split.length > 0) {
                    str = split[0];
                }
            } catch (Exception unused) {
            }
        }
        cy.a(this);
        com.xiaomi.channel.commonutils.logger.b.e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", vc=" + com.xiaomi.push.g.a(getApplicationContext(), getPackageName()) + ", uuid=" + str);
    }

    /* renamed from: a  reason: collision with other method in class */
    private int[] m619a() {
        String[] split;
        String a2 = ah.a(getApplicationContext()).a(gl.FallDownTimeRange.a(), "");
        if (!TextUtils.isEmpty(a2) && (split = a2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && split.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(split[0]).intValue();
                iArr[1] = Integer.valueOf(split[1]).intValue();
                if (iArr[0] >= 0 && iArr[0] <= 23 && iArr[1] >= 0 && iArr[1] <= 23) {
                    if (iArr[0] != iArr[1]) {
                        return iArr;
                    }
                }
            } catch (NumberFormatException e2) {
                com.xiaomi.channel.commonutils.logger.b.d("parse falldown time range failure: " + e2);
            }
        }
        return null;
    }

    private String a() {
        String m588a = com.xiaomi.push.j.m588a("ro.miui.region");
        return TextUtils.isEmpty(m588a) ? com.xiaomi.push.j.m588a("ro.product.locale.region") : m588a;
    }

    private String b() {
        String str;
        com.xiaomi.push.ah.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        int i2 = 0;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            ap a2 = ap.a(this);
            String str2 = null;
            while (true) {
                if (!TextUtils.isEmpty(str2) && a2.a() != 0) {
                    break;
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = a();
                }
                try {
                    synchronized (obj) {
                        if (i2 < 30) {
                            obj.wait(1000L);
                        } else {
                            obj.wait(30000L);
                        }
                    }
                } catch (InterruptedException unused) {
                }
                i2++;
            }
            str = a();
        } else {
            str = "CN";
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        com.xiaomi.channel.commonutils.logger.b.m14a("wait coutrycode :" + str + " cost = " + elapsedRealtime2 + " , count = " + i2);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(1:3)(1:37)|4|(2:29|(3:31|(1:33)(1:35)|34)(10:36|10|(1:12)|13|(1:15)|16|17|(1:19)|21|(2:23|24)(1:26)))(1:8)|9|10|(0)|13|(0)|16|17|(0)|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e4, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e5, code lost:
        com.xiaomi.channel.commonutils.logger.b.a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00de A[Catch: Exception -> 0x00e4, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e4, blocks: (B:26:0x00d8, B:28:0x00de), top: B:36:0x00d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c() {
        String str;
        ch.a().m203d();
        com.xiaomi.push.service.m.a(getApplicationContext()).m691a();
        com.xiaomi.push.service.b a2 = com.xiaomi.push.service.b.a(getApplicationContext());
        String a3 = a2.a();
        com.xiaomi.channel.commonutils.logger.b.m15a("XMPushService", "region of cache is " + a3);
        String str2 = "";
        if (TextUtils.isEmpty(a3)) {
            String b2 = b();
            str = b2;
            a3 = com.xiaomi.push.j.a(b2).name();
        } else {
            str = "";
        }
        String str3 = "CN";
        if (!TextUtils.isEmpty(a3) && com.xiaomi.push.n.China.name().equals(a3)) {
            a2.a(a3, true);
            a2.b("CN", true);
        } else if (!TextUtils.isEmpty(a3)) {
            if ("com.xiaomi.xmsf".equals(getPackageName())) {
                str3 = "";
            } else {
                str2 = com.xiaomi.push.n.China.name();
            }
            a2.a(str2, true);
            a2.b(str3, true);
            a3 = str2;
        } else {
            a3 = com.xiaomi.push.n.China.name();
            com.xiaomi.channel.commonutils.logger.b.m16a("XMPushService", "after check, appRegion is ", a3, ", countryCode=", str);
            if (com.xiaomi.push.n.China.name().equals(a3)) {
                fc.a("cn.app.chat.xiaomi.net");
            }
            a(a3);
            if (m624h()) {
                com.xiaomi.channel.commonutils.logger.b.m15a("XMPushService", "-->postOnCreate(): try trigger connect now");
                final j jVar = new j(11) { // from class: com.xiaomi.push.service.XMPushService.13
                    @Override // com.xiaomi.push.service.XMPushService.j
                    public String a() {
                        return "prepare the mi push account.";
                    }

                    @Override // com.xiaomi.push.service.XMPushService.j
                    /* renamed from: a */
                    public void mo345a() {
                        w.a(XMPushService.this);
                        if (com.xiaomi.push.av.m117a((Context) XMPushService.this)) {
                            XMPushService.this.a(true);
                        }
                    }
                };
                a(jVar);
                com.xiaomi.push.service.q.a(new q.a() { // from class: com.xiaomi.push.service.XMPushService.14
                    @Override // com.xiaomi.push.service.q.a
                    public void a() {
                        XMPushService.this.a(jVar);
                    }
                });
            }
            if (com.xiaomi.push.s.m605a()) {
                this.f910a.a(this);
            }
            if ("com.xiaomi.xmsf".equals(getPackageName())) {
                return;
            }
            com.xiaomi.push.g.a((Context) this, getApplicationInfo(), true);
            return;
        }
        str = str3;
        com.xiaomi.channel.commonutils.logger.b.m16a("XMPushService", "after check, appRegion is ", a3, ", countryCode=", str);
        if (com.xiaomi.push.n.China.name().equals(a3)) {
        }
        a(a3);
        if (m624h()) {
        }
        if (com.xiaomi.push.s.m605a()) {
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
        }
    }

    private static void a(String str) {
        if (com.xiaomi.push.n.China.name().equals(str)) {
            ch.a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
            ch.a("cn.app.chat.xiaomi.net", "111.13.141.211:443");
            ch.a("cn.app.chat.xiaomi.net", "39.156.81.172:443");
            ch.a("cn.app.chat.xiaomi.net", "111.202.1.250:443");
            ch.a("cn.app.chat.xiaomi.net", "123.125.102.213:443");
            ch.a("resolver.msg.xiaomi.net", "111.13.142.153:443");
            ch.a("resolver.msg.xiaomi.net", "111.202.1.252:443");
        }
    }

    private void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String string = extras.getString("digest");
        com.xiaomi.push.service.m.a(getApplicationContext()).m692a(string);
        co.a(this, string);
    }

    private void d() {
        com.xiaomi.push.aw m110a = com.xiaomi.push.av.m110a();
        com.xiaomi.push.service.m.a(getApplicationContext()).a(m110a);
        if (m110a != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("network changed,");
            sb.append("[type: " + m110a.m120a() + "[" + m110a.m122b() + "], state: " + m110a.m119a() + "/" + m110a.m118a());
            com.xiaomi.channel.commonutils.logger.b.m15a("XMPushService", sb.toString());
            NetworkInfo.State m119a = m110a.m119a();
            if (m119a == NetworkInfo.State.SUSPENDED || m119a == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m15a("XMPushService", "network changed, no active network");
        }
        if (ep.a() != null) {
            ep.a().m347a();
        }
        ga.m421a((Context) this);
        this.f899a.d();
        if (com.xiaomi.push.av.m117a((Context) this)) {
            if (m635c() && m622f()) {
                b(false);
            }
            if (!m635c() && !m636d()) {
                this.f911a.a(1);
                a(new e());
            }
            dc.a(this).a();
        } else {
            a(new g(2, null));
        }
        e();
    }

    /* renamed from: f  reason: collision with other method in class */
    private boolean m622f() {
        if (SystemClock.elapsedRealtime() - this.f896a < 30000) {
            return false;
        }
        return com.xiaomi.push.av.c(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public void m629a() {
        if (SystemClock.elapsedRealtime() - this.f896a >= fh.a() && com.xiaomi.push.av.c(this)) {
            b(true);
        }
    }

    private void b(boolean z) {
        this.f896a = SystemClock.elapsedRealtime();
        if (!m635c()) {
            a(true);
        } else if (com.xiaomi.push.av.m117a((Context) this)) {
            c(new o(z));
        } else {
            c(new g(17, null));
            a(true);
        }
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            com.xiaomi.channel.commonutils.logger.b.d("onStart() with intent NULL");
        } else {
            try {
                String stringExtra = intent.getStringExtra(an.w);
                String stringExtra2 = intent.getStringExtra(an.G);
                String stringExtra3 = intent.getStringExtra("mipush_app_package");
                if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && !"miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(intent.getAction())) {
                    com.xiaomi.channel.commonutils.logger.b.m15a("XMPushService", String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), stringExtra, stringExtra2, stringExtra3));
                }
                com.xiaomi.channel.commonutils.logger.b.m15a("XMPushService", String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s, intent = %s", intent.getAction(), stringExtra, stringExtra2, stringExtra3, com.xiaomi.push.j.a(intent)));
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.d("onStart() cause error: " + th.getMessage());
                return;
            }
        }
        if (intent != null && intent.getAction() != null) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f911a.m698a()) {
                    com.xiaomi.channel.commonutils.logger.b.d("ERROR, the job controller is blocked.");
                    am.a().a(this, 14);
                    stopSelf();
                } else {
                    a(new i(intent));
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                i iVar = new i(intent);
                iVar.a(currentTimeMillis);
                a(iVar);
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 50) {
            com.xiaomi.channel.commonutils.logger.b.c("[Prefs] spend " + currentTimeMillis2 + " ms, too more times.");
        }
    }

    private void b(Intent intent) {
        long j2;
        String stringExtra = intent.getStringExtra(an.G);
        String stringExtra2 = intent.getStringExtra(an.K);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        am a2 = am.a();
        es esVar = null;
        if (bundleExtra != null) {
            fo foVar = (fo) a(new fo(bundleExtra), stringExtra, stringExtra2);
            if (foVar == null) {
                return;
            }
            esVar = es.a(foVar, a2.a(foVar.k(), foVar.m()).h);
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j2 = Long.parseLong(intent.getStringExtra(an.t));
                } catch (NumberFormatException unused) {
                    j2 = 0;
                }
                String stringExtra3 = intent.getStringExtra(an.u);
                String stringExtra4 = intent.getStringExtra(an.v);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                am.b a3 = a2.a(stringExtra5, String.valueOf(j2));
                if (a3 != null) {
                    es esVar2 = new es();
                    try {
                        esVar2.a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    esVar2.a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    esVar2.a(j2, stringExtra3, stringExtra4);
                    esVar2.a(intent.getStringExtra("ext_pkt_id"));
                    esVar2.a(byteArrayExtra, a3.h);
                    com.xiaomi.channel.commonutils.logger.b.m14a("send a message: chid=" + stringExtra5 + ", packetId=" + intent.getStringExtra("ext_pkt_id"));
                    esVar = esVar2;
                }
            }
        }
        if (esVar != null) {
            c(new aw(this, esVar));
        }
    }

    private void c(Intent intent) {
        String stringExtra = intent.getStringExtra(an.G);
        String stringExtra2 = intent.getStringExtra(an.K);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        int length = parcelableArrayExtra.length;
        fo[] foVarArr = new fo[length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i2 = 0; i2 < parcelableArrayExtra.length; i2++) {
            foVarArr[i2] = new fo((Bundle) parcelableArrayExtra[i2]);
            foVarArr[i2] = (fo) a(foVarArr[i2], stringExtra, stringExtra2);
            if (foVarArr[i2] == null) {
                return;
            }
        }
        am a2 = am.a();
        es[] esVarArr = new es[length];
        for (int i3 = 0; i3 < length; i3++) {
            fo foVar = foVarArr[i3];
            esVarArr[i3] = es.a(foVar, a2.a(foVar.k(), foVar.m()).h);
        }
        c(new com.xiaomi.push.service.c(this, esVarArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:152:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:369:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Intent intent, long j2) {
        int i2;
        String b2;
        SharedPreferences sharedPreferences;
        am a2 = am.a();
        boolean z = true;
        int i3 = 0;
        if (an.d.equalsIgnoreCase(intent.getAction()) || an.j.equalsIgnoreCase(intent.getAction())) {
            String stringExtra = intent.getStringExtra(an.w);
            if (TextUtils.isEmpty(intent.getStringExtra(an.C))) {
                com.xiaomi.channel.commonutils.logger.b.m14a("security is empty. ignore.");
            } else if (!TextUtils.isEmpty(stringExtra)) {
                boolean m618a = m618a(stringExtra, intent);
                am.b a3 = a(stringExtra, intent);
                if (!com.xiaomi.push.av.b(this)) {
                    this.f910a.a(this, a3, false, 2, null);
                } else if (m635c()) {
                    if (a3.f960a == am.c.unbind) {
                        c(new b(a3));
                    } else if (m618a) {
                        c(new p(a3));
                    } else if (a3.f960a == am.c.binding) {
                        com.xiaomi.channel.commonutils.logger.b.m14a(String.format("the client is binding. %1$s %2$s.", a3.g, am.b.a(a3.f965b)));
                    } else if (a3.f960a == am.c.binded) {
                        this.f910a.a(this, a3, true, 0, null);
                    }
                } else {
                    a(true);
                }
            } else {
                com.xiaomi.channel.commonutils.logger.b.d("channel id is empty, do nothing!");
            }
        } else if (an.i.equalsIgnoreCase(intent.getAction())) {
            String stringExtra2 = intent.getStringExtra(an.G);
            String stringExtra3 = intent.getStringExtra(an.w);
            String stringExtra4 = intent.getStringExtra(an.t);
            com.xiaomi.channel.commonutils.logger.b.m14a("Service called close channel chid = " + stringExtra3 + " res = " + am.b.a(stringExtra4));
            if (TextUtils.isEmpty(stringExtra3)) {
                for (String str : a2.m661a(stringExtra2)) {
                    a(str, 2);
                }
            } else if (TextUtils.isEmpty(stringExtra4)) {
                a(stringExtra3, 2);
            } else {
                a(stringExtra3, stringExtra4, 2, null, null);
            }
        } else if (an.e.equalsIgnoreCase(intent.getAction())) {
            b(intent);
        } else if (an.g.equalsIgnoreCase(intent.getAction())) {
            c(intent);
        } else if (an.f.equalsIgnoreCase(intent.getAction())) {
            fp a4 = a(new fn(intent.getBundleExtra("ext_packet")), intent.getStringExtra(an.G), intent.getStringExtra(an.K));
            if (a4 != null) {
                c(new aw(this, es.a(a4, a2.a(a4.k(), a4.m()).h)));
            }
        } else if (an.h.equalsIgnoreCase(intent.getAction())) {
            fp a5 = a(new fr(intent.getBundleExtra("ext_packet")), intent.getStringExtra(an.G), intent.getStringExtra(an.K));
            if (a5 != null) {
                c(new aw(this, es.a(a5, a2.a(a5.k(), a5.m()).h)));
            }
        } else if (an.k.equals(intent.getAction())) {
            String stringExtra5 = intent.getStringExtra(an.w);
            String stringExtra6 = intent.getStringExtra(an.t);
            if (stringExtra5 != null) {
                com.xiaomi.channel.commonutils.logger.b.m14a("request reset connection from chid = " + stringExtra5);
                am.b a6 = am.a().a(stringExtra5, stringExtra6);
                if (a6 != null && a6.h.equals(intent.getStringExtra(an.C)) && a6.f960a == am.c.binded) {
                    fb m627a = m627a();
                    if (m627a == null || !m627a.a(SystemClock.elapsedRealtime() - 15000)) {
                        c(new q());
                    }
                }
            }
        } else {
            String str2 = null;
            r9 = null;
            am.b a7 = null;
            str2 = null;
            if (an.l.equals(intent.getAction())) {
                String stringExtra7 = intent.getStringExtra(an.G);
                List<String> m661a = a2.m661a(stringExtra7);
                if (m661a.isEmpty()) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("open channel should be called first before update info, pkg=" + stringExtra7);
                    return;
                }
                String stringExtra8 = intent.getStringExtra(an.w);
                String stringExtra9 = intent.getStringExtra(an.t);
                if (TextUtils.isEmpty(stringExtra8)) {
                    stringExtra8 = m661a.get(0);
                }
                if (TextUtils.isEmpty(stringExtra9)) {
                    Collection<am.b> m660a = a2.m660a(stringExtra8);
                    if (m660a != null && !m660a.isEmpty()) {
                        a7 = m660a.iterator().next();
                    }
                } else {
                    a7 = a2.a(stringExtra8, stringExtra9);
                }
                if (a7 != null) {
                    if (intent.hasExtra(an.E)) {
                        a7.e = intent.getStringExtra(an.E);
                    }
                    if (intent.hasExtra(an.F)) {
                        a7.f = intent.getStringExtra(an.F);
                    }
                }
            } else if ("android.intent.action.SCREEN_ON".equals(intent.getAction()) || "android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                    if (m625i()) {
                        return;
                    }
                    com.xiaomi.channel.commonutils.logger.b.m14a("exit falldown mode, activate alarm.");
                    e();
                    if (m635c() || m636d()) {
                        return;
                    }
                    a(true);
                } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction()) && m625i() && ea.m339a()) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("enter falldown mode, stop alarm.");
                    ea.a();
                }
            } else if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                if (ap.a(getApplicationContext()).m668a() && ap.a(getApplicationContext()).a() == 0) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("register without being provisioned. " + intent.getStringExtra("mipush_app_package"));
                    return;
                }
                final byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                final String stringExtra10 = intent.getStringExtra("mipush_app_package");
                boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                final int intExtra = intent.getIntExtra("mipush_env_type", 1);
                com.xiaomi.push.service.r.a(this).d(stringExtra10);
                if (booleanExtra && !"com.xiaomi.xmsf".equals(getPackageName())) {
                    c(new j(14) { // from class: com.xiaomi.push.service.XMPushService.2
                        @Override // com.xiaomi.push.service.XMPushService.j
                        public String a() {
                            return "clear account cache.";
                        }

                        @Override // com.xiaomi.push.service.XMPushService.j
                        /* renamed from: a */
                        public void mo345a() {
                            com.xiaomi.push.service.q.m710a((Context) XMPushService.this);
                            am.a().m663a("5");
                            com.xiaomi.push.y.a(intExtra);
                            XMPushService.this.f901a.c(fc.a());
                            com.xiaomi.channel.commonutils.logger.b.m14a("clear account and start registration. " + stringExtra10);
                            XMPushService.this.a(byteArrayExtra, stringExtra10);
                        }
                    });
                } else {
                    a(byteArrayExtra, stringExtra10);
                }
            } else if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                String stringExtra11 = intent.getStringExtra("mipush_app_package");
                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                boolean booleanExtra2 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                if (com.xiaomi.push.service.k.a(byteArrayExtra2, stringExtra11)) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("duplicate msg from: " + String.valueOf(stringExtra11));
                    return;
                }
                if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                    com.xiaomi.push.service.r.a(this).a(stringExtra11);
                    if (com.xiaomi.push.j.m591a(getApplicationContext())) {
                        v.a(stringExtra11);
                    }
                } else if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction())) {
                    v.a(stringExtra11, byteArrayExtra2, j2);
                }
                a(stringExtra11, byteArrayExtra2, booleanExtra2);
            } else if (aq.a.equals(intent.getAction())) {
                String stringExtra12 = intent.getStringExtra("uninstall_pkg_name");
                if (stringExtra12 == null || TextUtils.isEmpty(stringExtra12.trim())) {
                    return;
                }
                try {
                    PackageInfo packageInfo = getPackageManager().getPackageInfo(stringExtra12, 0);
                    if (packageInfo == null || packageInfo.applicationInfo == null || !com.xiaomi.push.i.m583a((Context) this, packageInfo.packageName)) {
                        z = false;
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m14a("dual space's app uninstalled " + stringExtra12);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if ("com.xiaomi.channel".equals(stringExtra12) && !am.a().m660a("1").isEmpty() && z) {
                    a("1", 0);
                    com.xiaomi.channel.commonutils.logger.b.m14a("close the miliao channel as the app is uninstalled.");
                    return;
                }
                SharedPreferences sharedPreferences2 = getSharedPreferences("pref_registered_pkg_names", 0);
                String string = sharedPreferences2.getString(stringExtra12, null);
                if (TextUtils.isEmpty(string) || !z) {
                    return;
                }
                SharedPreferences.Editor edit = sharedPreferences2.edit();
                edit.remove(stringExtra12);
                edit.commit();
                if (x.m727b((Context) this, stringExtra12)) {
                    x.c(this, stringExtra12);
                }
                x.m721a((Context) this, stringExtra12);
                ac.a(getApplicationContext(), stringExtra12);
                if (!m635c() || string == null) {
                    return;
                }
                try {
                    w.a(this, w.a(stringExtra12, string));
                    com.xiaomi.channel.commonutils.logger.b.m14a("uninstall " + stringExtra12 + " msg sent");
                } catch (fj e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e2.getMessage());
                    a(10, e2);
                }
            } else if (aq.b.equals(intent.getAction())) {
                String stringExtra13 = intent.getStringExtra("data_cleared_pkg_name");
                if (TextUtils.isEmpty(stringExtra13)) {
                    return;
                }
                try {
                    sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                    if (sharedPreferences != null) {
                        try {
                            str2 = sharedPreferences.getString(stringExtra13, null);
                        } catch (Throwable th) {
                            th = th;
                            com.xiaomi.channel.commonutils.logger.b.m14a("Fail to get sp or appId : " + th);
                            if (!TextUtils.isEmpty(str2)) {
                            }
                            ac.a((Context) this, stringExtra13);
                            if (com.xiaomi.push.j.m591a(getApplicationContext())) {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sharedPreferences = null;
                }
                if (!TextUtils.isEmpty(str2)) {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.remove(stringExtra13);
                    edit2.commit();
                    if (x.m727b((Context) this, stringExtra13)) {
                        x.c(this, stringExtra13);
                    }
                    x.m721a((Context) this, stringExtra13);
                    a(stringExtra13, hq.a(w.b(stringExtra13, str2)), true);
                }
                ac.a((Context) this, stringExtra13);
                if (com.xiaomi.push.j.m591a(getApplicationContext())) {
                    return;
                }
                v.a(stringExtra13);
            } else if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                String stringExtra14 = intent.getStringExtra(an.G);
                int intExtra2 = intent.getIntExtra(an.H, -2);
                if (TextUtils.isEmpty(stringExtra14)) {
                    return;
                }
                if (intExtra2 >= -1) {
                    x.a(this, stringExtra14, intExtra2, intent.getIntExtra(an.I, -1));
                } else {
                    x.a(this, stringExtra14, intent.getStringExtra(an.M), intent.getStringExtra(an.N));
                }
            } else if ("com.xiaomi.mipush.CLEAR_HEADSUPNOTIFICATION".equals(intent.getAction())) {
                String stringExtra15 = intent.getStringExtra(an.G);
                if (TextUtils.isEmpty(stringExtra15)) {
                    return;
                }
                x.m726b((Context) this, stringExtra15);
            } else if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                String stringExtra16 = intent.getStringExtra(an.G);
                String stringExtra17 = intent.getStringExtra(an.L);
                if (intent.hasExtra(an.J)) {
                    int intExtra3 = intent.getIntExtra(an.J, 0);
                    b2 = com.xiaomi.push.bb.b(stringExtra16 + intExtra3);
                    i3 = intExtra3;
                    z = false;
                } else {
                    b2 = com.xiaomi.push.bb.b(stringExtra16);
                }
                if (TextUtils.isEmpty(stringExtra16) || !TextUtils.equals(stringExtra17, b2)) {
                    com.xiaomi.channel.commonutils.logger.b.d("invalid notification for " + stringExtra16);
                } else if (z) {
                    x.c(this, stringExtra16);
                } else {
                    x.b(this, stringExtra16, i3);
                }
            } else if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                String stringExtra18 = intent.getStringExtra("mipush_app_package");
                if (!TextUtils.isEmpty(stringExtra18)) {
                    com.xiaomi.push.service.r.a(this).b(stringExtra18);
                }
                if ("com.xiaomi.xmsf".equals(getPackageName())) {
                    return;
                }
                a(19, (Exception) null);
                e();
                stopSelf();
            } else if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                String stringExtra19 = intent.getStringExtra("mipush_app_package");
                byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                String stringExtra20 = intent.getStringExtra("mipush_app_id");
                String stringExtra21 = intent.getStringExtra("mipush_app_token");
                if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                    com.xiaomi.push.service.r.a(this).c(stringExtra19);
                }
                if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                    com.xiaomi.push.service.r.a(this).e(stringExtra19);
                    com.xiaomi.push.service.r.a(this).f(stringExtra19);
                }
                if (byteArrayExtra3 == null) {
                    com.xiaomi.push.service.t.a(this, stringExtra19, byteArrayExtra3, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
                    return;
                }
                com.xiaomi.push.service.t.b(stringExtra19, byteArrayExtra3);
                a(new com.xiaomi.push.service.s(this, stringExtra19, stringExtra20, stringExtra21, byteArrayExtra3));
                if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                    if (this.f904a == null) {
                        this.f904a = new f();
                        com.xiaomi.push.m.a(this, this.f904a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), (String) null, (Handler) null);
                    }
                    if (this.f913a == null) {
                        this.f913a = com.xiaomi.push.av.m112a((Context) this);
                    }
                }
            } else if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                String stringExtra22 = intent.getStringExtra("mipush_app_package");
                byte[] byteArrayExtra4 = intent.getByteArrayExtra("mipush_payload");
                gk gkVar = new gk();
                try {
                    hq.a(gkVar, byteArrayExtra4);
                    ge.a(this).a(gkVar, stringExtra22);
                } catch (hv e3) {
                    com.xiaomi.channel.commonutils.logger.b.a(e3);
                }
            } else if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                com.xiaomi.channel.commonutils.logger.b.m14a("[Alarm] Service called on timer");
                if (m625i()) {
                    if (ea.m339a()) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("enter falldown mode, stop alarm");
                        ea.a();
                    }
                } else {
                    ea.a(false);
                    if (m622f()) {
                        b(false);
                    }
                }
                a aVar = this.f903a;
                if (aVar != null) {
                    aVar.a();
                }
            } else if ("com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                com.xiaomi.channel.commonutils.logger.b.m14a("Service called on check alive.");
                if (m622f()) {
                    b(false);
                }
            } else if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                com.xiaomi.channel.commonutils.logger.b.m14a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                ea.a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                d();
            } else if ("miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(intent.getAction())) {
                a(intent);
            } else if ("com.xiaomi.xmsf.USE_INTELLIGENT_HB".equals(intent.getAction())) {
                if (intent.getExtras() == null || (i2 = intent.getExtras().getInt("effectivePeriod", 0)) <= 0 || i2 > 604800) {
                    return;
                }
                com.xiaomi.push.service.m.a(getApplicationContext()).a(i2);
            } else if ("action_cr_config".equals(intent.getAction())) {
                boolean booleanExtra3 = intent.getBooleanExtra("action_cr_event_switch", false);
                long longExtra = intent.getLongExtra("action_cr_event_frequency", 86400L);
                boolean booleanExtra4 = intent.getBooleanExtra("action_cr_perf_switch", false);
                long longExtra2 = intent.getLongExtra("action_cr_perf_frequency", 86400L);
                boolean booleanExtra5 = intent.getBooleanExtra("action_cr_event_en", true);
                long longExtra3 = intent.getLongExtra("action_cr_max_file_size", Config.DEFAULT_MAX_FILE_LENGTH);
                Config build = Config.getBuilder().setEventUploadSwitchOpen(booleanExtra3).setEventUploadFrequency(longExtra).setPerfUploadSwitchOpen(booleanExtra4).setPerfUploadFrequency(longExtra2).setAESKey(bm.a(getApplicationContext())).setEventEncrypted(booleanExtra5).setMaxFileLength(longExtra3).build(getApplicationContext());
                if ("com.xiaomi.xmsf".equals(getPackageName()) || longExtra <= 0 || longExtra2 <= 0 || longExtra3 <= 0) {
                    return;
                }
                dt.a(getApplicationContext(), build);
            } else if (an.n.equals(intent.getAction())) {
                com.xiaomi.push.service.l.a(getApplicationContext(), intent);
            } else if (an.o.equals(intent.getAction())) {
                String stringExtra23 = intent.getStringExtra("ext_downward_pkt_id");
                if (TextUtils.isEmpty(stringExtra23)) {
                    return;
                }
                at.a().b(stringExtra23, intent.getLongExtra("ext_app_receive_time", 0L));
            } else if (an.p.equals(intent.getAction())) {
                v.a(intent.getStringExtra("mipush_app_package"), intent.getByteArrayExtra("mipush_payload"), j2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final String str, final byte[] bArr, boolean z) {
        Collection<am.b> m660a = am.a().m660a("5");
        if (m660a.isEmpty()) {
            if (z) {
                com.xiaomi.push.service.t.b(str, bArr);
            }
        } else if (m660a.iterator().next().f960a == am.c.binded) {
            a(new j(4) { // from class: com.xiaomi.push.service.XMPushService.3
                @Override // com.xiaomi.push.service.XMPushService.j
                public String a() {
                    return "send mi push message";
                }

                @Override // com.xiaomi.push.service.XMPushService.j
                /* renamed from: a */
                public void mo345a() {
                    try {
                        w.a(XMPushService.this, str, bArr);
                    } catch (fj e2) {
                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                        XMPushService.this.a(10, e2);
                    }
                }
            });
        } else if (z) {
            com.xiaomi.push.service.t.b(str, bArr);
        }
    }

    public void a(byte[] bArr, String str) {
        if (bArr == null) {
            com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
            com.xiaomi.channel.commonutils.logger.b.m14a("register request without payload");
            return;
        }
        hc hcVar = new hc();
        try {
            hq.a(hcVar, bArr);
            if (hcVar.f681a == gg.Registration) {
                hg hgVar = new hg();
                try {
                    hq.a(hgVar, hcVar.m500a());
                    a(new com.xiaomi.push.service.s(this, hcVar.b(), hgVar.b(), hgVar.c(), bArr));
                    du.a(getApplicationContext()).a(hcVar.b(), "E100003", hgVar.a(), 6002, null);
                } catch (hv e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("app register error. " + e2);
                    com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data action error.");
                }
            } else {
                com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " registration action required.");
                com.xiaomi.channel.commonutils.logger.b.m14a("register request with invalid payload");
            }
        } catch (hv e3) {
            com.xiaomi.channel.commonutils.logger.b.d("app register fail. " + e3);
            com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data container error.");
        }
    }

    private fp a(fp fpVar, String str, String str2) {
        am a2 = am.a();
        List<String> m661a = a2.m661a(str);
        if (m661a.isEmpty()) {
            com.xiaomi.channel.commonutils.logger.b.m14a("open channel should be called first before sending a packet, pkg=" + str);
            return null;
        }
        fpVar.o(str);
        String k2 = fpVar.k();
        if (TextUtils.isEmpty(k2)) {
            k2 = m661a.get(0);
            fpVar.l(k2);
        }
        am.b a3 = a2.a(k2, fpVar.m());
        if (!m635c()) {
            com.xiaomi.channel.commonutils.logger.b.m14a("drop a packet as the channel is not connected, chid=" + k2);
            return null;
        } else if (a3 == null || a3.f960a != am.c.binded) {
            com.xiaomi.channel.commonutils.logger.b.m14a("drop a packet as the channel is not opened, chid=" + k2);
            return null;
        } else if (TextUtils.equals(str2, a3.i)) {
            return fpVar;
        } else {
            com.xiaomi.channel.commonutils.logger.b.m14a("invalid session. " + str2);
            return null;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private boolean m618a(String str, Intent intent) {
        am.b a2 = am.a().a(str, intent.getStringExtra(an.t));
        boolean z = false;
        if (a2 == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(an.K);
        String stringExtra2 = intent.getStringExtra(an.C);
        if (!TextUtils.isEmpty(a2.i) && !TextUtils.equals(stringExtra, a2.i)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("session changed. old session=" + a2.i + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(a2.h)) {
            return z;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("security changed. chid = " + str + " sechash = " + com.xiaomi.push.bb.a(stringExtra2));
        return true;
    }

    private am.b a(String str, Intent intent) {
        am.b a2 = am.a().a(str, intent.getStringExtra(an.t));
        if (a2 == null) {
            a2 = new am.b(this);
        }
        a2.g = intent.getStringExtra(an.w);
        a2.f965b = intent.getStringExtra(an.t);
        a2.c = intent.getStringExtra(an.A);
        a2.f962a = intent.getStringExtra(an.G);
        a2.e = intent.getStringExtra(an.E);
        a2.f = intent.getStringExtra(an.F);
        a2.f964a = intent.getBooleanExtra(an.D, false);
        a2.h = intent.getStringExtra(an.C);
        a2.i = intent.getStringExtra(an.K);
        a2.d = intent.getStringExtra(an.B);
        a2.f961a = this.f910a;
        a2.a((Messenger) intent.getParcelableExtra(an.O));
        a2.f954a = getApplicationContext();
        am.a().a(a2);
        return a2;
    }

    public void a(String str, String str2, int i2, String str3, String str4) {
        am.b a2 = am.a().a(str, str2);
        if (a2 != null) {
            a(new s(a2, i2, str4, str3));
        }
        am.a().m664a(str, str2);
    }

    private void a(String str, int i2) {
        Collection<am.b> m660a = am.a().m660a(str);
        if (m660a != null) {
            for (am.b bVar : m660a) {
                if (bVar != null) {
                    a(new s(bVar, i2, null, null));
                }
            }
        }
        am.a().m663a(str);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        onStart(intent, i3);
        return com.xiaomi.push.j.m591a((Context) this) ? 1 : 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f898a.getBinder();
    }

    private void c(j jVar) {
        this.f911a.a(jVar);
    }

    public void a(j jVar) {
        a(jVar, 0L);
    }

    public void a(j jVar, long j2) {
        try {
            this.f911a.a(jVar, j2);
        } catch (IllegalStateException e2) {
            com.xiaomi.channel.commonutils.logger.b.m14a("can't execute job err = " + e2.getMessage());
        }
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        f fVar = this.f904a;
        if (fVar != null) {
            a(fVar);
            this.f904a = null;
        }
        Object obj = this.f913a;
        if (obj != null) {
            com.xiaomi.push.av.a(this, obj);
            this.f913a = null;
        }
        t tVar = this.f907a;
        if (tVar != null) {
            a(tVar);
            this.f907a = null;
        }
        k kVar = this.f905a;
        if (kVar != null) {
            a(kVar);
            this.f905a = null;
        }
        r rVar = this.f906a;
        if (rVar != null) {
            a(rVar);
            this.f906a = null;
        }
        a aVar = this.f903a;
        if (aVar != null) {
            a(aVar);
            this.f903a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f897a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f897a);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.d("unregister super-power-mode err:" + th.getMessage());
            }
        }
        this.f915a.clear();
        this.f911a.m700b();
        a(new j(2) { // from class: com.xiaomi.push.service.XMPushService.4
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "disconnect for service destroy.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                if (XMPushService.this.f900a != null) {
                    XMPushService.this.f900a.b(15, (Exception) null);
                    XMPushService.this.f900a = null;
                }
            }
        });
        a(new l());
        am.a().b();
        am.a().a(this, 15);
        am.a().m662a();
        this.f899a.b(this);
        ax.a().m677a();
        ea.a();
        i();
        co.b(this, this.f899a);
        cu.b(this, this.f899a);
        super.onDestroy();
        com.xiaomi.channel.commonutils.logger.b.m14a("Service destroyed");
    }

    public void a(es esVar) {
        fb fbVar = this.f900a;
        if (fbVar != null) {
            fbVar.b(esVar);
            return;
        }
        throw new fj("try send msg while connection is null.");
    }

    public void a(es[] esVarArr) {
        fb fbVar = this.f900a;
        if (fbVar != null) {
            fbVar.a(esVarArr);
            return;
        }
        throw new fj("try send msg while connection is null.");
    }

    public void a(boolean z) {
        this.f909a.a(z);
    }

    public void a(am.b bVar) {
        if (bVar != null) {
            long a2 = bVar.a();
            com.xiaomi.channel.commonutils.logger.b.m14a("schedule rebind job in " + (a2 / 1000));
            a(new b(bVar), a2);
        }
    }

    public void a(int i2, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        fb fbVar = this.f900a;
        sb.append(fbVar == null ? null : Integer.valueOf(fbVar.hashCode()));
        com.xiaomi.channel.commonutils.logger.b.m14a(sb.toString());
        fb fbVar2 = this.f900a;
        if (fbVar2 != null) {
            fbVar2.b(i2, exc);
            this.f900a = null;
        }
        a(7);
        a(4);
        am.a().a(this, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g  reason: collision with other method in class */
    public boolean m623g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m630a() {
        boolean m117a = com.xiaomi.push.av.m117a((Context) this);
        boolean z = am.a().m658a() > 0;
        boolean z2 = !m634b();
        boolean m624h = m624h();
        boolean z3 = !m623g();
        boolean z4 = m117a && z && z2 && m624h && z3;
        if (!z4) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;", Boolean.valueOf(m117a), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(m624h), Boolean.valueOf(z3)));
        }
        return z4;
    }

    /* renamed from: h  reason: collision with other method in class */
    private boolean m624h() {
        boolean z;
        String packageName = getPackageName();
        if ("com.xiaomi.xmsf".equals(packageName)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("current sdk expect region is cn");
            z = com.xiaomi.push.n.China.name().equals(com.xiaomi.push.service.b.a(getApplicationContext()).a());
        } else {
            z = !com.xiaomi.push.service.r.a(this).m713b(packageName);
        }
        if (!z) {
            com.xiaomi.channel.commonutils.logger.b.m16a("XMPushService", "-->isPushEnabled(): isEnabled=", Boolean.valueOf(z), ", package=", packageName, ", region=", com.xiaomi.push.service.b.a(getApplicationContext()).a());
        }
        return z;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m634b() {
        try {
            Class<?> a2 = com.xiaomi.push.s.a(this, "miui.os.Build");
            Field field = a2.getField("IS_CM_CUSTOMIZATION_TEST");
            Field field2 = a2.getField("IS_CU_CUSTOMIZATION_TEST");
            Field field3 = a2.getField("IS_CT_CUSTOMIZATION_TEST");
            if (!field.getBoolean(null) && !field2.getBoolean(null)) {
                if (!field3.getBoolean(null)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (m630a()) {
            if (ea.m339a()) {
                return;
            }
            ea.a(true);
            return;
        }
        ea.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        fb fbVar = this.f900a;
        if (fbVar != null && fbVar.m384b()) {
            com.xiaomi.channel.commonutils.logger.b.d("try to connect while connecting.");
            return;
        }
        fb fbVar2 = this.f900a;
        if (fbVar2 != null && fbVar2.m385c()) {
            com.xiaomi.channel.commonutils.logger.b.d("try to connect while is connected.");
            return;
        }
        this.f901a.b(com.xiaomi.push.av.m113a((Context) this));
        g();
        if (this.f900a == null) {
            am.a().a(this);
            c(false);
        }
    }

    private void c(boolean z) {
        try {
            if (com.xiaomi.push.s.m605a()) {
                if (z) {
                    if (com.xiaomi.push.j.m591a((Context) this)) {
                        Intent intent = new Intent("miui.intent.action.NETWORK_CONNECTED");
                        intent.addFlags(WXVideoFileObject.FILE_SIZE_LIMIT);
                        sendBroadcast(intent);
                    }
                    for (aa aaVar : (aa[]) this.f915a.toArray(new aa[0])) {
                        aaVar.mo679a();
                    }
                } else if (com.xiaomi.push.j.m591a((Context) this)) {
                    Intent intent2 = new Intent("miui.intent.action.NETWORK_BLOCKED");
                    intent2.addFlags(WXVideoFileObject.FILE_SIZE_LIMIT);
                    sendBroadcast(intent2);
                }
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    private void g() {
        try {
            this.f899a.a(this.f902a, new fl() { // from class: com.xiaomi.push.service.XMPushService.5
                @Override // com.xiaomi.push.fl
                /* renamed from: a */
                public boolean mo206a(fp fpVar) {
                    return true;
                }
            });
            this.f899a.e();
            this.f900a = this.f899a;
        } catch (fj e2) {
            com.xiaomi.channel.commonutils.logger.b.a("fail to create Slim connection", e2);
            this.f899a.b(3, e2);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public com.xiaomi.push.service.h m628a() {
        return new com.xiaomi.push.service.h();
    }

    /* renamed from: b  reason: collision with other method in class */
    public com.xiaomi.push.service.h m632b() {
        return this.f910a;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class h extends j {
        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Init Job";
        }

        h() {
            super(Player.VOLUME_MAX);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            XMPushService.this.c();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class l extends j {
        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "ask the job queue to quit";
        }

        public l() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            XMPushService.this.f911a.m697a();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class j extends n.b {
        public abstract String a();

        /* renamed from: a */
        public abstract void mo345a();

        public j(int i) {
            super(i);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != 4 && this.a != 8) {
                com.xiaomi.channel.commonutils.logger.b.m15a(com.xiaomi.channel.commonutils.logger.a.a, a());
            }
            mo345a();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class m extends j {
        private fp a;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        public m(fp fpVar) {
            super(8);
            this.a = fpVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            XMPushService.this.f908a.a(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class i extends j {
        private long a;

        /* renamed from: a  reason: collision with other field name */
        private Intent f927a;

        public i(Intent intent) {
            super(15);
            this.f927a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            XMPushService.this.a(this.f927a, this.a);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Handle intent action = " + this.f927a.getAction();
        }

        public void a(long j) {
            this.a = j;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class d extends j {
        private es a;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        public d(es esVar) {
            super(8);
            this.a = esVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            XMPushService.this.f908a.a(this.a);
            if (com.xiaomi.push.service.e.a(this.a)) {
                XMPushService.this.a(new at.a(), 15000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class b extends j {

        /* renamed from: a  reason: collision with other field name */
        am.b f924a;

        public b(am.b bVar) {
            super(9);
            this.f924a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            try {
                if (!XMPushService.this.m635c()) {
                    com.xiaomi.channel.commonutils.logger.b.d("trying bind while the connection is not created, quit!");
                } else {
                    am.b a = am.a().a(this.f924a.g, this.f924a.f965b);
                    if (a == null) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("ignore bind because the channel " + this.f924a.g + " is removed ");
                    } else if (a.f960a == am.c.unbind) {
                        a.a(am.c.binding, 0, 0, (String) null, (String) null);
                        XMPushService.this.f900a.a(a);
                        eq.a(XMPushService.this, a);
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m14a("trying duplicate bind, ingore! " + a.f960a);
                    }
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("Meet error when trying to bind. " + e);
                XMPushService.this.a(10, e);
            } catch (Throwable unused) {
            }
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind the client. " + this.f924a.g;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class c extends j {
        private final am.b a;

        public c(am.b bVar) {
            super(12);
            this.a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            this.a.a(am.c.unbind, 1, 21, (String) null, (String) null);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind time out. chid=" + this.a.g;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return TextUtils.equals(((c) obj).a.g, this.a.g);
            }
            return false;
        }

        public int hashCode() {
            return this.a.g.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class p extends j {

        /* renamed from: a  reason: collision with other field name */
        am.b f931a;

        public p(am.b bVar) {
            super(4);
            this.f931a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            try {
                this.f931a.a(am.c.unbind, 1, 16, (String) null, (String) null);
                XMPushService.this.f900a.a(this.f931a.g, this.f931a.f965b);
                XMPushService xMPushService = XMPushService.this;
                xMPushService.a(new b(this.f931a), 300L);
            } catch (fj e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                XMPushService.this.a(10, e);
            }
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "rebind the client. " + this.f931a.g;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class s extends j {

        /* renamed from: a  reason: collision with other field name */
        am.b f932a;

        /* renamed from: a  reason: collision with other field name */
        String f933a;
        int b;

        /* renamed from: b  reason: collision with other field name */
        String f934b;

        public s(am.b bVar, int i, String str, String str2) {
            super(9);
            this.f932a = bVar;
            this.b = i;
            this.f933a = str;
            this.f934b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            if (this.f932a.f960a != am.c.unbind && XMPushService.this.f900a != null) {
                try {
                    XMPushService.this.f900a.a(this.f932a.g, this.f932a.f965b);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
            this.f932a.a(am.c.unbind, this.b, 0, this.f934b, this.f933a);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "unbind the channel. " + this.f932a.g;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class e extends j {
        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "do reconnect..";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public e() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            if (XMPushService.this.m630a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                    return;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("should not connect. quit the job.");
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class g extends j {

        /* renamed from: a  reason: collision with other field name */
        public Exception f926a;
        public int b;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "disconnect the connection.";
        }

        g(int i, Exception exc) {
            super(2);
            this.b = i;
            this.f926a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            XMPushService.this.a(this.b, this.f926a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class q extends j {
        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "reset the connection.";
        }

        q() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            XMPushService.this.a(11, (Exception) null);
            if (XMPushService.this.m630a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class o extends j {

        /* renamed from: a  reason: collision with other field name */
        boolean f930a;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "send ping..";
        }

        public o(boolean z) {
            super(4);
            this.f930a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo345a() {
            if (XMPushService.this.m635c()) {
                try {
                    if (!this.f930a) {
                        eq.a();
                    }
                    XMPushService.this.f900a.b(this.f930a);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) {
        try {
            com.xiaomi.push.ah.a();
            for (int i2 = 100; i2 > 0; i2--) {
                if (com.xiaomi.push.av.b(context)) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("network connectivity ok.");
                    return true;
                }
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception unused2) {
            return true;
        }
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m635c() {
        fb fbVar = this.f900a;
        return fbVar != null && fbVar.m385c();
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m636d() {
        fb fbVar = this.f900a;
        return fbVar != null && fbVar.m384b();
    }

    /* renamed from: a  reason: collision with other method in class */
    public fb m627a() {
        return this.f900a;
    }

    public void a(int i2) {
        this.f911a.a(i2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m631a(int i2) {
        return this.f911a.m699a(i2);
    }

    public void b(j jVar) {
        this.f911a.a(jVar.a, jVar);
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar) {
        com.xiaomi.channel.commonutils.logger.b.c("begin to connect...");
        ep.a().a(fbVar);
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, int i2, Exception exc) {
        ep.a().a(fbVar, i2, exc);
        if (m625i()) {
            return;
        }
        a(false);
    }

    @Override // com.xiaomi.push.fe
    public void b(fb fbVar) {
        ep.a().b(fbVar);
        c(true);
        this.f909a.m670a();
        if (!ea.m339a() && !m625i()) {
            com.xiaomi.channel.commonutils.logger.b.m14a("reconnection successful, reactivate alarm.");
            ea.a(true);
        }
        Iterator<am.b> it = am.a().m659a().iterator();
        while (it.hasNext()) {
            a(new b(it.next()));
        }
        if (this.f916a || !com.xiaomi.push.j.m591a(getApplicationContext())) {
            return;
        }
        com.xiaomi.push.af.a(getApplicationContext()).a(new Runnable() { // from class: com.xiaomi.push.service.XMPushService.6
            @Override // java.lang.Runnable
            public void run() {
                XMPushService.this.f916a = true;
                try {
                    com.xiaomi.channel.commonutils.logger.b.m14a("try to trigger the wifi digest broadcast.");
                    Object systemService = XMPushService.this.getApplicationContext().getSystemService("MiuiWifiService");
                    if (systemService != null) {
                        com.xiaomi.push.ax.b(systemService, "sendCurrentWifiDigestInfo", new Object[0]);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, Exception exc) {
        ep.a().a(fbVar, exc);
        c(false);
        if (m625i()) {
            return;
        }
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class f extends BroadcastReceiver {
        f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.push.av.m116a();
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class t extends BroadcastReceiver {
        t() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!XMPushService.this.f916a) {
                XMPushService.this.f916a = true;
            }
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class k extends BroadcastReceiver {
        k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.channel.commonutils.logger.b.m14a("[HB] hold short heartbeat, " + com.xiaomi.push.j.a(intent));
            if (intent == null || intent.getExtras() == null) {
                return;
            }
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class r extends BroadcastReceiver {
        r() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* renamed from: i  reason: collision with other method in class */
    private boolean m625i() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && j() && !com.xiaomi.push.i.m585b((Context) this) && !com.xiaomi.push.i.m582a(getApplicationContext());
    }

    private boolean j() {
        int intValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i2 = this.a;
        int i3 = this.f917b;
        if (i2 > i3) {
            if (intValue >= i2 || intValue < i3) {
                return true;
            }
        } else if (i2 < i3 && intValue >= i2 && intValue < i3) {
            return true;
        }
        return false;
    }

    private boolean k() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return ah.a(this).a(gl.ForegroundServiceSwitch.a(), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b  reason: collision with other method in class */
    public void m633b() {
        com.xiaomi.push.service.m.a(getApplicationContext()).m696d();
        Iterator it = new ArrayList(this.f914a).iterator();
        while (it.hasNext()) {
            ((n) it.next()).mo423a();
        }
    }

    public void a(n nVar) {
        synchronized (this.f914a) {
            this.f914a.add(nVar);
        }
    }

    private void i() {
        synchronized (this.f914a) {
            this.f914a.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with other field name */
        private final Object f923a;

        private a() {
            this.f923a = new Object();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            long currentTimeMillis = System.currentTimeMillis();
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] heartbeat alarm has been triggered.");
            if (an.r.equals(intent.getAction())) {
                if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
                    com.xiaomi.channel.commonutils.logger.b.c("[Alarm] Ping XMChannelService on timer");
                    try {
                        Intent intent2 = new Intent(context, XMPushService.class);
                        intent2.putExtra("time_stamp", System.currentTimeMillis());
                        intent2.setAction("com.xiaomi.push.timer");
                        ServiceClient.getInstance(context).startServiceSafely(intent2);
                        a(3000L);
                        com.xiaomi.channel.commonutils.logger.b.m14a("[Alarm] heartbeat alarm finish in " + (System.currentTimeMillis() - currentTimeMillis));
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("[Alarm] cancel the old ping timer");
            ea.a();
        }

        private void a(long j) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.wait in the UI thread!");
                return;
            }
            synchronized (this.f923a) {
                try {
                    this.f923a.wait(j);
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("[Alarm] interrupt from waiting state. " + e);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.notifyAll in the UI thread!");
                return;
            }
            synchronized (this.f923a) {
                try {
                    this.f923a.notifyAll();
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("[Alarm] notify lock. " + e);
                }
            }
        }
    }

    /* renamed from: e  reason: collision with other method in class */
    public static boolean m621e() {
        return b;
    }
}