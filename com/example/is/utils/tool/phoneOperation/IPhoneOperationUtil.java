package com.example.is.utils.tool.phoneOperation;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
public interface IPhoneOperationUtil {
    boolean controlPhoneBlock(Context context, boolean z);

    boolean disableCamera(Context context, boolean z);

    boolean gotoWifiSetting(Context context, boolean z);

    boolean setScreenCaptureDisabled(Context context, boolean z);

    boolean shutDown(Activity activity, boolean z);

    boolean turnOnEyeComfort(Context context, boolean z);
}