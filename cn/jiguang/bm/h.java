package cn.jiguang.bm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.bp.j;

public class h {
    private static Boolean c;
    private static final BroadcastReceiver a = new BroadcastReceiver() { // from class: cn.jiguang.bm.h.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras;
            try {
                cn.jiguang.bp.h.a("JOperateProccessHelper", "onReceive:" + intent);
                if (intent == null) {
                    return;
                }
                final Context applicationContext = context.getApplicationContext();
                String action = intent.getAction();
                cn.jiguang.bp.h.a("JOperateProccessHelper", "action:" + action);
                if (!"cn.jiguang.joperate.to_main_process_action".equals(action) || (extras = intent.getExtras()) == null) {
                    return;
                }
                final String string = extras.getString(com.alipay.sdk.packet.e.p);
                cn.jiguang.bp.h.a("JOperateProccessHelper", "type:" + string);
                final Bundle bundle = extras.getBundle("bundle_data");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                f.a(new Runnable() { // from class: cn.jiguang.bm.h.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b.a(applicationContext.getApplicationContext(), string, bundle);
                    }
                }, new int[0]);
            } catch (Throwable unused) {
            }
        }
    };
    private static boolean b = false;
    private static String d = null;

    public static void a(Context context) {
        if (!b && b(context)) {
            synchronized (h.class) {
                if (b) {
                    return;
                }
                cn.jiguang.bp.h.a("JOperateProccessHelper", "init");
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("cn.jiguang.joperate.to_main_process_action");
                j.a(context, a, intentFilter, c(context), null);
                b = true;
            }
        }
    }

    public static void a(Context context, String str, Bundle bundle) {
        if (context.getPackageName().equals(f.g(context))) {
            return;
        }
        cn.jiguang.bp.h.a("JOperateProccessHelper", "toMainProcess:" + str);
        Intent intent = new Intent("cn.jiguang.joperate.to_main_process_action");
        intent.setPackage(context.getPackageName());
        intent.putExtra(com.alipay.sdk.packet.e.p, str);
        intent.putExtra("bundle_data", bundle);
        context.getApplicationContext().sendBroadcast(intent, c(context));
    }

    public static boolean b(Context context) {
        if (c == null) {
            c = Boolean.valueOf(context.getPackageName().equals(f.g(context)));
        }
        return c.booleanValue();
    }

    private static String c(Context context) {
        String str = d;
        if (str != null) {
            return str;
        }
        String str2 = context.getPackageName() + ".permission.JOPERATE_MESSAGE";
        if (!cn.jiguang.f.a.g(context, str2)) {
            if (cn.jiguang.bk.c.a().g()) {
                cn.jiguang.bp.h.e("JOperateProccessHelper", "The permission should be defined JO- " + str2);
            }
            str2 = context.getPackageName() + cn.jiguang.a.a.a;
            if (!cn.jiguang.f.a.g(context, str2)) {
                if (cn.jiguang.bk.c.a().g()) {
                    cn.jiguang.bp.h.e("JOperateProccessHelper", "The permission should be defined JP- " + str2);
                }
                str2 = "android.permission.INTERNET";
            }
        }
        d = str2;
        cn.jiguang.bp.h.a("JOperateProccessHelper", "getReceiverPermission:" + d);
        return d;
    }
}