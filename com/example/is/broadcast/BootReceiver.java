package com.example.is.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.example.is.activities.login.LoadActivity;
import com.xckj.base.Constant.ISConstant;
import java.io.File;

public class BootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
            File file = new File(ISConstant.ISPAD_DEBUG_FILE_NAME);
            if (file.isFile() && file.exists()) {
                Intent intent2 = new Intent(context, LoadActivity.class);
                intent2.addFlags(268435456);
                context.startActivity(intent2);
            }
        }
    }
}