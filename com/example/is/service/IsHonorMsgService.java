package com.example.is.service;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.hihonor.push.sdk.HonorMessageService;
import com.hihonor.push.sdk.HonorPushDataMsg;
import com.hyphenate.chat.EMClient;

public class IsHonorMsgService extends HonorMessageService {
    private final String TAG = "IsHonorMsgService";

    public void onMessageReceived(HonorPushDataMsg honorPushDataMsg) {
    }

    public void onNewToken(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sendRegTokenToServer(str);
    }

    private void sendRegTokenToServer(String str) {
        if (Build.MANUFACTURER.contains("HUAWEI")) {
            EMClient.getInstance().sendHMSPushTokenToServer(str);
        }
        Log.e("IsHonorMsgService", "sendRegTokenToServer ");
    }
}