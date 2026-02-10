package com.xckj.base.Utils.tool;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.xckj.base.R;
import java.util.regex.Pattern;

public class IsStringUtil {
    public static final String USER_TYPE_PARENT = "家长";
    public static final String USER_TYPE_STUDENT = "学生";
    public static final String USER_TYPE_TEACHER = "教师";

    public static boolean isEmpty(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() <= 0) {
            return true;
        }
        String charSequence2 = charSequence.toString();
        return charSequence2.equals("") || charSequence2.equals("null") || charSequence2.equals("(null)") || charSequence2.equals("<null>");
    }

    public static String getChatName(String str, String str2) {
        if (str == null || str2 == null) {
            return "";
        }
        if (str.length() == 4) {
            if (str2.contains(USER_TYPE_TEACHER)) {
                return str2;
            }
            return str2 + USER_TYPE_TEACHER;
        } else if (str.length() == 7) {
            if (str2.contains(USER_TYPE_STUDENT)) {
                return str2;
            }
            return str2 + USER_TYPE_STUDENT;
        } else if (str2.contains(USER_TYPE_PARENT)) {
            return str2;
        } else {
            return str2 + USER_TYPE_PARENT;
        }
    }

    public static String getUserType(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        String[] split = str.split("_");
        if (split.length >= 2) {
            str2 = split[1];
        } else {
            str2 = split[0];
        }
        return str2.length() == 4 ? USER_TYPE_TEACHER : str2.length() == 7 ? USER_TYPE_STUDENT : (str2.length() == 8 && str2.toUpperCase().endsWith("F")) ? USER_TYPE_PARENT : "";
    }

    public static int getBadgeColorByUserType(Context context, String str) {
        int i;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 755321:
                if (str.equals(USER_TYPE_STUDENT)) {
                    c = 0;
                    break;
                }
                break;
            case 766089:
                if (str.equals(USER_TYPE_PARENT)) {
                    c = 1;
                    break;
                }
                break;
            case 828367:
                if (str.equals(USER_TYPE_TEACHER)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                i = R.color.user_head_logo_default_student;
                break;
            case 1:
                i = R.color.user_head_logo_default_parent;
                break;
            case 2:
                i = R.color.user_head_logo_default_teacher;
                break;
            default:
                i = R.color.contact_text_blue;
                break;
        }
        return ContextCompat.getColor(context, i);
    }

    public static String getUserName(String str, String str2) {
        return (str == null || str2 == null) ? "" : str.contains(str2) ? str.substring(0, str.indexOf(str2)) : str;
    }

    public static boolean isPhoneNumber(String str) {
        return Pattern.compile("^[0-9]{11}$").matcher(str).find();
    }
}