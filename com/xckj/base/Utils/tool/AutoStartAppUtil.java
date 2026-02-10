package com.xckj.base.Utils.tool;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.view.View;
import com.xckj.base.R;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.ActivityController;
import java.util.List;

public class AutoStartAppUtil {
    private static Context contexts;
    public static boolean is_alert;
    public static boolean no_alert;
    public static ResolveInfo resolveinfo;
    private static String uris;

    public static void doPackageName(Context context, String str) {
        PackageInfo packageInfo;
        List<ResolveInfo> queryIntentActivities;
        synchronized (context.getApplicationContext()) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                packageInfo = null;
            }
        }
        if (packageInfo == null) {
            is_alert = true;
            return;
        }
        is_alert = false;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(packageInfo.packageName);
        synchronized (context.getApplicationContext()) {
            queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        }
        if (queryIntentActivities == null) {
            return;
        }
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            resolveinfo = resolveInfo;
        }
        no_alert = resolveinfo != null;
    }

    public static void is_alertshow(Context context, String str, String str2) {
        uris = str2;
        contexts = context;
        ISAlertDialog createDialog = ISAlertDialog.createDialog(context, R.string.toast_tishi, str, R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.AutoStartAppUtil.1
            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                iSAlertDialog.dismiss();
            }
        }, R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.AutoStartAppUtil.2
            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                iSAlertDialog.dismiss();
                if (AutoStartAppUtil.uris == null || "".equals(AutoStartAppUtil.uris) || !AppInfoUtil.getBrowserApp(AutoStartAppUtil.contexts, AutoStartAppUtil.uris)) {
                    return;
                }
                ToastUtil.showToast(AutoStartAppUtil.contexts, AutoStartAppUtil.contexts.getString(R.string.toast_anzhuang));
                ActivityController.finishAll();
            }
        });
        createDialog.setCancelable(false);
        createDialog.show();
    }
}