package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsPrivacyAccess;
import com.tencent.smtt.sdk.a.e;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class d {
    private static String a = "EmergencyManager";
    private static int b = 0;
    private static int c = 1;
    private static int d = 2;
    private static int e = 3;
    private static int f = 4;
    private static int g = 5;
    private static d h;
    private long i = 60000;
    private long j = 86400000;
    private boolean k = false;

    private d() {
    }

    public static synchronized d a() {
        d dVar;
        synchronized (d.class) {
            if (h == null) {
                h = new d();
            }
            dVar = h;
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Context context, int i, List<com.tencent.smtt.sdk.a.b> list) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.tencent.smtt.sdk.a.g a2 = com.tencent.smtt.sdk.a.g.a();
        List<String> a3 = a2.a(context, "emergence_ids");
        HashSet hashSet = new HashSet();
        if (a3 != null && !a3.isEmpty()) {
            for (String str3 : a3) {
                String[] a4 = com.tencent.smtt.sdk.a.g.a(str3);
                if (a4 != null && a4.length == 4) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a4[0])));
                }
            }
        }
        for (com.tencent.smtt.sdk.a.b bVar : list) {
            int b2 = bVar.b();
            int a5 = bVar.a();
            if (hashSet.contains(Integer.valueOf(a5))) {
                str = a;
                str2 = "Command has been executed: " + bVar.toString() + ", ignored";
            } else if (bVar.e()) {
                str = a;
                str2 = "Command is out of date: " + bVar.toString() + ", now: " + com.tencent.smtt.sdk.a.a.a(System.currentTimeMillis());
            } else {
                linkedHashMap.put(Integer.valueOf(b2), bVar.c());
                a2.a(context, "emergence_ids", com.tencent.smtt.sdk.a.g.a(new String[]{String.valueOf(a5), String.valueOf(bVar.b()), String.valueOf(bVar.c()), String.valueOf(bVar.d())}));
            }
            TbsLog.d(str, str2);
        }
        a(context, Integer.valueOf(i), linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046 A[Catch: all -> 0x00e7, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x001d, B:6:0x0025, B:13:0x003e, B:15:0x0046, B:16:0x004a, B:20:0x005d, B:21:0x008b, B:23:0x0091, B:25:0x009d, B:27:0x00a3, B:29:0x00a7, B:31:0x00bc, B:35:0x00c9, B:34:0x00c5, B:17:0x004e, B:7:0x0029, B:12:0x0039), top: B:43:0x0001, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[Catch: all -> 0x00e7, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x001d, B:6:0x0025, B:13:0x003e, B:15:0x0046, B:16:0x004a, B:20:0x005d, B:21:0x008b, B:23:0x0091, B:25:0x009d, B:27:0x00a3, B:29:0x00a7, B:31:0x00bc, B:35:0x00c9, B:34:0x00c5, B:17:0x004e, B:7:0x0029, B:12:0x0039), top: B:43:0x0001, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void b(final Context context) {
        int i;
        Integer valueOf;
        String configurePrivacy;
        String[] a2;
        com.tencent.smtt.sdk.a.c cVar = new com.tencent.smtt.sdk.a.c();
        cVar.a(com.tencent.smtt.utils.b.a(context));
        cVar.b(com.tencent.smtt.utils.b.d(context));
        if (TbsPrivacyAccess.AndroidVersion.isEnabled()) {
            valueOf = Integer.valueOf(com.tencent.smtt.utils.b.b(context));
        } else {
            try {
                i = Integer.parseInt(TbsPrivacyAccess.getConfigurePrivacy(context, TbsPrivacyAccess.ConfigurablePrivacy.ANDROID_VERSION, "0"));
            } catch (Throwable unused) {
                i = 0;
            }
            if (i != 0) {
                valueOf = Integer.valueOf(i);
            }
            if (TbsPrivacyAccess.DeviceModel.isEnabled()) {
                configurePrivacy = TbsPrivacyAccess.getConfigurePrivacy(context, TbsPrivacyAccess.ConfigurablePrivacy.DEVICE_MODEL, "");
                if (!TextUtils.isEmpty(configurePrivacy)) {
                }
                cVar.d("x5webview");
                cVar.b(Integer.valueOf(QbSdk.getTbsSdkVersion()));
                cVar.c(Integer.valueOf(QbSdk.getTbsVersion(context)));
                ArrayList arrayList = new ArrayList();
                for (String str : com.tencent.smtt.sdk.a.g.a().a(context, "emergence_ids")) {
                    try {
                        if (!TextUtils.isEmpty(str) && (a2 = com.tencent.smtt.sdk.a.g.a(str)) != null && a2.length == 4) {
                            int parseInt = Integer.parseInt(a2[0]);
                            if (System.currentTimeMillis() < Long.parseLong(a2[3])) {
                                arrayList.add(Integer.valueOf(parseInt));
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                cVar.a(arrayList);
                new com.tencent.smtt.sdk.a.e(context, com.tencent.smtt.utils.o.a(context).j(), cVar.a()).a(new e.a() { // from class: com.tencent.smtt.sdk.d.1
                    @Override // com.tencent.smtt.sdk.a.e.a
                    public void a(String str2) {
                        d dVar;
                        Context context2;
                        int i2;
                        ArrayList arrayList2;
                        com.tencent.smtt.sdk.a.d a3 = com.tencent.smtt.sdk.a.d.a(str2);
                        if (a3 == null || a3.a() != 0) {
                            dVar = d.this;
                            context2 = context;
                            i2 = d.e;
                            arrayList2 = new ArrayList();
                        } else {
                            com.tencent.smtt.sdk.a.g.a().a(context, "emergence_req_interval", a3.b());
                            List<com.tencent.smtt.sdk.a.b> c2 = a3.c();
                            if (c2 != null) {
                                d.this.a(context, d.b, c2);
                                return;
                            }
                            dVar = d.this;
                            context2 = context;
                            i2 = d.d;
                            arrayList2 = new ArrayList();
                        }
                        dVar.a(context2, i2, arrayList2);
                    }
                });
            } else {
                configurePrivacy = com.tencent.smtt.utils.b.c(context);
            }
            cVar.c(configurePrivacy);
            cVar.d("x5webview");
            cVar.b(Integer.valueOf(QbSdk.getTbsSdkVersion()));
            cVar.c(Integer.valueOf(QbSdk.getTbsVersion(context)));
            ArrayList arrayList2 = new ArrayList();
            while (r1.hasNext()) {
            }
            cVar.a(arrayList2);
            new com.tencent.smtt.sdk.a.e(context, com.tencent.smtt.utils.o.a(context).j(), cVar.a()).a(new e.a() { // from class: com.tencent.smtt.sdk.d.1
                @Override // com.tencent.smtt.sdk.a.e.a
                public void a(String str2) {
                    d dVar;
                    Context context2;
                    int i2;
                    ArrayList arrayList22;
                    com.tencent.smtt.sdk.a.d a3 = com.tencent.smtt.sdk.a.d.a(str2);
                    if (a3 == null || a3.a() != 0) {
                        dVar = d.this;
                        context2 = context;
                        i2 = d.e;
                        arrayList22 = new ArrayList();
                    } else {
                        com.tencent.smtt.sdk.a.g.a().a(context, "emergence_req_interval", a3.b());
                        List<com.tencent.smtt.sdk.a.b> c2 = a3.c();
                        if (c2 != null) {
                            d.this.a(context, d.b, c2);
                            return;
                        }
                        dVar = d.this;
                        context2 = context;
                        i2 = d.d;
                        arrayList22 = new ArrayList();
                    }
                    dVar.a(context2, i2, arrayList22);
                }
            });
        }
        cVar.a(valueOf);
        if (TbsPrivacyAccess.DeviceModel.isEnabled()) {
        }
        cVar.c(configurePrivacy);
        cVar.d("x5webview");
        cVar.b(Integer.valueOf(QbSdk.getTbsSdkVersion()));
        cVar.c(Integer.valueOf(QbSdk.getTbsVersion(context)));
        ArrayList arrayList22 = new ArrayList();
        while (r1.hasNext()) {
        }
        cVar.a(arrayList22);
        new com.tencent.smtt.sdk.a.e(context, com.tencent.smtt.utils.o.a(context).j(), cVar.a()).a(new e.a() { // from class: com.tencent.smtt.sdk.d.1
            @Override // com.tencent.smtt.sdk.a.e.a
            public void a(String str2) {
                d dVar;
                Context context2;
                int i2;
                ArrayList arrayList222;
                com.tencent.smtt.sdk.a.d a3 = com.tencent.smtt.sdk.a.d.a(str2);
                if (a3 == null || a3.a() != 0) {
                    dVar = d.this;
                    context2 = context;
                    i2 = d.e;
                    arrayList222 = new ArrayList();
                } else {
                    com.tencent.smtt.sdk.a.g.a().a(context, "emergence_req_interval", a3.b());
                    List<com.tencent.smtt.sdk.a.b> c2 = a3.c();
                    if (c2 != null) {
                        d.this.a(context, d.b, c2);
                        return;
                    }
                    dVar = d.this;
                    context2 = context;
                    i2 = d.d;
                    arrayList222 = new ArrayList();
                }
                dVar.a(context2, i2, arrayList222);
            }
        });
    }

    public synchronized void a(Context context) {
        com.tencent.smtt.sdk.a.g a2;
        if (!this.k) {
            this.k = true;
            com.tencent.smtt.sdk.a.g a3 = com.tencent.smtt.sdk.a.g.a();
            if (a3.b()) {
                a(context, f, new ArrayList());
            } else {
                a3.a(context);
                try {
                    long b2 = com.tencent.smtt.sdk.a.g.a().b(context, "emergence_timestamp");
                    long b3 = com.tencent.smtt.sdk.a.g.a().b(context, "emergence_req_interval");
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - b2;
                    long min = Math.min(Math.max(this.i, b3), this.j);
                    if (j > min) {
                        String str = a;
                        TbsLog.d(str, "Emergency configuration is out of date, attempt to query again, " + (j / 1000) + " seconds has past");
                        com.tencent.smtt.sdk.a.g.a().a(context, "emergence_timestamp", currentTimeMillis);
                        b(context);
                    } else {
                        a(context, c, new ArrayList());
                        String str2 = a;
                        TbsLog.d(str2, "Emergency configuration is up to date, " + (j / 1000) + " seconds has past, need " + (Math.abs(j - min) / 1000) + " more seconds for an another request");
                    }
                    a2 = com.tencent.smtt.sdk.a.g.a();
                } catch (Exception e2) {
                    a(context, g, new ArrayList());
                    String str3 = a;
                    TbsLog.d(str3, "Unexpected exception happened when query emergency configuration: " + e2.getMessage());
                    a2 = com.tencent.smtt.sdk.a.g.a();
                }
                a2.c();
            }
        }
    }

    public synchronized void a(Context context, Integer num, Map<Integer, String> map) {
        c.a().b(context);
        TbsLog.e(a, "Dispatch emergency commands on tbs extension");
        QbSdk.a(context, num, map);
        g a2 = g.a(true);
        if (a2 == null) {
            return;
        }
        u a3 = a2.a();
        if (a3 == null) {
            return;
        }
        DexLoader c2 = a3.c();
        if (c2 != null) {
            TbsLog.e(a, "Dispatch emergency commands on tbs shell");
            c2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.e(a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
    }
}