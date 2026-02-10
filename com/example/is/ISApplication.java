package com.example.is;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Application;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.content.ContextCompat;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.alipay.sdk.util.i;
import com.example.is.activities.TabActivity;
import com.example.is.activities.login.LoadActivity;
import com.example.is.bean.jsonbean.AntiAddictionJsonBean;
import com.example.is.bean.jsonbean.AuthorizationAPPJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.net.AppUpdateUtil;
import com.example.is.utils.net.BlockAppUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.DebuggerUtils;
import com.example.is.utils.tool.ReadWriteFileUtils;
import com.example.is.utils.ui.KeyboardUtil;
import com.example.is.utils.ui.MyImageLoader;
import com.google.gson.Gson;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.LazyInputStream;
import com.xckj.base.BaseApplication;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.ActivityController;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.CoreConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.ThemeConfig;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.isptchat.EaseUI;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.PermissionActivity;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class ISApplication extends BaseApplication {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static ISAlertDialog dialog;
    private static Context mContext;
    private static ProgressDialog progressDialog;
    private LoginResultInfoBean loginInfo;
    private Timer timer;
    private long startTime = 0;
    private HashMap<String, String> quanAttentionChangeMap = new HashMap<>();

    public LoginResultInfoBean getLoginInfo() {
        LoginResultInfoBean loginResultInfoBean = this.loginInfo;
        if (loginResultInfoBean == null || IsStringUtil.isEmpty(loginResultInfoBean.getUserID())) {
            this.loginInfo = getLoginInfoFromSp();
        }
        return this.loginInfo;
    }

    public void setLoginInfo(LoginResultInfoBean loginResultInfoBean) {
        this.loginInfo = loginResultInfoBean;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        if (!ISConstant.DEBUG_MODE && PhoneInfoUtil.checkGetRootAuth()) {
            ToastUtil.showToast(this, getString(R.string.phone_is_root) + getString(2131820745));
            ActivityController.finishAll();
            System.exit(0);
            return;
        }
        DebuggerUtils.checkDebuggableInNotDebugModel(this);
        super.onCreate();
        getApplicationContext();
        ISConstant.ISPT_PATH = getExternalFilesDir("ispt").getAbsolutePath();
        mContext = this;
        registerActivityLifecycleCallbacks(new IsActivityLifecycleCallbacks());
    }

    private boolean shouldInitMiPush() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses();
        String str = getApplicationInfo().processName;
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid && str.equals(runningAppProcessInfo.processName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initGallery() {
        ThemeConfig build = new ThemeConfig.Builder().setTitleBarBgColor(UIUtils.getColor(this, (int) R.color.zhuangtailan)).setCheckSelectedColor(UIUtils.getColor(this, (int) R.color.default_btn_bg)).setFabNornalColor(UIUtils.getColor(this, (int) R.color.default_btn_bg)).setFabPressedColor(UIUtils.getColor(this, (int) R.color.default_btn_bg)).build();
        String str = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/";
        FileSelect.init(new CoreConfig.Builder(this, new MyImageLoader(), build).setDebug(ISConstant.DEBUG_MODE).setTakePhotoFolder(new File(str)).setEditPhotoCacheFolder(new File(str)).setFunctionConfig(new FunctionConfig.Builder().setEnableCamera(true).setEnableEdit(false).setEnableCrop(false).setEnableRotate(true).setCropSquare(false).setEnablePreview(false).build()).build());
    }

    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        AGConnectServicesConfig.fromContext(context).overlayWith(new LazyInputStream(context) { // from class: com.example.is.ISApplication.1
            public InputStream get(Context context2) {
                try {
                    return context2.getAssets().open("agconnect-services.json");
                } catch (IOException unused) {
                    return null;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LoginResultInfoBean getLoginInfoFromSp() {
        LoginResultInfoBean loginResultInfoBean = new LoginResultInfoBean();
        String valueOf = String.valueOf(SPUtils.get(this, "schoolID", ""));
        String valueOf2 = String.valueOf(SPUtils.get(this, "userID", ""));
        String valueOf3 = String.valueOf(SPUtils.get(this, "phone", ""));
        String valueOf4 = String.valueOf(SPUtils.get(this, "userPassword", ""));
        String valueOf5 = String.valueOf(SPUtils.get(this, "encryptedPassword", ""));
        String valueOf6 = String.valueOf(SPUtils.get(this, "schoolName", ""));
        String valueOf7 = String.valueOf(SPUtils.get(this, "userName", ""));
        String valueOf8 = String.valueOf(SPUtils.get(this, "posname", ""));
        String valueOf9 = String.valueOf(SPUtils.get(this, "userType", ""));
        String valueOf10 = String.valueOf(SPUtils.get(this, "userRight", ""));
        String valueOf11 = String.valueOf(SPUtils.get(this, "schoolIP", ""));
        String valueOf12 = String.valueOf(SPUtils.get(this, "loginInterfaceIP", ""));
        String valueOf13 = String.valueOf(SPUtils.get(this, "navicolor", ""));
        String valueOf14 = String.valueOf(SPUtils.get(this, "btnColor", ""));
        String valueOf15 = String.valueOf(SPUtils.get(this, "photo", ""));
        String valueOf16 = String.valueOf(SPUtils.get(this, "version", "0"));
        String valueOf17 = String.valueOf(SPUtils.get(this, "udpateUrl", "http://app.ispt.com.cn/APP/ISandroid.apk"));
        String valueOf18 = String.valueOf(SPUtils.get(this, "versionPrompt", ""));
        boolean booleanValue = ((Boolean) SPUtils.get(this, "needUpdate", false)).booleanValue();
        String valueOf19 = String.valueOf(SPUtils.get(this, "wxBindingImg", ""));
        String valueOf20 = String.valueOf(SPUtils.get(this, "wxFlag", ""));
        String valueOf21 = String.valueOf(SPUtils.get(this, JThirdPlatFormInterface.KEY_TOKEN, ""));
        String valueOf22 = String.valueOf(SPUtils.get(this, "customIP", ""));
        int intValue = ((Integer) SPUtils.get(this, "vipFlag", 0)).intValue();
        String valueOf23 = String.valueOf(SPUtils.get(this, "chatType", ""));
        ArrayList<String> arrayList = (ArrayList) SPUtils.get(this, "ChatAd", (Object) null);
        String valueOf24 = String.valueOf(String.valueOf(SPUtils.get(this, "ChatAdStatus", "0")));
        String valueOf25 = String.valueOf(SPUtils.get(this, "AutoLoginChat", ""));
        String valueOf26 = String.valueOf(SPUtils.get(this, "chatPayMoney", ""));
        String valueOf27 = String.valueOf(SPUtils.get(this, "chatPhoto", ""));
        String valueOf28 = String.valueOf(SPUtils.get(this, "groupid", ""));
        long longValue = ((Long) SPUtils.get(this, "dbVersion_time", 0L)).longValue();
        String valueOf29 = String.valueOf(SPUtils.get(this, "homeUrl", ""));
        boolean booleanValue2 = ((Boolean) SPUtils.get(this, "contactVisibility", true)).booleanValue();
        ((Integer) SPUtils.get(this, "advertID", 0)).intValue();
        int intValue2 = ((Integer) SPUtils.get(this, "needShowAdvert", 0)).intValue();
        String valueOf30 = String.valueOf(SPUtils.get(this, "advertShowUrl", ""));
        int intValue3 = ((Integer) SPUtils.get(this, "repeatAdvert", 1)).intValue();
        loginResultInfoBean.setSchoolID(valueOf);
        loginResultInfoBean.setUserID(valueOf2);
        loginResultInfoBean.setPhone(valueOf3);
        loginResultInfoBean.setPassword(valueOf4);
        loginResultInfoBean.setEncryptedPassword(valueOf5);
        loginResultInfoBean.setSchoolName(valueOf6);
        loginResultInfoBean.setUserName(valueOf7);
        loginResultInfoBean.setPosname(valueOf8);
        loginResultInfoBean.setUserType(valueOf9);
        loginResultInfoBean.setUserRight(valueOf10);
        loginResultInfoBean.setUserImage(valueOf15);
        loginResultInfoBean.setChatID(valueOf + "_" + valueOf2);
        StringBuilder sb = new StringBuilder();
        sb.append(valueOf7);
        sb.append(valueOf9);
        loginResultInfoBean.setChatName(sb.toString());
        loginResultInfoBean.setVersion(valueOf16);
        loginResultInfoBean.setUpdateUrl(valueOf17);
        loginResultInfoBean.setVersionPrompt(valueOf18);
        loginResultInfoBean.setNeedUpdate(booleanValue);
        loginResultInfoBean.setGroupId(valueOf7 + valueOf28);
        if (ISConstant.DEBUG_MODE) {
            if ("http://app.ispt.com.cn:8084/isschool".equals(valueOf22)) {
                loginResultInfoBean.setSchoolIp(valueOf11);
                loginResultInfoBean.setLoginInterfaceIP(valueOf12);
            } else {
                loginResultInfoBean.setSchoolIp(valueOf22);
                loginResultInfoBean.setLoginInterfaceIP(valueOf22);
            }
        } else {
            loginResultInfoBean.setSchoolIp(valueOf11);
            loginResultInfoBean.setLoginInterfaceIP(valueOf12);
        }
        String schoolIp = loginResultInfoBean.getSchoolIp();
        if (schoolIp.contains("/isschool")) {
            schoolIp = schoolIp.replaceAll("/isschool", "");
        } else if (schoolIp.contains("/isedu")) {
            schoolIp = schoolIp.replaceAll("/isedu", "");
        }
        loginResultInfoBean.setWebServiceUrl(schoolIp + ISConstant.WEB_SERVER_METHOD);
        loginResultInfoBean.setNavicolor(valueOf13);
        loginResultInfoBean.setBtnColor(valueOf14);
        loginResultInfoBean.setWxBindingImg(valueOf19);
        loginResultInfoBean.setWxFlag(valueOf20);
        loginResultInfoBean.setToken(valueOf21);
        loginResultInfoBean.setLoginFlag(false);
        loginResultInfoBean.setIsVip(intValue);
        loginResultInfoBean.setChatPhoto(valueOf27);
        loginResultInfoBean.setChatType(valueOf23);
        loginResultInfoBean.setChatAd(arrayList);
        loginResultInfoBean.setChatAdStatus(valueOf24);
        loginResultInfoBean.setAutoLoginChat(valueOf25);
        loginResultInfoBean.setChatPayMoney(valueOf26);
        loginResultInfoBean.setVersionLastTime(longValue);
        loginResultInfoBean.setHomeUrl(valueOf29);
        loginResultInfoBean.setContactVisibility(booleanValue2);
        loginResultInfoBean.setNeedShowAdvert(intValue2);
        loginResultInfoBean.setAdvertshowUrl(valueOf30);
        loginResultInfoBean.setRepeatAdvert(intValue3);
        return loginResultInfoBean;
    }

    public static Context getContext() {
        return mContext;
    }

    public Timer getTimer() {
        return this.timer;
    }

    public long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class IsActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        boolean isRunInForeground;
        int mFinalCount;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        private IsActivityLifecycleCallbacks() {
            this.isRunInForeground = false;
            this.mFinalCount = 0;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof TabActivity) {
                this.isRunInForeground = false;
                requestWallowTime(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.mFinalCount++;
            if (EaseUI.getInstance().getNotifier() != null) {
                EaseUI.getInstance().getNotifier().reset();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            String str;
            if ((activity instanceof LoadActivity) || (activity instanceof PermissionActivity)) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            requestWallowTime(activity);
            String str2 = ISApplication.this.getLoginInfo().getSchoolID() + "_" + ISApplication.this.getLoginInfo().getUserID();
            boolean z = (String.valueOf(SPUtils.get(activity, "dbVersion_ID", "")).equals(str2) || str2.equals("_")) ? false : true;
            long versionLastTime = ISApplication.this.getLoginInfo().getVersionLastTime();
            if (versionLastTime <= 0) {
                return;
            }
            if (currentTimeMillis - versionLastTime < 14400000 ? z : true) {
                if (IsStringUtil.isEmpty(ISApplication.this.loginInfo.getSchoolIp())) {
                    str = ISUrlConstant.GET_VERSION_URL;
                } else {
                    str = ISApplication.this.loginInfo.getSchoolIp() + ISUrlConstant.GET_VERSION_URL_WITH_SCHOOL_IP;
                }
                AppUpdateUtil.getNewVersion(activity, str, ISApplication.this.loginInfo.getUserID(), ISApplication.this.loginInfo.getSchoolID(), false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            String userType = ((ISApplication) activity.getApplication()).getLoginInfo().getUserType();
            if (!AppInfoUtil.isAppOnForeground(activity) && this.isRunInForeground && "学生".equals(userType)) {
                long longValue = ((Long) SPUtils.get(activity, "residueUseTime", 0L)).longValue();
                long currentTimeMillis = ISApplication.this.startTime != 0 ? System.currentTimeMillis() : 0L;
                SPUtils.put(activity, "residueUseTime", Long.valueOf(longValue - (currentTimeMillis - ISApplication.this.startTime)));
                SPUtils.put(activity, "residueStartTime", Long.valueOf(ISApplication.this.startTime));
                SPUtils.put(activity, "residueEndTime", Long.valueOf(currentTimeMillis));
                if (ISApplication.this.timer != null) {
                    ISApplication.this.timer.cancel();
                }
                this.isRunInForeground = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i = this.mFinalCount - 1;
            this.mFinalCount = i;
            if (i == 0) {
                ToastUtil.showToast(ISApplication.this, ISApplication.this.getString(2131820745) + ISApplication.this.getString(R.string.app_enter_background));
            }
        }

        private void requestWallowTime(final Activity activity) {
            Class<?> cls;
            if (activity instanceof LoadActivity) {
                return;
            }
            LoginResultInfoBean loginInfo = ((ISApplication) activity.getApplication()).getLoginInfo();
            final String userID = loginInfo.getUserID();
            String userType = loginInfo.getUserType();
            final String schoolIp = loginInfo.getSchoolIp();
            final String schoolID = loginInfo.getSchoolID();
            if (AppInfoUtil.isAppOnForeground(activity) && !this.isRunInForeground && "学生".equals(userType)) {
                ISApplication.this.startTime = System.currentTimeMillis();
                long longValue = ((Long) SPUtils.get(activity, "residueStartTime", 0L)).longValue();
                long longValue2 = ((Long) SPUtils.get(activity, "residueEndTime", 0L)).longValue();
                try {
                    cls = Class.forName("com.example.is.activities.login.InputUserAndPasswordActvity").newInstance().getClass();
                } catch (Exception e) {
                    e.printStackTrace();
                    cls = null;
                }
                if (activity.getClass().equals(cls)) {
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("sl_id", schoolID);
                hashMap.put("userid", userID);
                hashMap.put("begintime", String.valueOf(longValue));
                hashMap.put("endtime", String.valueOf(longValue2));
                ISHttpUtils.post(schoolIp + ISUrlConstant.GET_WALLOW_TIME__URL_WITH_SCHOOL_IP, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.ISApplication.IsActivityLifecycleCallbacks.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str) {
                        try {
                            long parseLong = Long.parseLong(((AntiAddictionJsonBean) new Gson().fromJson(str, AntiAddictionJsonBean.class)).getRemainTime());
                            SPUtils.put(ISApplication.mContext, "residueStartTime", 0L);
                            SPUtils.put(ISApplication.mContext, "residueEndTime", 0L);
                            SPUtils.put(activity, "residueUseTime", Long.valueOf(parseLong));
                            IsActivityLifecycleCallbacks.this.parseResidue(activity, parseLong, schoolIp, schoolID, userID);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            IsActivityLifecycleCallbacks.this.parseResidue(activity, ((Long) SPUtils.get(activity, "residueUseTime", Long.valueOf((long) JConstants.DAY))).longValue(), schoolIp, schoolID, userID);
                        }
                    }

                    public void onFail(String str, String str2) {
                        IsActivityLifecycleCallbacks.this.parseResidue(activity, ((Long) SPUtils.get(activity, "residueUseTime", Long.valueOf((long) JConstants.DAY))).longValue(), schoolIp, schoolID, userID);
                    }

                    public void onFail(int i, String str) {
                        IsActivityLifecycleCallbacks.this.parseResidue(activity, ((Long) SPUtils.get(activity, "residueUseTime", Long.valueOf((long) JConstants.DAY))).longValue(), schoolIp, schoolID, userID);
                    }
                }, new Object[0]);
                this.isRunInForeground = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void parseResidue(final Activity activity, long j, final String str, final String str2, final String str3) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                if (i > 0) {
                    TimerTask timerTask = new TimerTask() { // from class: com.example.is.ISApplication.IsActivityLifecycleCallbacks.2
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            try {
                                ToastUtil.showToast(activity, (int) R.string.toast_use_time_over);
                                ActivityController.finishAll();
                                Intent intent = new Intent(activity, Class.forName("com.example.is.activities.login.InputUserAndPasswordActvity").newInstance().getClass());
                                intent.putExtra("isShowClose", false);
                                intent.putExtra(ISMsgConstant.INTENT_KEY_KICK_ALERT, false);
                                activity.startActivity(intent);
                                final long currentTimeMillis = System.currentTimeMillis();
                                long unused = ISApplication.this.startTime;
                                HashMap hashMap = new HashMap();
                                hashMap.put("sl_id", str2);
                                hashMap.put("userid", str3);
                                hashMap.put("begintime", String.valueOf(ISApplication.this.startTime));
                                hashMap.put("endtime", String.valueOf(currentTimeMillis));
                                ISHttpUtils.post(str + ISUrlConstant.GET_WALLOW_TIME__URL_WITH_SCHOOL_IP, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.ISApplication.IsActivityLifecycleCallbacks.2.1
                                    public void onCancelled() {
                                    }

                                    public void onFail(int i2, String str4) {
                                    }

                                    public void onFail(String str4, String str5) {
                                    }

                                    public void onProgress(double d) {
                                    }

                                    public void onSuccess(String str4) {
                                    }

                                    public void onFinish() {
                                        ISApplication.this.startTime = currentTimeMillis;
                                        SPUtils.put(activity, "residueUseTime", 0L);
                                    }
                                }, new Object[0]);
                                IsActivityLifecycleCallbacks.this.isRunInForeground = false;
                                cancel();
                                ISApplication.this.timer.cancel();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    };
                    ISApplication.this.timer = new Timer();
                    ISApplication.this.timer.schedule(timerTask, j, 5000L);
                    return;
                }
                return;
            }
            ToastUtil.showToast(activity, (int) R.string.toast_use_time_over);
            ActivityController.finishAll();
            try {
                Intent intent = new Intent(activity, Class.forName("com.example.is.activities.login.InputUserAndPasswordActvity").newInstance().getClass());
                intent.putExtra("isShowClose", false);
                intent.putExtra(ISMsgConstant.INTENT_KEY_KICK_ALERT, false);
                activity.startActivity(intent);
                this.isRunInForeground = false;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void checkLocalAuthFile(Activity activity) {
        if (IsStringUtil.isEmpty(String.valueOf(SPUtils.get(activity, "authorizationCode", "")))) {
            String readFileContent = ReadWriteFileUtils.readFileContent(ISConstant.ISPT_PATH + "padauthorizeation");
            if (IsStringUtil.isEmpty(readFileContent)) {
                return;
            }
            String[] split = readFileContent.trim().split(i.b);
            HashMap hashMap = new HashMap();
            for (String str : split) {
                if (!IsStringUtil.isEmpty(str) && str.contains("=")) {
                    String[] split2 = str.trim().split("=");
                    if (split2.length >= 2) {
                        String str2 = split2[0];
                        String str3 = split2[1];
                        if (!IsStringUtil.isEmpty(str2) && !IsStringUtil.isEmpty(str3)) {
                            hashMap.put(str2, str3);
                        }
                    }
                }
            }
            String str4 = (String) hashMap.get("mac");
            if (IsStringUtil.isEmpty(str4)) {
                return;
            }
            try {
                if (PhoneInfoUtil.getMacAddress(activity).equals(AESCodingUtils.aES128Decrypt(str4, "1qazxsw23edczxcv").replace("authorization", ""))) {
                    String str5 = (String) hashMap.get("authorizationCode");
                    if (IsStringUtil.isEmpty(str5)) {
                        return;
                    }
                    SPUtils.put(activity, "authorizationCode", str5);
                    SPUtils.put(activity, "authorizationFlag", 0);
                    String str6 = (String) hashMap.get("authorizationValidity");
                    if (IsStringUtil.isEmpty(str6)) {
                        return;
                    }
                    SPUtils.put(activity, "authorizationValidity", str6);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void checkAuthorizationTime(Activity activity) {
        SPUtils.put(activity, "authorizationLastTime", Long.valueOf(System.currentTimeMillis()));
        try {
            String replace = AESCodingUtils.aES128Decrypt(String.valueOf(SPUtils.get(activity, "authorizationValidity", "")), "1qazxsw23edczxcv").replace("authorization", "");
            int intValue = ((Integer) SPUtils.get(activity, "authorizationCheckNumber", 0)).intValue();
            SPUtils.put(activity, "authorizationCheckNumber", Integer.valueOf(intValue + 1));
            if (System.currentTimeMillis() - new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(replace).getTime() >= 0) {
                checkAuthorizationCode(activity);
            } else if (intValue >= 19) {
                checkAuthorizationCode(activity);
            }
        } catch (Exception e) {
            e.printStackTrace();
            checkAuthorizationCode(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAuthorizationCode(final Activity activity) {
        if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_PHONE_STATE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            PermissionDialog.showPermissionDialog(activity, getString(2131821569), new ISAlertDialog.OnClickListener() { // from class: com.example.is.ISApplication.2
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(activity).permission(new String[]{"android.permission.READ_PHONE_STATE", "android.permission.ACCESS_COARSE_LOCATION"}).onGranted(new Action() { // from class: com.example.is.ISApplication.2.2
                        public void onAction(List<String> list) {
                            ISApplication.this.requestAuthorization(activity);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.ISApplication.2.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(activity, new String[]{"android.permission.READ_PHONE_STATE"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(activity);
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(activity, 2131886361);
                                iSAlertDialog2.setTitle(2131822020);
                                iSAlertDialog2.setMessage(activity.getString(2131821560));
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.ISApplication.2.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.ISApplication.2.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.cancel();
                                    }
                                });
                                iSAlertDialog2.show();
                                return;
                            }
                            SPUtils.put(activity, "authorizationCheckNumber", 0);
                            ISApplication.this.showNoAuthorizationAlert(activity, activity.getString(2131821481));
                            ToastUtil.showToast(activity, 2131821560);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else {
            requestAuthorization(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestAuthorization(final Activity activity) {
        String valueOf = String.valueOf(SPUtils.get(activity, "authorizationCode", ""));
        String macAddress = PhoneInfoUtil.getMacAddress(activity);
        HashMap hashMap = new HashMap();
        hashMap.put("returnVal", valueOf);
        hashMap.put("mac", macAddress);
        hashMap.put("equipmentType", "pad");
        hashMap.put("appname", "isapp");
        ISHttpUtils.post(ISUrlConstant.AUTHORIZATION_CODE_URL, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.ISApplication.3
            public void onCancelled() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                String str2;
                AuthorizationAPPJsonBean authorizationAPPJsonBean = (AuthorizationAPPJsonBean) new Gson().fromJson(str, AuthorizationAPPJsonBean.class);
                if ("0".equals(authorizationAPPJsonBean.getState())) {
                    String deadLine = authorizationAPPJsonBean.getDeadLine();
                    String returnVal = authorizationAPPJsonBean.getReturnVal();
                    SPUtils.put(activity, "authorizationCode", returnVal);
                    String str3 = "authorizationCode=" + returnVal + i.b;
                    try {
                        str3 = str3 + "mac=" + AESCodingUtils.encryptToAES128("authorization" + PhoneInfoUtil.getMacAddress(activity), "1qazxsw23edczxcv") + i.b;
                        String encryptToAES128 = AESCodingUtils.encryptToAES128("authorization" + deadLine, "1qazxsw23edczxcv");
                        SPUtils.put(activity, "authorizationValidity", encryptToAES128);
                        str2 = str3 + "authorizationValidity=" + encryptToAES128 + i.b;
                    } catch (Exception e) {
                        e.printStackTrace();
                        str2 = str3;
                    }
                    ReadWriteFileUtils.writeContentToFile(ISConstant.ISPT_PATH, "padauthorizeation", str2);
                    SPUtils.put(activity, "authorizationFlag", 0);
                    if (ISApplication.dialog != null) {
                        ISApplication.dialog.dismiss();
                    }
                    Log.e("cjqlog", "onSuccess 授权成功");
                    return;
                }
                SPUtils.get(activity, "authorizationFlag", 1);
                ISApplication.this.showNoAuthorizationAlert(activity, authorizationAPPJsonBean.getMsg());
            }

            public void onFail(String str, String str2) {
                if (!IsStringUtil.isEmpty(String.valueOf(SPUtils.get(activity, "authorizationCode", "")))) {
                    if (ISApplication.dialog != null) {
                        ISApplication.dialog.dismiss();
                        return;
                    }
                    return;
                }
                ISApplication iSApplication = ISApplication.this;
                Activity activity2 = activity;
                iSApplication.showNoAuthorizationAlert(activity2, activity2.getString(2131821481));
            }

            public void onFail(int i, String str) {
                if (!IsStringUtil.isEmpty(String.valueOf(SPUtils.get(activity, "authorizationCode", "")))) {
                    if (ISApplication.dialog != null) {
                        ISApplication.dialog.dismiss();
                        return;
                    }
                    return;
                }
                ISApplication iSApplication = ISApplication.this;
                Activity activity2 = activity;
                iSApplication.showNoAuthorizationAlert(activity2, activity2.getString(2131821481));
            }

            public void onFinish() {
                if (ISApplication.progressDialog != null) {
                    ISApplication.progressDialog.dismiss();
                }
                SPUtils.put(activity, "authorizationCheckNumber", 0);
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNoAuthorizationAlert(Activity activity, String str) {
        ISAlertDialog iSAlertDialog = dialog;
        if (iSAlertDialog == null) {
            createNoAuthorizationAlert(activity);
            dialog.setMessage(str);
            dialog.show();
        } else if (!iSAlertDialog.isShowing()) {
            dialog.setMessage(str);
            dialog.show();
        } else if (str.equals(dialog.getMessage())) {
        } else {
            dialog.setMessage(str);
        }
    }

    private void createNoAuthorizationAlert(final Activity activity) {
        if (dialog != null) {
            return;
        }
        ISAlertDialog iSAlertDialog = new ISAlertDialog(activity, 2131886361);
        dialog = iSAlertDialog;
        iSAlertDialog.setTitle(getString(2131820695));
        dialog.setPositiveButton(2131821674, new ISAlertDialog.OnClickListener() { // from class: com.example.is.ISApplication.4
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                ISApplication.this.checkAuthorizationCode(activity);
                if (ISApplication.progressDialog == null) {
                    ProgressDialog unused = ISApplication.progressDialog = new ProgressDialog(activity, 3);
                }
                ISApplication.progressDialog.setMessage(ISApplication.this.getString(2131821266));
                ISApplication.progressDialog.setCancelable(false);
                ISApplication.progressDialog.show();
            }
        });
        dialog.setNegativeButton(2131820877, new ISAlertDialog.OnClickListener() { // from class: com.example.is.ISApplication.5
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                Calendar calendar = Calendar.getInstance();
                int i = calendar.get(1);
                int i2 = calendar.get(5);
                ISApplication iSApplication = ISApplication.this;
                Activity activity2 = activity;
                iSApplication.back_home(activity2, String.valueOf(i) + (calendar.get(2) + 1) + i2);
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.ISApplication.6
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (ISApplication.dialog != null) {
                    ISAlertDialog unused = ISApplication.dialog = null;
                }
            }
        });
        dialog.setCloseViewVisible(false);
        dialog.setCancelable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void back_home(final Activity activity, String str) {
        final String md5Coding = MDCodingUtil.md5Coding("ispad" + str);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(R.string.alert_quit);
        final View inflate = LayoutInflater.from(activity).inflate(R.layout.back_home_layout, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.back_home_ed);
        builder.setView(inflate);
        editText.setInputType(0);
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.ISApplication.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                EditText editText2 = editText;
                editText2.setSelection(editText2.getText().toString().length());
                if (KeyboardUtil.keyboardView != null) {
                    KeyboardUtil.showKeyboard();
                    return false;
                }
                new KeyboardUtil(inflate, activity, editText);
                KeyboardUtil.showKeyboard();
                return false;
            }
        });
        builder.setNegativeButton(2131820897, new DialogInterface.OnClickListener() { // from class: com.example.is.ISApplication.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                String obj = editText.getText().toString();
                String substring = md5Coding.substring(0, 6);
                if (!obj.equals("")) {
                    if (obj.equals(substring)) {
                        ISConstant.SHOW_NAR = true;
                        PhoneInfoUtil.showBar(activity);
                        BlockAppUtil.startSanAPK(activity, "com.xckj.blockapp", "http://app.ispt.com.cn/APP/block.apk");
                    } else {
                        ToastUtil.showToast(activity, (int) R.string.pwd_error_and_try_again);
                    }
                } else {
                    ToastUtil.showToast(activity, (int) R.string.pwd_empty_and_entry);
                }
                KeyboardUtil.keyboardView = null;
            }
        });
        builder.setPositiveButton(2131820797, new DialogInterface.OnClickListener() { // from class: com.example.is.ISApplication.9
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                KeyboardUtil.keyboardView = null;
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    public HashMap<String, String> getQuanAttentionChangeMap() {
        return this.quanAttentionChangeMap;
    }
}