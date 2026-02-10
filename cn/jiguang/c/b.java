package cn.jiguang.c;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.android.IDataShare;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.bk.f;
import cn.jiguang.bk.g;
import cn.jiguang.bq.d;
import cn.jiguang.bx.e;
import cn.jiguang.by.c;
import cn.jiguang.f.h;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreHelperAction;
import cn.jpush.android.service.DataShare;
import com.amap.api.services.district.DistrictSearchQuery;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

public class b extends JCoreHelperAction {
    public static List<Integer> a;
    private static final String[] c;
    private boolean d = false;
    public boolean b = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a implements Callable<Map<String, String>> {
        private Context b;
        private Integer c;

        public a(Context context, Integer num) {
            this.b = context;
            this.c = num;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Map<String, String> call() {
            return cn.jiguang.dy.b.c(this.b, this.c.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.c.b$b  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class C0017b extends cn.jiguang.cm.b {
        private Context b;
        private Intent c;
        private String d;

        public C0017b(Context context, Intent intent, String str) {
            this.b = context;
            this.d = str;
            this.c = intent;
            this.h = "JCoreHelper#PushReceiverAction";
        }

        @Override // cn.jiguang.cm.b
        public void a() {
            try {
                ActionManager.getInstance().handleMessage(this.b, this.d, this.c);
                b.this.a(this.b, this.c);
            } catch (Throwable th) {
                d.l("JCoreHelper", "[PushReceiverAction failed:]" + th.getMessage());
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(18);
        a.add(13);
        a.add(52);
        a.add(98);
        a.add(7);
        a.add(111);
        a.add(99);
        a.add(104);
        a.add(119);
        a.add(120);
        a.add(121);
        c = new String[]{"JDevice", "JWakeCmd", "JWake", "JCommon", "JArp", "JLocation"};
    }

    private static PackageInfo a(Context context, Object... objArr) {
        Object obj;
        if (context == null || objArr == null) {
            return null;
        }
        int i = 0;
        String str = "";
        if (objArr.length == 1) {
            if (objArr[0] instanceof String) {
                str = (String) objArr[0];
            } else if (objArr[0] instanceof Integer) {
                obj = objArr[0];
                i = ((Integer) obj).intValue();
            }
        } else if (objArr.length > 1 && (objArr[0] instanceof String) && (objArr[1] instanceof Integer)) {
            str = (String) objArr[0];
            obj = objArr[1];
            i = ((Integer) obj).intValue();
        }
        return !TextUtils.isEmpty(str) ? cn.jiguang.f.a.b(context, str, i) : cn.jiguang.f.a.a(context, i);
    }

    private static Bundle a(Context context, int i, Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            if (i == 4096) {
                if (bundle != null) {
                    a(context, cn.jiguang.bk.a.a(bundle, "arg1"));
                }
                return bundle2;
            } else if (i == 4098) {
                JCoreManager.init(context);
                return bundle2;
            } else {
                switch (i) {
                    case 36864:
                        a(bundle);
                        return null;
                    case 36865:
                        if (JCoreManager.isInternal()) {
                            JConstants.testAndroidQ();
                        }
                        return null;
                    default:
                        return null;
                }
            }
        } catch (Throwable th) {
            d.l("JCoreHelper", "si e:" + th);
            return null;
        }
    }

    private Boolean a(int i) {
        if (!a.contains(Integer.valueOf(i))) {
            if (f.a()) {
                return i == 82 ? true : null;
            } else if (g.a()) {
                return null;
            }
        }
        return false;
    }

    public static Object a(Context context) {
        try {
            Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 94, null, null, new Object[0]);
            if (onEvent instanceof Bundle) {
                return new JSONObject(((Bundle) onEvent).getString("de_inf"));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private Object a(Context context, String str, int i) {
        boolean b = cn.jiguang.bk.d.b(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isServiceProcess", b);
        d.c("JCoreHelper", "getDeviceInfoToService isServiceProcess：" + b);
        if (b) {
            Object a2 = e.a(context, "deviceinfo", null);
            d.c("JCoreHelper", "getDeviceInfoToService deviceInfoJson：" + a2);
            if (a2 instanceof JSONObject) {
                bundle.putString("de_inf", a2.toString());
            }
        } else {
            IDataShare dataShare = DataShare.getInstance(cn.jiguang.bk.d.a(context));
            if (dataShare != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("cmd_event_bundle_cmd", i);
                if (str != null) {
                    bundle2.putString("cmd_event_bundle_sdk_type", str);
                }
                bundle = dataShare.execute("INTERNAL_API", "cmd_event_bundle", bundle2);
            }
        }
        d.c("JCoreHelper", "getDeviceInfoToService deviceInfoBundle：" + bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, Intent intent) {
        Method declaredMethod;
        Boolean bool;
        boolean z;
        d.c("JCoreHelper", "[handleReceiverIntent]:" + intent.getAction());
        e.a(context, "get_receiver", intent);
        String action = intent.getAction();
        if (action == null) {
            d.i("JCoreHelper", "onReceive empty action");
        } else if (action.equals("android.intent.action.USER_PRESENT")) {
            d.f("JCoreHelper", "onReceiveandroid.intent.action.USER_PRESENT");
            cn.jiguang.a.a.a(context, true, 0L);
            a(context, JConstants.SDK_TYPE, "user_present", (Bundle) null);
        } else if (action.equals("android.intent.action.SCREEN_ON")) {
            cn.jiguang.a.a.a(context, false, 0L);
        } else if (action.equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE")) {
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo == null) {
                d.i("JCoreHelper", "Not found networkInfo");
                return;
            }
            d.c("JCoreHelper", "Connection state changed to - " + networkInfo.toString());
            if (2 == networkInfo.getType() || 3 == networkInfo.getType()) {
                d.c("JCoreHelper", "MMS or SUPL network state change, to do nothing!");
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            if (booleanExtra) {
                d.c("JCoreHelper", "No any network is connected");
                extras.putBoolean("connected", false);
            } else {
                try {
                    if (NetworkInfo.State.CONNECTED == networkInfo.getState()) {
                        d.c("JCoreHelper", "Network is connected.");
                        extras.putBoolean("connected", true);
                    } else if (NetworkInfo.State.DISCONNECTED == networkInfo.getState()) {
                        d.c("JCoreHelper", "Network is disconnected.");
                        extras.putBoolean("connected", false);
                    } else {
                        d.c("JCoreHelper", "other network state - " + networkInfo.getState() + ". Do nothing.");
                    }
                } catch (Throwable unused) {
                    extras.putBoolean("connected", cn.jiguang.f.a.e(context));
                }
            }
            cn.jiguang.a.a.a(context, "tcp_a15", extras);
        } else if (!action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED") && !action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
            if (action.equals("noti_open_proxy") && intent.getBooleanExtra("debug_notification", false)) {
                String stringExtra = intent.getStringExtra("toastText");
                if (TextUtils.isEmpty(stringExtra)) {
                    return;
                }
                Toast makeText = Toast.makeText(context, stringExtra, 0);
                try {
                    View view = makeText.getView();
                    if (view instanceof LinearLayout) {
                        View childAt = ((LinearLayout) view).getChildAt(0);
                        if (childAt instanceof TextView) {
                            TextView textView = (TextView) childAt;
                            if (!cn.jiguang.f.g.a(stringExtra)) {
                                textView.setText(stringExtra);
                            }
                            textView.setTextSize(13.0f);
                        }
                    }
                } catch (Exception unused2) {
                }
                makeText.show();
            }
        } else {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                try {
                    Class<?> cls = Class.forName("android.os.PowerManager");
                    if (cls != null) {
                        if (action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED")) {
                            Method declaredMethod2 = cls.getDeclaredMethod("isDeviceIdleMode", new Class[0]);
                            if (declaredMethod2 != null) {
                                bool = (Boolean) declaredMethod2.invoke(powerManager, new Object[0]);
                                z = bool.booleanValue();
                            }
                            z = true;
                        } else {
                            if (action.equals("android.os.action.POWER_SAVE_MODE_CHANGED") && (declaredMethod = cls.getDeclaredMethod("isPowerSaveMode", new Class[0])) != null) {
                                bool = (Boolean) declaredMethod.invoke(powerManager, new Object[0]);
                                z = bool.booleanValue();
                            }
                            z = true;
                        }
                        if (z) {
                            return;
                        }
                        d.c("JCoreHelper", "doze or powersave mode exit.");
                        cn.jiguang.a.a.a(context, true, 0L);
                    }
                } catch (Throwable th) {
                    d.l("JCoreHelper", "handle DEVICE_IDLE_MODE_CHANGED or POWER_SAVE_MODE_CHANGED fail:" + th);
                }
            }
        }
    }

    private static void a(Context context, Bundle bundle) {
        if (bundle != null && !bundle.isEmpty()) {
            try {
                d.c("JCoreHelper", "setSDKConfigs");
                int i = 86400;
                try {
                    int i2 = bundle.getInt("heartbeat_interval", JConstants.DEFAULT_HEARTBEAT_INTERVAL);
                    if (i2 < 30) {
                        i2 = 30;
                    } else if (i2 > 86400) {
                        i2 = 86400;
                    }
                    JConstants.DEFAULT_HEARTBEAT_INTERVAL = i2;
                    d.c("JCoreHelper", "set heartbeat interval=" + i2);
                } catch (Throwable unused) {
                }
                try {
                    int i3 = bundle.getInt("alarm_delay", JConstants.DEFAULT_ALARM_DELAY);
                    if (i3 <= 86400) {
                        i = i3;
                    }
                    if (i < JConstants.DEFAULT_HEARTBEAT_INTERVAL + 5) {
                        i = JConstants.DEFAULT_HEARTBEAT_INTERVAL + 5;
                    }
                    JConstants.DEFAULT_ALARM_DELAY = i;
                    d.c("JCoreHelper", "set alarm delay=" + i);
                } catch (Throwable unused2) {
                }
                byte b = (byte) bundle.getInt("tcp_algorithm", -1);
                if (b >= 0) {
                    JConstants.tcpAlgorithm = b;
                    d.c("JCoreHelper", "set tcp algorithm=" + ((int) b));
                }
                if (bundle.containsKey("tcp_report")) {
                    cn.jiguang.bs.f.d = bundle.getBoolean("tcp_report");
                }
                if (bundle.containsKey("plugin_report_switch")) {
                    context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putBoolean("plugin_report_switch", bundle.getBoolean("plugin_report_switch")).apply();
                }
                if (bundle.containsKey("plugin_multi_switch")) {
                    context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putBoolean("plugin_multi_switch", bundle.getBoolean("plugin_multi_switch")).apply();
                }
                int i4 = bundle.getInt("ipv_config", -1);
                c.a(i4);
                if (i4 != 2 && i4 != 3) {
                    if (i4 == 0 || i4 == 1) {
                        cn.jiguang.bs.f.i = true;
                        return;
                    }
                    return;
                }
                cn.jiguang.bs.f.i = false;
            } catch (Throwable unused3) {
            }
        }
    }

    public static void a(Context context, String str) {
        cn.jiguang.bk.a.a(context, str);
    }

    public static void a(Context context, String str, int i, int i2, int i3) {
        Bundle bundle = new Bundle();
        bundle.putString(com.alipay.sdk.cons.c.e, str);
        bundle.putInt("custom", i);
        bundle.putInt("dynamic", i2);
        bundle.putInt("sdk_v", i3);
        e.a(context, "set_sdktype_info", bundle);
    }

    public static void a(Context context, String str, Bundle bundle) {
        cn.jiguang.a.a.a(context, str, bundle);
    }

    private static void a(Context context, String str, Bundle bundle, String str2) {
        if (bundle != null) {
            bundle.putString("sdk_type", str);
            cn.jiguang.a.a.a(context, str2, bundle);
        }
    }

    public static void a(Context context, String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        d.d("JCoreHelper", "runActionWithService action:" + str2);
        bundle.putString("sdk_type", str);
        bundle.putString("internal_action", str2);
        cn.jiguang.a.a.a(context, "a3", bundle);
    }

    public static void a(Context context, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_auth", z);
            a(context, "set_auth", bundle);
        } catch (Throwable th) {
            d.j("JCoreHelper", "sendSaveAuth error:" + th);
        }
    }

    public static void a(Bundle bundle) {
    }

    private static void a(String str, String str2, boolean z, int i, String str3, Throwable th) {
        cn.jiguang.bq.b.a(str, str2, z, i, str3, th);
    }

    private Object b(Context context, String str, int i) {
        boolean b = cn.jiguang.bk.d.b(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isServiceProcess", b);
        d.c("JCoreHelper", "getLocInfoToService isServiceProcess：" + b);
        if (b) {
            Object a2 = e.a(context, "get_loc_info", null);
            if (a2 instanceof Bundle) {
                bundle = (Bundle) a2;
                bundle.putBoolean("isServiceProcess", true);
            }
        } else {
            IDataShare dataShare = DataShare.getInstance(cn.jiguang.bk.d.a(context));
            if (dataShare != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("cmd_event_bundle_cmd", i);
                if (str != null) {
                    bundle2.putString("cmd_event_bundle_sdk_type", str);
                }
                bundle = dataShare.execute("INTERNAL_API", "cmd_event_bundle", bundle2);
            }
        }
        d.c("JCoreHelper", "getLocInfoToService locInfoBundle：" + bundle);
        return bundle;
    }

    private static void b(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("sdk_type", str);
        cn.jiguang.a.a.a(context, "tcp_a8", bundle);
    }

    public static Pair<String, Long> c(Context context) {
        return cn.jiguang.bk.a.d(context);
    }

    private static void c(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("sdk_type", str);
        cn.jiguang.a.a.a(context, "tcp_a9", bundle);
    }

    private static void c(Context context, String str, Bundle bundle) {
        if (bundle != null) {
            try {
                boolean z = bundle.getBoolean("sdk_banned");
                d.c("JCoreHelper", "[handleSdkBannedStatusChanged] sdk banned: " + z);
                if (z) {
                    b(context, str);
                    cn.jiguang.cb.b.a().b(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_CASCADE_LIGHT);
                } else {
                    c(context, str);
                }
            } catch (Throwable th) {
                d.i("JCoreHelper", "network change handler error, " + th.getMessage());
            }
        }
    }

    private static void d(Context context, String str, Bundle bundle) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (bundle != null) {
            try {
                d.c("JCoreHelper", "[handleConnectionChanged] connected: " + bundle.getBoolean("connected"));
            } catch (Throwable th) {
                d.i("JCoreHelper", "network change handler error, " + th.getMessage());
                return;
            }
        }
        h.a();
        Intent intent = new Intent();
        intent.setAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            intent.putExtra("networkInfo", activeNetworkInfo);
            d.c("JCoreHelper", "networkInfo, available: " + activeNetworkInfo.isAvailable() + ", type: " + activeNetworkInfo.getType());
        }
        ActionManager.getInstance().handleMessage(context, str, intent);
        e.a(context, "action_net_changed", bundle);
        cn.jiguang.a.a.a(context, "tcp_a15", bundle);
    }

    public void a(Context context, boolean z, int i) {
        d.c("JCoreHelper", "changeForegroudStat:" + z + ", userActiveType:" + i);
        this.b = z;
        cn.jiguang.bt.b.a = z;
        Bundle bundle = new Bundle();
        bundle.putBoolean("foreground", this.b);
        bundle.putInt("user_type", i);
        cn.jiguang.a.a.a(context, "a4", bundle);
        if (this.b) {
            cn.jiguang.bm.e.a(context, 3);
            return;
        }
        this.d = true;
        cn.jiguang.bm.e.a(context);
    }

    public void b(Context context, String str, Bundle bundle) {
        cn.jiguang.a.a.b(context, str, bundle);
    }

    public boolean b(Context context) {
        try {
            Bundle a2 = cn.jiguang.bk.e.a().a(context, "INTERNAL_API", "isTcpLoggedIn", null, cn.jiguang.bk.d.a(context));
            return (a2 == null || !a2.containsKey("state")) ? cn.jiguang.bx.h.a().d() : a2.getBoolean("state");
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Bundle directHandle(Context context, String str, String str2, Bundle bundle) {
        return cn.jiguang.bk.e.a().b(context, str, str2, bundle);
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Object onCommonMethod(Context context, String str, Object obj) {
        return e.a(context, str, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x02c7 A[Catch: all -> 0x0a28, TryCatch #4 {all -> 0x0a28, blocks: (B:3:0x0010, B:5:0x001a, B:11:0x004c, B:14:0x0057, B:16:0x005a, B:18:0x0060, B:20:0x006f, B:22:0x0072, B:24:0x0078, B:25:0x0085, B:27:0x0091, B:28:0x0096, B:30:0x00a5, B:31:0x00ae, B:39:0x00d4, B:41:0x00da, B:43:0x00df, B:45:0x00e2, B:47:0x00e8, B:49:0x00f7, B:51:0x00fa, B:53:0x0100, B:55:0x010f, B:56:0x0118, B:58:0x0122, B:59:0x012b, B:61:0x0135, B:63:0x0138, B:65:0x013c, B:67:0x0141, B:69:0x0148, B:71:0x0150, B:73:0x0155, B:75:0x015a, B:77:0x0163, B:80:0x0170, B:82:0x0173, B:84:0x0179, B:85:0x019f, B:87:0x01a8, B:90:0x01af, B:92:0x01b3, B:94:0x01b9, B:96:0x01c0, B:97:0x01d1, B:99:0x01d4, B:101:0x01d9, B:104:0x01e0, B:106:0x01e3, B:108:0x01e9, B:109:0x01f5, B:113:0x01fd, B:115:0x0201, B:117:0x0207, B:119:0x020d, B:120:0x0220, B:122:0x0225, B:123:0x022a, B:125:0x0231, B:127:0x0235, B:129:0x023b, B:131:0x0241, B:134:0x0254, B:136:0x0257, B:138:0x025d, B:140:0x0268, B:142:0x026b, B:144:0x0271, B:145:0x0275, B:147:0x027c, B:149:0x027f, B:151:0x0285, B:153:0x0290, B:155:0x0293, B:157:0x0299, B:158:0x029d, B:160:0x02a4, B:162:0x02a7, B:164:0x02ad, B:166:0x02c7, B:168:0x02d1, B:170:0x02d5, B:172:0x02db, B:174:0x02e2, B:176:0x02e9, B:177:0x030d, B:178:0x0316, B:180:0x0321, B:182:0x0325, B:184:0x032b, B:38:0x00cf, B:187:0x0335, B:188:0x0346, B:190:0x034b, B:193:0x0356, B:195:0x0359, B:197:0x035f, B:199:0x0365, B:210:0x03b7, B:211:0x03c9, B:212:0x03ce, B:213:0x03d2, B:200:0x0386, B:202:0x038a, B:204:0x0390, B:208:0x03b1, B:214:0x03d7, B:218:0x03e3, B:220:0x03e7, B:222:0x03ed, B:225:0x03f5, B:227:0x0408, B:229:0x040c, B:231:0x0412, B:233:0x0418, B:236:0x0420, B:238:0x043a, B:241:0x0443, B:243:0x0447, B:246:0x0463, B:248:0x0466, B:250:0x0475, B:252:0x0479, B:255:0x04bc, B:257:0x04bf, B:259:0x04c5, B:261:0x04cf, B:263:0x04d3, B:265:0x04d9, B:266:0x04dd, B:269:0x04e9, B:270:0x04ee, B:273:0x04f9, B:275:0x04fc, B:277:0x0502, B:278:0x0536, B:280:0x0541, B:282:0x0545, B:283:0x054e, B:285:0x0557, B:287:0x055b, B:288:0x0564, B:290:0x056c, B:291:0x0575, B:294:0x057d, B:296:0x0580, B:298:0x0586, B:299:0x0597, B:302:0x05a2, B:304:0x05a5, B:306:0x05ab, B:307:0x05bc, B:310:0x05c6, B:312:0x05c9, B:314:0x05cf, B:315:0x05dc, B:318:0x05e6, B:320:0x05e9, B:322:0x05ef, B:323:0x05fc, B:325:0x0603, B:327:0x0607, B:328:0x0638, B:330:0x0645, B:332:0x064c, B:334:0x0650, B:336:0x0656, B:338:0x0678, B:340:0x067e, B:341:0x0683, B:343:0x068c, B:345:0x0695, B:348:0x069c, B:350:0x06a0, B:352:0x06a6, B:354:0x06ac, B:355:0x06d9, B:358:0x06e0, B:360:0x06e3, B:362:0x06e9, B:365:0x06f4, B:367:0x06f8, B:369:0x06fe, B:371:0x0704, B:374:0x0717, B:376:0x071b, B:378:0x0721, B:380:0x0727, B:382:0x073e, B:384:0x0742, B:385:0x0747, B:387:0x0750, B:389:0x0753, B:391:0x0759, B:393:0x0768, B:395:0x076b, B:397:0x0771, B:399:0x077c, B:401:0x0780, B:403:0x0786, B:405:0x078d, B:407:0x0793, B:408:0x07e2, B:411:0x07e9, B:413:0x07ec, B:415:0x07f2, B:417:0x0802, B:419:0x0805, B:421:0x080b, B:425:0x081e, B:429:0x0826, B:431:0x082e, B:433:0x0842, B:435:0x0845, B:437:0x084b, B:438:0x085f, B:453:0x088f, B:455:0x0892, B:457:0x0898, B:442:0x086b, B:444:0x086f, B:446:0x0875, B:448:0x0879, B:450:0x087f, B:458:0x08ab, B:461:0x08b4, B:463:0x08b7, B:465:0x08bd, B:466:0x08d7, B:470:0x08e9, B:471:0x08fa, B:473:0x0903, B:476:0x090e, B:478:0x0911, B:480:0x0917, B:482:0x0928, B:485:0x0933, B:487:0x0937, B:489:0x093b, B:491:0x0941, B:493:0x094a, B:497:0x0979, B:499:0x097d, B:501:0x0983, B:503:0x0992, B:505:0x0995, B:508:0x099e, B:510:0x09a1, B:512:0x09a7, B:514:0x09ad, B:517:0x09ba, B:520:0x09c4, B:522:0x09c7, B:524:0x09cd, B:526:0x09d3, B:534:0x09ed, B:529:0x09de, B:535:0x09f3, B:536:0x09fa, B:537:0x09fe, B:539:0x0a03, B:541:0x0a08, B:543:0x0a0d, B:545:0x0a12, B:547:0x0a17, B:548:0x0a1b, B:549:0x0a1f, B:550:0x0a23, B:33:0x00b3), top: B:562:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:624:? A[RETURN, SYNTHETIC] */
    @Override // cn.jiguang.internal.JCoreHelperAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object onEvent(Context context, String str, int i, String str2, Bundle bundle, Object... objArr) {
        Runnable runnable;
        Runnable runnable2;
        Object obj;
        String str3;
        char c2;
        Throwable th;
        String str4;
        Bundle bundle2;
        String str5;
        String str6;
        Bundle bundle3;
        String str7;
        boolean z;
        cn.jiguang.bx.b a2;
        int i2;
        String str8;
        String str9;
        try {
            Context appContext = JConstants.getAppContext(context);
            Boolean a3 = a(i);
            if (a3 == null || a3.booleanValue()) {
                return a3;
            }
            String str10 = "SCHEDULE_TASK";
            String str11 = "NORMAL_TASK";
            String str12 = "MAJOR_TASK";
            boolean z2 = false;
            switch (i) {
                case 0:
                    b(appContext, str);
                    return null;
                case 1:
                    c(appContext, str);
                    return null;
                case 2:
                    b(appContext, str2, bundle);
                    return null;
                case 3:
                    a(appContext, str, str2, bundle);
                    return null;
                case 4:
                    return cn.jiguang.d.a.b(appContext);
                case 5:
                    return cn.jiguang.d.a.d(appContext);
                case 6:
                    return cn.jiguang.d.a.g(appContext);
                case 7:
                    return cn.jiguang.d.a.e(appContext);
                case 8:
                    return cn.jiguang.d.a.h(appContext);
                case 9:
                    a(appContext, str2);
                    return null;
                case 10:
                    a(appContext, str2, bundle);
                    cn.jiguang.b.c.a(appContext);
                    return null;
                case 11:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                        return null;
                    }
                    if (TextUtils.isEmpty(str) || !str.toLowerCase().equals("jpush")) {
                        if (!Arrays.asList(c).contains(str2)) {
                            str10 = str2;
                        }
                        str12 = str10;
                    }
                    runnable = (Runnable) objArr[0];
                    cn.jiguang.cm.d.a(str12, runnable);
                    return null;
                case 12:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                        return null;
                    }
                    if (!TextUtils.isEmpty(str) && str.toLowerCase().equals("jpush")) {
                        str11 = "MAJOR_TASK";
                    }
                    runnable2 = (Runnable) objArr[0];
                    cn.jiguang.cm.d.a(str11, runnable2);
                    return null;
                case 13:
                case 32:
                case 33:
                case 87:
                case 104:
                case 113:
                case 114:
                default:
                    return null;
                case 14:
                    obj = (objArr == null || objArr.length <= 0) ? null : objArr[0];
                    cn.jiguang.bs.f.a(appContext, str, obj);
                    return null;
                case 15:
                    if (objArr == null || objArr.length <= 1 || !(objArr[1] instanceof ReportCallBack)) {
                        return null;
                    }
                    cn.jiguang.bs.f.a(appContext, (JSONObject) objArr[0], (ReportCallBack) objArr[1]);
                    return null;
                case 16:
                    str3 = "tcp_a3";
                    a(appContext, str, bundle, str3);
                    return null;
                case 17:
                    str3 = "tcp_a5";
                    a(appContext, str, bundle, str3);
                    return null;
                case 18:
                    if (objArr == null || objArr.length <= 2) {
                        return null;
                    }
                    if (objArr.length <= 3 || !(objArr[3] instanceof Throwable)) {
                        c2 = 1;
                        th = null;
                    } else {
                        th = (Throwable) objArr[3];
                        c2 = 1;
                    }
                    a(str, str2, ((Boolean) objArr[c2]).booleanValue(), ((Integer) objArr[0]).intValue(), (String) objArr[2], th);
                    return null;
                case 19:
                    return (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) ? Long.valueOf(cn.jiguang.d.b.b(appContext)) : Long.valueOf(cn.jiguang.d.b.a(appContext, ((Long) objArr[0]).longValue()));
                case 20:
                    return Long.valueOf(cn.jiguang.d.a.f(appContext));
                case 21:
                    return Boolean.valueOf(cn.jiguang.d.b.a(appContext));
                case 22:
                    cn.jiguang.g.b.a(appContext, cn.jiguang.g.a.x().a((cn.jiguang.g.a<String>) str2));
                    return null;
                case 23:
                    JConstants.testCountry = str2;
                    try {
                        Bundle bundle4 = new Bundle();
                        bundle4.putString(DistrictSearchQuery.KEYWORDS_COUNTRY, str2);
                        a(appContext, JConstants.SDK_TYPE, DistrictSearchQuery.KEYWORDS_COUNTRY, bundle4);
                        return null;
                    } catch (Throwable unused) {
                        return null;
                    }
                case 24:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Integer)) {
                        return null;
                    }
                    new Bundle().putInt("cmd", ((Integer) objArr[0]).intValue());
                    a(appContext, JConstants.SDK_TYPE, "old_cmd", (Bundle) null);
                    return null;
                case 25:
                    return Integer.valueOf(cn.jiguang.a.a.c);
                case 26:
                    str4 = "enable";
                    if (objArr != null && objArr.length > 1 && (objArr[0] instanceof JSONObject) && (objArr[1] == null || (objArr[1] instanceof String))) {
                        return cn.jiguang.d.a.a(appContext, (JSONObject) objArr[0], (String) objArr[1]);
                    }
                    if (objArr == null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                        bundle2 = new Bundle();
                        bundle2.putBoolean(str4, ((Boolean) objArr[0]).booleanValue());
                        str5 = "lbsenable";
                        a(appContext, JConstants.SDK_TYPE, str5, bundle2);
                        return null;
                    }
                    return null;
                case 27:
                    str4 = "enable";
                    return objArr == null ? null : null;
                case 28:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) {
                        return null;
                    }
                    bundle2 = new Bundle();
                    bundle2.putLong("forenry", ((Long) objArr[0]).longValue());
                    str5 = "lbsforenry";
                    a(appContext, JConstants.SDK_TYPE, str5, bundle2);
                    return null;
                case 29:
                    str6 = PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_STATE;
                    if (objArr != null) {
                        if ((objArr.length > 0) && (objArr[0] instanceof Integer)) {
                            bundle3 = new Bundle();
                            bundle3.putInt("scence", ((Integer) objArr[0]).intValue());
                            a(appContext, JConstants.SDK_TYPE, str6, bundle3);
                            return null;
                        }
                        return null;
                    }
                    return null;
                case 30:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Integer)) {
                        return null;
                    }
                    return a(appContext, ((Integer) objArr[0]).intValue(), bundle);
                case 31:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Intent)) {
                        return null;
                    }
                    cn.jiguang.cm.d.a("MAJOR_TASK", new C0017b(appContext, (Intent) objArr[0], str));
                    return null;
                case 34:
                    return cn.jiguang.d.a.i(appContext);
                case 35:
                    if (objArr != null && objArr.length > 2 && (objArr[0] instanceof Long) && (objArr[1] instanceof String) && (objArr[2] instanceof String)) {
                        cn.jiguang.g.b.b(appContext, cn.jiguang.g.a.k().a((cn.jiguang.g.a<Long>) Long.valueOf(((Long) objArr[0]).longValue())), cn.jiguang.g.a.n().a((cn.jiguang.g.a<String>) ((String) objArr[1])), cn.jiguang.g.a.l().a((cn.jiguang.g.a<String>) ((String) objArr[2])), cn.jiguang.g.a.m().a((cn.jiguang.g.a<Long>) Long.valueOf(System.currentTimeMillis())));
                        return null;
                    }
                    return null;
                case 36:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
                        return null;
                    }
                    cn.jiguang.cn.c.a(appContext, (String) objArr[0]);
                    return null;
                case 37:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) {
                        return null;
                    }
                    cn.jiguang.d.b.b(appContext, ((Long) objArr[0]).longValue());
                    return null;
                case 38:
                    cn.jiguang.g.b.a(appContext, "cn.jiguang.sdk.user.profile");
                    return null;
                case 39:
                    cn.jiguang.bs.f.a(appContext, objArr != null ? objArr[0] : null);
                    return null;
                case 40:
                    if (objArr == null || objArr.length <= 1 || !(objArr[0] instanceof Boolean) || !(objArr[1] instanceof Long)) {
                        return null;
                    }
                    cn.jiguang.a.a.a(appContext, ((Boolean) objArr[0]).booleanValue(), ((Long) objArr[1]).longValue());
                    return null;
                case 41:
                    if (objArr == null || objArr.length <= 1 || !(objArr[0] instanceof String) || !(objArr[1] instanceof JSONObject)) {
                        return null;
                    }
                    return Boolean.valueOf(cn.jiguang.bs.f.a(appContext, (String) objArr[0], (JSONObject) objArr[1]));
                case 42:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
                        return null;
                    }
                    return cn.jiguang.d.a.a(appContext, (String) objArr[0]);
                case 43:
                    return cn.jiguang.d.a.b();
                case 44:
                    if (objArr == null || objArr.length <= 1 || !(objArr[0] instanceof String) || !(objArr[1] instanceof Long)) {
                        return null;
                    }
                    cn.jiguang.g.b.a(appContext, cn.jiguang.g.a.t().a((cn.jiguang.g.a<String>) ((String) objArr[0])), cn.jiguang.g.a.u().a((cn.jiguang.g.a<Long>) Long.valueOf(((Long) objArr[1]).longValue())));
                    return null;
                case 45:
                    return cn.jiguang.d.a.j(appContext);
                case 46:
                    return Integer.valueOf(cn.jiguang.d.a.k(appContext));
                case 47:
                    return Integer.valueOf(cn.jiguang.d.a.m(appContext));
                case 48:
                    cn.jiguang.bs.d.a(appContext);
                    return null;
                case 49:
                    return true;
                case 50:
                    str3 = "tcp_a4";
                    a(appContext, str, bundle, str3);
                    return null;
                case 51:
                    if (objArr != null && objArr.length == 1 && (objArr[0] instanceof Integer)) {
                        cn.jiguang.g.b.a(appContext, cn.jiguang.g.a.p().a((cn.jiguang.g.a<Integer>) Integer.valueOf(((Integer) objArr[0]).intValue())));
                        return null;
                    }
                    return null;
                case 52:
                    a(bundle);
                    return null;
                case 53:
                    return Boolean.valueOf(cn.jiguang.bk.c.a().a(appContext));
                case 54:
                    if (objArr == null || objArr.length <= 2) {
                        return null;
                    }
                    int intValue = ((Integer) objArr[1]).intValue();
                    int intValue2 = ((Integer) objArr[2]).intValue();
                    Bundle bundle5 = new Bundle();
                    bundle5.putString(com.alipay.sdk.cons.c.e, (String) objArr[0]);
                    bundle5.putInt("custom", intValue);
                    bundle5.putInt("dynamic", intValue2);
                    e.a(appContext, "set_sdktype_info", bundle5);
                    return null;
                case 55:
                    a(appContext, bundle);
                    return null;
                case 56:
                    if ("resume".equals(str2)) {
                        if (JConstants.isInstrumentationHookFailed) {
                            PushSA.getInstance().onResume(appContext);
                            return null;
                        }
                        return null;
                    } else if ("pause".equals(str2)) {
                        if (JConstants.isInstrumentationHookFailed) {
                            PushSA.getInstance().onPause(appContext);
                            return null;
                        }
                        return null;
                    } else if ("kill".equals(str2)) {
                        PushSA.getInstance().onKillProcess(appContext);
                        return null;
                    } else if ("enable".equals(str2)) {
                        if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                            return null;
                        }
                        PushSA.getInstance().setStatEnable(((Boolean) objArr[0]).booleanValue());
                        return null;
                    } else if ("s_timeout".equals(str2)) {
                        if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) {
                            return null;
                        }
                        PushSA.getInstance().setInterval(((Long) objArr[0]).longValue());
                        return null;
                    } else if ("f_resume".equals(str2)) {
                        if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
                            return null;
                        }
                        PushSA.getInstance().onFragmentResume(appContext, (String) objArr[0]);
                        return null;
                    } else if (!"f_pause".equals(str2) || objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
                        return null;
                    } else {
                        PushSA.getInstance().onFragmentPause(appContext, (String) objArr[0]);
                        return null;
                    }
                case 57:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Integer)) {
                        return null;
                    }
                    d.c("JCoreHelper", "SET_SHARE_PROCESS_STATE state:" + objArr[0]);
                    cn.jiguang.g.b.a(appContext, cn.jiguang.g.a.v().a((cn.jiguang.g.a<Integer>) Integer.valueOf(((Integer) objArr[0]).intValue())));
                    return null;
                case 58:
                    return Boolean.valueOf(cn.jiguang.d.a.l(appContext));
                case 59:
                    str3 = "tcp_a20";
                    a(appContext, str, bundle, str3);
                    return null;
                case 60:
                    String str13 = "unknown msg";
                    if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                        z2 = ((Boolean) objArr[0]).booleanValue();
                    }
                    if (objArr != null && objArr.length > 1 && (objArr[1] instanceof String)) {
                        str13 = (String) objArr[1];
                    }
                    return Boolean.valueOf(JConstants.isAndroidQ(appContext, z2, str13));
                case 61:
                    if (objArr == null || objArr.length <= 7) {
                        return null;
                    }
                    cn.jiguang.bs.f.a(appContext, ((Integer) objArr[0]).intValue(), (JSONObject) objArr[1], (byte[]) objArr[2], ((Integer) objArr[3]).intValue(), (File) objArr[4], (Set) objArr[5], (ReportCallBack) objArr[6], (String) objArr[7]);
                    return null;
                case 62:
                    if (objArr == null || objArr.length <= 0) {
                        return null;
                    }
                    cn.jiguang.bk.e.a().a(appContext, (String) objArr[0], str2, bundle);
                    return null;
                case 63:
                    if (objArr == null || objArr.length <= 1) {
                        return null;
                    }
                    return cn.jiguang.bk.e.a().a(appContext, (String) objArr[0], str2, bundle, (String) objArr[1]);
                case 64:
                    if (objArr != null && objArr.length == 1 && (objArr[0] instanceof Integer)) {
                        if (!cn.jiguang.cn.a.c(appContext)) {
                            d.c("JCoreHelper", "user had close dynamic");
                            return null;
                        }
                        try {
                            FutureTask futureTask = new FutureTask(new a(appContext, (Integer) objArr[0]));
                            cn.jiguang.cm.d.a("FUTURE_TASK", futureTask);
                            return futureTask.get(2L, TimeUnit.SECONDS);
                        } catch (TimeoutException unused2) {
                            d.c("JCoreHelper", "get plugin path timeout");
                            return null;
                        }
                    }
                    return null;
                case 65:
                    str7 = "user had close dynamic load";
                    if (objArr != null && objArr.length == 1 && (objArr[0] instanceof Integer)) {
                        if (cn.jiguang.cn.a.c(appContext)) {
                            cn.jiguang.dy.b.a().a(appContext, ((Integer) objArr[0]).intValue(), "");
                            return null;
                        }
                        d.i("JCoreHelper", str7);
                        return null;
                    }
                    return null;
                case 66:
                    if (objArr == null || objArr.length <= 0) {
                        return null;
                    }
                    if (JConstants.SDK_VERSION_INT < 250 && (objArr[0] instanceof Boolean)) {
                        z = ((Boolean) objArr[0]).booleanValue();
                        d.c("JCoreHelper", "old change fore:" + z);
                        a(appContext, z, -1);
                    } else if (JConstants.SDK_VERSION_INT < 250 || !(objArr[0] instanceof Integer)) {
                        d.c("JCoreHelper", "unkown change fore");
                        return null;
                    } else {
                        int intValue3 = ((Integer) objArr[0]).intValue();
                        d.c("JCoreHelper", "new change fore:" + intValue3);
                        boolean z3 = intValue3 != 0;
                        a(appContext, z3, intValue3);
                        z = z3;
                    }
                    if (!z) {
                        obj = null;
                        cn.jiguang.bs.f.a(appContext, (Object) null);
                        cn.jiguang.bs.f.a(appContext, str, obj);
                        return null;
                    }
                    cn.jiguang.a.a.a(appContext, false, 0L);
                    bundle3 = new Bundle();
                    bundle3.putInt("scence", 1);
                    str6 = PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_STATE;
                    a(appContext, JConstants.SDK_TYPE, str6, bundle3);
                    return null;
                case 67:
                    return Boolean.valueOf(b(appContext));
                case 68:
                    return a(appContext);
                case 69:
                    if (objArr != null && objArr.length == 1 && (objArr[0] instanceof Integer)) {
                        if (cn.jiguang.cn.a.c(appContext)) {
                            cn.jiguang.dy.b.a().a(appContext, ((Integer) objArr[0]).intValue());
                            return null;
                        }
                        str7 = "user had close dynamic load";
                        d.i("JCoreHelper", str7);
                        return null;
                    }
                    return null;
                case 70:
                    cn.jiguang.b.a.a().a(appContext);
                    return null;
                case 71:
                    cn.jiguang.b.a.a().b(appContext);
                    return null;
                case 72:
                    if (objArr != null && objArr.length == 4 && (objArr[0] instanceof String) && (objArr[1] instanceof Integer) && (objArr[2] instanceof Integer)) {
                        a(appContext, (String) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
                        return null;
                    }
                    return null;
                case 73:
                    if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                        Bundle bundle6 = new Bundle();
                        bundle6.putBoolean("enable", ((Boolean) objArr[0]).booleanValue());
                        a(appContext, JConstants.SDK_TYPE, "set_wake_enable", bundle6);
                    }
                    if (bundle == null) {
                        e.a(appContext, "waked", bundle);
                        return null;
                    }
                    return null;
                case 74:
                    if (bundle == null) {
                    }
                    break;
                case 75:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                        return null;
                    }
                    runnable = (Runnable) objArr[0];
                    cn.jiguang.cm.d.a(str12, runnable);
                    return null;
                case 76:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                        return null;
                    }
                    cn.jiguang.cm.d.a("FUTURE_TASK", (Runnable) objArr[0]);
                    return null;
                case 77:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                        return null;
                    }
                    runnable2 = (Runnable) objArr[0];
                    cn.jiguang.cm.d.a(str11, runnable2);
                    return null;
                case 78:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                        return null;
                    }
                    cn.jiguang.cm.d.a("SCHEDULE_TASK", (Runnable) objArr[0]);
                    return null;
                case 79:
                    if (objArr == null || objArr.length <= 1 || !(objArr[0] instanceof String) || !(objArr[1] instanceof String)) {
                        return null;
                    }
                    return Boolean.valueOf(cn.jiguang.f.c.a(appContext, (String) objArr[0], (String) objArr[1]));
                case 80:
                    d(appContext, str, bundle);
                    return null;
                case 81:
                    c(appContext, str, bundle);
                    return null;
                case 82:
                    return false;
                case 83:
                    if (objArr == null || objArr.length <= 1 || !(objArr[0] instanceof Runnable) || !(objArr[1] instanceof Integer)) {
                        return null;
                    }
                    cn.jiguang.cm.d.a("DELAY_TASK", (Runnable) objArr[0], ((Integer) objArr[1]).intValue());
                    return null;
                case 84:
                case 85:
                    return "";
                case 86:
                    return cn.jiguang.bk.b.a(appContext);
                case 88:
                    if (objArr == null || objArr.length <= 0 || JConstants.SDK_VERSION_INT <= 284) {
                        return null;
                    }
                    a2 = cn.jiguang.bx.b.a();
                    i2 = 20002;
                    str8 = (String) objArr[0];
                    a2.a(appContext, i2, 0, str8);
                    return null;
                case 89:
                case 90:
                    return cn.jiguang.bm.e.a(appContext, str2, bundle);
                case 91:
                    return b(appContext, str, i);
                case 92:
                    return cn.jiguang.a.a.b;
                case 93:
                    if (objArr == null || objArr.length < 2 || !(objArr[0] instanceof Thread) || !(objArr[1] instanceof Throwable)) {
                        return null;
                    }
                    cn.jiguang.cd.h.a().a((Thread) objArr[0], (Throwable) objArr[1]);
                    return null;
                case 94:
                    return a(appContext, str, i);
                case 95:
                    return Boolean.valueOf(cn.jiguang.f.a.l(appContext));
                case 96:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                        return null;
                    }
                    boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
                    d.d("JCoreHelper", "saveAuth：" + booleanValue);
                    cn.jiguang.cn.a.a(booleanValue, true);
                    a(appContext, booleanValue);
                    return null;
                case 97:
                    ArrayList arrayList = new ArrayList();
                    e.a(appContext, "get_installed_pkg_list", arrayList);
                    return arrayList;
                case 98:
                    return Boolean.valueOf(cn.jiguang.cn.a.a());
                case 99:
                    return a(appContext, objArr);
                case 100:
                    return cn.jiguang.bl.b.a(appContext, str2, bundle, objArr);
                case 101:
                    return cn.jiguang.bl.a.a(appContext, "dy_getDInfo", null, null);
                case 102:
                    return Integer.valueOf(cn.jiguang.cn.c.a);
                case 103:
                    return cn.jiguang.bl.a.a(appContext, str2, bundle, (objArr == null || objArr.length <= 0) ? null : objArr[0]);
                case 105:
                    a(appContext, JConstants.SDK_TYPE, "open_log", bundle);
                    return null;
                case 106:
                    cn.jiguang.ck.a.a().a(appContext, bundle);
                    return null;
                case 107:
                    return new cn.jiguang.cc.c().c(appContext);
                case 108:
                    if (bundle != null) {
                        e.a(appContext, "SYNC_COLLECT_CONFIG", bundle);
                        str9 = "a7";
                        a(appContext, str9, bundle);
                        return null;
                    }
                    return null;
                case 109:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                        return null;
                    }
                    cn.jiguang.cn.a.a(appContext, ((Boolean) objArr[0]).booleanValue());
                    return null;
                case 110:
                    if (!cn.jiguang.cn.a.b(appContext)) {
                        cn.jiguang.a.a.c(appContext);
                    }
                    if (objArr == null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                        cn.jiguang.cn.a.c(appContext, ((Boolean) objArr[0]).booleanValue());
                        return null;
                    }
                    return null;
                case 111:
                    cn.jiguang.bt.c.a().a(appContext, str, bundle);
                    return null;
                case 112:
                    a2 = cn.jiguang.bx.b.a();
                    i2 = 35;
                    str8 = "start to get";
                    a2.a(appContext, i2, 0, str8);
                    return null;
                case 115:
                    return objArr == null ? null : null;
                case 116:
                    return Boolean.valueOf(cn.jiguang.f.a.a(appContext, bundle.getInt("configID"), false));
                case 117:
                    str9 = "a10";
                    a(appContext, str9, bundle);
                    return null;
                case 118:
                    cn.jiguang.dy.b.a().b(appContext, 1);
                    return null;
                case 119:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                        return null;
                    }
                    cn.jiguang.cn.a.g(appContext, ((Boolean) objArr[0]).booleanValue());
                    return null;
                case 120:
                    if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                        return null;
                    }
                    cn.jiguang.cn.a.b(appContext, ((Boolean) objArr[0]).booleanValue());
                    return null;
                case 121:
                    return Boolean.valueOf(cn.jiguang.cn.a.e(appContext));
            }
        } catch (Throwable th2) {
            d.i("JCoreHelper", "onEvent:" + th2);
            return null;
        }
    }
}