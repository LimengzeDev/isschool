package com.heytap.mcssdk.utils;

public class ApkInfoUtil {
    private static final String FBE = "file";
    private static final String RO_CRYPTO_TYPE = "ro.crypto.type";

    public static boolean isFBEVersion() {
        return FBE.equals(get(RO_CRYPTO_TYPE));
    }

    private static String get(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception unused) {
            return null;
        }
    }
}