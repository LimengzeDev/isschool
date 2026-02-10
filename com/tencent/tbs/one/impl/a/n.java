package com.tencent.tbs.one.impl.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

public final class n {
    private static SharedPreferences a;
    private static SharedPreferences.Editor b;

    private static String a() {
        int nextInt = new Random().nextInt(2147483646);
        return Build.FINGERPRINT + nextInt;
    }

    public static String a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("tsui", 0);
        a = sharedPreferences;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("tsui", "");
            if (!TextUtils.isEmpty(string)) {
                g.a("getSDKUID from sp is " + string, new Object[0]);
                return string;
            }
        }
        StringBuilder sb = new StringBuilder();
        String a2 = a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.currentTimeMillis());
        String sb3 = sb2.toString();
        String c = c(context);
        if (a2 != null && a2.length() > 0) {
            sb.append(a2);
            sb.append("|");
        }
        if (sb3 != null && sb3.length() > 0) {
            sb.append(sb3);
            sb.append("|");
        }
        if (c != null && c.length() > 0) {
            sb.append(c);
            sb.append("|");
        }
        String replace = b(context).replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        if (replace != null && replace.length() > 0) {
            sb.append(replace);
        }
        if (sb.length() > 0) {
            try {
                String a3 = a(a(sb.toString()));
                if (a3 != null && a3.length() > 0) {
                    g.a("getSDKUID sha1 is " + a3, new Object[0]);
                    a(context, "tsui", a3);
                    return a3;
                }
            } catch (Exception e) {
                Log.getStackTraceString(e);
            }
        }
        String replace2 = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        g.a("getSDKUID default is " + replace2, new Object[0]);
        a(context, "tsui", replace2);
        return replace2;
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb.append("0");
            }
            sb.append(hexString);
        }
        return sb.toString().toUpperCase(Locale.CHINA);
    }

    private static void a(Context context, String str, String str2) {
        if (a == null) {
            a = context.getApplicationContext().getSharedPreferences("tsui", 0);
        }
        SharedPreferences.Editor edit = a.edit();
        b = edit;
        edit.putString(str, str2);
        b.commit();
    }

    private static byte[] a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            return messageDigest.digest();
        } catch (Exception unused) {
            return "".getBytes();
        }
    }

    private static String b(Context context) {
        try {
            String b2 = e.b(context);
            int nextInt = new Random().nextInt(2147483646);
            StringBuilder sb = new StringBuilder();
            sb.append(nextInt);
            sb.append(Build.BOARD.length() % 10);
            sb.append(Build.BRAND.length() % 10);
            sb.append(Build.DEVICE.length() % 10);
            sb.append(Build.HARDWARE.length() % 10);
            sb.append(Build.ID.length() % 10);
            sb.append(b2.length() % 10);
            sb.append(Build.PRODUCT.length() % 10);
            sb.append(c(context).length() % 10);
            return new UUID(sb.toString().hashCode(), c(context).hashCode()).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String c(Context context) {
        try {
            String string = context.getSharedPreferences("uifa", 0).getString("serial", "");
            if (!TextUtils.isEmpty(string) && !string.contains("unknown")) {
                return string;
            }
            return a();
        } catch (Exception unused) {
            return "unknown";
        }
    }
}