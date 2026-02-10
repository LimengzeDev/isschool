package com.telpo.ble;

public class ConvertUtil {
    public static String hex2dec(String str) {
        if (str != null) {
            return Long.toString(Long.parseLong(str, 16), 10);
        }
        return null;
    }

    public static String bytes2hex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}