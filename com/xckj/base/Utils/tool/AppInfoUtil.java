package com.xckj.base.Utils.tool;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tencent.tbs.reader.ITbsReader;
import com.xckj.base.R;
import com.xckj.base.Utils.ToastUtil;
import java.util.List;

public class AppInfoUtil {
    /* JADX WARN: Removed duplicated region for block: B:5:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isActivityRunning(Context context, String str) {
        for (ActivityManager.RunningTaskInfo runningTaskInfo : ((ActivityManager) context.getSystemService("activity")).getRunningTasks(100)) {
            if (str.equals(runningTaskInfo.topActivity.getClassName()) || str.equals(runningTaskInfo.baseActivity.getClassName())) {
                return true;
            }
            while (r2.hasNext()) {
            }
        }
        return false;
    }

    public static boolean isAppOnForeground(Context context) {
        String packageName = context.getPackageName();
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
        return runningTasks.size() > 0 && runningTasks.get(0).topActivity != null && packageName.equals(runningTasks.get(0).topActivity.getPackageName());
    }

    public static boolean isActivityForeground(Context context, String str) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        return (context == null || IsStringUtil.isEmpty(str) || (runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1)) == null || runningTasks.size() <= 0 || !str.equals(runningTasks.get(0).topActivity.getClassName())) ? false : true;
    }

    public static String getVersionName(Context context) {
        PackageManager packageManager = context.getPackageManager();
        String str = "0";
        try {
            synchronized (context.getApplicationContext()) {
                str = packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return str;
    }

    public static boolean getBrowserApp(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setDataAndType(Uri.parse("http://"), null);
        synchronized (context.getApplicationContext()) {
            if (context.getPackageManager().queryIntentActivities(intent, 32).size() > 0) {
                try {
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    if (isIntentAvaileble(context, intent2)) {
                        context.startActivity(intent2);
                    } else {
                        ToastUtil.showToast(context, R.string.alert_no_intent_target);
                    }
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            }
            ToastUtil.showToast(context, R.string.notbrow);
            return false;
        }
    }

    public static boolean isContainApp(Context context, String str, String str2) {
        boolean z = false;
        if (context == null || str == null || str2 == null) {
            return false;
        }
        synchronized (context.getApplicationContext()) {
            PackageManager packageManager = context.getPackageManager();
            List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);
            int i = 0;
            while (true) {
                if (i < installedPackages.size()) {
                    if (installedPackages.get(i) != null && str2.equals(installedPackages.get(i).packageName) && str.equals((String) packageManager.getApplicationLabel(installedPackages.get(i).applicationInfo))) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        return z;
    }

    public static boolean isContainApp(Context context, String str) {
        boolean z = false;
        if (context == null || str == null) {
            return false;
        }
        synchronized (context.getApplicationContext()) {
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
            int i = 0;
            while (true) {
                if (i < installedPackages.size()) {
                    if (installedPackages.get(i) != null && str.equals(installedPackages.get(i).packageName)) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        return z;
    }

    public static void uninstallApp(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.DELETE", Uri.fromParts("package", str, null));
        if (isIntentAvaileble(context, intent)) {
            context.startActivity(intent);
        } else {
            ToastUtil.showToast(context, R.string.alert_no_intent_target);
        }
    }

    public static void openApp(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(packageInfo.packageName);
            ResolveInfo next = context.getPackageManager().queryIntentActivities(intent, 0).iterator().next();
            if (next != null) {
                String str2 = next.activityInfo.packageName;
                String str3 = next.activityInfo.name;
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.addCategory("android.intent.category.LAUNCHER");
                intent2.setComponent(new ComponentName(str2, str3));
                intent2.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
                if (isIntentAvaileble(context, intent2)) {
                    context.startActivity(intent2);
                } else {
                    ToastUtil.showToast(context, R.string.alert_no_intent_target);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isIntentAvaileble(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, 0).size() > 0;
    }
}