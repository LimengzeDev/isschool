package com.hyphenate.chat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.hyphenate.util.EMLog;

public class EMMonitorReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.PACKAGE_REMOVED".equals(intent.getAction())) {
            intent.getBooleanExtra("android.intent.extra.REPLACING", false);
            return;
        }
        try {
            context.startService(new Intent(context, EMChatService.class));
        } catch (Exception e) {
            EMLog.d("EMMonitorReceiver", "exception in start service, e: " + e.getMessage());
        }
    }
}