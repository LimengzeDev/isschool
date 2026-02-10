package com.example.is.utils.tool;

import android.content.Context;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.IsStringUtil;

public class UserInfoUtil {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void clearLoginInfo(Context context) {
        if (context == null) {
            return;
        }
        String valueOf = String.valueOf(SPUtils.get(context, "yesvip_userid", ""));
        String valueOf2 = String.valueOf(SPUtils.get(context, "yesvip_schoolid", ""));
        String valueOf3 = String.valueOf(SPUtils.get(context, "yesvip_payname", ""));
        String valueOf4 = String.valueOf(SPUtils.get(context, "yesvip_paytype", ""));
        String valueOf5 = String.valueOf(SPUtils.get(context, "customIP", ""));
        String valueOf6 = String.valueOf(SPUtils.get(context, "schooldbversion", "0.00000000"));
        long longValue = ((Long) SPUtils.get(context, "dbVersion_time", 0L)).longValue();
        int intValue = ((Integer) SPUtils.get(context, "authorizationFlag", 1)).intValue();
        String valueOf7 = String.valueOf(SPUtils.get(context, "authorizationCode", ""));
        String valueOf8 = String.valueOf(SPUtils.get(context, "authorizationValidity", ""));
        long longValue2 = ((Long) SPUtils.get(context, "authorizationLastTime", 0L)).longValue();
        int intValue2 = ((Integer) SPUtils.get(context, "authorizationCheckNumber", 0)).intValue();
        SPUtils.clear(context);
        SPUtils.put(context, "yesvip_userid", valueOf);
        SPUtils.put(context, "yesvip_schoolid", valueOf2);
        SPUtils.put(context, "yesvip_payname", valueOf3);
        SPUtils.put(context, "yesvip_paytype", valueOf4);
        SPUtils.put(context, "customIP", valueOf5);
        SPUtils.put(context, "schooldbversion", valueOf6);
        SPUtils.put(context, "dbVersion_time", Long.valueOf(longValue));
        SPUtils.put(context, "authorizationFlag", Integer.valueOf(intValue));
        SPUtils.put(context, "authorizationCode", valueOf7);
        SPUtils.put(context, "authorizationValidity", valueOf8);
        SPUtils.put(context, "authorizationLastTime", Long.valueOf(longValue2));
        SPUtils.put(context, "authorizationCheckNumber", Integer.valueOf(intValue2));
    }

    public static boolean isEduUser(String str) {
        return !IsStringUtil.isEmpty(str) && str.contains("edu");
    }
}