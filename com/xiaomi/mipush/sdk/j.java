package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xckj.base.Constant.BlockConstant;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import java.util.HashMap;

public class j {
    private static volatile j a;

    /* renamed from: a  reason: collision with other field name */
    private final Context f88a;

    private static j a(Context context) {
        if (a == null) {
            synchronized (j.class) {
                if (a == null) {
                    a = new j(context);
                }
            }
        }
        return a;
    }

    private j(Context context) {
        this.f88a = context.getApplicationContext();
    }

    public static void a(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 1, z);
    }

    public static void b(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 2, z);
    }

    public static void c(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 3, z);
    }

    public static void d(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 4, z);
    }

    public static void e(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 8, z);
    }

    public static void f(Context context, hc hcVar, Intent intent, boolean z) {
        b m41a = b.m41a(context);
        if (TextUtils.isEmpty(m41a.m49c()) || TextUtils.isEmpty(m41a.d())) {
            a(context).a(hcVar, intent, 6, z);
        } else if (m41a.m53f()) {
            a(context).a(hcVar, intent, 7, z);
        } else {
            a(context).a(hcVar, intent, 5, z);
        }
    }

    public static void a(Context context, hc hcVar, Intent intent, long j) {
        a(context).a(hcVar, intent, 0, true, j);
    }

    private void a(hc hcVar, Intent intent, int i, boolean z) {
        a(hcVar, intent, i, z, System.currentTimeMillis());
    }

    private void a(hc hcVar, Intent intent, int i, boolean z, long j) {
        if (com.xiaomi.push.j.m591a(this.f88a) || !com.xiaomi.push.j.m590a() || hcVar == null || hcVar.f681a != gg.SendMessage || hcVar.m494a() == null || !z) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("click to start activity result:" + String.valueOf(i));
        hf hfVar = new hf(hcVar.m494a().m460a(), false);
        hfVar.c(gq.SDK_START_ACTIVITY.f561a);
        hfVar.b(hcVar.m495a());
        hfVar.d(hcVar.f688b);
        hfVar.f700a = new HashMap();
        hfVar.f700a.put(BlockConstant.KEY_BLOCK_RESULT, String.valueOf(i));
        hfVar.f700a.put("time", String.valueOf(j));
        hfVar.f700a.put("sdk_vc", String.valueOf((int) BuildConfig.VERSION_CODE));
        if (intent != null) {
            long longExtra = intent.getLongExtra("nca_create_time", 0L);
            if (longExtra > 0) {
                hfVar.f700a.put("nca_create_time", String.valueOf(longExtra));
            }
            long longExtra2 = intent.getLongExtra("nca_resume_time", 0L);
            if (longExtra2 > 0) {
                hfVar.f700a.put("nca_resume_time", String.valueOf(longExtra2));
            }
            long longExtra3 = intent.getLongExtra("pmh_handle_time", 0L);
            if (longExtra3 > 0) {
                hfVar.f700a.put("pmh_handle_time", String.valueOf(longExtra3));
            }
        }
        u.a(this.f88a).a(hfVar, gg.Notification, false, false, null, true, hcVar.f688b, hcVar.f684a, true, false);
    }
}