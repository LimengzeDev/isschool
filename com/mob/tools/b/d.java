package com.mob.tools.b;

import android.content.Context;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0112r;
import com.mob.commons.ab;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public class d {
    private static d a = null;
    private static volatile boolean d = false;
    private Context b;
    private HashMap<String, Object> c;
    private volatile File g;
    private long k;
    private long l;
    private long m;
    private final byte[] e = new byte[0];
    private AtomicBoolean f = new AtomicBoolean(false);
    private ConcurrentLinkedQueue<CountDownLatch> h = new ConcurrentLinkedQueue<>();
    private volatile String i = null;
    private volatile int j = -1;

    public static d a(Context context) {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new d(context);
                }
            }
        }
        return a;
    }

    private d(Context context) {
        this.b = context;
    }

    public final CountDownLatch a() {
        return a(e());
    }

    public void a(int i) {
        this.j = i;
    }

    public int b() {
        return this.j;
    }

    public final CountDownLatch a(final String str) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        NLog mobLog = MobLog.getInstance();
        mobLog.d("dhs ofr: " + countDownLatch, new Object[0]);
        this.h.offer(countDownLatch);
        z.f.execute(new Runnable() { // from class: com.mob.tools.b.d.1
            /* JADX WARN: Removed duplicated region for block: B:45:0x02bd A[Catch: all -> 0x04ad, TryCatch #6 {, blocks: (B:4:0x0009, B:9:0x0064, B:11:0x00c4, B:13:0x00cc, B:14:0x0130, B:19:0x0155, B:21:0x01b5, B:23:0x01bd, B:24:0x0221, B:68:0x03da, B:70:0x043c, B:72:0x0444, B:73:0x04a8, B:83:0x05a4, B:84:0x05ad, B:6:0x001f, B:8:0x005e, B:16:0x0132, B:18:0x0145, B:35:0x0286, B:37:0x028e, B:39:0x0294, B:43:0x029d, B:45:0x02bd, B:47:0x02e3, B:54:0x033e, B:56:0x036c, B:58:0x0378, B:60:0x0385, B:62:0x038b, B:67:0x03cf, B:48:0x02f6, B:53:0x032b), top: B:104:0x0009 }] */
            /* JADX WARN: Removed duplicated region for block: B:53:0x032b A[Catch: all -> 0x04ad, TryCatch #6 {, blocks: (B:4:0x0009, B:9:0x0064, B:11:0x00c4, B:13:0x00cc, B:14:0x0130, B:19:0x0155, B:21:0x01b5, B:23:0x01bd, B:24:0x0221, B:68:0x03da, B:70:0x043c, B:72:0x0444, B:73:0x04a8, B:83:0x05a4, B:84:0x05ad, B:6:0x001f, B:8:0x005e, B:16:0x0132, B:18:0x0145, B:35:0x0286, B:37:0x028e, B:39:0x0294, B:43:0x029d, B:45:0x02bd, B:47:0x02e3, B:54:0x033e, B:56:0x036c, B:58:0x0378, B:60:0x0385, B:62:0x038b, B:67:0x03cf, B:48:0x02f6, B:53:0x032b), top: B:104:0x0009 }] */
            /* JADX WARN: Removed duplicated region for block: B:66:0x03cc A[Catch: all -> 0x03cf, TRY_LEAVE, TryCatch #5 {all -> 0x03cf, blocks: (B:64:0x03c6, B:66:0x03cc), top: B:102:0x03c6 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                String str2;
                File b;
                boolean z;
                String a2;
                HashMap a3;
                synchronized (d.this.e) {
                    com.mob.tools.c.a.c.set(true);
                    long currentTimeMillis = System.currentTimeMillis();
                    MobLog.getInstance().d("dhs stch: " + d.this.e(str), new Object[0]);
                    File file = new File(MobSDK.getContext().getFilesDir(), C0112r.b("003PcbcbTg"));
                    if (!d.this.e(str)) {
                        boolean unused = d.d = false;
                        ResHelper.deleteFileAndFolder(file);
                        d.this.m = System.currentTimeMillis() - currentTimeMillis;
                        MobLog.getInstance().d("dhs ctd: " + countDownLatch, new Object[0]);
                        countDownLatch.countDown();
                        d.this.h.remove(countDownLatch);
                        MobLog.getInstance().d("dhs tt " + d.this.m, new Object[0]);
                        if (d.this.m > 3500 && d.this.b() == 16) {
                            com.mob.commons.g a4 = com.mob.commons.g.a();
                            Throwable th = new Throwable(("-t-" + d.this.m) + "-d-" + d.this.l + "-l-" + d.this.k + " ");
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            sb.append(d.this.i);
                            a4.a(3, 11, th, sb.toString());
                        }
                        return;
                    }
                    d.this.a(0);
                    String b2 = d.this.b(str);
                    if (TextUtils.isEmpty(b2)) {
                        boolean unused2 = d.d = false;
                        com.mob.commons.g.a().a(-1, 4, "", "");
                        d.this.m = System.currentTimeMillis() - currentTimeMillis;
                        MobLog.getInstance().d("dhs ctd: " + countDownLatch, new Object[0]);
                        countDownLatch.countDown();
                        d.this.h.remove(countDownLatch);
                        MobLog.getInstance().d("dhs tt " + d.this.m, new Object[0]);
                        if (d.this.m > 3500 && d.this.b() == 16) {
                            com.mob.commons.g a5 = com.mob.commons.g.a();
                            Throwable th2 = new Throwable(("-t-" + d.this.m) + "-d-" + d.this.l + "-l-" + d.this.k + " ");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("");
                            sb2.append(d.this.i);
                            a5.a(3, 11, th2, sb2.toString());
                        }
                        return;
                    }
                    if (!DH.SyncMtd.isInMainProcess()) {
                        String str3 = DH.SyncMtd.getCurrentProcessName() + "";
                        String packageName = DH.SyncMtd.getPackageName();
                        if (str3.contains(packageName)) {
                            str3 = str3.replace(packageName, "");
                        }
                        str2 = b2 + "_" + str3.replace(Constants.COLON_SEPARATOR, "");
                        try {
                            MobLog.getInstance().d("dhs cld nm " + str2, new Object[0]);
                        } catch (Throwable unused3) {
                        }
                        b = d.this.b(file, str2);
                        z = b == null && b.exists() && b.isFile();
                        MobLog.getInstance().d("dhs cac: " + z, new Object[0]);
                        String MD5 = Data.MD5(b);
                        if (z) {
                            d.this.a(8);
                            d dVar = d.this;
                            a2 = dVar.a(dVar.c(str), b, b2);
                        } else {
                            d.this.a(5);
                            boolean equals = b2.equals(MD5);
                            MobLog.getInstance().d("dhs m5: " + equals, new Object[0]);
                            if (equals) {
                                MobLog.getInstance().d("dhs tbm: " + d.this.f.get(), new Object[0]);
                                if (!d.this.f.compareAndSet(false, true)) {
                                    MD5 = "";
                                }
                                a2 = MD5;
                            } else {
                                d.this.a(6);
                                d dVar2 = d.this;
                                a2 = dVar2.a(dVar2.c(str), b, b2);
                            }
                        }
                        MobLog.getInstance().d("dhs cl:  tm5: " + a2 + ", cm5: " + d.this.i, new Object[0]);
                        if (!TextUtils.isEmpty(a2) && !a2.equals(d.this.i)) {
                            d.this.a(b);
                            a3 = d.this.a(b, a2);
                            if (a3 != null || a3.isEmpty()) {
                                try {
                                    if (b.exists()) {
                                        b.delete();
                                    }
                                } catch (Throwable unused4) {
                                }
                                MobLog.getInstance().d("dhs l fail", new Object[0]);
                            } else {
                                MobLog.getInstance().d("dhs l succ", new Object[0]);
                                f fVar = new f(a3);
                                d.this.i = Data.MD5(b);
                                boolean unused5 = d.d = c.a(d.this.b).a(fVar);
                                d.this.a(16);
                                MobLog.getInstance().d("dhs fin", new Object[0]);
                            }
                        }
                        d.this.m = System.currentTimeMillis() - currentTimeMillis;
                        MobLog.getInstance().d("dhs ctd: " + countDownLatch, new Object[0]);
                        countDownLatch.countDown();
                        d.this.h.remove(countDownLatch);
                        MobLog.getInstance().d("dhs tt " + d.this.m, new Object[0]);
                        if (d.this.m > 3500 && d.this.b() == 16) {
                            com.mob.commons.g.a().a(3, 11, new Throwable(("-t-" + d.this.m) + "-d-" + d.this.l + "-l-" + d.this.k + " "), "" + d.this.i);
                        }
                        com.mob.tools.c.a.c.set(false);
                    }
                    str2 = b2;
                    b = d.this.b(file, str2);
                    if (b == null) {
                    }
                    MobLog.getInstance().d("dhs cac: " + z, new Object[0]);
                    String MD52 = Data.MD5(b);
                    if (z) {
                    }
                    MobLog.getInstance().d("dhs cl:  tm5: " + a2 + ", cm5: " + d.this.i, new Object[0]);
                    if (!TextUtils.isEmpty(a2)) {
                        d.this.a(b);
                        a3 = d.this.a(b, a2);
                        if (a3 != null) {
                        }
                        if (b.exists()) {
                        }
                        MobLog.getInstance().d("dhs l fail", new Object[0]);
                    }
                    d.this.m = System.currentTimeMillis() - currentTimeMillis;
                    MobLog.getInstance().d("dhs ctd: " + countDownLatch, new Object[0]);
                    countDownLatch.countDown();
                    d.this.h.remove(countDownLatch);
                    MobLog.getInstance().d("dhs tt " + d.this.m, new Object[0]);
                    if (d.this.m > 3500) {
                        com.mob.commons.g.a().a(3, 11, new Throwable(("-t-" + d.this.m) + "-d-" + d.this.l + "-l-" + d.this.k + " "), "" + d.this.i);
                    }
                    com.mob.tools.c.a.c.set(false);
                }
            }
        });
        return countDownLatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        if (this.g != null && this.g.exists()) {
            if (this.g.delete()) {
                MobLog.getInstance().d("dhs dof succ", new Object[0]);
            } else {
                MobLog.getInstance().d("dhs dof fail", new Object[0]);
            }
        }
        this.g = file;
    }

    public static boolean c() {
        return d;
    }

    public CountDownLatch d() {
        ConcurrentLinkedQueue<CountDownLatch> concurrentLinkedQueue = this.h;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return this.h.peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> a(File file, String str) {
        HashMap hashMap = new HashMap();
        String c = ab.a().c();
        if (TextUtils.isEmpty(c)) {
            c = HashonHelper.fromHashMap(hashMap);
        }
        HashMap<String, Object> hashMap2 = new HashMap<>();
        if (this.c == null) {
            HashMap<String, Object> hashMap3 = new HashMap<>();
            this.c = hashMap3;
            hashMap3.put("cacheMap", new ConcurrentHashMap());
            this.c.put("invokeTimesMap", new ConcurrentHashMap());
            this.c.put("expireTimeMap", new ConcurrentHashMap());
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            com.mob.commons.cc.a.a(MobSDK.getContext(), file.getAbsolutePath(), c, hashMap2, this.c);
            this.k = System.currentTimeMillis() - currentTimeMillis;
            MobLog.getInstance().d(TextUtils.isEmpty(null) ? String.format("dhs l %d", Long.valueOf(this.k)) : null, new Object[0]);
        } catch (Throwable th) {
            try {
                r3 = "dhs l e: " + th.getMessage();
                hashMap2.clear();
                com.mob.commons.g.a().a(5, b(), th, "" + str);
                MobLog.getInstance().d(th);
            } catch (Throwable unused) {
            }
            this.k = System.currentTimeMillis() - currentTimeMillis;
            if (TextUtils.isEmpty(r3)) {
                r3 = String.format("dhs l %d", Long.valueOf(this.k));
            }
            MobLog.getInstance().d(r3, new Object[0]);
        }
        return hashMap2;
    }

    private String e() {
        try {
            String str = (String) com.mob.commons.b.b(C0112r.b("002[eheh"), (Object) null);
            return str == null ? (String) com.mob.commons.b.b(C0112r.b("009;eheecidkefch;hbg"), (Object) null) : str;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split("#")) == null || split.length != 2) {
            return null;
        }
        return split[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split("#")) == null || split.length != 2) {
            return null;
        }
        return split[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File b(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        d(str);
        return new File(file, str);
    }

    private void d(String str) {
        File dataCacheFile = ResHelper.getDataCacheFile(this.b, str);
        if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
            return;
        }
        dataCacheFile.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        return (TextUtils.isEmpty(b(str)) || TextUtils.isEmpty(c(str))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, File file, String str2) {
        FileOutputStream fileOutputStream;
        if (!TextUtils.isEmpty(str) && file != null) {
            long currentTimeMillis = System.currentTimeMillis();
            String str3 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    MobLog.getInstance().d("dhs d...", new Object[0]);
                    new NetworkHelper().download(str, fileOutputStream, null);
                    String MD5 = Data.MD5(file);
                    if (TextUtils.equals(str2, MD5)) {
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(null)) {
                            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis2;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis2));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        return MD5;
                    }
                    com.mob.commons.g.a().a(-1, 20, "", str2);
                    if (file.exists()) {
                        file.delete();
                    }
                    v.a(fileOutputStream);
                    if (TextUtils.isEmpty(null)) {
                        long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis;
                        this.l = currentTimeMillis3;
                        str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis3));
                    }
                    MobLog.getInstance().d(str3, new Object[0]);
                    return "";
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        str3 = "dhs d e: " + th.getMessage();
                        MobLog.getInstance().d(th);
                        com.mob.commons.g.a().a(2, b(), th, "" + str2);
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis4;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis4));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        return "";
                    } catch (Throwable th2) {
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long currentTimeMillis5 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis5;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis5));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }
        return "";
    }
}