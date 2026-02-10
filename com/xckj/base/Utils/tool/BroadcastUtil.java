package com.xckj.base.Utils.tool;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.tbs.reader.ITbsReader;

public class BroadcastUtil {
    public static void sendIsBroadcast(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            intent.addFlags(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
        }
        context.sendBroadcast(intent);
    }
}