package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

public class TbsVideoUtils {
    private static s a;

    private static void a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (a == null) {
                g.a(true).a(context, false, false);
                u a2 = g.a(true).a();
                DexLoader c = a2 != null ? a2.c() : null;
                if (c != null) {
                    a = new s(c);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        a(context);
        s sVar = a;
        if (sVar != null) {
            sVar.a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        a(context);
        s sVar = a;
        return sVar != null ? sVar.a(context) : "";
    }
}