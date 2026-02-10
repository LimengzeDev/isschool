package com.example.is.service;

import android.os.Build;
import android.util.Log;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import com.hyphenate.chat.EMClient;
import com.xckj.base.Utils.tool.IsStringUtil;

public class ISHmsMessageService extends HmsMessageService {
    private final String TAG = "ISHmsMessageService";

    public void onNewToken(String str) {
        Log.d("ISHmsMessageService", "Refreshed token: " + str);
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        sendRegTokenToServer(str);
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        Log.e("cjqlog", "onMessageReceived ");
    }

    private void sendRegTokenToServer(String str) {
        if (Build.MANUFACTURER.contains("HUAWEI")) {
            EMClient.getInstance().sendHMSPushTokenToServer(str);
        }
        Log.e("ISHmsMessageService", "sendRegTokenToServer ");
    }
}