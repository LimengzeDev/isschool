package com.zkteco.android.biometric.core.utils;

import android.util.Log;

public class LogHelper {
    private static final String TAG = "BiometricSDKLogger";
    private static int level = 3;

    public static void v(String str) {
        if (level < 3) {
            Log.v(TAG, str);
        }
    }

    public static void d(String str) {
        if (level < 4) {
            Log.d(TAG, str);
        }
    }

    public static void e(String str) {
        if (level < 7) {
            Log.e(TAG, str);
        }
    }

    public static int getLevel() {
        return level;
    }

    public static void setLevel(int i) {
        level = i;
    }

    public static void i(String str) {
        if (level < 5) {
            Log.i(TAG, str);
        }
    }

    public static void w(String str) {
        if (level < 5) {
            Log.w(TAG, str);
        }
    }

    public static void printStackTrace(Throwable th) {
        Log.e(TAG, Log.getStackTraceString(th));
    }
}