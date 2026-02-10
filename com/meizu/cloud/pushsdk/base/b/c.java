package com.meizu.cloud.pushsdk.base.b;

import android.os.HandlerThread;
import android.os.Looper;
import com.meizu.cloud.pushsdk.base.b.b;
import java.util.HashMap;
import java.util.Map;

public class c {
    private static Map<b.a, b> a = new HashMap();
    private static b b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.meizu.cloud.pushsdk.base.b.c$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.a.values().length];
            a = iArr;
            try {
                iArr[b.a.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.a.IO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.a.EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.a.COMPUTATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static HandlerThread a(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.setDaemon(true);
        handlerThread.start();
        return handlerThread;
    }

    public static b a() {
        if (b == null) {
            b = a(b.a.EVENT);
        }
        return b;
    }

    public static synchronized b a(b.a aVar) {
        b bVar;
        synchronized (c.class) {
            bVar = a.get(aVar);
            if (bVar == null) {
                int i = AnonymousClass1.a[aVar.ordinal()];
                if (i == 1) {
                    bVar = new b(Looper.getMainLooper());
                } else if (i == 2) {
                    bVar = new b(a("io").getLooper());
                } else if (i == 3) {
                    bVar = new b(a("event").getLooper());
                } else if (i == 4) {
                    bVar = new b(a("computation").getLooper());
                }
                a.put(aVar, bVar);
            }
        }
        return bVar;
    }
}