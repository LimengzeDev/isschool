package com.loc;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.hcnetsdk.jna.HCNetSDKByJNA;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: ApsManager.java */
public final class e {
    static boolean g = false;
    Context e;
    private List<Messenger> w;
    private boolean o = false;
    private boolean p = false;
    String a = null;
    b b = null;
    private long q = 0;
    private long r = 0;
    private eo s = null;
    AMapLocation c = null;
    private long t = 0;
    private int u = 0;
    a d = null;
    private j v = null;
    ej f = null;
    HashMap<Messenger, Long> h = new HashMap<>();
    fo i = null;
    long j = 0;
    long k = 0;
    String l = null;
    private boolean x = true;
    private String y = "";
    AMapLocationClientOption m = null;
    AMapLocationClientOption n = new AMapLocationClientOption();

    /* compiled from: ApsManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x010e A[Catch: all -> 0x011c, TryCatch #2 {all -> 0x011c, blocks: (B:21:0x0058, B:24:0x005e, B:55:0x0118, B:26:0x0063, B:27:0x006c, B:28:0x0071, B:30:0x0075, B:32:0x007d, B:34:0x0089, B:35:0x0092, B:37:0x009a, B:39:0x00a6, B:40:0x00ae, B:42:0x00b2, B:44:0x00ba, B:46:0x00c6, B:48:0x00db, B:49:0x00e1, B:50:0x00e7, B:51:0x00ed, B:52:0x00f8, B:53:0x0103, B:54:0x010e, B:20:0x0051), top: B:64:0x0051 }] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void handleMessage(Message message) {
            Messenger messenger;
            Throwable th;
            Bundle bundle;
            int i;
            e eVar;
            String str;
            try {
                bundle = message.getData();
                try {
                    messenger = message.replyTo;
                    if (bundle != null) {
                        try {
                            if (!bundle.isEmpty()) {
                                if (!e.this.a(bundle.getString("c"))) {
                                    if (message.what == 1) {
                                        fo.a((String) null, (int) HCNetSDKByJNA.NET_DVR_GET_DOOR_STATUS_HOLIDAY_PLAN);
                                        eo b = e.b("invalid handlder scode!!!#1002");
                                        ei eiVar = new ei();
                                        eiVar.f("#1002");
                                        eiVar.e("conitue");
                                        e.this.a(messenger, b, b.k(), eiVar);
                                        return;
                                    }
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                fj.a(th, "ApsServiceCore", "ActionHandler handlerMessage");
                                i = message.what;
                                if (i != 0) {
                                }
                                super.handleMessage(message);
                            } catch (Throwable th3) {
                                fj.a(th3, "actionHandler", "handleMessage");
                                return;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    messenger = null;
                    th = th4;
                }
            } catch (Throwable th5) {
                messenger = null;
                th = th5;
                bundle = null;
            }
            i = message.what;
            if (i != 0) {
                e.this.a(bundle);
                e.this.a(messenger, bundle);
            } else if (i != 1) {
                switch (i) {
                    case 9:
                        e.this.a(bundle);
                        e.this.f();
                        break;
                    case 10:
                        e.this.a(bundle);
                        eVar = e.this;
                        str = "FINE_LOC";
                        eVar.a(messenger, bundle, str);
                        break;
                    case 11:
                        e.this.c();
                        break;
                    case 12:
                        e.this.a(messenger);
                        break;
                    case 13:
                        Messenger messenger2 = message.replyTo;
                        if (messenger2 != null && e.this.w != null && !e.this.w.contains(messenger2)) {
                            e.this.w.add(messenger2);
                            if (e.this.w.size() == 1) {
                                e.this.e();
                                break;
                            }
                        }
                        break;
                    case 14:
                        Messenger messenger3 = message.replyTo;
                        if (messenger3 != null && e.this.w != null && e.this.w.contains(messenger3)) {
                            e.this.w.remove(messenger3);
                        }
                        if (e.this.w != null && e.this.w.size() == 0) {
                            e.this.f.h();
                            break;
                        }
                        break;
                    case 15:
                        e.this.a(bundle);
                        eVar = e.this;
                        str = "COARSE_LOC";
                        eVar.a(messenger, bundle, str);
                        break;
                }
            } else {
                e.this.a(bundle);
                e.this.b(messenger, bundle);
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ApsManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                e.this.v = new j(e.this.e);
                fi.b(e.this.e);
                fi.a(e.this.e);
                e.this.f = new ej(false);
                super.onLooperPrepared();
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable th) {
                fj.a(th, "APSManager$ActionThread", "run");
            }
        }
    }

    public e(Context context) {
        this.e = null;
        this.e = context;
    }

    private static eo a(int i, String str) {
        try {
            eo eoVar = new eo("");
            eoVar.setErrorCode(i);
            eoVar.setLocationDetail(str);
            return eoVar;
        } catch (Throwable th) {
            fj.a(th, "ApsServiceCore", "newInstanceAMapLoc");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        try {
            if (this.o) {
                ej ejVar = this.f;
                if (ejVar != null) {
                    ejVar.a();
                    return;
                }
                return;
            }
            fj.a(this.e);
            if (bundle != null) {
                this.n = fj.a(bundle.getBundle("optBundle"));
            }
            this.f.a(this.e);
            this.f.b();
            a(this.n);
            this.f.c();
            this.o = true;
            this.x = true;
            this.y = "";
            List<Messenger> list = this.w;
            if (list == null || list.size() <= 0) {
                return;
            }
            e();
        } catch (Throwable th) {
            this.x = false;
            th.printStackTrace();
            this.y = th.getMessage();
            fj.a(th, "ApsServiceCore", "init");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger) {
        this.h.remove(messenger);
    }

    private static void a(Messenger messenger, int i, Bundle bundle) {
        if (messenger != null) {
            try {
                Message obtain = Message.obtain();
                obtain.setData(bundle);
                obtain.what = i;
                messenger.send(obtain);
            } catch (Throwable th) {
                fj.a(th, "ApsServiceCore", "sendMessage");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty() || this.p) {
                    return;
                }
                this.p = true;
                b(messenger);
            } catch (Throwable th) {
                fj.a(th, "ApsServiceCore", "doInitAuth");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger, AMapLocation aMapLocation, String str, ei eiVar) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("nb", str);
        bundle.putParcelable("statics", eiVar);
        this.h.put(messenger, Long.valueOf(fq.b()));
        a(messenger, 1, bundle);
    }

    private void a(Messenger messenger, String str) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putInt("I_MAX_GEO_DIS", fi.i() * 3);
        bundle.putInt("I_MIN_GEO_DIS", fi.i());
        bundle.putParcelable("loc", this.c);
        a(messenger, "COARSE_LOC".equals(str) ? 103 : 6, bundle);
    }

    private void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            ej ejVar = this.f;
            if (ejVar != null) {
                ejVar.a(aMapLocationClientOption);
            }
            if (aMapLocationClientOption != null) {
                g = aMapLocationClientOption.isKillProcess();
                if (this.m != null) {
                    if (aMapLocationClientOption.isOffset() != this.m.isOffset() || aMapLocationClientOption.isNeedAddress() != this.m.isNeedAddress() || aMapLocationClientOption.isLocationCacheEnable() != this.m.isLocationCacheEnable() || this.m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.r = 0L;
                    }
                    if (aMapLocationClientOption.isOffset() != this.m.isOffset() || this.m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.c = null;
                    }
                }
                this.m = aMapLocationClientOption;
            }
        } catch (Throwable th) {
            fj.a(th, "ApsServiceCore", "setExtra");
        }
    }

    private static AMapLocationClientOption b(Bundle bundle) {
        AMapLocationClientOption aMapLocationClientOption = null;
        try {
            aMapLocationClientOption = fj.a(bundle.getBundle("optBundle"));
            String string = bundle.getString("d");
            if (!TextUtils.isEmpty(string)) {
                o.a(string);
            }
        } catch (Throwable th) {
            fj.a(th, "APSManager", "parseBundle");
        }
        return aMapLocationClientOption;
    }

    static /* synthetic */ eo b(String str) {
        return a(10, str);
    }

