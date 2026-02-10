package cn.jpush.android.local;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.ad.a;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.JCommonService;
import cn.jpush.android.service.JPushMessageService;
import cn.jpush.android.x.b;

public class JPushConstants {
    public static int BUILD_ID = 341;
    public static final String ENCODING_UTF_8 = "UTF-8";
    public static final int FORE_GROUND = 0;
    public static final int FORE_GROUND_NO = 1;
    public static final int FORE_GROUND_UNKNOWN = -1;
    public static final String HTTPS_PRE = "https://";
    public static final String HTTP_PRE = "http://";
    public static final boolean IG = false;
    public static boolean IS_HB_PERIOD_ENABLE = true;
    public static String SDK_NAME = "";
    public static final String SDK_TYPE = "JPUSH";
    public static int SDK_VERSION_CODE = 531;
    public static String SDK_VERSION_NAME = "5.3.1";
    public static boolean SUPPORT_DY = true;
    private static final String TAG = "JPushConstants";
    public static boolean THIRD_ENABLE = true;
    private static final String USER_MESSAGE_RECEIVER_ACTION = "cn.jpush.android.intent.SERVICE_MESSAGE";
    public static int isForeGround = -1;
    private static boolean isInitLife = false;
    private static Boolean isSameProcessWithJCommonService = null;
    private static boolean isTestAndroidQ = false;
    private static JPushMessageService jPushMessageService;
    public static Context mApplicationContext;
    private static String messageServiceClass;
    private static String messageServiceProcess;
    private static boolean tcpConnected;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class TEST_CONFIG {
        public static String TEST_FILE_URL = "";
        public static String TEST_FILE_VERSION = "";
    }

    public static boolean canGetLbsInBackGround(Context context) {
        String str;
        if (isAndroidQ(context, true, "canGetLbsInBackGround")) {
            if (isForeGround != 1 || a.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                str = (isForeGround == -1 && !a.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) ? "app is unkonwn foreground stat and no android.permission.ACCESS_BACKGROUND_LOCATION" : "app is unkonwn foreground stat and no android.permission.ACCESS_BACKGROUND_LOCATION";
            } else {
                str = "app is not in foreground and no android.permission.ACCESS_BACKGROUND_LOCATION";
            }
            Logger.ww(TAG, str);
            return false;
        }
        return true;
    }

    public static void changeForegroudStat(Context context, boolean z) {
        Logger.d(TAG, "changeForegroudStat:" + z);
        isForeGround = !z ? 1 : 0;
        Bundle bundle = new Bundle();
        bundle.putBoolean("foreground", z);
        JCoreHelper.runActionWithService(context, SDK_TYPE, "change_foreground", bundle);
    }

    private static void defaultRegister(Context context, ActivityLifeCallBack activityLifeCallBack) {
        Activity j;
        if (Build.VERSION.SDK_INT < 14 || !(context instanceof Application)) {
            return;
        }
        String c = a.c(context);
        String packageName = context.getPackageName();
        if (c == null || packageName == null || !context.getPackageName().equals(c)) {
            Logger.d(TAG, "need not initPageLifecycle in other process :" + c);
            d dVar = new d();
            dVar.r = 1;
            b.a(context, "sync_reg_lifecycle", dVar, (Intent) null);
            return;
        }
        ((Application) context).registerActivityLifecycleCallbacks(activityLifeCallBack);
        if (ActivityLifeCallBack.activityTaskCount == 0 && (j = a.j(context)) != null) {
            activityLifeCallBack.onActivityCreated(j, null);
            activityLifeCallBack.onActivityStarted(j);
            activityLifeCallBack.onActivityResumed(j);
        }
        Logger.d(TAG, "initPageLifecycle in main process, packageName:" + packageName + ", currentProcessName:" + c);
    }

    public static Context getAppContext(Context context) {
        if (mApplicationContext == null && context != null) {
            mApplicationContext = context.getApplicationContext();
        }
        return mApplicationContext;
    }

