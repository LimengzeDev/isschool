package com.example.is.utils.tool.phoneOperation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.xckj.base.Constant.BlockConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;

/* JADX INFO: Access modifiers changed from: package-private */
public class BaseAndroidPhoneOperationUtil implements IPhoneOperationUtil {
    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean disableCamera(Context context, boolean z) {
        return false;
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean setScreenCaptureDisabled(Context context, boolean z) {
        return false;
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean turnOnEyeComfort(Context context, boolean z) {
        return false;
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean controlPhoneBlock(Context context, boolean z) {
        try {
            synchronized (context.getApplicationContext()) {
                Intent intent = new Intent();
                intent.setAction("action.is.operation_phone");
                for (String str : BlockConstant.CATEGORY_BLOCK) {
                    intent.addCategory(str);
                }
                intent.putExtra("isVisible", z);
                intent.addFlags(268435456);
                if (AppInfoUtil.isIntentAvaileble(context, intent)) {
                    context.getApplicationContext().startActivity(intent);
                } else {
                    ToastUtil.showToast(context, 2131820715);
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean shutDown(Activity activity, boolean z) {
        synchronized (activity.getApplicationContext()) {
            try {
                try {
                    PackageInfo packageInfo = activity.getApplicationContext().getPackageManager().getPackageInfo("com.xckj.blockapp", 0);
                    if (z) {
                        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                        intent.setPackage(packageInfo.packageName);
                        ResolveInfo next = activity.getApplicationContext().getPackageManager().queryIntentActivities(intent, 0).iterator().next();
                        if (next != null) {
                            String str = next.activityInfo.packageName;
                            String str2 = next.activityInfo.name;
                            Intent intent2 = new Intent("android.intent.action.MAIN");
                            intent2.addCategory("android.intent.category.LAUNCHER");
                            intent2.addFlags(268435456);
                            intent2.setComponent(new ComponentName(str, str2));
                            intent2.putExtra("isShutDown", true);
                            if (AppInfoUtil.isIntentAvaileble(activity, intent2)) {
                                activity.getApplicationContext().startActivity(intent2);
                            } else {
                                ToastUtil.showToast(activity, 2131820715);
                            }
                            return true;
                        }
                        return false;
                    }
                    return true;
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean gotoWifiSetting(Context context, boolean z) {
        synchronized (context.getApplicationContext()) {
            try {
                try {
                    PackageInfo packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo("com.xckj.blockapp", 0);
                    Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                    intent.setPackage(packageInfo.packageName);
                    ResolveInfo next = context.getApplicationContext().getPackageManager().queryIntentActivities(intent, 0).iterator().next();
                    if (next != null) {
                        String str = next.activityInfo.packageName;
                        String str2 = next.activityInfo.name;
                        Intent intent2 = new Intent("android.intent.action.MAIN");
                        intent2.addCategory("android.intent.category.LAUNCHER");
                        intent2.addFlags(268435456);
                        intent2.setComponent(new ComponentName(str, str2));
                        intent2.putExtra("isShowWifiSetting", z);
                        if (AppInfoUtil.isIntentAvaileble(context, intent2)) {
                            context.getApplicationContext().startActivity(intent2);
                        } else {
                            ToastUtil.showToast(context, 2131820715);
                        }
                        return true;
                    }
                    return false;
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}