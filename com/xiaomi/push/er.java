package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.push.dq;
import com.xiaomi.push.service.am;
import java.util.HashMap;

class er {
    public static void a(am.b bVar, String str, fb fbVar) {
        String a;
        dq.c cVar = new dq.c();
        if (!TextUtils.isEmpty(bVar.c)) {
            cVar.a(bVar.c);
        }
        if (!TextUtils.isEmpty(bVar.e)) {
            cVar.d(bVar.e);
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            cVar.e(bVar.f);
        }
        cVar.b(bVar.f964a ? "1" : "0");
        if (!TextUtils.isEmpty(bVar.d)) {
            cVar.c(bVar.d);
        } else {
            cVar.c("XIAOMI-SASL");
        }
        es esVar = new es();
        esVar.c(bVar.f965b);
        esVar.a(Integer.parseInt(bVar.g));
        esVar.b(bVar.f962a);
        esVar.a("BIND", (String) null);
        esVar.a(esVar.e());
        com.xiaomi.channel.commonutils.logger.b.m14a("[Slim]: bind id=" + esVar.e());
        HashMap hashMap = new HashMap();
        hashMap.put("challenge", str);
        hashMap.put("token", bVar.c);
        hashMap.put("chid", bVar.g);
        hashMap.put("from", bVar.f965b);
        hashMap.put("id", esVar.e());
        hashMap.put("to", "xiaomi.com");
        if (bVar.f964a) {
            hashMap.put("kick", "1");
        } else {
            hashMap.put("kick", "0");
        }
        if (!TextUtils.isEmpty(bVar.e)) {
            hashMap.put("client_attrs", bVar.e);
        } else {
            hashMap.put("client_attrs", "");
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            hashMap.put("cloud_attrs", bVar.f);
        } else {
            hashMap.put("cloud_attrs", "");
        }
        if (bVar.d.equals("XIAOMI-PASS") || bVar.d.equals("XMPUSH-PASS")) {
            a = ba.a(bVar.d, null, hashMap, bVar.h);
        } else {
            bVar.d.equals("XIAOMI-SASL");
            a = null;
        }
        cVar.f(a);
        esVar.a(cVar.a(), (String) null);
        fbVar.b(esVar);
    }

    public static void a(String str, String str2, fb fbVar) {
        es esVar = new es();
        esVar.c(str2);
        esVar.a(Integer.parseInt(str));
        esVar.a("UBND", (String) null);
        fbVar.b(esVar);
    }
}