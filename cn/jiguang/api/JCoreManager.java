package cn.jiguang.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.bk.f;
import cn.jiguang.bq.d;
import cn.jiguang.c.b;
import cn.jiguang.d.a;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreInternalHelper;
import com.alipay.sdk.packet.e;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class JCoreManager {
    private static final String TAG = "JCoreManager";
    private static final AtomicBoolean isInited = new AtomicBoolean();

    public static void addActivityLifeCallback(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        a.a(activityLifecycleCallbacks);
    }

    public static void addDispatchAction(String str, String str2) {
        a.a(str, str2);
    }

    public static void changeLiveStatus(boolean z) {
    }

    public static Context getAppContext(Context context) {
        return JConstants.getAppContext(context);
    }

    @Deprecated
    public static boolean getConnectionState(Context context) {
        Object onEvent = JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 67, false, null, null, new Object[0]);
        if (onEvent instanceof Boolean) {
            return ((Boolean) onEvent).booleanValue();
        }
        return false;
    }

    public static boolean getDebugMode() {
        return JConstants.DEBUG_MODE;
    }

    public static void init(Context context) {
        Context appContext = JConstants.getAppContext(context);
        if (appContext == null) {
            return;
        }
        if (!cn.jiguang.cn.a.a()) {
            d.l(TAG, "user don't auth, so return init");
            return;
        }
        JConstants.isCallInit.set(true);
        AtomicBoolean atomicBoolean = isInited;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        try {
            if (f.a(appContext)) {
                atomicBoolean.set(false);
                JConstants.isCallInit.set(false);
                return;
            }
            a.a(appContext);
            JCoreInternalHelper.getInstance().onEvent(appContext, JConstants.SDK_TYPE, 10, true, "tcp_a1", null, new Object[0]);
        } catch (Throwable unused) {
        }
    }

    public static void initCrashHandler(Context context) {
        onEvent(context, JConstants.SDK_TYPE, 70, true, null, null, new Object[0]);
    }

    public static boolean isInternal() {
        return false;
    }

    public static boolean isTestEnv() {
        return JConstants.isTestEnv();
    }

    public static Object onEvent(Context context, String str, int i, String str2, Bundle bundle, Object... objArr) {
        boolean z;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            case 18:
            case 19:
            case 20:
            case 21:
            case 25:
            case 26:
            case 32:
            case 33:
            case 34:
            case 42:
            case 43:
            case 45:
            case 46:
            case 47:
            case 49:
            case 52:
            case 53:
            case 58:
            case 60:
            case 63:
            case 64:
            case 67:
            case 68:
            case 69:
            case 75:
            case 76:
            case 77:
            case 78:
            case 82:
            case 83:
            case 90:
            case 91:
            case 92:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 108:
            case 109:
            case 110:
            case 119:
            case 120:
            case 121:
                z = false;
                break;
            default:
                z = true;
                break;
        }
        return onEvent(context, str, i, z, str2, bundle, objArr);
    }

    public static Object onEvent(Context context, String str, int i, boolean z, String str2, Bundle bundle, Object... objArr) {
        if (!b.a.contains(Integer.valueOf(i))) {
            if (96 == i) {
                try {
                    boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
                    d.d(TAG, "saveAuth：" + booleanValue);
                    cn.jiguang.cn.a.a(booleanValue, true);
                } catch (Throwable unused) {
                }
            }
            init(context);
        }
        return JCoreInternalHelper.getInstance().onEvent(context, str, i, z, str2, bundle, objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:2:0x0000, B:5:0x000c, B:8:0x0013, B:10:0x001b, B:12:0x0040, B:14:0x0046, B:9:0x0019), top: B:19:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #0 {all -> 0x006b, blocks: (B:2:0x0000, B:5:0x000c, B:8:0x0013, B:10:0x001b, B:12:0x0040, B:14:0x0046, B:9:0x0019), top: B:19:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void register(Context context, String str) {
        try {
            String b = cn.jiguang.bk.a.b(context);
            if (!TextUtils.isEmpty(b) && !b.equals(str)) {
                d.j(TAG, "[register] not same appkey with manifest,please check it");
                d.e(TAG, "[register]  appkey =" + JConstants.APP_KEY + " originKep=" + str);
                if (!f.a(context)) {
                    JConstants.isCallInit.set(false);
                    return;
                }
                JConstants.isCallInit.set(true);
                a.a(context);
                Bundle bundle = new Bundle();
                bundle.putString(com.alipay.sdk.sys.a.f, str);
                JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 10, true, "a5", bundle, new Object[0]);
                return;
            }
            JConstants.APP_KEY = str;
            d.e(TAG, "[register]  appkey =" + JConstants.APP_KEY + " originKep=" + str);
            if (!f.a(context)) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void removeActivityLifeCallback(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        a.b(activityLifecycleCallbacks);
    }

    public static void reportWakedData(Context context, Bundle bundle, int i) {
        if (context == null) {
            d.j(TAG, "[reportWakedData] context was null");
        } else if (bundle == null) {
            d.j(TAG, "[reportWakedData] bundle was null");
        } else {
            int i2 = bundle.getInt(e.p, -1);
            if (i2 != -1) {
                i = i2;
            }
            if (i != 8 && i != 16) {
                d.j(TAG, "[reportWakedData] wrong type:" + i);
                return;
            }
            bundle.putInt(e.p, i);
            d.c(TAG, "action - reportWakedData" + bundle.toString());
            onEvent(context, null, 74, null, bundle, new Object[0]);
        }
    }

    public static void requestPermission(Context context) {
        String str;
        if (context == null) {
            str = "[requestPermission] context was null";
        } else if (!(context instanceof Activity)) {
            str = "[requestPermission] context must instanceof Activity";
        } else if (Build.VERSION.SDK_INT < 23) {
            str = "[requestPermission] android.os.Build.VERSION.SDK_INT<23";
        } else if (context.getApplicationInfo().targetSdkVersion >= 23) {
            if (Build.VERSION.SDK_INT < 23 || context.getApplicationInfo().targetSdkVersion < 23) {
                return;
            }
            try {
                LinkedList linkedList = new LinkedList();
                linkedList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                linkedList.add("android.permission.READ_EXTERNAL_STORAGE");
                linkedList.add("android.permission.ACCESS_FINE_LOCATION");
                linkedList.add("android.permission.READ_PHONE_STATE");
                if (JConstants.isAndroidQ(context, false, "will request background location permission")) {
                    linkedList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                }
                List<String> a = cn.jiguang.f.a.a(context, linkedList);
                if (a != null && !a.isEmpty()) {
                    d.a(TAG, "lackPermissions:" + a);
                    Class.forName("android.app.Activity").getDeclaredMethod("requestPermissions", String[].class, Integer.TYPE).invoke(context, a.toArray(new String[a.size()]), 1);
                    return;
                }
                return;
            } catch (Exception e) {
                d.j(TAG, "#unexcepted - requestPermission e:" + e);
                return;
            }
        } else {
            str = "[requestPermission] app targetSdkVersion<23";
        }
        d.j(TAG, str);
    }

    public static void setAnalysisAction(JAnalyticsAction jAnalyticsAction) {
        JConstants.jAnalyticsAction = jAnalyticsAction;
    }

    public static void setDebugMode(boolean z) {
        JConstants.DEBUG_MODE = z;
    }

    public static void setLBSEnable(Context context, boolean z) {
        d.c(TAG, "action - setLBSEnable-control:" + z);
        if (!z) {
            try {
                cn.jiguang.g.b.a(context, cn.jiguang.g.a.L().a((cn.jiguang.g.a<Boolean>) false));
            } catch (Throwable unused) {
            }
        }
        onEvent(context, null, 27, null, null, Boolean.valueOf(z));
    }

    public static void setSDKConfigs(Context context, Bundle bundle) {
        JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 55, true, null, bundle, new Object[0]);
    }

    public static void stopCrashHandler(Context context) {
        onEvent(context, JConstants.SDK_TYPE, 71, true, null, null, new Object[0]);
    }

    public static void unRegister(Context context) {
        JConstants.isCallInit.set(true);
        a.a(context);
        JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 10, true, "tcp_a23", null, new Object[0]);
    }
}