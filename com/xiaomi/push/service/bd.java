package com.xiaomi.push.service;

import android.content.Context;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class bd implements XMPushService.n {
    private static Context a;

    /* renamed from: a  reason: collision with other field name */
    private static final boolean f1001a = Log.isLoggable("UNDatas", 3);

    /* renamed from: a  reason: collision with other field name */
    private static final Map<Integer, Map<String, List<String>>> f1000a = new HashMap();

    public bd(Context context) {
        a = context;
    }

    @Override // com.xiaomi.push.service.XMPushService.n
    /* renamed from: a */
    public void mo423a() {
        Map<Integer, Map<String, List<String>>> map = f1000a;
        if (map.size() > 0) {
            synchronized (map) {
                b();
            }
        }
    }

    private static void b() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(f1000a);
        if (hashMap.size() > 0) {
            for (Integer num : hashMap.keySet()) {
                Map map = (Map) hashMap.get(num);
                if (map != null && map.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (String str : map.keySet()) {
                        sb.append(str);
                        sb.append(Constants.COLON_SEPARATOR);
                        List list = (List) map.get(str);
                        if (!com.xiaomi.push.t.a(list)) {
                            for (int i = 0; i < list.size(); i++) {
                                if (i != 0) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                sb.append((String) list.get(i));
                            }
                        }
                        sb.append(";");
                    }
                    hf a2 = a(null, aj.a(), gq.NotificationRemoved.f561a, null);
                    a2.a("removed_reason", String.valueOf(num));
                    a2.a("all_delete_msgId_appId", sb.toString());
                    com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload all removed messages reason: " + num + " allIds: " + sb.toString());
                    a(a, a2);
                }
                f1000a.remove(num);
            }
        }
    }

    private static void a(Context context, final hf hfVar) {
        if (f1001a) {
            com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload message notification:" + hfVar);
        }
        com.xiaomi.push.af.a(context).a(new Runnable() { // from class: com.xiaomi.push.service.bd.1
            @Override // java.lang.Runnable
            public void run() {
                byte[] a2 = hq.a(w.a(hf.this.d(), hf.this.b(), hf.this, gg.Notification));
                if (bd.a instanceof XMPushService) {
                    ((XMPushService) bd.a).a(hf.this.d(), a2, true);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m14a("UNDatas UploadNotificationDatas failed because not xmsf");
                }
            }
        });
    }

    private static hf a(String str, String str2, String str3, String str4) {
        hf hfVar = new hf();
        if (str3 != null) {
            hfVar.c(str3);
        }
        if (str != null) {
            hfVar.b(str);
        }
        if (str2 != null) {
            hfVar.a(str2);
        }
        if (str4 != null) {
            hfVar.d(str4);
        }
        hfVar.a(false);
        return hfVar;
    }
}