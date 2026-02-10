package com.example.is.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import cn.jpush.android.api.JPushInterface;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.ActivityController;

public class LogoutBroReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (ISBroadcastConstant.LOGIN_LOG_OUT.equals(intent.getAction())) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ISConstant.LAST_LOGOUT_BROADCAST_TIME <= 30000) {
                return;
            }
            ISConstant.LAST_LOGOUT_BROADCAST_TIME = currentTimeMillis;
            boolean booleanExtra = intent.getBooleanExtra("showLoginAlert", false);
            String stringExtra = intent.getStringExtra("loginAlertMessage");
            String valueOf = String.valueOf(SPUtils.get(context, "yesvip_userid", ""));
            String valueOf2 = String.valueOf(SPUtils.get(context, "yesvip_schoolid", ""));
            String valueOf3 = String.valueOf(SPUtils.get(context, "yesvip_payname", ""));
            String valueOf4 = String.valueOf(SPUtils.get(context, "yesvip_paytype", ""));
            String valueOf5 = String.valueOf(SPUtils.get(context, "customIP", ""));
            String valueOf6 = String.valueOf(SPUtils.get(context, "schooldbversion", "0.00000000"));
            String valueOf7 = String.valueOf(SPUtils.get(context, "loginInputId", ""));
            String valueOf8 = String.valueOf(SPUtils.get(context, "userID", ""));
            long longValue = ((Long) SPUtils.get(context, "dbVersion_time", 0L)).longValue();
            SPUtils.clear(context);
            SPUtils.put(context, "yesvip_userid", valueOf);
            SPUtils.put(context, "yesvip_schoolid", valueOf2);
            SPUtils.put(context, "yesvip_payname", valueOf3);
            SPUtils.put(context, "yesvip_paytype", valueOf4);
            SPUtils.put(context, "customIP", valueOf5);
            SPUtils.put(context, "schooldbversion", valueOf6);
            SPUtils.put(context, "dbVersion_time", Long.valueOf(longValue));
            JPushInterface.deleteAlias(context, 1);
            SPUtils.put(context, "loginFlag", false);
            ActivityController.finishAll();
            if (!IsStringUtil.isEmpty(valueOf7)) {
                if (valueOf7.contains("F")) {
                    if (BaseStringUtil.isNumeric(valueOf8)) {
                        reLogin(context, false, false, valueOf8, "", booleanExtra, stringExtra);
                        return;
                    } else {
                        reLogin(context, false, false, "", "", booleanExtra, stringExtra);
                        return;
                    }
                }
                reLogin(context, false, false, valueOf7, "", booleanExtra, stringExtra);
                return;
            }
            reLogin(context, false, false, "", "", booleanExtra, stringExtra);
        }
    }

    private void reLogin(Context context, boolean z, boolean z2, String str, String str2, boolean z3, String str3) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                Intent intent = new Intent(context, Class.forName("com.example.is.activities.login.InputUserAndPasswordActvity").newInstance().getClass());
                intent.putExtra("isShowClose", z);
                intent.putExtra(ISMsgConstant.INTENT_KEY_KICK_ALERT, z2);
                intent.putExtra(ISMsgConstant.INTENT_KEY_USERID, str);
                intent.putExtra(ISMsgConstant.INTENT_KEY_PWD, str2);
                intent.putExtra("showLoginAlert", z3);
                intent.putExtra("loginAlertMessage", str3);
                intent.addFlags(268435456);
                if (AppInfoUtil.isIntentAvaileble(context, intent)) {
                    context.startActivity(intent);
                } else {
                    ToastUtil.showToast(context, 2131820715);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}