    public static String getMessageServiceClass(Context context) {
        ComponentInfo a;
        String str;
        try {
            str = messageServiceClass;
        } catch (Throwable th) {
            Logger.d(TAG, "getUserServiceClass failed:" + th.getMessage());
        }
        if (str != null) {
            return str;
        }
        Intent intent = new Intent();
        intent.setAction(USER_MESSAGE_RECEIVER_ACTION);
        intent.setPackage(context.getPackageName());
        ResolveInfo resolveService = context.getPackageManager().resolveService(intent, 0);
        if (resolveService != null && resolveService.serviceInfo != null) {
            String str2 = resolveService.serviceInfo.name;
            if (!TextUtils.isEmpty(str2)) {
                Class<?> cls = Class.forName(str2);
                if (JPushMessageService.class.isAssignableFrom(cls)) {
                    messageServiceClass = str2;
                    messageServiceProcess = resolveService.serviceInfo.processName;
                    Logger.ii(TAG, "found messageServiceClass :" + messageServiceClass + " at " + messageServiceProcess + " by getCommonServiceNames");
                    try {
                        String str3 = messageServiceProcess;
                        if (str3 != null && str3.equals(a.c(context))) {
                            jPushMessageService = (JPushMessageService) cls.newInstance();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (TextUtils.isEmpty(messageServiceClass) && (a = a.a(context, context.getPackageName(), JPushMessageService.class)) != null) {
            messageServiceClass = a.name;
            messageServiceProcess = a.processName;
            Logger.ii(TAG, "found messageServiceClass :" + messageServiceClass + " at " + messageServiceProcess + " by getComponentInfo");
            try {
                String str4 = messageServiceProcess;
                if (str4 != null && str4.equals(a.c(context))) {
                    jPushMessageService = (JPushMessageService) Class.forName(messageServiceClass).newInstance();
                }
            } catch (Throwable unused2) {
            }
        }
        if (TextUtils.isEmpty(messageServiceClass)) {
            messageServiceClass = "";
        }
        if (TextUtils.isEmpty(messageServiceProcess)) {
            messageServiceProcess = "";
        }
        return messageServiceClass;
    }

    public static JPushMessageService getPushMessageService(Context context) {
        getMessageServiceClass(getAppContext(context));
        return jPushMessageService;
    }

    public static void init(Context context) {
        initPageLifecycle(context);
    }

    private static void initPageLifecycle(Context context) {
        if (context == null) {
            Logger.w(TAG, "[initPageLifecycle] context is null");
            return;
        }
        Logger.d(TAG, "initPageLifecycle init, isInitLife: " + isInitLife);
        if (isInitLife) {
            return;
        }
        context.getApplicationContext();
        try {
            isInitLife = true;
            JCoreManager.addActivityLifeCallback(new ActivityLifeCallBack());
            Logger.d(TAG, "initPageLifecycle init to JCore ");
        } catch (Throwable th) {
            Logger.ww(TAG, "registerActivityLifecycleCallbacks failed:" + th.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0029, code lost:
        if (r3.getApplicationInfo().targetSdkVersion <= 28) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isAndroidQ(Context context, boolean z, String str) {
        boolean z2 = true;
        if (!z) {
            z2 = isTestAndroidQ ? false : false;
        } else if (isTestAndroidQ) {
        }
        if (z2) {
            Logger.d(TAG, "is Android Q, msg: " + str);
        }
        return z2;
    }

    public static boolean isSameProcessWithJCommonService(Context context) {
        Boolean bool;
        boolean z;
        try {
            bool = isSameProcessWithJCommonService;
        } catch (Throwable th) {
            Logger.w(TAG, "call isSameProcessWithJCommonService failed:" + th.getMessage());
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        if (messageServiceProcess == null) {
            getMessageServiceClass(context);
        }
        ComponentInfo a = a.a(context, context.getPackageName(), JCommonService.class);
        if (a != null) {
            if (a.processName.equals(messageServiceProcess)) {
                Logger.dd(TAG, "same process with JCommonService");
                z = true;
            } else {
                Logger.dd(TAG, "is not same process with JCommonService");
                z = false;
            }
            isSameProcessWithJCommonService = z;
            return isSameProcessWithJCommonService.booleanValue();
        }
        return false;
    }

    public static boolean isTcpConnected() {
        return tcpConnected;
    }

    public static void setTcpConnected(boolean z) {
        tcpConnected = z;
    }

    public static void testAndroidQ() {
    }
}