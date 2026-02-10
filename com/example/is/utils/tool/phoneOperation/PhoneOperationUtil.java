package com.example.is.utils.tool.phoneOperation;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.xckj.base.Utils.tool.IsStringUtil;

public class PhoneOperationUtil {
    private static volatile PhoneOperationUtil instance;
    private static IPhoneOperationUtil operation;

    private PhoneOperationUtil() {
    }

    public static PhoneOperationUtil getInstance() {
        if (instance == null) {
            synchronized (PhoneOperationUtil.class) {
                if (instance == null) {
                    instance = new PhoneOperationUtil();
                    if (!IsStringUtil.isEmpty(Build.MANUFACTURER) && Build.MANUFACTURER.equals("HUAWEI")) {
                        operation = new HuaweiPhoneOperationUtil();
                    } else {
                        operation = new BaseAndroidPhoneOperationUtil();
                    }
                }
            }
        }
        return instance;
    }

    public boolean controlPhoneBlock(Context context, boolean z) {
        return operation.controlPhoneBlock(context, z);
    }

    public boolean shutDown(Activity activity, boolean z) {
        return operation.shutDown(activity, z);
    }

    public boolean gotoWifiSetting(Context context, boolean z) {
        return operation.gotoWifiSetting(context, z);
    }

    public boolean turnOnEyeComfort(Context context, boolean z) {
        return operation.turnOnEyeComfort(context, z);
    }

    public boolean disableCamera(Context context, boolean z) {
        return operation.disableCamera(context, z);
    }
}