    private void b(Messenger messenger) {
        try {
            this.f.f();
            if (fi.k()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("installMockApp", true);
                a(messenger, 9, bundle);
            }
        } catch (Throwable th) {
            fj.a(th, "ApsServiceCore", "initAuth");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0127 A[Catch: all -> 0x016d, TryCatch #2 {all -> 0x016d, blocks: (B:4:0x0008, B:7:0x0010, B:9:0x0029, B:11:0x002f, B:14:0x0047, B:16:0x004c, B:18:0x0079, B:20:0x0086, B:22:0x008f, B:24:0x00a0, B:43:0x011f, B:45:0x0127, B:46:0x012d, B:48:0x0131, B:49:0x013c, B:51:0x0140, B:62:0x0169, B:54:0x014f, B:56:0x0155, B:58:0x0159, B:26:0x00a9, B:28:0x00b9, B:31:0x00c3, B:33:0x00cb, B:38:0x00eb, B:34:0x00d3, B:36:0x00dc, B:37:0x00e4), top: B:67:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0131 A[Catch: all -> 0x016d, TryCatch #2 {all -> 0x016d, blocks: (B:4:0x0008, B:7:0x0010, B:9:0x0029, B:11:0x002f, B:14:0x0047, B:16:0x004c, B:18:0x0079, B:20:0x0086, B:22:0x008f, B:24:0x00a0, B:43:0x011f, B:45:0x0127, B:46:0x012d, B:48:0x0131, B:49:0x013c, B:51:0x0140, B:62:0x0169, B:54:0x014f, B:56:0x0155, B:58:0x0159, B:26:0x00a9, B:28:0x00b9, B:31:0x00c3, B:33:0x00cb, B:38:0x00eb, B:34:0x00d3, B:36:0x00dc, B:37:0x00e4), top: B:67:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0140 A[Catch: all -> 0x016d, TRY_LEAVE, TryCatch #2 {all -> 0x016d, blocks: (B:4:0x0008, B:7:0x0010, B:9:0x0029, B:11:0x002f, B:14:0x0047, B:16:0x004c, B:18:0x0079, B:20:0x0086, B:22:0x008f, B:24:0x00a0, B:43:0x011f, B:45:0x0127, B:46:0x012d, B:48:0x0131, B:49:0x013c, B:51:0x0140, B:62:0x0169, B:54:0x014f, B:56:0x0155, B:58:0x0159, B:26:0x00a9, B:28:0x00b9, B:31:0x00c3, B:33:0x00cb, B:38:0x00eb, B:34:0x00d3, B:36:0x00dc, B:37:0x00e4), top: B:67:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Messenger messenger, Bundle bundle) {
        eo eoVar;
        String str;
        j jVar;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                ei eiVar = new ei();
                eiVar.e("conitue");
                AMapLocationClientOption b2 = b(bundle);
                a(b2);
                if (this.h.containsKey(messenger) && !b2.isOnceLocation()) {
                    if (fq.b() - this.h.get(messenger).longValue() < 800) {
                        return;
                    }
                }
                AMapLocation aMapLocation = null;
                if (!this.x) {
                    this.s = a(9, "init error : " + this.y + "#0901");
                    eiVar.f("#0901");
                    eo eoVar2 = this.s;
                    a(messenger, eoVar2, eoVar2.k(), eiVar);
                    fo.a((String) null, 2091);
                    return;
                }
                long b3 = fq.b();
                if (fq.a(this.s) && b3 - this.r < 600) {
                    eo eoVar3 = this.s;
                    a(messenger, eoVar3, eoVar3.k(), eiVar);
                    this.f.a(this.s, 3);
                    return;
                }
                eiVar.c(fq.b());
                eo a2 = this.f.a(eiVar);
                this.s = a2;
                if (a2.getLocationType() != 6 && this.s.getLocationType() != 5) {
                    if (this.s.getLocationType() == 2) {
                        this.f.a(this.s, 3);
                    } else if (this.s.getLocationType() == 4) {
                        this.f.a(this.s, 4);
                    }
                    this.s = this.f.a(this.s);
                    if (fq.a(this.s)) {
                        this.r = fq.b();
                    }
                    if (this.s == null) {
                        this.s = a(8, "loc is null#0801");
                        eiVar.f("#0801");
                    }
                    eoVar = this.s;
                    if (eoVar == null) {
                        String k = eoVar.k();
                        aMapLocation = this.s.clone();
                        str = k;
                    } else {
                        str = null;
                    }
                    if (b2.isLocationCacheEnable() && (jVar = this.v) != null) {
                        aMapLocation = jVar.a(aMapLocation, str, b2.getLastLocationLifeCycle());
                    }
                    a(messenger, aMapLocation, str, eiVar);
                }
                this.f.a(this.s, 2);
                this.s = this.f.a(this.s);
                if (fq.a(this.s)) {
                }
                if (this.s == null) {
                }
                eoVar = this.s;
                if (eoVar == null) {
                }
                if (b2.isLocationCacheEnable()) {
                    aMapLocation = jVar.a(aMapLocation, str, b2.getLastLocationLifeCycle());
                }
                a(messenger, aMapLocation, str, eiVar);
            } catch (Throwable th) {
                fj.a(th, "ApsServiceCore", "doLocation");
            }
        }
    }

