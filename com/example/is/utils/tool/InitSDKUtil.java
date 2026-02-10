package com.example.is.utils.tool;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.core.content.ContextCompat;
import cn.jiguang.api.JCoreInterface;
import cn.jpush.android.api.JPushInterface;
import com.example.is.R;
import com.example.is.activities.tool.DebugUrlActivity;
import com.example.is.appUtil.AppAboutConstant;
import com.example.is.utils.tool.SensorManagerHelper;
import com.example.is.utils.ui.MyImageLoader;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.hihonor.push.sdk.HonorPushCallback;
import com.hihonor.push.sdk.HonorPushClient;
import com.huawei.hms.aaid.HmsInstanceId;
import com.hyphenate.chat.EMOptions;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.util.EMLog;
import com.meizu.cloud.pushsdk.PushManager;
import com.mob.MobSDK;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.tbs.reader.ITbsReaderCallback;
import com.tencent.tbs.reader.TbsFileInterfaceImpl;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.PushConfig;
import com.vivo.push.listener.IPushQueryActionListener;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.CrashHandlerUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.CoreConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.ThemeConfig;
import com.xckj.httplibrary.HttpHelper;
import com.xckj.httplibrary.examples.XutilsFrameProcessor;
import com.xckj.isptchat.EaseUI;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.io.File;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import org.xutils.x;

