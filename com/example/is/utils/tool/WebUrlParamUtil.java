package com.example.is.utils.tool;

import android.app.Activity;
import android.os.Build;
import com.alipay.sdk.sys.a;
import com.example.is.ISApplication;
import com.example.is.bean.login.LoginResultInfoBean;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;

public class WebUrlParamUtil {
    private static String getAppInfoParam(Activity activity, String str) {
        String str2;
        String versionName = AppInfoUtil.getVersionName(activity);
        String[] strArr = {""};
        strArr[0] = PhoneInfoUtil.getPhoneSerialNo(activity);
        StringBuilder sb = new StringBuilder();
        if (str.contains("#")) {
            String[] split = str.split("#");
            String str3 = split[0];
            if (split.length > 1) {
                for (int i = 1; i < split.length; i++) {
                    sb.append("#");
                    sb.append(split[i]);
                }
            }
            str2 = sb.toString();
            str = str3;
        } else {
            str2 = "";
        }
        if (str != null) {
            if (str.contains("?")) {
                return str + "&sys=android&version=" + versionName + "&sysversion=" + Build.VERSION.SDK_INT + "&appname=isapp&wifimac=" + PhoneInfoUtil.getWifiMacAddress(activity) + "&serialno=" + strArr[0] + str2;
            }
            return str + "?sys=android&version=" + versionName + "&sysversion=" + Build.VERSION.SDK_INT + "&appname=isapp&wifimac=" + PhoneInfoUtil.getWifiMacAddress(activity) + "&serialno=" + strArr[0] + str2;
        }
        return "";
    }

    private static String getUserInfoParam(Activity activity, String str) {
        String str2 = "";
        if (str == null) {
            return "";
        }
        LoginResultInfoBean loginInfo = ((ISApplication) activity.getApplication()).getLoginInfo();
        String schoolID = loginInfo.getSchoolID();
        String userID = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        String replace = !IsStringUtil.isEmpty(navicolor) ? navicolor.replace("#", "").replace("0x", "") : "";
        String encryptedPassword = loginInfo.getEncryptedPassword();
        StringBuilder sb = new StringBuilder();
        if (str.contains("#")) {
            String[] split = str.split("#");
            String str3 = split[0];
            if (split.length > 1) {
                for (int i = 1; i < split.length; i++) {
                    sb.append("#");
                    sb.append(split[i]);
                }
            }
            str2 = sb.toString();
            str = str3;
        }
        if (str.contains("?")) {
            return str + "&sl_id=" + schoolID + "&userid=" + userID + "&t=" + encryptedPassword + "&color=" + replace + str2;
        }
        return str + "?sl_id=" + schoolID + "&userid=" + userID + "&t=" + encryptedPassword + "&color=" + replace + str2;
    }

    public static String getQuanInfoParam(Activity activity, String str) {
        String str2;
        String str3 = "";
        if (str == null) {
            return "";
        }
        LoginResultInfoBean loginInfo = ((ISApplication) activity.getApplication()).getLoginInfo();
        String schoolID = loginInfo.getSchoolID();
        String userID = loginInfo.getUserID();
        String valueOf = String.valueOf(SPUtils.get(activity, schoolID + "_" + userID + "_quan_area", ""));
        String valueOf2 = String.valueOf(SPUtils.get(activity, schoolID + "_" + userID + "_quan_usertype", ""));
        String valueOf3 = String.valueOf(SPUtils.get(activity, schoolID + "_" + userID + "_quan_activitytype", ""));
        StringBuilder sb = new StringBuilder();
        if (!IsStringUtil.isEmpty(valueOf)) {
            sb.append("&quanArea=");
            sb.append(valueOf);
        }
        if (!IsStringUtil.isEmpty(valueOf2)) {
            sb.append("&quanUserType=");
            sb.append(valueOf2);
        }
        if (!IsStringUtil.isEmpty(valueOf3)) {
            sb.append("&quanActivityType=");
            sb.append(valueOf3);
        }
        StringBuilder sb2 = new StringBuilder();
        if (str.contains("#")) {
            String[] split = str.split("#");
            str2 = split[0];
            if (split.length > 1) {
                for (int i = 1; i < split.length; i++) {
                    sb2.append("#");
                    sb2.append(split[i]);
                }
            }
            str3 = sb2.toString();
        } else {
            str2 = str;
        }
        if (IsStringUtil.isEmpty(sb)) {
            return str;
        }
        if (str2.contains("?")) {
            return str2 + a.b + sb.substring(1, sb.length()) + str3;
        }
        return str2 + "?" + sb.substring(1, sb.length()) + str3;
    }

    public static String generateUrlWithUrl(Activity activity, String str) {
        return (activity == null || IsStringUtil.isEmpty(str)) ? "" : getAppInfoParam(activity, getUserInfoParam(activity, str));
    }

    public static String generateUrlWithParurl(Activity activity, String str, String str2) {
        if (activity == null || IsStringUtil.isEmpty(str) || IsStringUtil.isEmpty(str2)) {
            return "";
        }
        return getAppInfoParam(activity, getUserInfoParam(activity, str + str2));
    }

    public static String generateUrlWithViewname(Activity activity, String str, String str2) {
        if (activity == null || IsStringUtil.isEmpty(str) || IsStringUtil.isEmpty(str2)) {
            return "";
        }
        return getAppInfoParam(activity, getUserInfoParam(activity, str + "/phone/" + str2));
    }
}