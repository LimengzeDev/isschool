package cn.jiguang.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import cn.jiguang.android.BuildConfig;
import cn.jiguang.android.IDataShare;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.bk.f;
import cn.jiguang.bx.c;
import cn.jiguang.bx.e;
import cn.jiguang.cd.h;
import cn.jiguang.cd.i;
import cn.jiguang.cn.d;
import cn.jiguang.f.b;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreInternalHelper;
import cn.jpush.android.service.DataShare;
import cn.jpush.android.service.JCommonService;
import cn.jpush.android.service.PushReceiver;
import com.amap.api.services.core.AMapException;
import java.util.Date;

public class a {
    public static String a = ".permission.JPUSH_MESSAGE";
    public static String b = "4.6.1";
    public static int c = 461;
    public static String d = "";
    public static Boolean e = null;
    public static Integer f = null;
    public static boolean g = false;
    public static boolean j;
    public static final Date h = b.c();
    public static final String i = d.b(new byte[]{85, 118, 97, 33, 60, 84, 32, 0, 98, 46, 73, 85, 85, 116, 18, 44});
    private static ServiceConnection k = new ServiceConnection() { // from class: cn.jiguang.a.a.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            cn.jiguang.bq.d.c("JCoreGobal", "action - onServiceConnected, ComponentName:" + componentName);
            try {
                cn.jiguang.bt.b.c(new cn.jiguang.cm.b("onServiceConnected-" + componentName) { // from class: cn.jiguang.a.a.1.1
                    @Override // cn.jiguang.cm.b
                    public void a() {
                        try {
                            cn.jiguang.bq.d.f("JCoreGobal", "Remote Service bind success.");
                            DataShare.init(IDataShare.Stub.asInterface(iBinder), cn.jiguang.bk.d.a(JConstants.getAppContext(null)));
                            a.c();
                        } catch (Throwable th) {
                            cn.jiguang.bq.d.l("JCoreGobal", "onServiceConnected run e:" + th);
                        }
                    }
                }, new int[0]);
            } catch (Throwable th) {
                cn.jiguang.bq.d.l("JCoreGobal", "onServiceConnected e:" + th);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            cn.jiguang.bq.d.c("JCoreGobal", "action - onServiceDisconnected, ComponentName:" + componentName);
            a.j = false;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.a.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class C0005a extends cn.jiguang.cm.b {
        Context a;
        boolean b;
        String c;
        Bundle d;

        C0005a(Context context, boolean z, String str, Bundle bundle) {
            this.a = context;
            this.b = z;
            this.c = str;
            this.d = bundle;
            this.h = "JCoreGlobal";
        }

        private void a(Bundle bundle) {
            if (bundle == null || !bundle.containsKey("is_auth")) {
                return;
            }
            boolean z = bundle.getBoolean("is_auth", true);
            boolean z2 = bundle.getBoolean("had_auth", true);
            cn.jiguang.bq.d.c("JCoreGobal", "setAuthFormBundle：auth=" + z + " hadAuth=" + z2);
            cn.jiguang.cn.a.a(z, z2);
        }

        private Bundle b(Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("is_auth", cn.jiguang.cn.a.a());
            bundle.putBoolean("had_auth", cn.jiguang.cn.a.b());
            cn.jiguang.bq.d.c("JCoreGobal", "setAuthFormBundle addAuthToBundle hadAuth=" + cn.jiguang.cn.a.b() + " auth=" + cn.jiguang.cn.a.a());
            return bundle;
        }

        @Override // cn.jiguang.cm.b
        public void a() {
            Context context;
            String str;
            Bundle bundle;
            String str2;
            try {
                cn.jiguang.bq.d.c("JCoreGobal", "action：" + this.c);
                cn.jiguang.bq.d.c("JCoreGobal", "inService：" + this.b);
                a(this.d);
                cn.jiguang.bq.d.c("JCoreGobal", "isAuth：" + cn.jiguang.cn.a.a());
                if (!cn.jiguang.cn.a.a()) {
                    cn.jiguang.bq.d.l("JCoreGobal", "user don't auth, so return init");
                } else if (!this.b) {
                    if (a.a(this.a)) {
                        this.d = b(this.d);
                        cn.jiguang.bk.d.a().a(this.a, this.c, this.d);
                    }
                } else {
                    if (this.c.equals("a5")) {
                        cn.jiguang.bx.b.a().a(this.a, AMapException.CODE_AMAP_ID_NOT_EXIST, 1, "");
                        cn.jiguang.g.b.a(this.a, cn.jiguang.g.a.y().a((cn.jiguang.g.a<Boolean>) true));
                        String string = this.d.getString(com.alipay.sdk.sys.a.f);
                        if (TextUtils.isEmpty(string)) {
                            cn.jiguang.bx.b.a().a(this.a, 0, 10003, cn.jiguang.cc.d.a(10003));
                            return;
                        }
                        String b = cn.jiguang.bk.a.b(this.a);
                        if (!TextUtils.isEmpty(b) && !b.equals(string)) {
                            cn.jiguang.bx.b.a().a(this.a, 0, 10002, cn.jiguang.cc.d.a(10002));
                            return;
                        }
                        cn.jiguang.f.a.g(this.a);
                        JConstants.APP_KEY = string;
                        if (c.a(this.a)) {
                            str2 = "tcp_a24";
                        } else {
                            String b2 = cn.jiguang.d.a.b(this.a);
                            if (!TextUtils.isEmpty(b2)) {
                                cn.jiguang.bx.b.a().a(this.a, AMapException.CODE_AMAP_ID_NOT_EXIST, 0, b2);
                            }
                            str2 = "tcp_a1";
                        }
                        this.c = str2;
                    } else if (this.c.equals("tcp_a23")) {
                        cn.jiguang.bx.b.a().a(this.a, 2000, 0, "success");
                    } else if (this.c.equals("a6")) {
                        f.a(this.a);
                    } else if (TextUtils.equals(this.c, "a8")) {
                        Bundle bundle2 = this.d;
                        if (bundle2 != null) {
                            cn.jiguang.cn.a.d(this.a, bundle2.getBoolean("enable_auto_wakeup"));
                        }
                    } else if (TextUtils.equals(this.c, "a11")) {
                        Bundle bundle3 = this.d;
                        if (bundle3 != null) {
                            cn.jiguang.cn.a.f(this.a, bundle3.getBoolean("enable_ci_priority"));
                            context = this.a;
                            str = "action_ci_priority";
                            bundle = this.d;
                            e.a(context, str, bundle);
                        }
                    } else if (TextUtils.equals(this.c, "a9")) {
                        Bundle bundle4 = this.d;
                        if (bundle4 != null) {
                            cn.jiguang.cn.a.e(this.a, bundle4.getBoolean("enable_dy"));
                        }
                    } else {
                        if (this.c.equals("a7")) {
                            context = this.a;
                            str = "SYNC_COLLECT_CONFIG";
                            bundle = this.d;
                        } else if (this.c.equals("a10")) {
                            context = this.a;
                            str = "GET_ANDROID_ID";
                            bundle = this.d;
                        }
                        e.a(context, str, bundle);
                    }
                    int b3 = a.b(this.a);
                    if (b3 == 0) {
                        cn.jiguang.bk.d.a().b(this.a, this.c, this.d);
                    } else if (b3 > 0) {
                        cn.jiguang.bx.b.a().a(this.a, AMapException.CODE_AMAP_SERVICE_MAINTENANCE, b3, cn.jiguang.cc.d.a(b3));
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.bq.d.l("JCoreGobal", "do action error: action" + this.c + " bundle=" + this.d);
                StringBuilder sb = new StringBuilder();
                sb.append("do action error:");
                sb.append(th.getMessage());
                cn.jiguang.bq.d.l("JCoreGobal", sb.toString());
            }
        }
    }

    public static void a(Context context, String str, Bundle bundle) {
        try {
            String c2 = cn.jiguang.bk.d.c(context);
            cn.jiguang.bq.d.c("JCoreGobal", "serviceName is " + c2);
            if ((cn.jiguang.bk.c.a().d() || cn.jiguang.bk.c.a().c() || cn.jiguang.bk.c.a().e()) && TextUtils.isEmpty(c2)) {
                cn.jiguang.bq.d.n("JCoreGobal", "AndroidManifest.xml missing required service:" + JCommonService.class.getCanonicalName() + ",please custom one service and extends JCommonService. Otherwise no service");
                return;
            }
            String a2 = cn.jiguang.f.a.a(context);
            cn.jiguang.bq.d.c("JCoreGobal", "curProcessName is " + a2);
            if (!TextUtils.isEmpty(c2)) {
                String a3 = cn.jiguang.bk.d.a(context);
                cn.jiguang.bq.d.c("JCoreGobal", "curProcessName is " + a2 + ", remoteProcessName is " + a3);
                if (!TextUtils.isEmpty(c2) && context.getPackageName().equals(a2)) {
                    cn.jiguang.cm.d.a("SDK_INIT", new C0005a(context, false, str, bundle));
                    return;
                } else if (TextUtils.isEmpty(a2) || !a2.equals(a3)) {
                    return;
                }
            } else if (!context.getPackageName().equals(a2)) {
                return;
            }
            b(context, str, bundle);
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JCoreGobal", "sendToServiceAction failed, " + th.getMessage());
        }
    }

    public static void a(Context context, boolean z, long j2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", z);
            bundle.putLong("delay_time", j2);
            a(context, "tcp_a2", bundle);
        } catch (Throwable th) {
            cn.jiguang.bq.d.j("JCoreGobal", "sendHeartBeat error:" + th);
        }
    }

    public static boolean a() {
        try {
            Class.forName("cn.jiguang.dy.b");
        } catch (Throwable unused) {
        }
        return true;
    }

    public static synchronized boolean a(Context context) {
        synchronized (a.class) {
            Boolean bool = e;
            if (bool != null) {
                return bool.booleanValue();
            } else if (context == null) {
                cn.jiguang.bq.d.m("JCoreGobal", "init failed,context is null");
                return false;
            } else {
                d(context);
                JConstants.mApplicationContext = context.getApplicationContext();
                cn.jiguang.bq.d.h("JCoreGobal", "main process init - jcore, SdkVersion:" + b + ", build id:" + BuildConfig.Build_ID + " build type:release");
                Context applicationContext = context.getApplicationContext();
                cn.jiguang.bk.c.a();
                String c2 = cn.jiguang.bk.d.c(applicationContext);
                if ((cn.jiguang.bk.c.a().d() || cn.jiguang.bk.c.a().c() || cn.jiguang.bk.c.a().e()) && TextUtils.isEmpty(c2)) {
                    e = false;
                    cn.jiguang.bq.d.n("JCoreGobal", "AndroidManifest.xml missing required service:" + JCommonService.class.getCanonicalName() + ",please custom one service and extends JCommonService. Otherwise no service");
                    return false;
                }
                try {
                    cn.jiguang.b.a.a().b();
                } catch (Throwable unused) {
                }
                i.a(applicationContext);
                e(applicationContext);
                g(applicationContext);
                cn.jiguang.bm.e.b(applicationContext);
                Boolean bool2 = true;
                e = bool2;
                return bool2.booleanValue();
            }
        }
    }

    public static synchronized int b(Context context) {
        synchronized (a.class) {
            Integer num = f;
            if (num != null) {
                return num.intValue();
            } else if (context == null) {
                cn.jiguang.bq.d.m("JCoreGobal", "init failed, context is null");
                return 1000;
            } else {
                d(context);
                if (cn.jiguang.f.a.b(context)) {
                    c();
                }
                cn.jiguang.bq.d.h("JCoreGobal", "service process init - jcore, SdkVersion:" + b + ", build id:" + BuildConfig.Build_ID + " build type:release");
                JConstants.mApplicationContext = context.getApplicationContext();
                Context applicationContext = context.getApplicationContext();
                int e2 = cn.jiguang.bk.a.e(applicationContext);
                if (e2 != 0) {
                    return e2;
                }
                int f2 = cn.jiguang.bk.a.f(applicationContext);
                if (f2 != 0) {
                    f = -1;
                    return f2;
                }
                if (a()) {
                    JCoreInternalHelper.getInstance().onEvent(applicationContext, JConstants.SDK_TYPE, 65, true, "", null, 1);
                }
                cn.jiguang.bk.c.a();
                try {
                    JConstants.isCallInit.set(true);
                } catch (Throwable unused) {
                }
                f(applicationContext);
                f = 0;
                i.a(applicationContext);
                h.a().b(applicationContext);
                cn.jiguang.b.a.a().e(applicationContext);
                e.a(applicationContext, "service_create", null);
                if (Build.VERSION.SDK_INT >= 21) {
                    cn.jiguang.by.a.a().a(applicationContext);
                }
                if (!((Boolean) cn.jiguang.g.b.a(applicationContext, cn.jiguang.g.a.T())).booleanValue()) {
                    cn.jiguang.bq.a.a(applicationContext);
                }
                cn.jiguang.ck.a.a().a(applicationContext);
                cn.jiguang.cn.a.a(applicationContext);
                return f.intValue();
            }
        }
    }

    public static void b(Context context, String str, Bundle bundle) {
        cn.jiguang.cm.d.a("SDK_SERVICE_INIT", new C0005a(context, true, str, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        j = true;
        cn.jiguang.d.a.a().sendCurrentState();
        cn.jiguang.bt.c.a().a(JConstants.getAppContext(null));
        if (JConstants.mApplicationContext != null) {
            JCoreManager.init(JConstants.mApplicationContext);
        }
    }

    public static void c(Context context) {
        try {
            cn.jiguang.bq.d.f("JCoreGobal", "unRegisterCommonService start");
            context.unbindService(k);
            String c2 = cn.jiguang.bk.d.c(context);
            if (TextUtils.isEmpty(c2)) {
                cn.jiguang.bq.d.f("JCoreGobal", "not found commonServiceClass（JCommonService）");
                return;
            }
            Intent intent = new Intent(JConstants.USER_SERVICE_ACTION);
            intent.setClassName(context, c2);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
            cn.jiguang.bq.d.f("JCoreGobal", "unRegisterCommonService end");
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JCoreGobal", "unregister service failed, " + th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007c A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:5:0x000b, B:8:0x0025, B:10:0x003b, B:11:0x0056, B:14:0x006c, B:16:0x007c, B:18:0x0092, B:19:0x00ab, B:12:0x005a, B:13:0x0060), top: B:22:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(Context context) {
        cn.jiguang.cm.b bVar;
        if (context == null) {
            return;
        }
        cn.jiguang.bq.d.c("JCoreGobal", "setInternalDebug");
        try {
            if (((Integer) cn.jiguang.g.b.a(context, cn.jiguang.g.a.ag())).intValue() != 1) {
                cn.jiguang.bq.d.c("JCoreGobal", "setInternalDebug close and delete log file");
                bVar = new cn.jiguang.cm.b() { // from class: cn.jiguang.a.a.3
                    @Override // cn.jiguang.cm.b
                    public void a() {
                        cn.jiguang.bq.c.a();
                    }
                };
            } else if (System.currentTimeMillis() <= ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.ai())).longValue()) {
                cn.jiguang.bq.d.c("JCoreGobal", "setInternalDebug open");
                g = true;
                if (((Integer) cn.jiguang.g.b.a(context, cn.jiguang.g.a.ah())).intValue() != 1) {
                    if (System.currentTimeMillis() <= ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.ai())).longValue()) {
                        cn.jiguang.bq.d.c("JCoreGobal", "setInternalDebug open");
                        JConstants.CMD_TO_PRINT_ALL_LOG = true;
                        return;
                    }
                    cn.jiguang.g.b.a(context, cn.jiguang.g.a.ah().a((cn.jiguang.g.a<Integer>) 0));
                    JConstants.CMD_TO_PRINT_ALL_LOG = false;
                    cn.jiguang.bq.d.c("JCoreGobal", "setInternalDebug is expire!");
                    return;
                }
                return;
            } else {
                cn.jiguang.g.b.a(context, cn.jiguang.g.a.ag().a((cn.jiguang.g.a<Integer>) 0));
                cn.jiguang.bq.d.c("JCoreGobal", "setInternalDebug is expire!");
                bVar = new cn.jiguang.cm.b() { // from class: cn.jiguang.a.a.2
                    @Override // cn.jiguang.cm.b
                    public void a() {
                        cn.jiguang.bq.c.a();
                    }
                };
            }
            cn.jiguang.cm.d.a("FUTURE_TASK", bVar);
            if (((Integer) cn.jiguang.g.b.a(context, cn.jiguang.g.a.ah())).intValue() != 1) {
            }
        } catch (Throwable unused) {
        }
    }

    private static void e(Context context) {
        String c2 = cn.jiguang.bk.d.c(context);
        if (TextUtils.isEmpty(c2)) {
            cn.jiguang.bq.d.f("JCoreGobal", "not found commonServiceClass（JCommonService）");
            return;
        }
        try {
            context.startService(new Intent(context.getApplicationContext(), Class.forName(c2)));
            cn.jiguang.bq.d.c("JCoreGobal", "start common service");
        } catch (Throwable unused) {
        }
    }

    private static void f(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            PushReceiver pushReceiver = new PushReceiver();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            if (Build.VERSION.SDK_INT < 28) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            String str = context.getPackageName() + a;
            cn.jiguang.cn.e.a(context, pushReceiver, intentFilter, str, null);
            if (cn.jiguang.cn.a.b(context)) {
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter2.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter2.addDataScheme("package");
                cn.jiguang.cn.e.a(context, pushReceiver, intentFilter2, str, null);
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.l("JCoreGobal", "registerPushReceiver fail:" + th);
        }
    }

    private static void g(Context context) {
        String str;
        String c2 = cn.jiguang.bk.d.c(context);
        if (TextUtils.isEmpty(c2)) {
            cn.jiguang.bq.d.f("JCoreGobal", "not found commonServiceClass（JCommonService）");
        } else if (DataShare.isBinding()) {
            cn.jiguang.bq.d.c("JCoreGobal", "is binding service");
        } else {
            try {
                Intent intent = new Intent();
                intent.setClass(context, Class.forName(c2));
                if (context.bindService(intent, k, 1)) {
                    cn.jiguang.bq.d.a("JCoreGobal", "Remote Service on binding...");
                    DataShare.setBinding();
                } else {
                    cn.jiguang.bq.d.a("JCoreGobal", "Remote Service bind failed");
                }
            } catch (SecurityException unused) {
                str = "Remote Service bind failed caused by SecurityException!";
                cn.jiguang.bq.d.j("JCoreGobal", str);
            } catch (Throwable th) {
                str = "Remote Service bind failed :" + th;
                cn.jiguang.bq.d.j("JCoreGobal", str);
            }
        }
    }
}