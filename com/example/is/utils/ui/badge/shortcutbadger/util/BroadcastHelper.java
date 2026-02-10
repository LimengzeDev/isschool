package com.example.is.utils.ui.badge.shortcutbadger.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

public class BroadcastHelper {
    public static boolean canResolveBroadcast(Context context, Intent intent) {
        List<ResolveInfo> queryBroadcastReceivers;
        PackageManager packageManager = context.getPackageManager();
        synchronized (context.getApplicationContext()) {
            queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        }
        return queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0;
    }
}