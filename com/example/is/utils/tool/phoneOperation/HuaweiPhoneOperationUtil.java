package com.example.is.utils.tool.phoneOperation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.xckj.base.Constant.BlockConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: Access modifiers changed from: package-private */
public class HuaweiPhoneOperationUtil implements IPhoneOperationUtil {
    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean controlPhoneBlock(Context context, boolean z) {
        try {
            Intent intent = new Intent();
            intent.setAction("action.is.operation_phone");
            for (String str : BlockConstant.CATEGORY_BLOCK) {
                intent.addCategory(str);
            }
            if (z) {
                intent.putExtra("flag", "cleanShieldPhone");
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.addCategory("android.intent.category.HOME");
                ArrayList arrayList = new ArrayList();
                Collections.addAll(arrayList, BlockConstant.BLACK_LIST_APP);
                intent.putExtra("list", arrayList);
                intent2.setFlags(268468224);
                if (AppInfoUtil.isIntentAvaileble(context, intent2)) {
                    context.startActivity(intent2);
                } else {
                    ToastUtil.showToast(context, 2131820715);
                }
            } else {
                intent.putExtra("flag", "shieldPhone");
                intent.putExtra("packageName", "com.xckj.blockapp");
                intent.putExtra("className", "com.xckj.launcher.activities.MainActivity");
                ArrayList arrayList2 = new ArrayList();
                Collections.addAll(arrayList2, BlockConstant.BLACK_LIST_APP);
                intent.putExtra("list", arrayList2);
                intent.setFlags(268468224);
                setCannotUninstallApp(context);
            }
            if (AppInfoUtil.isIntentAvaileble(context, intent)) {
                context.startActivity(intent);
            } else {
                ToastUtil.showToast(context, 2131820715);
            }
            SystemClock.sleep(2000L);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void setCannotUninstallApp(Context context) {
        Intent intent = new Intent();
        intent.setAction("action.is.operation_phone");
        for (String str : BlockConstant.CATEGORY_BLOCK) {
            intent.addCategory(str);
        }
        intent.putExtra("flag", "addDisallowedUninstallPackages");
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, context.getPackageName());
        intent.putExtra("list", arrayList);
        intent.setFlags(268468224);
        if (AppInfoUtil.isIntentAvaileble(context, intent)) {
            context.startActivity(intent);
        } else {
            ToastUtil.showToast(context, 2131820715);
        }
        SystemClock.sleep(2000L);
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean shutDown(Activity activity, boolean z) {
        synchronized (activity.getApplicationContext()) {
            if (z) {
                try {
                    Intent intent = new Intent();
                    intent.setAction("action.is.operation_phone");
                    for (String str : BlockConstant.CATEGORY_BLOCK) {
                        intent.addCategory(str);
                    }
                    intent.putExtra("flag", "shutdownDevice");
                    if (AppInfoUtil.isIntentAvaileble(activity, intent)) {
                        activity.startActivityForResult(intent, 1635);
                    } else {
                        ToastUtil.showToast(activity, 2131820715);
                    }
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            }
            return true;
        }
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean gotoWifiSetting(Context context, boolean z) {
        synchronized (context.getApplicationContext()) {
            try {
                try {
                    Intent intent = new Intent();
                    intent.setClassName("com.android.settings", "com.android.settings.Settings$WifiSettingsActivity");
                    if (AppInfoUtil.isIntentAvaileble(context, intent)) {
                        context.startActivity(intent);
                    } else {
                        ToastUtil.showToast(context, 2131820715);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean turnOnEyeComfort(Context context, boolean z) {
        Intent intent = new Intent();
        intent.setAction("action.is.operation_phone");
        for (String str : BlockConstant.CATEGORY_BLOCK) {
            intent.addCategory(str);
        }
        intent.putExtra("flag", "turnOnEyeComfort");
        intent.putExtra("disabled", z);
        if (AppInfoUtil.isIntentAvaileble(context, intent)) {
            context.startActivity(intent);
            return true;
        }
        ToastUtil.showToast(context, 2131820715);
        return true;
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean disableCamera(Context context, boolean z) {
        Intent intent = new Intent();
        intent.setAction("action.is.operation_phone");
        for (String str : BlockConstant.CATEGORY_BLOCK) {
            intent.addCategory(str);
        }
        intent.putExtra("flag", "cameraDisable");
        intent.putExtra("disabled", z);
        if (AppInfoUtil.isIntentAvaileble(context, intent)) {
            context.startActivity(intent);
            return true;
        }
        ToastUtil.showToast(context, 2131820715);
        return true;
    }

    @Override // com.example.is.utils.tool.phoneOperation.IPhoneOperationUtil
    public boolean setScreenCaptureDisabled(Context context, boolean z) {
        Intent intent = new Intent();
        intent.setAction("action.is.operation_phone");
        for (String str : BlockConstant.CATEGORY_BLOCK) {
            intent.addCategory(str);
        }
        intent.putExtra("flag", "ScreenCaptureDisable");
        intent.putExtra("disabled", z);
        if (AppInfoUtil.isIntentAvaileble(context, intent)) {
            context.startActivity(intent);
            return true;
        }
        ToastUtil.showToast(context, 2131820715);
        return true;
    }
}