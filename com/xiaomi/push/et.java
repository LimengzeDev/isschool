package com.xiaomi.push;

import android.util.Log;
import com.xiaomi.push.ew;

/* JADX INFO: Access modifiers changed from: package-private */
public class et {
    private static final boolean a = Log.isLoggable("BCompressed", 3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(es esVar, byte[] bArr) {
        try {
            byte[] a2 = ew.a.a(bArr);
            if (a) {
                com.xiaomi.channel.commonutils.logger.b.m15a("BCompressed", "decompress " + bArr.length + " to " + a2.length + " for " + esVar);
                if (esVar.f426a == 1) {
                    com.xiaomi.channel.commonutils.logger.b.m15a("BCompressed", "decompress not support upStream");
                }
            }
            return a2;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m15a("BCompressed", "decompress error " + e);
            return bArr;
        }
    }
}