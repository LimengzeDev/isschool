package com.xiaomi.push;

import android.content.Context;
import com.xckj.base.Constant.ISKeyConstant;
import java.util.HashMap;
import java.util.List;

public class cq {
    private final String a = "disconnection_event";
    private final String b = ISKeyConstant.CHAT_KEY_HONGBAO_COUNT;
    private final String c = "host";
    private final String d = "network_state";
    private final String e = "reason";
    private final String f = "ping_interval";
    private final String g = "network_type";
    private final String h = "wifi_digest";
    private final String i = "duration";
    private final String j = "disconnect_time";
    private final String k = "connect_time";
    private final String l = "xmsf_vc";
    private final String m = "android_vc";
    private final String n = "uuid";

    public void a(Context context, List<cp> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        co.a("upload size = " + list.size());
        String m709a = com.xiaomi.push.service.q.m709a(context);
        for (cp cpVar : list) {
            HashMap hashMap = new HashMap();
            hashMap.put(ISKeyConstant.CHAT_KEY_HONGBAO_COUNT, Integer.valueOf(cpVar.a()));
            hashMap.put("host", cpVar.m210a());
            hashMap.put("network_state", Integer.valueOf(cpVar.b()));
            hashMap.put("reason", Integer.valueOf(cpVar.c()));
            hashMap.put("ping_interval", Long.valueOf(cpVar.m209a()));
            hashMap.put("network_type", Integer.valueOf(cpVar.d()));
            hashMap.put("wifi_digest", cpVar.m212b());
            hashMap.put("connected_network_type", Integer.valueOf(cpVar.e()));
            hashMap.put("duration", Long.valueOf(cpVar.m211b()));
            hashMap.put("disconnect_time", Long.valueOf(cpVar.m213c()));
            hashMap.put("connect_time", Long.valueOf(cpVar.m214d()));
            hashMap.put("xmsf_vc", Integer.valueOf(cpVar.f()));
            hashMap.put("android_vc", Integer.valueOf(cpVar.g()));
            hashMap.put("uuid", m709a);
            ei.a().a("disconnection_event", hashMap);
        }
    }
}