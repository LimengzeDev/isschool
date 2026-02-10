package com.example.is.utils.net;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.core.content.ContextCompat;
import cn.jpush.android.local.JPushConstants;
import com.example.is.R;
import com.example.is.utils.net.http.DownloadCallBack;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.Iterator;
import java.util.List;

public class FindPackage {
    public static Boolean findByPackageName(Context context, String str) {
        PackageInfo packageInfo;
        synchronized (context.getApplicationContext()) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                packageInfo = null;
            }
        }
        return Boolean.valueOf(packageInfo != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Boolean findBrowser(Context context) {
        List<ResolveInfo> queryIntentActivities;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setDataAndType(Uri.parse(JPushConstants.HTTP_PRE), null);
        synchronized (context.getApplicationContext()) {
            queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
        }
        if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
            return true;
        }
        ToastUtil.showToast(context, (int) R.string.have_not_browser);
        return false;
    }

    public static void startApp(Context context, String str, String str2) {
        List<ResolveInfo> queryIntentActivities;
        ResolveInfo resolveInfo = null;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.setPackage(str);
        synchronized (context.getApplicationContext()) {
            queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        }
        if (queryIntentActivities == null) {
            return;
        }
        Iterator<ResolveInfo> it = queryIntentActivities.iterator();
        while (it.hasNext()) {
            resolveInfo = it.next();
        }
        if (resolveInfo != null) {
            String str3 = resolveInfo.activityInfo.name;
            Intent intent2 = new Intent("android.intent.action.MAIN");
            intent2.addCategory("android.intent.category.LAUNCHER");
            intent2.setComponent(new ComponentName(str, str3));
            if (AppInfoUtil.isIntentAvaileble(context, intent2)) {
                context.startActivity(intent2);
                return;
            } else {
                ToastUtil.showToast(context, 2131820715);
                return;
            }
        }
        ToastUtil.showToast(context, str2);
    }

    public static void showDownloadAppAlert(Activity activity, String str, String str2, String str3, String str4) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(activity, 2131886361);
        iSAlertDialog.setTitle(str);
        iSAlertDialog.setMessage(str2);
        iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.setPositiveButton(2131820897, new AnonymousClass1(str3, activity, str, str2, str3, str4, str2));
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.net.FindPackage$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$PackageName;
        final /* synthetic */ String val$appurl;
        final /* synthetic */ Activity val$context;
        final /* synthetic */ String val$message;
        final /* synthetic */ String val$myMessage;
        final /* synthetic */ String val$myUrl;
        final /* synthetic */ String val$title;

        AnonymousClass1(String str, Activity activity, String str2, String str3, String str4, String str5, String str6) {
            this.val$myUrl = str;
            this.val$context = activity;
            this.val$title = str2;
            this.val$message = str3;
            this.val$appurl = str4;
            this.val$PackageName = str5;
            this.val$myMessage = str6;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            String str = this.val$myUrl;
            if (str != null && !str.equals("")) {
                if (FindPackage.findBrowser(this.val$context).booleanValue()) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        FindPackage.startDownload(this.val$context, this.val$title, this.val$message, this.val$appurl, this.val$PackageName, this.val$myUrl);
                        return;
                    } else if (ContextCompat.checkSelfPermission(this.val$context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                        FindPackage.startDownload(this.val$context, this.val$title, this.val$message, this.val$appurl, this.val$PackageName, this.val$myUrl);
                        return;
                    } else {
                        Activity activity = this.val$context;
                        PermissionDialog.showPermissionDialog(activity, activity.getString(2131821570), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.net.FindPackage.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                iSAlertDialog2.dismiss();
                                AndPermission.with(AnonymousClass1.this.val$context).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.utils.net.FindPackage.1.1.2
                                    public void onAction(List<String> list) {
                                        FindPackage.startDownload(AnonymousClass1.this.val$context, AnonymousClass1.this.val$title, AnonymousClass1.this.val$message, AnonymousClass1.this.val$appurl, AnonymousClass1.this.val$PackageName, AnonymousClass1.this.val$myUrl);
                                    }
                                }).onDenied(new Action() { // from class: com.example.is.utils.net.FindPackage.1.1.1
                                    public void onAction(List<String> list) {
                                        if (AndPermission.hasAlwaysDeniedPermission(AnonymousClass1.this.val$context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                                            final SettingService permissionSetting = AndPermission.permissionSetting(AnonymousClass1.this.val$context);
                                            ISAlertDialog iSAlertDialog3 = new ISAlertDialog(AnonymousClass1.this.val$context, 2131886361);
                                            iSAlertDialog3.setTitle(2131822020);
                                            iSAlertDialog3.setMessage(AnonymousClass1.this.val$context.getString(2131821570));
                                            iSAlertDialog3.setCancelable(false);
                                            iSAlertDialog3.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.net.FindPackage.1.1.1.1
                                                public void OnClick(ISAlertDialog iSAlertDialog4, View view3) {
                                                    iSAlertDialog4.dismiss();
                                                    permissionSetting.execute();
                                                }
                                            });
                                            iSAlertDialog3.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.net.FindPackage.1.1.1.2
                                                public void OnClick(ISAlertDialog iSAlertDialog4, View view3) {
                                                    iSAlertDialog4.dismiss();
                                                    permissionSetting.cancel();
                                                }
                                            });
                                            iSAlertDialog3.show();
                                            return;
                                        }
                                        ToastUtil.showToast(AnonymousClass1.this.val$context, 2131821570);
                                    }
                                }).start();
                            }
                        }, (ISAlertDialog.OnClickListener) null);
                        return;
                    }
                }
                return;
            }
            ToastUtil.showToast(this.val$context, this.val$myMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startDownload(final Context context, String str, String str2, String str3, final String str4, String str5) {
        final ProgressDialog progressDialog = new ProgressDialog(context);
        AppUpdateUtil.downloadFile(str5, getDownloadPath(str4 + ".apk"), new DownloadCallBack<String>() { // from class: com.example.is.utils.net.FindPackage.2
            @Override // com.example.is.utils.net.http.DownloadCallBack
            public void onSuccess(String str6) {
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                AppUpdateUtil.installApk(context, str6, "0.0", str4);
            }

            @Override // com.example.is.utils.net.http.DownloadCallBack
            public void onProgress(double d) {
                FindPackage.showProgressDialog(context, progressDialog, d);
            }

            @Override // com.example.is.utils.net.http.DownloadCallBack
            public void onFail() {
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                ToastUtil.showToast(context, 2131821470);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showProgressDialog(Context context, ProgressDialog progressDialog, double d) {
        if (progressDialog == null) {
            progressDialog = new ProgressDialog(context);
        }
        if (progressDialog.isShowing()) {
            progressDialog.setProgress((int) (d * 100.0d));
            return;
        }
        progressDialog.setProgressStyle(1);
        progressDialog.setTitle(context.getString(R.string.updateAlert));
        progressDialog.setProgress((int) (d * 100.0d));
        progressDialog.setMax(100);
        progressDialog.show();
    }

    private static String getDownloadPath(String str) {
        String str2 = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/update/";
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str2 + str;
    }
}