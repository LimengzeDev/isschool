package com.example.is.utils.ui.badge.shortcutbadger;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import com.example.is.utils.ui.badge.shortcutbadger.impl.AdwHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.ApexHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.AsusHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.DefaultBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.HuaweiHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NovaHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.OPPOHomeBader;
import com.example.is.utils.ui.badge.shortcutbadger.impl.SamsungHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.SonyHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.VivoHomeBadger;
import com.example.is.utils.ui.badge.shortcutbadger.impl.ZukHomeBadger;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public final class ShortcutBadger {
    private static final List<Class<? extends Badger>> BADGERS;
    private static final String LOG_TAG = "ShortcutBadger";
    private static ComponentName sComponentName;
    private static Badger sShortcutBadger;

    static {
        LinkedList linkedList = new LinkedList();
        BADGERS = linkedList;
        linkedList.add(AdwHomeBadger.class);
        linkedList.add(ApexHomeBadger.class);
        linkedList.add(NewHtcHomeBadger.class);
        linkedList.add(NovaHomeBadger.class);
        linkedList.add(SonyHomeBadger.class);
        linkedList.add(AsusHomeBadger.class);
        linkedList.add(HuaweiHomeBadger.class);
        linkedList.add(OPPOHomeBader.class);
        linkedList.add(SamsungHomeBadger.class);
        linkedList.add(ZukHomeBadger.class);
        linkedList.add(VivoHomeBadger.class);
    }

    public static boolean applyCount(Context context, int i) {
        try {
            applyCountOrThrow(context, i);
            return true;
        } catch (ShortcutBadgeException e) {
            if (Log.isLoggable(LOG_TAG, 3)) {
                Log.d(LOG_TAG, "Unable to execute badge", e);
                return false;
            }
            return false;
        }
    }

    public static void applyCountOrThrow(Context context, int i) throws ShortcutBadgeException {
        if (sShortcutBadger == null && !initBadger(context)) {
            throw new ShortcutBadgeException("No default launcher available");
        }
        try {
            sShortcutBadger.executeBadge(context, sComponentName, i);
        } catch (Exception e) {
            throw new ShortcutBadgeException("Unable to execute badge", e);
        }
    }

    public static boolean removeCount(Context context) {
        return applyCount(context, 0);
    }

    public static void removeCountOrThrow(Context context) throws ShortcutBadgeException {
        applyCountOrThrow(context, 0);
    }

    public static void applyNotification(Context context, Notification notification, int i) {
        if ("Xiaomi".equalsIgnoreCase(Build.MANUFACTURER)) {
            try {
                Object obj = notification.getClass().getDeclaredField("extraNotification").get(notification);
                obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(i));
            } catch (Exception e) {
                if (Log.isLoggable(LOG_TAG, 3)) {
                    Log.d(LOG_TAG, "Unable to execute badge", e);
                }
            }
        }
    }

    private static boolean initBadger(Context context) {
        Intent launchIntentForPackage;
        ResolveInfo resolveActivity;
        synchronized (context.getApplicationContext()) {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        }
        if (launchIntentForPackage == null) {
            Log.e(LOG_TAG, "Unable to find launch intent for package " + context.getPackageName());
            return false;
        }
        sComponentName = launchIntentForPackage.getComponent();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        synchronized (context.getApplicationContext()) {
            resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
        }
        if (resolveActivity == null || resolveActivity.activityInfo.name.toLowerCase().contains("resolver")) {
            return false;
        }
        String str = resolveActivity.activityInfo.packageName;
        Iterator<Class<? extends Badger>> it = BADGERS.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Badger badger = null;
            try {
                badger = it.next().newInstance();
            } catch (Exception unused) {
            }
            if (badger != null && badger.getSupportLaunchers().contains(str)) {
                sShortcutBadger = badger;
                break;
            }
        }
        if (sShortcutBadger == null) {
            if ("ZUK".equalsIgnoreCase(Build.MANUFACTURER)) {
                sShortcutBadger = new ZukHomeBadger();
                return true;
            } else if ("OPPO".equalsIgnoreCase(Build.MANUFACTURER)) {
                sShortcutBadger = new OPPOHomeBader();
                return true;
            } else if ("VIVO".equalsIgnoreCase(Build.MANUFACTURER)) {
                sShortcutBadger = new VivoHomeBadger();
                return true;
            } else {
                sShortcutBadger = new DefaultBadger();
                return true;
            }
        }
        return true;
    }

    private ShortcutBadger() {
    }
}