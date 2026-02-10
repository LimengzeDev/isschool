package com.hyphenate.push.a;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushType;
import com.hyphenate.util.EMLog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class a {
    private static final String a = "PushUtil";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.hyphenate.push.a.a$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EMPushType.values().length];
            a = iArr;
            try {
                iArr[EMPushType.MIPUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EMPushType.OPPOPUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[EMPushType.VIVOPUSH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[EMPushType.MEIZUPUSH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[EMPushType.HMSPUSH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a() {
        BufferedReader bufferedReader;
        String str = "";
        BufferedReader bufferedReader2 = null;
        try {
            try {
                try {
                    Runtime runtime = Runtime.getRuntime();
                    bufferedReader = new BufferedReader(new InputStreamReader(runtime.exec("getprop ro.miui.ui.version.name").getInputStream()), 1024);
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            str = bufferedReader.readLine();
            bufferedReader.close();
            bufferedReader.close();
        } catch (IOException unused3) {
            bufferedReader2 = bufferedReader;
            Log.e("DeviceUtils", "Unable to read sysprop ro.miui.ui.version.name");
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            if (TextUtils.isEmpty(str)) {
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
        return TextUtils.isEmpty(str) ? "XIAOMI" : Build.MANUFACTURER.replace("-", "_").toUpperCase();
    }

    public static boolean a(Context context) {
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == myPid) {
                return context.getApplicationInfo().packageName.equals(runningAppProcessInfo.processName);
            }
        }
        return false;
    }

    public static boolean a(EMPushType eMPushType, EMPushConfig eMPushConfig) {
        String str;
        String a2 = a();
        EMLog.e(a, "Current device manufacturer: " + a2);
        int i = AnonymousClass1.a[eMPushType.ordinal()];
        if (i == 1) {
            str = "XIAOMI";
        } else if (i == 2) {
            str = "OPPO";
        } else if (i == 3) {
            str = "VIVO";
        } else if (i != 4) {
            if (i != 5) {
                return false;
            }
            return a2.contains("HUAWEI") || a2.contains("HONOR") || a2.contains("PTAC");
        } else {
            str = "MEIZU";
        }
        return a2.contains(str);
    }
}