    public static void d() {
        g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (fq.m(this.e)) {
            return;
        }
        try {
            ej ejVar = this.f;
            if (ejVar == null || ejVar == null) {
                return;
            }
            ejVar.a(this.d);
            this.f.g();
        } catch (Throwable th) {
            fj.a(th, "ApsServiceCore", "startColl");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            fi.c(this.e);
        } catch (Throwable th) {
            fj.a(th, "ApsServiceCore", "doCallOtherSer");
        }
    }

    public final void a() {
        try {
            this.i = new fo();
            b bVar = new b("amapLocCoreThread");
            this.b = bVar;
            bVar.setPriority(5);
            this.b.start();
            this.d = new a(this.b.getLooper());
            this.w = new ArrayList();
        } catch (Throwable th) {
            fj.a(th, "ApsServiceCore", "onCreate");
        }
    }

    public final void a(Intent intent) {
        a aVar;
        if (!"true".equals(intent.getStringExtra("as")) || (aVar = this.d) == null) {
            return;
        }
        aVar.sendEmptyMessageDelayed(9, 100L);
    }

    final void a(Messenger messenger, Bundle bundle, String str) {
        AMapLocationClientOption b2;
        float f;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                double d = bundle.getDouble("lat");
                double d2 = bundle.getDouble("lon");
                float f2 = bundle.getFloat("radius");
                long j = bundle.getLong(CrashHianalyticsData.TIME);
                if ("FINE_LOC".equals(str)) {
                    AMapLocation aMapLocation = new AMapLocation("gps");
                    aMapLocation.setLatitude(d);
                    aMapLocation.setLocationType(1);
                    aMapLocation.setLongitude(d2);
                    aMapLocation.setAccuracy(f2);
                    aMapLocation.setTime(j);
                    this.f.a(aMapLocation);
                }
                if (fi.h() && (b2 = b(bundle)) != null && b2.isNeedAddress()) {
                    a(b2);
                    AMapLocation aMapLocation2 = this.c;
                    if (aMapLocation2 != null) {
                        f = fq.a(new double[]{d, d2, aMapLocation2.getLatitude(), this.c.getLongitude()});
                        if (f < fi.i() * 3) {
                            a(messenger, str);
                        }
                    } else {
                        f = -1.0f;
                    }
                    if (f == -1.0f || f > fi.i()) {
                        a(bundle);
                        eo a2 = this.f.a(d, d2);
                        this.c = a2;
                        if (a2 == null || TextUtils.isEmpty(a2.getAdCode())) {
                            return;
                        }
                        a(messenger, str);
                    }
                }
            } catch (Throwable th) {
                fj.a(th, "ApsServiceCore", "doLocationGeo");
            }
        }
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(this.l)) {
            this.l = fj.b(this.e);
        }
        return !TextUtils.isEmpty(str) && str.equals(this.l);
    }

    public final Handler b() {
        return this.d;
    }

    public final void b(Intent intent) {
        String stringExtra = intent.getStringExtra("a");
        if (!TextUtils.isEmpty(stringExtra)) {
            m.a(this.e, stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("b");
        this.a = stringExtra2;
        l.a(stringExtra2);
        String stringExtra3 = intent.getStringExtra("d");
        if (TextUtils.isEmpty(stringExtra3)) {
            return;
        }
        o.a(stringExtra3);
    }

    public final void c() {
        try {
            HashMap<Messenger, Long> hashMap = this.h;
            if (hashMap != null) {
                hashMap.clear();
                this.h = null;
            }
            List<Messenger> list = this.w;
            if (list != null) {
                list.clear();
            }
            j jVar = this.v;
            if (jVar != null) {
                jVar.c();
                this.v = null;
            }
            this.o = false;
            this.p = false;
            this.f.e();
            a aVar = this.d;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
            }
            this.d = null;
            if (this.b != null) {
                if (Build.VERSION.SDK_INT >= 18) {
                    fm.a(this.b, HandlerThread.class, "quitSafely", new Object[0]);
                } else {
                    this.b.quit();
                }
            }
            this.b = null;
            if (this.i != null && this.j != 0 && this.k != 0) {
                long b2 = fq.b() - this.j;
                fo.a(this.e, this.i.c(this.e), this.i.d(this.e), this.k, b2);
                this.i.e(this.e);
            }
            fo.a(this.e);
            an.b();
            if (g) {
                Process.killProcess(Process.myPid());
            }
        } catch (Throwable th) {
            fj.a(th, "apm", "tdest");
        }
    }
}