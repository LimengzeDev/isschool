package com.example.is.utils.net;

import android.app.Activity;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import com.example.is.BuildConfig;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.GetVersionAndColorJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.service.SysDownloadReceiver;
import com.example.is.utils.net.http.DownloadCallBack;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.ServeTacticsUtil;
import com.google.gson.Gson;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.AlertUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.ActivityController;
import com.xckj.httplibrary.CommonHttpCallback;
import java.io.File;
import java.util.HashMap;

public class AppUpdateUtil {
    private static BroadcastReceiver broadcastReceiver = null;
    private static long downloadId = 0;
    private static ProgressDialog downloadProgressDilaog = null;
    private static boolean isRegisterReceiver = false;
    private static ProgressDialog progressDialog;

    private static String getDownloadPath(String str) {
        String str2 = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/update/";
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str2 + str;
    }

    public static void showUpdateAlert(final Activity activity, final String str, final String str2, final float f, final String str3, final boolean z) {
        final String downloadPath = getDownloadPath("isapp_" + f + ".apk");
        if (new File(downloadPath).exists()) {
            new File(downloadPath).delete();
        }
        ISAlertDialog iSAlertDialog = new ISAlertDialog(activity, 2131886361);
        iSAlertDialog.setTitle((int) R.string.updateAlert);
        iSAlertDialog.setMessage(str2);
        iSAlertDialog.setPositiveButton((int) R.string.app_update, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.net.AppUpdateUtil.1
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                if (Build.VERSION.SDK_INT >= 30) {
                    AppUpdateUtil.gotoDownload(activity, str, str2, f, str3, z, downloadPath);
                } else {
                    AppUpdateUtil.gotoDownload(activity, str, str2, f, str3, z, downloadPath);
                }
            }
        });
        if (z) {
            iSAlertDialog.setNegativeButton((int) R.string.app_noupdate, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.net.AppUpdateUtil.2
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    ActivityController.finishAll();
                }
            });
            iSAlertDialog.setCloseViewVisible(false);
        } else {
            iSAlertDialog.setNegativeButton((int) R.string.app_noupdate, (ISAlertDialog.OnClickListener) null);
        }
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gotoDownload(final Activity activity, String str, String str2, float f, String str3, boolean z, String str4) {
        DownloadManager downloadManager = (DownloadManager) activity.getSystemService("download");
        long j = downloadId;
        if (j != 0) {
            try {
                downloadManager.remove(j);
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
        if (!isRegisterReceiver) {
            activity.registerReceiver(new SysDownloadReceiver(), new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
            isRegisterReceiver = true;
        }
        Uri parse = Uri.parse(str3);
        if (Build.VERSION.SDK_INT >= 24) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().build());
        }
        DownloadManager.Request request = new DownloadManager.Request(parse);
        request.setAllowedNetworkTypes(3);
        request.setNotificationVisibility(1);
        request.setDestinationUri(Uri.fromFile(new File(str4)));
        Log.e("cjqlog", "onAction " + str4);
        request.allowScanningByMediaScanner();
        request.setTitle("ischool更新下载");
        if (Build.VERSION.SDK_INT >= 24) {
            request.setRequiresDeviceIdle(false);
            request.setRequiresCharging(false);
        }
        long enqueue = downloadManager.enqueue(request);
        downloadId = enqueue;
        listener(activity, enqueue, str4, String.valueOf(f));
        ToastUtil.showToast(activity, (int) R.string.download_start);
        if (z) {
            activity.runOnUiThread(new Runnable() { // from class: com.example.is.utils.net.AppUpdateUtil.3
                @Override // java.lang.Runnable
                public void run() {
                    if (AppUpdateUtil.progressDialog == null) {
                        ProgressDialog unused = AppUpdateUtil.progressDialog = new ProgressDialog(activity, 3);
                    }
                    AppUpdateUtil.progressDialog.setMessage(activity.getString(R.string.updateAlert));
                    AppUpdateUtil.progressDialog.setCancelable(false);
                    AppUpdateUtil.progressDialog.show();
                }
            });
        }
    }

    private static void listener(final Activity activity, final long j, final String str, final String str2) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
        BroadcastReceiver broadcastReceiver2 = new BroadcastReceiver() { // from class: com.example.is.utils.net.AppUpdateUtil.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getLongExtra("extra_download_id", -1L) == j) {
                    if (AppUpdateUtil.progressDialog != null && AppUpdateUtil.progressDialog.isShowing()) {
                        AppUpdateUtil.progressDialog.dismiss();
                    }
                    ToastUtil.showToast(context, (int) R.string.download_end);
                    AppUpdateUtil.installApk(context, str, str2, BuildConfig.APPLICATION_ID);
                    activity.unregisterReceiver(AppUpdateUtil.broadcastReceiver);
                }
            }
        };
        broadcastReceiver = broadcastReceiver2;
        activity.registerReceiver(broadcastReceiver2, intentFilter);
    }

    private static void showProgressDialog(Activity activity, double d) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (downloadProgressDilaog == null) {
            downloadProgressDilaog = new ProgressDialog(activity);
        }
        if (downloadProgressDilaog.isShowing()) {
            downloadProgressDilaog.setProgress((int) (d * 100.0d));
            return;
        }
        downloadProgressDilaog.setProgressStyle(1);
        downloadProgressDilaog.setTitle(activity.getString(R.string.updateAlert));
        downloadProgressDilaog.setProgress((int) (d * 100.0d));
        downloadProgressDilaog.setMax(100);
        downloadProgressDilaog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void downloadFile(String str, String str2, final DownloadCallBack<String> downloadCallBack) {
        if (!IsStringUtil.isEmpty(str2) && new File(str2).exists()) {
            downloadCallBack.onSuccess(str2);
        } else {
            ISHttpUtils.download(str, null, null, new CommonHttpCallback<File>() { // from class: com.example.is.utils.net.AppUpdateUtil.5
                public void onFinish() {
                }

                public void onSuccess(File file) {
                    DownloadCallBack.this.onSuccess(file.getPath());
                }

                public void onFail(String str3, String str4) {
                    DownloadCallBack.this.onFail();
                }

                public void onFail(int i, String str3) {
                    DownloadCallBack.this.onFail();
                }

                public void onProgress(double d) {
                    DownloadCallBack.this.onProgress(d);
                }

                public void onCancelled() {
                    DownloadCallBack.this.onFail();
                }
            }, str2, false);
        }
    }

    public static void installApk(Context context, String str, String str2, String str3) {
        PackageInfo packageArchiveInfo;
        boolean z = false;
        isRegisterReceiver = false;
        File file = new File(str);
        if (!file.exists()) {
            ToastUtil.showToast(context, (int) R.string.apk_is_delete_or_moved);
            return;
        }
        synchronized (context.getApplicationContext()) {
            packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
        }
        String str4 = null;
        String str5 = "0.0";
        if (packageArchiveInfo != null) {
            packageArchiveInfo.applicationInfo.sourceDir = str;
            packageArchiveInfo.applicationInfo.publicSourceDir = str;
            str4 = packageArchiveInfo.packageName;
            str5 = packageArchiveInfo.versionName;
        }
        String[] split = str5.split("\\.");
        String[] split2 = str2.split("\\.");
        if (split.length != 0 && split2.length != 0) {
            if (split.length <= split2.length) {
                int i = 0;
                boolean z2 = false;
                while (true) {
                    if (i >= split.length) {
                        z = z2;
                        break;
                    } else if (Integer.valueOf(split[i]).intValue() > Integer.valueOf(split2[i]).intValue()) {
                        break;
                    } else if (Integer.valueOf(split[i]).intValue() < Integer.valueOf(split2[i]).intValue()) {
                        break;
                    } else {
                        i++;
                        z2 = true;
                    }
                }
            } else {
                for (int i2 = 0; i2 < split2.length; i2++) {
                    if (Integer.valueOf(split[i2]).intValue() >= Integer.valueOf(split2[i2]).intValue()) {
                        z = true;
                        break;
                    }
                }
            }
        }
        if (str4 == null || !str4.equals(str3) || "0.0".equals(str5) || !z) {
            ToastUtil.showToast(context, (int) R.string.apk_file_have_error);
            file.delete();
            return;
        }
        "com.xckj.blockapp".equals(str4);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.setDataAndType(FileUtils.getFileUri(context, file), "application/vnd.android.package-archive");
        intent.addFlags(1);
        if (AppInfoUtil.isIntentAvaileble(context, intent)) {
            context.startActivity(intent);
        } else {
            ToastUtil.showToast(context, 2131820715);
        }
    }

    public static void installApkWithDownloadId(Context context, String str) {
        PackageInfo packageArchiveInfo;
        try {
            isRegisterReceiver = false;
            if (IsStringUtil.isEmpty(str)) {
                return;
            }
            if (str.startsWith("file://")) {
                str = str.replace("file://", "");
            }
            File file = new File(str);
            if (!file.exists()) {
                ToastUtil.showToast(context, (int) R.string.apk_is_delete_or_moved);
                return;
            }
            synchronized (context.getApplicationContext()) {
                packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
            }
            if (packageArchiveInfo != null) {
                packageArchiveInfo.applicationInfo.sourceDir = str;
                packageArchiveInfo.applicationInfo.publicSourceDir = str;
                String str2 = packageArchiveInfo.packageName;
                String str3 = packageArchiveInfo.versionName;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.setDataAndType(FileUtils.getFileUri(context, file), "application/vnd.android.package-archive");
            intent.addFlags(1);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.net.AppUpdateUtil$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean val$needShowAlert;
        final /* synthetic */ String val$schoolID;
        final /* synthetic */ String val$url;
        final /* synthetic */ String val$userID;

        AnonymousClass6(Activity activity, String str, String str2, String str3, boolean z) {
            this.val$activity = activity;
            this.val$schoolID = str;
            this.val$userID = str2;
            this.val$url = str3;
            this.val$needShowAlert = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            final LoginResultInfoBean loginInfo = ((ISApplication) this.val$activity.getApplication()).getLoginInfo();
            HashMap hashMap = new HashMap();
            if (!IsStringUtil.isEmpty(this.val$schoolID)) {
                hashMap.put("sl_id", this.val$schoolID);
            }
            if (!IsStringUtil.isEmpty(this.val$userID)) {
                hashMap.put("userID", this.val$userID);
            }
            hashMap.put("appname", "isapp");
            long currentTimeMillis = System.currentTimeMillis();
            SPUtils.put(this.val$activity, "dbVersion_time", Long.valueOf(currentTimeMillis));
            if (!IsStringUtil.isEmpty(this.val$schoolID) && !IsStringUtil.isEmpty(this.val$userID)) {
                Activity activity = this.val$activity;
                SPUtils.put(activity, "dbVersion_ID", this.val$schoolID + "_" + this.val$userID);
            }
            loginInfo.setVersionLastTime(currentTimeMillis);
            ISHttpUtils.post(this.val$url, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.net.AppUpdateUtil.6.1
                public void onCancelled() {
                }

                public void onFail(int i, String str) {
                }

                public void onFail(String str, String str2) {
                }

                public void onFinish() {
                }

                public void onProgress(double d) {
                }

                /* JADX WARN: Removed duplicated region for block: B:40:0x01fd  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x0250  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x0261  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onSuccess(String str) {
                    final String str2;
                    final String str3;
                    final String str4;
                    String str5;
                    String downloadUrl;
                    final GetVersionAndColorJsonBean getVersionAndColorJsonBean = (GetVersionAndColorJsonBean) new Gson().fromJson(str, GetVersionAndColorJsonBean.class);
                    String versionName = AppInfoUtil.getVersionName(AnonymousClass6.this.val$activity);
                    String version = getVersionAndColorJsonBean.getVersion();
                    String testversion = getVersionAndColorJsonBean.getTestversion();
                    String valueOf = String.valueOf(SPUtils.get(AnonymousClass6.this.val$activity, "isNeedNewTactics", ""));
                    boolean z = false;
                    if (IsStringUtil.isEmpty(valueOf)) {
                        SPUtils.put(AnonymousClass6.this.val$activity, "isNeedNewTactics", getVersionAndColorJsonBean.getServeTacticsVersion());
                    } else if (!IsStringUtil.isEmpty(getVersionAndColorJsonBean.getServeTacticsVersion()) && Integer.valueOf(valueOf).intValue() < Integer.valueOf(getVersionAndColorJsonBean.getServeTacticsVersion()).intValue()) {
                        SPUtils.put(AnonymousClass6.this.val$activity, "isAgreeTactics", false);
                        ServeTacticsUtil.showServeTacticsAlert(AnonymousClass6.this.val$activity, AnonymousClass6.this.val$activity.getString(R.string.tactics_update), new ServeTacticsUtil.ServeTacticsCallBack() { // from class: com.example.is.utils.net.AppUpdateUtil.6.1.1
                            @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                            public void onSuccess() {
                                SPUtils.put(AnonymousClass6.this.val$activity, "isNeedNewTactics", getVersionAndColorJsonBean.getServeTacticsVersion());
                            }

                            @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                            public void onFailed() {
                                SPUtils.put(AnonymousClass6.this.val$activity, "isNeedNewTactics", getVersionAndColorJsonBean.getServeTacticsVersion());
                                ActivityController.finishAll();
                            }
                        });
                        return;
                    }
                    boolean z2 = true;
                    if (BaseStringUtil.isFloat(version)) {
                        Float valueOf2 = Float.valueOf(Float.parseFloat(version));
                        Float valueOf3 = Float.valueOf(Float.parseFloat(versionName));
                        if (BaseStringUtil.isFloat(testversion)) {
                            Float valueOf4 = Float.valueOf(Float.parseFloat(testversion));
                            if (valueOf4.floatValue() > valueOf2.floatValue()) {
                                downloadUrl = "http://app.ispt.com.cn/APP/ISandroid_test.apk";
                                valueOf2 = valueOf4;
                                str5 = AnonymousClass6.this.val$activity.getString(R.string.msg_alert) + valueOf4 + AnonymousClass6.this.val$activity.getString(R.string.toast_yao);
                            } else {
                                str5 = AnonymousClass6.this.val$activity.getString(R.string.new_check) + version + AnonymousClass6.this.val$activity.getString(R.string.toast_new);
                                if (IsStringUtil.isEmpty(getVersionAndColorJsonBean.getDownloadUrl())) {
                                    downloadUrl = "http://app.ispt.com.cn/APP/ISandroid.apk".replace(".apk", "") + "_" + version + ".apk";
                                } else {
                                    downloadUrl = getVersionAndColorJsonBean.getDownloadUrl();
                                }
                            }
                            if (valueOf2.floatValue() > valueOf3.floatValue()) {
                                if (getVersionAndColorJsonBean.getInstalltype() == 1) {
                                    versionName = version;
                                    z = true;
                                    str3 = str5;
                                    str4 = downloadUrl;
                                    str2 = versionName;
                                    boolean z3 = z2;
                                    z2 = z;
                                    z = z3;
                                } else {
                                    versionName = version;
                                    z = true;
                                }
                            }
                            z2 = false;
                            str3 = str5;
                            str4 = downloadUrl;
                            str2 = versionName;
                            boolean z32 = z2;
                            z2 = z;
                            z = z32;
                        } else if (valueOf2.floatValue() > valueOf3.floatValue()) {
                            String str6 = AnonymousClass6.this.val$activity.getString(R.string.new_check) + version + AnonymousClass6.this.val$activity.getString(R.string.toast_new);
                            if (getVersionAndColorJsonBean.getInstalltype() == 1) {
                                str2 = version;
                                str4 = "http://app.ispt.com.cn/APP/ISandroid.apk";
                                z = true;
                            } else {
                                str2 = version;
                                str4 = "http://app.ispt.com.cn/APP/ISandroid.apk";
                            }
                            str3 = str6;
                        }
                        SPUtils.put(AnonymousClass6.this.val$activity, "version", str2);
                        SPUtils.put(AnonymousClass6.this.val$activity, "needUpdate", Boolean.valueOf(z2));
                        SPUtils.put(AnonymousClass6.this.val$activity, "udpateUrl", str4);
                        SPUtils.put(AnonymousClass6.this.val$activity, "versionPrompt", str3);
                        SPUtils.put(AnonymousClass6.this.val$activity, "navicolor", getVersionAndColorJsonBean.getYearColor());
                        loginInfo.setCompelUpdate(z);
                        loginInfo.setNeedUpdate(z2);
                        loginInfo.setVersionPrompt(str3);
                        loginInfo.setVersion(str2);
                        loginInfo.setUpdateUrl(str4);
                        loginInfo.setNavicolor(getVersionAndColorJsonBean.getYearColor());
                        if (z) {
                            long currentTimeMillis2 = System.currentTimeMillis() - 14400000;
                            SPUtils.put(AnonymousClass6.this.val$activity, "dbVersion_time", Long.valueOf(currentTimeMillis2));
                            if (!IsStringUtil.isEmpty(AnonymousClass6.this.val$schoolID) && !IsStringUtil.isEmpty(AnonymousClass6.this.val$userID)) {
                                SPUtils.put(AnonymousClass6.this.val$activity, "dbVersion_ID", AnonymousClass6.this.val$schoolID + "_" + AnonymousClass6.this.val$userID);
                            }
                            loginInfo.setVersionLastTime(currentTimeMillis2);
                        }
                        if (!z2) {
                            final boolean z4 = z;
                            AnonymousClass6.this.val$activity.runOnUiThread(new Runnable() { // from class: com.example.is.utils.net.AppUpdateUtil.6.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    AppUpdateUtil.showUpdateAlert(AnonymousClass6.this.val$activity, AnonymousClass6.this.val$activity.getString(R.string.updateAlert), str3, Float.parseFloat(str2), str4, z4);
                                }
                            });
                            return;
                        } else if (AnonymousClass6.this.val$needShowAlert) {
                            AnonymousClass6.this.val$activity.runOnUiThread(new Runnable() { // from class: com.example.is.utils.net.AppUpdateUtil.6.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    AlertUtil.showConfirmAlert(AnonymousClass6.this.val$activity, (int) R.string.updateAlert, (int) R.string.is_new_version_now, 2131820897);
                                }
                            });
                            return;
                        } else {
                            return;
                        }
                    }
                    str2 = versionName;
                    str3 = "";
                    str4 = "http://app.ispt.com.cn/APP/ISandroid.apk";
                    z2 = false;
                    SPUtils.put(AnonymousClass6.this.val$activity, "version", str2);
                    SPUtils.put(AnonymousClass6.this.val$activity, "needUpdate", Boolean.valueOf(z2));
                    SPUtils.put(AnonymousClass6.this.val$activity, "udpateUrl", str4);
                    SPUtils.put(AnonymousClass6.this.val$activity, "versionPrompt", str3);
                    SPUtils.put(AnonymousClass6.this.val$activity, "navicolor", getVersionAndColorJsonBean.getYearColor());
                    loginInfo.setCompelUpdate(z);
                    loginInfo.setNeedUpdate(z2);
                    loginInfo.setVersionPrompt(str3);
                    loginInfo.setVersion(str2);
                    loginInfo.setUpdateUrl(str4);
                    loginInfo.setNavicolor(getVersionAndColorJsonBean.getYearColor());
                    if (z) {
                    }
                    if (!z2) {
                    }
                }
            }, new Object[0]);
        }
    }

    public static void getNewVersion(Activity activity, String str, String str2, String str3, boolean z) {
        new Thread(new AnonymousClass6(activity, str3, str2, str, z)).start();
    }
}