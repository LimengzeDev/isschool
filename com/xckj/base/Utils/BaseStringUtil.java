package com.xckj.base.Utils;

import android.graphics.Color;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BaseStringUtil {
    public static String getUnNullString(String str) {
        return str != null ? str : "";
    }

    public static boolean isNumeric(String str) {
        if (IsStringUtil.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static boolean isContainChinese(String str) {
        return Pattern.compile("[一-龥]").matcher(str).find();
    }

    public static boolean strIsPositiveFloat(String str) {
        if (IsStringUtil.isEmpty(str)) {
            return false;
        }
        Pattern compile = Pattern.compile("[0-9]\\d*");
        Pattern compile2 = Pattern.compile("\\+[0-9]\\d*");
        Matcher matcher = compile.matcher(str);
        Matcher matcher2 = compile2.matcher(str);
        if (matcher.matches() || matcher2.matches()) {
            return true;
        }
        return Pattern.compile("[0-9]\\d*.\\d*|0.\\d*[0-9]\\d*").matcher(str).matches() || Pattern.compile("\\+([0-9]\\d*.\\d*|0.\\d*[0-9]\\d*)").matcher(str).matches();
    }

    public static int getColorByString(String str) {
        if (str == null || !str.contains("#")) {
            return -1;
        }
        return Color.parseColor(str);
    }

    public static boolean isFloat(String str) {
        try {
            Float.parseFloat(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String md5Codingispad(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 should be supported?", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("MD5 should be supported?", e2);
        }
    }

    public static String listToString(List<String> list, String str, String str2, String str3, String str4) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append(str);
        }
        for (int i = 0; i < list.size(); i++) {
            if (str3 != null) {
                sb.append(str3);
            }
            sb.append(list.get(i));
            if (str4 != null) {
                sb.append(str4);
            }
            if (i != list.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append(str2);
        return sb.toString();
    }

    public static String formatEncode(String str) {
        if (IsStringUtil.isEmpty(str)) {
            return "";
        }
        try {
            URL url = new URL(str);
            return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toURL().toString();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}