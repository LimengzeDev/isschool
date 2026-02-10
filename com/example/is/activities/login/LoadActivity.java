package com.example.is.activities.login;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.R;
import com.example.is.activities.setting.ChangePsdActivity;
import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.presenter.LoadPresenter;
import com.example.is.utils.net.AppUpdateUtil;
import com.example.is.utils.net.BlockAppUtil;
import com.example.is.utils.tool.ServeTacticsUtil;
import com.example.is.utils.tool.phoneOperation.PhoneOperationUtil;
import com.example.is.view.ILoadView;
import com.mob.MobSDK;
import com.mob.OperationCallback;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.NaviBarUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseMVPActivity;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class LoadActivity extends BaseMVPActivity<ILoadView, LoadPresenter> implements ILoadView {
    private static final String FLAG_ONE_SCHOOL_USERS = "2";
    private static final String FLAG_ONE_USER = "1";
    private static final String FLAG_RESULT_ERROR = "0";
    private static final String FLAG_RESULT_OK = "1";
    private static final String FLAG_USERS_PHONE_LOGIN = "3";
    private static final String FLAG_USERS_STUDENT_LOGIN = "5";
    private static final String FLAG_USERS_TEACHER_LOGIN = "4";
    private static final String FLAG_USER_PASSWORD_ERROR = "0";
    private static final String KEY_FLAG = "flag";
    private static final String KEY_MSG = "msg";
    private static final String KEY_NEED_CHANGE_PWD = "errorPswCheck";
    private Intent extraIntent;
    private String intentPassword;
    private String intentSchoolId;
    private String intentUserId;
    private int debugIPMode = 0;
    private InputLoginInfoBean loginInfo = new InputLoginInfoBean();

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(final Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        StatusBarUtil.initLoadSystemBar(this);
        setContentView(R.layout.load_image);
        Intent intent = getIntent();
        if (!isTaskRoot() && intent != null) {
            String action = intent.getAction();
            if (intent.hasCategory("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(action)) {
                finish();
                return;
            }
        }
        if (intent != null) {
            this.intentSchoolId = intent.getStringExtra("schoolID");
            this.intentUserId = intent.getStringExtra("userId");
            this.intentPassword = intent.getStringExtra("userPassword");
            if (!IsStringUtil.isEmpty(this.intentUserId) && !IsStringUtil.isEmpty(this.intentPassword)) {
                this.loginInfo.setLoginInputID(this.intentUserId);
                this.loginInfo.setPassword(this.intentPassword);
                if (!IsStringUtil.isEmpty(this.intentSchoolId)) {
                    this.loginInfo.setSchoolId(this.intentSchoolId);
                }
                ((LoadPresenter) this.p).sendToGetLoginFlag(this.loginInfo);
                return;
            }
        }
        if (!((Boolean) SPUtils.get(this, "isAgreeTactics", false)).booleanValue()) {
            ServeTacticsUtil.showServeTacticsAlert(this, null, new ServeTacticsUtil.ServeTacticsCallBack() { // from class: com.example.is.activities.login.LoadActivity.1
                @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                public void onSuccess() {
                    LoadActivity.this.startLoad(bundle);
                }

                @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                public void onFailed() {
                    LoadActivity.this.finish();
                }
            });
            return;
        }
        MobSDK.submitPolicyGrantResult(true, (OperationCallback) null);
        startLoad(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startLoad(Bundle bundle) {
        if (bundle != null) {
            this.extraIntent = (Intent) bundle.getParcelable("jumpIntent");
        } else {
            this.extraIntent = (Intent) getIntent().getParcelableExtra("jumpIntent");
        }
        NaviBarUtil.initSystemBar(this);
        getSPInfoAndLogin();
    }

    protected void onResume() {
        super.onResume();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("jumpIntent", this.extraIntent);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.ILoadView
    public void getSPInfoAndLogin() {
        String valueOf = String.valueOf(SPUtils.get(this, JThirdPlatFormInterface.KEY_TOKEN, ""));
        String valueOf2 = String.valueOf(SPUtils.get(this, "schoolID", ""));
        final String valueOf3 = String.valueOf(SPUtils.get(this, "userID", ""));
        String valueOf4 = String.valueOf(SPUtils.get(this, "phone", ""));
        String valueOf5 = String.valueOf(SPUtils.get(this, "userPassword", ""));
        String valueOf6 = String.valueOf(SPUtils.get(this, "encryptedPassword", ""));
        final String valueOf7 = String.valueOf(SPUtils.get(this, "loginInputId", ""));
        String valueOf8 = String.valueOf(SPUtils.get(this, "loginInterfaceIP", ""));
        this.loginInfo.setAPPVersion(AppInfoUtil.getVersionName(this));
        this.loginInfo.setSchoolId(valueOf2);
        this.loginInfo.setLoginInputID(valueOf7);
        this.loginInfo.setPassword(valueOf5);
        this.loginInfo.setEncryptedPassword(valueOf6);
        this.loginInfo.setUserId(valueOf3);
        this.loginInfo.setPhone(valueOf4);
        this.loginInfo.setToken(valueOf);
        this.loginInfo.setLoginInterfaceIP(valueOf8);
        if (IsStringUtil.isEmpty(valueOf) || IsStringUtil.isEmpty(valueOf8)) {
            runOnUiThread(new Runnable() { // from class: com.example.is.activities.login.LoadActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    SPUtils.put(LoadActivity.this, "loginFlag", false);
                    if (IsStringUtil.isEmpty(valueOf3) || IsStringUtil.isEmpty(valueOf7)) {
                        LoadActivity.this.gotoLoginActivity("", "");
                    } else {
                        LoadActivity.this.loginFail(R.string.please_relogin);
                    }
                    LoadActivity.this.finish();
                }
            });
        } else {
            ((LoadPresenter) this.p).sendToGetConfig(this.loginInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.ILoadView
    public void getLoginFlag(LoginGetFlagJsonBean loginGetFlagJsonBean) {
        LoginGetFlagJsonBean.LoginUserInfoBean loginUserInfoBean;
        if (loginGetFlagJsonBean == null) {
            hideLoading();
            showToastMsg(2131821470);
            gotoLoginActivity("", "");
            return;
        }
        String flag = loginGetFlagJsonBean.getFlag();
        if (IsStringUtil.isEmpty(flag)) {
            hideLoading();
            showToastMsg(2131821470);
            gotoLoginActivity("", "");
        } else if ("0".equals(flag)) {
            hideLoading();
            if (IsStringUtil.isEmpty(loginGetFlagJsonBean.getMsg())) {
                ToastUtil.showToast(this, (int) R.string.loginError);
            } else {
                ToastUtil.showToast(this, loginGetFlagJsonBean.getMsg());
            }
            gotoLoginActivity("", "");
        } else if ("1".equals(flag)) {
            if (loginGetFlagJsonBean.getResult() == null || loginGetFlagJsonBean.getResult().size() <= 0 || (loginUserInfoBean = loginGetFlagJsonBean.getResult().get(0)) == null) {
                return;
            }
            this.loginInfo.setSchoolId(String.valueOf(loginUserInfoBean.getSchoolid()));
            this.loginInfo.setUserId(String.valueOf(loginUserInfoBean.getUserid()));
            this.loginInfo.setPhone(String.valueOf(loginUserInfoBean.getTel()));
            this.loginInfo.setToken(loginGetFlagJsonBean.getToken());
            this.loginInfo.setLoginInterfaceIP(String.valueOf(loginUserInfoBean.getWebServerHttp()));
            if (!IsStringUtil.isEmpty(loginUserInfoBean.getMixPassword())) {
                this.loginInfo.setEncryptedPassword(loginUserInfoBean.getMixPassword());
            }
            if (IsStringUtil.isEmpty(this.loginInfo.getSchoolId())) {
                showToastMsg(2131821470);
            } else {
                ((LoadPresenter) this.p).sendToGetConfig(this.loginInfo);
            }
        } else if ("2".equals(flag) || "3".equals(flag) || "4".equals(flag) || FLAG_USERS_STUDENT_LOGIN.equals(flag)) {
            Iterator<LoginGetFlagJsonBean.LoginUserInfoBean> it = loginGetFlagJsonBean.getResult().iterator();
            while (it.hasNext()) {
                LoginGetFlagJsonBean.LoginUserInfoBean next = it.next();
                if (next.getSchoolid().equals(this.intentSchoolId)) {
                    this.loginInfo.setSchoolId(String.valueOf(next.getSchoolid()));
                    this.loginInfo.setUserId(String.valueOf(next.getUserid()));
                    this.loginInfo.setPhone(String.valueOf(next.getTel()));
                    this.loginInfo.setToken(loginGetFlagJsonBean.getToken());
                    this.loginInfo.setLoginInterfaceIP(String.valueOf(next.getWebServerHttp()));
                    if (!IsStringUtil.isEmpty(next.getMixPassword())) {
                        this.loginInfo.setEncryptedPassword(next.getMixPassword());
                    }
                    if (!IsStringUtil.isEmpty(this.loginInfo.getSchoolId())) {
                        ((LoadPresenter) this.p).sendToGetConfig(this.loginInfo);
                        return;
                    }
                }
            }
            showToastMsg(R.string.login_user_without_slid);
            gotoLoginActivity(this.intentUserId, this.intentPassword);
        } else {
            hideLoading();
            showToastMsg(2131821624);
            gotoLoginActivity("", "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public LoadPresenter m74createPersenter() {
        return new LoadPresenter(this);
    }

    @Override // com.example.is.view.ILoadView
    public void loginFail(final int i) {
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.login.LoadActivity.3
            @Override // java.lang.Runnable
            public void run() {
                LoadActivity.this.hideLoading();
                LoadActivity.this.showToastMsg(i);
                String userId = LoadActivity.this.loginInfo.getUserId();
                String loginInputID = LoadActivity.this.loginInfo.getLoginInputID();
                String password = LoadActivity.this.loginInfo.getPassword();
                String phone = LoadActivity.this.loginInfo.getPhone();
                if (IsStringUtil.isEmpty(password)) {
                    password = "";
                }
                if (IsStringUtil.isEmpty(userId)) {
                    LoadActivity.this.gotoLoginActivity("", "");
                } else if (userId.contains("F")) {
                    if (BaseStringUtil.isNumeric(phone)) {
                        LoadActivity.this.gotoLoginActivity(phone, password);
                    } else {
                        LoadActivity.this.gotoLoginActivity("", "");
                    }
                } else {
                    LoadActivity loadActivity = LoadActivity.this;
                    if (!IsStringUtil.isEmpty(loginInputID)) {
                        userId = loginInputID;
                    }
                    loadActivity.gotoLoginActivity(userId, password);
                }
                LoadActivity.this.finish();
            }
        });
    }

    @Override // com.example.is.view.ILoadView
    public void loginFail(final String str) {
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.login.LoadActivity.4
            @Override // java.lang.Runnable
            public void run() {
                LoadActivity.this.hideLoading();
                LoadActivity.this.showToastMsg(str);
                String userId = LoadActivity.this.loginInfo.getUserId();
                String loginInputID = LoadActivity.this.loginInfo.getLoginInputID();
                String password = LoadActivity.this.loginInfo.getPassword();
                String phone = LoadActivity.this.loginInfo.getPhone();
                if (IsStringUtil.isEmpty(userId) || IsStringUtil.isEmpty(password)) {
                    LoadActivity.this.gotoLoginActivity("", "");
                } else if (userId.contains("F")) {
                    if (BaseStringUtil.isNumeric(phone)) {
                        LoadActivity.this.gotoLoginActivity(phone, password);
                    } else {
                        LoadActivity.this.gotoLoginActivity("", "");
                    }
                } else {
                    LoadActivity loadActivity = LoadActivity.this;
                    if (!IsStringUtil.isEmpty(loginInputID)) {
                        userId = loginInputID;
                    }
                    loadActivity.gotoLoginActivity(userId, password);
                }
                LoadActivity.this.finish();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.ILoadView
    public void getLoginConfig(final Map<String, Object> map) {
        if (map == null) {
            loginFail(2131821470);
            return;
        }
        String valueOf = String.valueOf(map.get(KEY_FLAG));
        if (IsStringUtil.isEmpty(valueOf)) {
            loginFail(2131821470);
            return;
        }
        String valueOf2 = String.valueOf(map.get(KEY_NEED_CHANGE_PWD));
        if (!IsStringUtil.isEmpty(valueOf2) && "1".equals(valueOf2)) {
            hideLoading();
            String valueOf3 = String.valueOf(map.get("msg"));
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(valueOf3);
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.LoadActivity.5
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    String valueOf4 = IsStringUtil.isEmpty(String.valueOf(map.get("webserverhttp"))) ? String.valueOf(map.get("webserverhttp")) : "http://app.ispt.com.cn:8084/isschool";
                    if (ISConstant.DEBUG_MODE) {
                        String valueOf5 = String.valueOf(SPUtils.get(LoadActivity.this, "customIP", ""));
                        if (!IsStringUtil.isEmpty(valueOf5) && !"http://app.ispt.com.cn:8084/isschool".equals(valueOf5) && valueOf5.endsWith("/isschool")) {
                            valueOf4 = valueOf5;
                        }
                    }
                    Intent intent = new Intent((Context) LoadActivity.this, (Class<?>) ChangePsdActivity.class);
                    intent.putExtra("schoolIp", valueOf4);
                    intent.putExtra("schoolId", LoadActivity.this.loginInfo.getSchoolId());
                    intent.putExtra("userId", LoadActivity.this.loginInfo.getUserId());
                    intent.putExtra("oldPwd", LoadActivity.this.loginInfo.getPassword());
                    intent.putExtra("needShowOldPwd", false);
                    LoadActivity.this.startActivities(new Intent[]{new Intent((Context) LoadActivity.this, (Class<?>) InputUserAndPasswordActvity.class), intent});
                    LoadActivity.this.finish();
                }
            });
            iSAlertDialog.show();
            return;
        }
        valueOf.hashCode();
        if (valueOf.equals("0")) {
            loginFail(String.valueOf(map.get("msg")));
        } else if (valueOf.equals("1")) {
            ((LoadPresenter) this.p).saveLoginInfo(this.loginInfo, map);
        } else {
            loginFail(2131821624);
        }
    }

    @Override // com.example.is.view.ILoadView
    public void loginSuccess() {
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.login.LoadActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent((Context) LoadActivity.this, Class.forName("com.example.is.activities.TabActivity").newInstance().getClass());
                    if (LoadActivity.this.extraIntent != null) {
                        LoadActivity.this.startActivities(new Intent[]{intent, LoadActivity.this.extraIntent});
                    } else {
                        try {
                            LoadActivity.this.startActivity(intent);
                        } catch (ActivityNotFoundException unused) {
                            ToastUtil.showToast(LoadActivity.this, 2131820715);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                LoadActivity.this.finish();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean checkBlockAppVersion() {
        float blockAppVersion = getBlockAppVersion();
        float assetsBlockAppVersion = getAssetsBlockAppVersion();
        if (blockAppVersion == 0.0f || assetsBlockAppVersion > blockAppVersion) {
            if (Boolean.valueOf(copyApkFromAssets(this, "block.apk", Environment.getExternalStorageDirectory().getAbsolutePath() + "/block.apk")).booleanValue()) {
                AppUpdateUtil.installApk(this, Environment.getExternalStorageDirectory().getAbsolutePath() + "/block.apk", String.valueOf(blockAppVersion), "com.xckj.blockapp");
                PhoneOperationUtil.getInstance().controlPhoneBlock(this, false);
            }
            return false;
        }
        return true;
    }

    private float getBlockAppVersion() {
        try {
            return Float.parseFloat(getPackageManager().getPackageInfo("com.xckj.blockapp", 1).versionName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private float getAssetsBlockAppVersion() {
        if (Boolean.valueOf(copyApkFromAssets(this, "block.apk", Environment.getExternalStorageDirectory().getAbsolutePath() + "/block.apk")).booleanValue()) {
            PackageInfo packageArchiveInfo = getPackageManager().getPackageArchiveInfo(Environment.getExternalStorageDirectory().getAbsolutePath() + "/block.apk", 1);
            if (packageArchiveInfo != null) {
                return Float.parseFloat(packageArchiveInfo.versionName);
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean copyApkFromAssets(Context context, String str, String str2) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821570), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.LoadActivity.7
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(LoadActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.activities.login.LoadActivity.7.2
                        public void onAction(List<String> list) {
                        }
                    }).onDenied(new Action() { // from class: com.example.is.activities.login.LoadActivity.7.1
                        public void onAction(List<String> list) {
                            if (list.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(LoadActivity.this);
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(LoadActivity.this, 2131886361);
                                iSAlertDialog2.setTitle(2131822020);
                                iSAlertDialog2.setMessage(LoadActivity.this.getString(2131821570));
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.LoadActivity.7.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                        ActivityController.finishAll();
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.LoadActivity.7.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.cancel();
                                        ActivityController.finishAll();
                                    }
                                });
                                iSAlertDialog2.show();
                            }
                        }
                    }).start();
                }
            }, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.LoadActivity.8
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    ActivityController.finishAll();
                }
            });
        }
        try {
            InputStream open = context.getAssets().open(str);
            File file = new File(str2);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.close();
                    open.close();
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean checkKeyboardAppVersion() {
        float keyboardAppVersion = getKeyboardAppVersion();
        float assetsKeyboardAppVersion = getAssetsKeyboardAppVersion();
        if (keyboardAppVersion == 0.0f || assetsKeyboardAppVersion > keyboardAppVersion) {
            if (Boolean.valueOf(copyApkFromAssets(this, "app_google_pinyin.apk", Environment.getExternalStorageDirectory().getAbsolutePath() + "/app_google_pinyin.apk")).booleanValue()) {
                AppUpdateUtil.installApk(this, Environment.getExternalStorageDirectory().getAbsolutePath() + "/app_google_pinyin.apk", String.valueOf(keyboardAppVersion), "com.xckj.ime.googlepinyin");
                return false;
            }
            return false;
        }
        return true;
    }

    private float getKeyboardAppVersion() {
        try {
            return Float.parseFloat(getPackageManager().getPackageInfo("com.xckj.ime.googlepinyin", 1).versionName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private float getAssetsKeyboardAppVersion() {
        if (Boolean.valueOf(copyApkFromAssets(this, "app_google_pinyin.apk", Environment.getExternalStorageDirectory().getAbsolutePath() + "/app_google_pinyin.apk")).booleanValue()) {
            PackageInfo packageArchiveInfo = getPackageManager().getPackageArchiveInfo(Environment.getExternalStorageDirectory().getAbsolutePath() + "/app_google_pinyin.apk", 1);
            if (packageArchiveInfo != null) {
                return Float.parseFloat(packageArchiveInfo.versionName);
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
        if (r0 != 1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean initPadEnvironment() {
        boolean z;
        int applicationEnabledSetting;
        List<String> homes = getHomes();
        if (homes != null && homes.size() != 0) {
            if (homes.size() == 1) {
                if (!"com.xckj.blockapp".equals(homes.get(0))) {
                    String str = homes.get(0);
                    if (BlockAppUtil.isAppInstall(this, str)) {
                        int applicationEnabledSetting2 = getPackageManager().getApplicationEnabledSetting(str);
                        if (applicationEnabledSetting2 != 0) {
                        }
                    }
                }
            }
            z = false;
            String settingPackageName = getSettingPackageName();
            boolean z2 = IsStringUtil.isEmpty(settingPackageName) || !(!BlockAppUtil.isAppInstall(this, settingPackageName) || (applicationEnabledSetting = getPackageManager().getApplicationEnabledSetting(settingPackageName)) == 0 || applicationEnabledSetting == 1);
            if (z || !z2) {
                if (BlockAppUtil.isAppInstall(this, "com.xckj.blockapp")) {
                    return PhoneOperationUtil.getInstance().controlPhoneBlock(this, false);
                }
                if (Boolean.valueOf(copyApkFromAssets(this, "block.apk", Environment.getExternalStorageDirectory().getAbsolutePath() + "/block.apk")).booleanValue()) {
                    AppUpdateUtil.installApk(this, Environment.getExternalStorageDirectory().getAbsolutePath() + "/block.apk", "0.1", "com.xckj.blockapp");
                    return PhoneOperationUtil.getInstance().controlPhoneBlock(this, false);
                }
                return false;
            }
            return true;
        }
        z = true;
        String settingPackageName2 = getSettingPackageName();
        if (IsStringUtil.isEmpty(settingPackageName2)) {
            if (z) {
            }
            if (BlockAppUtil.isAppInstall(this, "com.xckj.blockapp")) {
            }
        }
        if (z) {
        }
        if (BlockAppUtil.isAppInstall(this, "com.xckj.blockapp")) {
        }
    }

    private List<String> getHomes() {
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        List<ResolveInfo> queryIntentActivities = getPackageManager().queryIntentActivities(intent, 65536);
        if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
            for (int i = 0; i < queryIntentActivities.size(); i++) {
                if (queryIntentActivities.get(i) != null && queryIntentActivities.get(i).activityInfo != null) {
                    arrayList.add(queryIntentActivities.get(i).activityInfo.packageName);
                }
            }
        }
        return arrayList;
    }

    private String getSettingPackageName() {
        List<ResolveInfo> queryIntentActivities = getPackageManager().queryIntentActivities(new Intent("android.settings.SETTINGS"), 65536);
        return (queryIntentActivities == null || queryIntentActivities.size() <= 0 || queryIntentActivities.get(0).activityInfo == null) ? "" : queryIntentActivities.get(0).activityInfo.packageName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean initKeyboardEnvironment() {
        if ("com.xckj.ime.googlepinyin".equals(getDefaultInputMethodPkgName())) {
            return true;
        }
        if (BlockAppUtil.isAppInstall(this, "com.xckj.ime.googlepinyin")) {
            return setDefaultKeyBoard("com.xckj.ime.googlepinyin");
        }
        if (Boolean.valueOf(copyApkFromAssets(this, "app_google_pinyin.apk", Environment.getExternalStorageDirectory().getAbsolutePath() + "/app_google_pinyin.apk")).booleanValue()) {
            AppUpdateUtil.installApk(this, Environment.getExternalStorageDirectory().getAbsolutePath() + "/app_google_pinyin.apk", "0.1", "com.xckj.ime.googlepinyin");
            return setDefaultKeyBoard("com.xckj.ime.googlepinyin");
        }
        return false;
    }

    private String getDefaultInputMethodPkgName() {
        String string = Settings.Secure.getString(getContentResolver(), "default_input_method");
        if (IsStringUtil.isEmpty(string)) {
            return null;
        }
        return string.split("/")[0];
    }

    private boolean setDefaultKeyBoard(String str) {
        try {
            String[] inputMethodIdList = getInputMethodIdList();
            if (inputMethodIdList != null && inputMethodIdList.length != 0) {
                String str2 = "";
                for (String str3 : inputMethodIdList) {
                    if (str3.toLowerCase().contains(str.toLowerCase())) {
                        str2 = str3;
                    }
                }
                if (str2.equals("")) {
                    return false;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    ((InputMethodManager) getApplicationContext().getSystemService("input_method")).showInputMethodPicker();
                    return false;
                }
                return Settings.Secure.putString(getContentResolver(), "default_input_method", str2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public String[] getInputMethodIdList() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || inputMethodManager.getInputMethodList() == null) {
            return new String[0];
        }
        String[] strArr = new String[inputMethodManager.getInputMethodList().size()];
        for (int i = 0; i < inputMethodManager.getInputMethodList().size(); i++) {
            strArr[i] = inputMethodManager.getInputMethodList().get(i).getId();
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void gotoLoginActivity(String str, String str2) {
        try {
            Intent intent = new Intent((Context) this, Class.forName("com.example.is.activities.login.InputUserAndPasswordActvity").newInstance().getClass());
            intent.putExtra("isShowClose", false);
            intent.putExtra(ISMsgConstant.INTENT_KEY_KICK_ALERT, false);
            intent.putExtra(ISMsgConstant.INTENT_KEY_USERID, str);
            intent.putExtra(ISMsgConstant.INTENT_KEY_PWD, str2);
            try {
                startActivity(intent);
                finish();
            } catch (ActivityNotFoundException unused) {
                ToastUtil.showToast(this, 2131820715);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}