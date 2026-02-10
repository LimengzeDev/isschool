package com.xiaomi.push.service;

import com.xiaomi.push.hf;

public class g {
    private static a a;

    /* renamed from: a  reason: collision with other field name */
    private static b f1007a;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        boolean a(hf hfVar);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface b {
    }

    public static void a(b bVar) {
        f1007a = bVar;
    }

    public static boolean a(hf hfVar) {
        if (a == null || hfVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("rc params is null, not cpra");
            return false;
        } else if (!com.xiaomi.push.j.m591a(com.xiaomi.push.s.m603a())) {
            com.xiaomi.channel.commonutils.logger.b.m14a("rc app not permission to cpra");
            return false;
        } else {
            return a.a(hfVar);
        }
    }
}