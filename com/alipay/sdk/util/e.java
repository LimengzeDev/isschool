package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.data.a;
import com.alipay.sdk.util.n;
import java.util.List;

public class e {
    public static final String a = "failed";
    public static final String b = "scheme_failed";
    private Activity c;
    private IAlixPay d;
    private boolean f;
    private a g;
    private final Object e = IAlixPay.class;
    private ServiceConnection h = new f(this);
    private String i = null;
    private IRemoteServiceCallback j = new h(this);

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        void a();

        void b();
    }

    public e(Activity activity, a aVar) {
        this.c = activity;
        this.g = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:3:0x0003, B:7:0x0017, B:10:0x0021, B:12:0x0027, B:15:0x002e, B:18:0x0037, B:20:0x003b, B:23:0x0048, B:25:0x0051, B:27:0x0055, B:28:0x0059, B:24:0x004d, B:6:0x0015), top: B:35:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(String str) {
        n.a a2;
        String str2 = "";
        try {
            List<a.C0042a> f = com.alipay.sdk.data.a.g().f();
            if (!com.alipay.sdk.data.a.g().q || f == null) {
                f = com.alipay.sdk.app.i.a;
            }
            a2 = n.a(this.c, f);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, com.alipay.sdk.app.statistic.c.F, th);
        }
        if (a2 == null || a2.a() || a2.b() || n.a(a2.a)) {
            return a;
        }
        if (a2.a != null && !"com.eg.android.AlipayGphone".equals(a2.a.packageName)) {
            str2 = a2.a.packageName;
            r1 = a2.a != null ? a2.a.versionCode : 0;
            a(a2);
            return a(str, str2, r1);
        }
        str2 = n.a();
        if (a2.a != null) {
        }
        a(a2);
        return a(str, str2, r1);
    }

    private void a(n.a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar == null || (packageInfo = aVar.a) == null) {
            return;
        }
        String str = packageInfo.packageName;
        Intent intent = new Intent();
        intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
        try {
            this.c.startActivity(intent);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, com.alipay.sdk.app.statistic.c.J, th);
        }
        Thread.sleep(200L);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:52:0x01aa
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    private java.lang.String a(java.lang.String r17, java.lang.String r18, int r19) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.e.a(java.lang.String, java.lang.String, int):java.lang.String");
    }

    private static boolean a(String str, Context context) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) == null) {
                com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, "BSPDetectFail", "");
                return false;
            }
            return true;
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ec, code lost:
        if (r9 != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ee, code lost:
        r9.setRequestedOrientation(0);
        r7.f = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012a, code lost:
        if (r9 != null) goto L49;
     */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.alipay.android.app.IAlixPay, android.content.ServiceConnection, com.alipay.sdk.util.e$a, com.alipay.android.app.IRemoteServiceCallback] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String a(String str, String str2) {
        Activity activity;
        String c;
        Activity activity2;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(n.a(str2));
        String a2 = n.a(this.c, str2);
        try {
            if (!this.c.getApplicationContext().bindService(intent, this.h, 1)) {
                throw new Throwable("bindService fail");
            }
            synchronized (this.e) {
                if (this.d == null) {
                    try {
                        this.e.wait(com.alipay.sdk.data.a.g().a());
                    } catch (InterruptedException e) {
                        com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, com.alipay.sdk.app.statistic.c.D, e);
                    }
                }
            }
            try {
            } catch (Throwable th) {
                try {
                    com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, com.alipay.sdk.app.statistic.c.A, th);
                    c = com.alipay.sdk.app.j.c();
                    try {
                        this.d.unregisterCallback(this.j);
                    } catch (Throwable th2) {
                        c.a(th2);
                    }
                    try {
                        this.c.getApplicationContext().unbindService(this.h);
                    } catch (Throwable th3) {
                        c.a(th3);
                    }
                    this.g = null;
                    this.j = null;
                    this.h = null;
                    this.d = null;
                    if (this.f) {
                        activity2 = this.c;
                    }
                } finally {
                    try {
                        this.d.unregisterCallback(this.j);
                    } catch (Throwable th4) {
                        c.a(th4);
                    }
                    try {
                        this.c.getApplicationContext().unbindService(this.h);
                    } catch (Throwable th5) {
                        c.a(th5);
                    }
                    this.g = null;
                    this.j = null;
                    this.h = null;
                    this.d = null;
                    if (this.f && (activity = this.c) != null) {
                        activity.setRequestedOrientation(0);
                        this.f = false;
                    }
                }
            }
            if (this.d == null) {
                String a3 = n.a(this.c, str2);
                com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, com.alipay.sdk.app.statistic.c.x, a2 + "|" + a3);
                return a;
            }
            a aVar = this.g;
            if (aVar != null) {
                aVar.a();
            }
            if (this.c.getRequestedOrientation() == 0) {
                this.c.setRequestedOrientation(1);
                this.f = true;
            }
            this.d.registerCallback(this.j);
            c = this.d.Pay(str);
            try {
                this.d.unregisterCallback(this.j);
            } catch (Throwable th6) {
                c.a(th6);
            }
            try {
                this.c.getApplicationContext().unbindService(this.h);
            } catch (Throwable th7) {
                c.a(th7);
            }
            this.g = null;
            this.j = null;
            this.h = null;
            this.d = null;
            if (this.f) {
                activity2 = this.c;
            }
            return c;
        } catch (Throwable th8) {
            com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, com.alipay.sdk.app.statistic.c.C, th8);
            return a;
        }
    }

    public void a() {
        this.c = null;
    }
}