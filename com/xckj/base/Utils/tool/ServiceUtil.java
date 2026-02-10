package com.xckj.base.Utils.tool;

import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class ServiceUtil {
    public static void startService(Context context, Intent intent) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        } catch (Error e) {
            e.printStackTrace();
        }
    }
}