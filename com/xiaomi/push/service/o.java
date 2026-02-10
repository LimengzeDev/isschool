package com.xiaomi.push.service;

import android.text.TextUtils;
import com.neutral.netsdk.HCNetSDK;
import com.xckj.httplibrary.ErrorCodeUtil;
import com.xiaomi.push.gf;
import com.xiaomi.push.gg;
import com.xiaomi.push.gk;
import com.xiaomi.push.gt;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class o implements gf {
    private final XMPushService a;

    public o(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.gf
    public void a(final List<gk> list, final String str, final String str2) {
        this.a.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.o.1
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "Send tiny data.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                String a = o.this.a(str);
                ArrayList<hf> a2 = az.a(list, str, a, HCNetSDK.EXCEPTION_EXCHANGE);
                if (a2 != null) {
                    Iterator<hf> it = a2.iterator();
                    while (it.hasNext()) {
                        hf next = it.next();
                        next.a("uploadWay", "longXMPushService");
                        hc a3 = w.a(str, a, next, gg.Notification);
                        if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str, str2)) {
                            if (a3.m494a() == null) {
                                gt gtVar = new gt();
                                gtVar.a(ErrorCodeUtil.ERROR_UNKNOWN);
                                a3.a(gtVar);
                            }
                            a3.m494a().b("ext_traffic_source_pkg", str2);
                        }
                        o.this.a.a(str, hq.a(a3), true);
                    }
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }
}