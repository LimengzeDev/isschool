package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import java.util.Map;

public class v {
    private static a a;

    /* renamed from: a  reason: collision with other field name */
    private static b f1049a;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        Map<String, String> a(Context context, hc hcVar);

        /* renamed from: a  reason: collision with other method in class */
        void m717a(Context context, hc hcVar);

        void a(Context context, hc hcVar, hf hfVar);

        void a(String str, byte[] bArr, long j);

        boolean a(Context context, hc hcVar, boolean z);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface b {
        void a(hc hcVar);

        void a(String str);

        /* renamed from: a  reason: collision with other method in class */
        boolean m718a(hc hcVar);
    }

    public static void a(Context context, hc hcVar, hf hfVar) {
        a aVar = a;
        if (aVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("The Listener of EventProcessor must be set. Please check extension plugin initialization.");
        } else {
            aVar.a(context, hcVar, hfVar);
        }
    }

    public static boolean a(Context context, hc hcVar, boolean z) {
        a aVar = a;
        if (aVar == null || hcVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("pepa judement listener or container is null");
            return false;
        }
        return aVar.a(context, hcVar, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m715a(Context context, hc hcVar) {
        a aVar = a;
        if (aVar == null || hcVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("handle msg wrong");
        } else {
            aVar.m717a(context, hcVar);
        }
    }

    public static void a(String str, byte[] bArr, long j) {
        a aVar = a;
        if (aVar == null || bArr == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("handle send msg wrong");
        } else {
            aVar.a(str, bArr, j);
        }
    }

    public static Map<String, String> a(Context context, hc hcVar) {
        a aVar = a;
        if (aVar == null || hcVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("pepa listener or container is null");
            return null;
        }
        return aVar.a(context, hcVar);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m716a(hc hcVar) {
        b bVar = f1049a;
        if (bVar == null || hcVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("pepa handleReceiveMessage is null");
            return false;
        }
        return bVar.m718a(hcVar);
    }

    public static void a(hc hcVar) {
        b bVar = f1049a;
        if (bVar == null || hcVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("pepa clearMessage is null");
        } else {
            bVar.a(hcVar);
        }
    }

    public static void a(String str) {
        b bVar = f1049a;
        if (bVar == null || str == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("pepa clearMessage is null");
        } else {
            bVar.a(str);
        }
    }
}