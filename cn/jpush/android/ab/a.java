package cn.jpush.android.ab;

import android.content.Context;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.ab.c;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ActionHelper;
import cn.jpush.android.local.JPushConstants;

public class a {
    public static String a = "JPushStatusUtils";
    private static boolean b = false;

    public static void a(Context context) {
        try {
            if (Math.abs(System.currentTimeMillis() - ((Long) Sp.get(context, Key.PushStatusSyncTime())).longValue()) > -1702967296) {
                boolean d = cn.jpush.android.cache.a.d(context);
                String str = a;
                StringBuilder sb = new StringBuilder();
                sb.append("push current status  =");
                sb.append(d ? "stop " : "resume");
                Logger.d(str, sb.toString());
                if (d) {
                    b = true;
                    JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "resume", null);
                    ActionHelper.getInstance().setPushStatusWithCallBack(context, 4, 0);
                }
            }
        } catch (Throwable th) {
            String str2 = a;
            Logger.d(str2, "syncCurrentStatus throwable=" + th);
        }
    }

    public static void a(Context context, int i, int i2) {
        String str;
        if (i == 0) {
            str = "set success";
            if (i2 == 0) {
                if (b) {
                    b = false;
                    Sp.set(context, Key.PushStatusSyncTime().set(Long.valueOf(System.currentTimeMillis())));
                } else {
                    cn.jpush.android.x.b.a(context, 2007, i, "set success");
                }
                cn.jpush.android.cache.a.a(context, 1);
                JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 0, null, null, new Object[0]);
                ActionHelper.getInstance().doSingleAction(context, "third_stop", null);
                return;
            } else if (1 != i2) {
                return;
            }
        } else {
            str = "set fail";
            if (i2 == 0) {
                cn.jpush.android.x.b.a(context, 2007, i, "set fail");
                return;
            } else if (1 != i2) {
                return;
            }
        }
        cn.jpush.android.x.b.a(context, 2006, i, str);
    }

    public static void a(Context context, long j, int i) {
        String str = a;
        Logger.d(str, "dealCallBack code=" + i);
        c.a a2 = c.a().a(context, j, i);
        a(context, i, a2 != null ? a2.b : -1);
    }
}