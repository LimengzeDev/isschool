package com.example.is.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.example.is.utils.ui.badge.shortcutbadger.ShortcutBadger;

public class BadgeBroReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("action.is.update.badge".equals(intent.getAction())) {
            ShortcutBadger.applyCount(context.getApplicationContext(), intent.getIntExtra("badgeno", 0));
        }
    }
}