public class InitSDKUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX WARN: Removed duplicated region for block: B:34:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void initSDK(final Application application) {
        ISConstant.DEBUG_MODE = ((Boolean) SPUtils.get(application, "debugMode", Boolean.valueOf(ISConstant.DEBUG_MODE))).booleanValue();
        new Thread(new Runnable() { // from class: com.example.is.utils.tool.InitSDKUtil$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                InitSDKUtil.lambda$initSDK$1(application);
            }
        }).start();
        HttpHelper.init(new XutilsFrameProcessor());
        CrashHandlerUtil.getInstance().init(application);
        PushManager.register(application, AppAboutConstant.MeiZuPushAppId, AppAboutConstant.MeiZuPushAppKey);
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!Build.MANUFACTURER.toUpperCase().contains("OPPO") && !Build.MANUFACTURER.toUpperCase().contains("ONEPLUS") && !Build.MANUFACTURER.toUpperCase().contains("REALME")) {
            if (Build.BRAND.toUpperCase().contains("HONOR") && HonorPushClient.getInstance().checkSupportHonorPush(application.getApplicationContext())) {
                if (HonorPushClient.getInstance().checkSupportHonorPush(application.getApplicationContext())) {
                    HonorPushClient.getInstance().init(application.getApplicationContext(), true);
                    HonorPushClient.getInstance().getPushToken(new HonorPushCallback<String>() { // from class: com.example.is.utils.tool.InitSDKUtil.3
                        public void onSuccess(String str) {
                            Log.i("HONOR_onSuccess", "onSuccess: " + str);
                        }

                        public void onFailure(int i, String str) {
                            Log.i("HONOR_onFailure", "onSuccess: " + i + str);
                        }
                    });
                }
            } else if (Build.MANUFACTURER.toUpperCase().contains("HUAWEI")) {
                new Thread(new Runnable() { // from class: com.example.is.utils.tool.InitSDKUtil.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String token = HmsInstanceId.getInstance(application.getApplicationContext()).getToken(AppAboutConstant.EMHWPushAppId, "HCM");
                            Log.i("HUAWEI", "get token: " + token);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }).start();
            } else if (Build.MANUFACTURER.toUpperCase().contains("VIVO")) {
                PushClient.getInstance(application).initialize(new PushConfig.Builder().agreePrivacyStatement(true).build());
                PushClient.getInstance(application.getApplicationContext()).turnOnPush(new IPushActionListener() { // from class: com.example.is.utils.tool.InitSDKUtil.5
                    public void onStateChanged(int i) {
                        Log.i("cjqlog", "turnOnPush.onStateChanged: " + i);
                        if (i == 0) {
                            PushClient.getInstance(application).getRegId(new IPushQueryActionListener() { // from class: com.example.is.utils.tool.InitSDKUtil.5.1
                                public void onSuccess(String str) {
                                    Log.i("cjqlog", "getRegId.onSuccess: " + str);
                                }

                                public void onFail(Integer num) {
                                    Log.i("cjqlog", "getRegId.onFail: " + num);
                                }
                            });
                        }
                    }
                });
            } else if (Build.MANUFACTURER.toUpperCase().contains("XIAOMI") && shouldInitMiPush(application)) {
                MiPushClient.registerPush(application, AppAboutConstant.MiPushAppId, AppAboutConstant.MiPushAppKey);
            }
            EMOptions eMOptions = new EMOptions();
            eMOptions.setAcceptInvitationAlways(true);
            eMOptions.setAutoLogin(false);
            eMOptions.setRequireAck(true);
            eMOptions.setRequireDeliveryAck(true);
            EMPushConfig.Builder builder = new EMPushConfig.Builder(application);
            if (!Build.MANUFACTURER.toUpperCase().contains("HUAWEI")) {
                builder.enableHWPush();
                eMOptions.setPushConfig(builder.build());
            } else if ((Build.MANUFACTURER.toUpperCase().contains("OPPO") || Build.MANUFACTURER.toUpperCase().contains("ONEPLUS") || Build.MANUFACTURER.toUpperCase().contains("REALME")) && ((Boolean) SPUtils.get(application, "isAgreeTactics", false)).booleanValue()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    builder.enableOppoPush(AppAboutConstant.OPPOPushAppKey, AppAboutConstant.OPPOPushAppSecret);
                    eMOptions.setPushConfig(builder.build());
                } else if (ContextCompat.checkSelfPermission(application, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    ToastUtil.showToast(application, 2131821571);
                } else {
                    builder.enableOppoPush(AppAboutConstant.OPPOPushAppKey, AppAboutConstant.OPPOPushAppSecret);
                    eMOptions.setPushConfig(builder.build());
                }
            }
            EaseUI.getInstance().init(application, eMOptions);
            x.Ext.init(application);
            if (ISConstant.DEBUG_MODE) {
                x.Ext.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.example.is.utils.tool.InitSDKUtil.6
                    @Override // javax.net.ssl.HostnameVerifier
                    public boolean verify(String str, SSLSession sSLSession) {
                        return true;
                    }
                });
            }
            QbSdk.setDownloadWithoutWifi(true);
            final QbSdk.PreInitCallback preInitCallback = new QbSdk.PreInitCallback() { // from class: com.example.is.utils.tool.InitSDKUtil.7
                public void onCoreInitFinished() {
                }

                public void onViewInitFinished(boolean z) {
                    Log.e("cjqlog", " onViewInitFinished is " + z);
                }
            };
            QbSdk.setTbsListener(new TbsListener() { // from class: com.example.is.utils.tool.InitSDKUtil.8
                public void onDownloadFinish(int i) {
                    Log.d("apptbs", "onDownloadFinish");
                }

                public void onInstallFinish(int i) {
                    Log.e("cjqlog", "onCreate 进入安装完成初始化");
                    QbSdk.initX5Environment(application.getApplicationContext(), preInitCallback);
                }

                public void onDownloadProgress(int i) {
                    Log.d("apptbs", "onDownloadProgress:" + i);
                }
            });
            if (QbSdk.canLoadX5(application.getApplicationContext())) {
                QbSdk.reset(application.getApplicationContext(), true);
                TbsDownloader.startDownload(application, true);
                return;
            }
            QbSdk.initX5Environment(application.getApplicationContext(), preInitCallback);
            return;
        }
        HeytapPushManager.init(application, true);
        HeytapPushManager.register(application.getApplicationContext(), AppAboutConstant.OPPOPushAppKey, AppAboutConstant.OPPOPushAppSecret, new ICallBackResultService() { // from class: com.example.is.utils.tool.InitSDKUtil.2
            public void onRegister(int i, String str) {
                Log.e("register", "onUnRegister: " + i + str);
            }

            public void onUnRegister(int i) {
                Log.e("register", "onUnRegister: " + i);
            }

            public void onSetPushTime(int i, String str) {
                Log.e("register", "onSetPushTime: " + i + str);
            }

            public void onGetPushStatus(int i, int i2) {
                Log.e("register", "onGetPushStatus: " + i + i2);
            }

            public void onGetNotificationStatus(int i, int i2) {
                Log.e("register", "onGetNotificationStatus: " + i + i2);
            }

            public void onError(int i, String str) {
                EMLog.e("register", "error: " + str);
            }
        });
        HeytapPushManager.requestNotificationPermission();
        EMOptions eMOptions2 = new EMOptions();
        eMOptions2.setAcceptInvitationAlways(true);
        eMOptions2.setAutoLogin(false);
        eMOptions2.setRequireAck(true);
        eMOptions2.setRequireDeliveryAck(true);
        EMPushConfig.Builder builder2 = new EMPushConfig.Builder(application);
        if (!Build.MANUFACTURER.toUpperCase().contains("HUAWEI")) {
        }
        EaseUI.getInstance().init(application, eMOptions2);
        x.Ext.init(application);
        if (ISConstant.DEBUG_MODE) {
        }
        QbSdk.setDownloadWithoutWifi(true);
        final QbSdk.PreInitCallback preInitCallback2 = new QbSdk.PreInitCallback() { // from class: com.example.is.utils.tool.InitSDKUtil.7
            public void onCoreInitFinished() {
            }

            public void onViewInitFinished(boolean z) {
                Log.e("cjqlog", " onViewInitFinished is " + z);
            }
        };
        QbSdk.setTbsListener(new TbsListener() { // from class: com.example.is.utils.tool.InitSDKUtil.8
            public void onDownloadFinish(int i) {
                Log.d("apptbs", "onDownloadFinish");
            }

            public void onInstallFinish(int i) {
                Log.e("cjqlog", "onCreate 进入安装完成初始化");
                QbSdk.initX5Environment(application.getApplicationContext(), preInitCallback2);
            }

            public void onDownloadProgress(int i) {
                Log.d("apptbs", "onDownloadProgress:" + i);
            }
        });
        if (QbSdk.canLoadX5(application.getApplicationContext())) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initSDK$1(final Application application) {
        CrashReport.initCrashReport(application, "38941def77", false);
        MobSDK.init(application);
        JCoreInterface.setWakeEnable(application.getApplicationContext(), false);
        JPushInterface.init(application.getApplicationContext());
        JPushInterface.initCrashHandler(application.getApplicationContext());
        initGallery(application);
        TbsFileInterfaceImpl.setLicenseKey("SX9k6doDrYl/wWdNzH8DsZd9xo0BSvyqfONXO5ulLmyLmAF0VWTBrlmOq2B9VL4W");
        TbsFileInterfaceImpl.initEngineAsync(application, new ITbsReaderCallback() { // from class: com.example.is.utils.tool.InitSDKUtil.1
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                Log.e("cjqtbs", "integer: " + num + "    O: " + obj + "    o1: " + obj2);
            }
        });
        new SensorManagerHelper(application).setOnShakeListener(new SensorManagerHelper.OnShakeListener() { // from class: com.example.is.utils.tool.InitSDKUtil$$ExternalSyntheticLambda0
            @Override // com.example.is.utils.tool.SensorManagerHelper.OnShakeListener
            public final void onShake() {
                InitSDKUtil.lambda$initSDK$0(application);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initSDK$0(Application application) {
        if (((Boolean) SPUtils.get(application, "debugMode", Boolean.valueOf(ISConstant.DEBUG_MODE))).booleanValue()) {
            DebugUrlActivity.startDebugActivity(application);
        }
    }

    private static boolean shouldInitMiPush(Application application) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) application.getSystemService("activity")).getRunningAppProcesses();
        String str = application.getApplicationInfo().processName;
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid && str.equals(runningAppProcessInfo.processName)) {
                return true;
            }
        }
        return false;
    }

    private static void initGallery(Application application) {
        ThemeConfig build = new ThemeConfig.Builder().setTitleBarBgColor(UIUtils.getColor(application, (int) R.color.zhuangtailan)).setCheckSelectedColor(UIUtils.getColor(application, (int) R.color.default_btn_bg)).setFabNornalColor(UIUtils.getColor(application, (int) R.color.default_btn_bg)).setFabPressedColor(UIUtils.getColor(application, (int) R.color.default_btn_bg)).build();
        String str = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/";
        FileSelect.init(new CoreConfig.Builder(application, new MyImageLoader(), build).setDebug(ISConstant.DEBUG_MODE).setTakePhotoFolder(new File(str)).setEditPhotoCacheFolder(new File(str)).setFunctionConfig(new FunctionConfig.Builder().setEnableCamera(true).setEnableEdit(false).setEnableCrop(false).setEnableRotate(true).setCropSquare(false).setEnablePreview(false).build()).build());
    }
}