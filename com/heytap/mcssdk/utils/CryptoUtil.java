package com.heytap.mcssdk.utils;

import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.heytap.mcssdk.base.Base64;
import com.heytap.msp.push.encrypt.AESEncrypt;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

public class CryptoUtil {
    public static String DES_KEY = "";
    public static final String DES_KEY_BASE64 = "Y29tLm5lYXJtZS5tY3M=";
    public static String mDecryptTag;

    public static byte[] getUTF8Bytes(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes(C.UTF8_NAME);
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    public static byte[] swapBytes(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            byte b = bArr[i];
            int i2 = i + 1;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    private static String getDesKey() {
        if (TextUtils.isEmpty(DES_KEY)) {
            DES_KEY = new String(Base64.decodeBase64(DES_KEY_BASE64));
        }
        byte[] swapBytes = swapBytes(getUTF8Bytes(DES_KEY));
        return swapBytes != null ? new String(swapBytes, Charset.forName(C.UTF8_NAME)) : "";
    }

    public static String desDecrypt(String str) {
        boolean z;
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            str2 = DESUtil.decrypt(str, getDesKey());
            LogUtil.d("sdkDecrypt desDecrypt des data " + str2);
            z = true;
        } catch (Exception e) {
            LogUtil.d("sdkDecrypt DES excepiton " + e.toString());
            z = false;
        }
        if (TextUtils.isEmpty(str2) ? false : z) {
            return str2;
        }
        try {
            str2 = AESEncrypt.decrypt(AESEncrypt.SDK_APP_SECRET, str);
            mDecryptTag = "AES";
            SharedPreferenceManager.getInstance().saveDecryptTag(mDecryptTag);
            LogUtil.d("sdkDecrypt desDecrypt aes data " + str2);
            return str2;
        } catch (Exception e2) {
            LogUtil.d("sdkDecrypt AES excepiton " + e2.toString());
            return str2;
        }
    }

    public static String aesDecrypt(String str) {
        boolean z;
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            str2 = AESEncrypt.decrypt(AESEncrypt.SDK_APP_SECRET, str);
            LogUtil.d("sdkDecrypt aesDecrypt aes data " + str2);
            z = true;
        } catch (Exception e) {
            LogUtil.d("sdkDecrypt AES excepiton " + e.toString());
            z = false;
        }
        if (TextUtils.isEmpty(str2) ? false : z) {
            return str2;
        }
        try {
            str2 = DESUtil.decrypt(str, getDesKey());
            mDecryptTag = "DES";
            SharedPreferenceManager.getInstance().saveDecryptTag(mDecryptTag);
            LogUtil.d("sdkDecrypt aesDecrypt des data " + str2);
            return str2;
        } catch (Exception e2) {
            LogUtil.d("sdkDecrypt DES excepiton " + e2.toString());
            return str2;
        }
    }

    public static String sdkDecrypt(String str) {
        LogUtil.d("sdkDecrypt start data " + str);
        if (TextUtils.isEmpty(mDecryptTag)) {
            mDecryptTag = SharedPreferenceManager.getInstance().getDecryptTag();
        }
        if ("DES".equals(mDecryptTag)) {
            LogUtil.d("sdkDecrypt start DES");
            return desDecrypt(str);
        }
        LogUtil.d("sdkDecrypt start AES");
        return aesDecrypt(str);
    }
}