package com.loc;

import android.app.Application;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.AMapLocationQualityReport;
import com.amap.api.location.APSService;
import com.amap.api.location.UmidtokenInfo;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.hcnetsdk.jna.HCNetSDKByJNA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: AmapLocationManager.java */
public final class d {
    private static boolean G = true;
    private static boolean I = false;
    private static AtomicBoolean J = new AtomicBoolean(false);
    public static volatile boolean g = false;
    private Context C;
    private g D;
    eo a;
    public c c;
    j j;
    Intent m;
    AMapLocationClientOption b = new AMapLocationClientOption();
    h d = null;
    private boolean E = false;
    private volatile boolean F = false;
    ArrayList<AMapLocationListener> e = new ArrayList<>();
    boolean f = false;
    public boolean h = true;
    public boolean i = true;
    Messenger k = null;
    Messenger l = null;
    int n = 0;
    private boolean H = true;
    b o = null;
    boolean p = false;
    AMapLocationClientOption.AMapLocationMode q = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;
    Object r = new Object();
    fo s = null;
    boolean t = false;
    e u = null;
    private AMapLocationClientOption K = new AMapLocationClientOption();
    private i L = null;
    String v = null;
    private ServiceConnection M = new ServiceConnection() { // from class: com.loc.d.2
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                d.this.k = new Messenger(iBinder);
                d.this.E = true;
                d.this.t = true;
            } catch (Throwable th) {
                fj.a(th, "ALManager", "onServiceConnected");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            d.this.k = null;
            d.this.E = false;
        }
    };
    AMapLocationQualityReport w = null;
    boolean x = false;
    boolean y = false;
    private volatile boolean N = false;
    a z = null;
    String A = null;
    boolean B = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AmapLocationManager.java */
    /* renamed from: com.loc.d$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: AmapLocationManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v7 */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ?? r0 = 0;
            try {
                super.handleMessage(message);
                int i = message.what;
                if (i == 11) {
                    d.this.a(message.getData());
                } else if (i == 12) {
                    d.this.b(message);
                } else if (i == 1011) {
                    d.this.a(14, (Bundle) null);
                    d.this.g();
                } else {
                    try {
                        switch (i) {
                            case 1002:
                                d.this.c((AMapLocationListener) message.obj);
                                return;
                            case 1003:
                                d.this.j();
                                d.this.a(13, (Bundle) null);
                                return;
                            case 1004:
                                d.this.l();
                                d.this.a(14, (Bundle) null);
                                return;
                            case 1005:
                                d.this.d((AMapLocationListener) message.obj);
                                return;
                            default:
                                switch (i) {
                                    case AnalyticsListener.EVENT_AUDIO_DISABLED /* 1014 */:
                                        d.this.a(message);
                                        return;
                                    case AnalyticsListener.EVENT_AUDIO_SESSION_ID /* 1015 */:
                                        d.this.d.a(d.this.b);
                                        d.this.a(1025, (Object) null, 300000L);
                                        return;
                                    case AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED /* 1016 */:
                                        if (fq.m(d.this.C)) {
                                            d.this.r();
                                            return;
                                        } else if (d.this.d.b()) {
                                            d.this.a((int) AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED, (Object) null, 1000L);
                                            return;
                                        } else {
                                            d.this.n();
                                            return;
                                        }
                                    case AnalyticsListener.EVENT_SKIP_SILENCE_ENABLED_CHANGED /* 1017 */:
                                        d.this.d.a();
                                        d.this.a(1025);
                                        return;
                                    case AnalyticsListener.EVENT_AUDIO_SINK_ERROR /* 1018 */:
                                        d.this.b = (AMapLocationClientOption) message.obj;
                                        if (d.this.b != null) {
                                            d.this.s();
                                            return;
                                        }
                                        return;
                                    default:
                                        switch (i) {
                                            case AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES /* 1023 */:
                                                d.this.c(message);
                                                return;
                                            case 1024:
                                                d.this.d(message);
                                                return;
                                            case 1025:
                                                if (d.this.d.f()) {
                                                    d.this.d.a();
                                                    d.this.d.a(d.this.b);
                                                }
                                                d.this.a(1025, (Object) null, 300000L);
                                                return;
                                            case 1026:
                                                d.this.D.a(d.this.b);
                                                return;
                                            case 1027:
                                                d.this.D.a();
                                                return;
                                            case AnalyticsListener.EVENT_VIDEO_SIZE_CHANGED /* 1028 */:
                                                d.this.f((AMapLocation) message.obj);
                                                return;
                                            default:
                                                return;
                                        }
                                }
                        }
                    } catch (Throwable th) {
                        r0 = message;
                        th = th;
                        if (r0 == 0) {
                            r0 = "handleMessage";
                        }
                        fj.a(th, "AMapLocationManage$MHandlerr", r0);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AmapLocationManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class b extends HandlerThread {
        d a;

        public b(String str, d dVar) {
            super(str);
            this.a = dVar;
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                this.a.j.a();
                fn.a(this.a.C);
                this.a.p();
                d dVar = this.a;
                if (dVar != null && dVar.C != null) {
                    fi.b(this.a.C);
                    fi.a(this.a.C);
                }
                super.onLooperPrepared();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: AmapLocationManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class c extends Handler {
        public c() {
        }

        public c(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                super.handleMessage(message);
                if (d.this.p) {
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    Message obtainMessage = d.this.z.obtainMessage();
                    obtainMessage.what = 11;
                    obtainMessage.setData(message.getData());
                    d.this.z.sendMessage(obtainMessage);
                    return;
                }
                if (i != 2) {
                    if (i == 13) {
                        if (d.this.a != null) {
                            d dVar = d.this;
                            dVar.a(dVar.a);
                            return;
                        }
                        AMapLocation aMapLocation = new AMapLocation("LBS");
                        aMapLocation.setErrorCode(33);
                        d.this.a(aMapLocation);
                        return;
                    }
                    switch (i) {
                        case 5:
                            Bundle data = message.getData();
                            data.putBundle("optBundle", fj.a(d.this.b));
                            d.this.a(10, data);
                            return;
                        case 6:
                            Bundle data2 = message.getData();
                            if (d.this.d != null) {
                                d.this.d.a(data2);
                                return;
                            }
                            return;
                        case 7:
                            d.this.H = message.getData().getBoolean("ngpsAble");
                            return;
                        case 8:
                            fo.a((String) null, 2141);
                            break;
                        case 9:
                            boolean unused = d.I = message.getData().getBoolean("installMockApp");
                            return;
                        case 10:
                            d.this.a((AMapLocation) message.obj);
                            return;
                        default:
                            switch (i) {
                                case 100:
                                    fo.a((String) null, 2155);
                                    break;
                                case 101:
                                    break;
                                case 102:
                                    Bundle data3 = message.getData();
                                    data3.putBundle("optBundle", fj.a(d.this.b));
                                    d.this.a(15, data3);
                                    return;
                                case 103:
                                    Bundle data4 = message.getData();
                                    if (d.this.D != null) {
                                        d.this.D.a(data4);
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                            Message obtain = Message.obtain();
                            obtain.what = AnalyticsListener.EVENT_VIDEO_SIZE_CHANGED;
                            obtain.obj = message.obj;
                            d.this.z.sendMessage(obtain);
                            if (d.this.K == null || !d.this.K.getCacheCallBack() || d.this.c == null) {
                                return;
                            }
                            d.this.c.removeMessages(13);
                            return;
                    }
                }
                Message obtain2 = Message.obtain();
                obtain2.what = 12;
                obtain2.obj = message.obj;
                d.this.z.sendMessage(obtain2);
                if (d.this.K == null || !d.this.K.getCacheCallBack() || d.this.c == null) {
                    return;
                }
                d.this.c.removeMessages(13);
            } catch (Throwable th) {
                fj.a(th, "AmapLocationManager$MainHandler", 0 == 0 ? "handleMessage" : null);
            }
        }
    }

    public d(Context context, Intent intent, Looper looper) {
        this.m = null;
        this.C = context;
        this.m = intent;
        b(looper);
    }

    private a a(Looper looper) {
        a aVar;
        synchronized (this.r) {
            aVar = new a(looper);
            this.z = aVar;
        }
        return aVar;
    }

    private eo a(ej ejVar, boolean z) {
        if (this.b.isLocationCacheEnable()) {
            try {
                return ejVar.a(z);
            } catch (Throwable th) {
                fj.a(th, "ALManager", "doFirstCacheLoc");
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        synchronized (this.r) {
            a aVar = this.z;
            if (aVar != null) {
                aVar.removeMessages(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Throwable th) {
                boolean z = (th instanceof IllegalStateException) && th.getMessage().contains("sending message to a Handler on a dead thread");
                if ((th instanceof RemoteException) || z) {
                    this.k = null;
                    this.E = false;
                }
                fj.a(th, "ALManager", "sendLocMessage");
                return;
            }
        }
        if (TextUtils.isEmpty(this.v)) {
            this.v = fj.b(this.C);
        }
        bundle.putString("c", this.v);
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.setData(bundle);
        obtain.replyTo = this.l;
        Messenger messenger = this.k;
        if (messenger != null) {
            messenger.send(obtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Object obj, long j) {
        synchronized (this.r) {
            if (this.z != null) {
                Message obtain = Message.obtain();
                obtain.what = i;
                if (obj instanceof Bundle) {
                    obtain.setData((Bundle) obj);
                } else {
                    obtain.obj = obj;
                }
                this.z.sendMessageDelayed(obtain, j);
            }
        }
    }

    private static void a(final Context context) {
        if (J.compareAndSet(false, true)) {
            cj.a().b(new ck() { // from class: com.loc.d.1
                @Override // com.loc.ck
                public final void a() {
                    o.e();
                    o.a(context);
                    o.h(context);
                }
            });
        }
    }

    private void a(Intent intent) {
        try {
            this.C.bindService(intent, this.M, 1);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "startServiceImpl");
        }
    }

    private void a(Intent intent, boolean z) {
        if (this.C != null) {
            if (Build.VERSION.SDK_INT >= 26 && z) {
                if (!t()) {
                    Log.e("amapapi", "-------------调用后台定位服务，缺少权限：android.permission.FOREGROUND_SERVICE--------------");
                    return;
                }
                try {
                    this.C.getClass().getMethod("startForegroundService", Intent.class).invoke(this.C, intent);
                } catch (Throwable unused) {
                }
                this.B = true;
            }
            this.C.startService(intent);
            this.B = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        ei eiVar;
        AMapLocation aMapLocation;
        h hVar;
        AMapLocation aMapLocation2 = null;
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                this.A = bundle.getString("nb");
                eiVar = (ei) bundle.getParcelable("statics");
                if (aMapLocation != null) {
                    try {
                        if (aMapLocation.getErrorCode() == 0 && (hVar = this.d) != null) {
                            hVar.c();
                            if (!TextUtils.isEmpty(aMapLocation.getAdCode())) {
                                h.y = aMapLocation;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        fj.a(th, "AmapLocationManager", "resultLbsLocationSuccess");
                        a(aMapLocation2, eiVar);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                eiVar = null;
                fj.a(th, "AmapLocationManager", "resultLbsLocationSuccess");
                a(aMapLocation2, eiVar);
            }
        } else {
            eiVar = null;
            aMapLocation = null;
        }
        h hVar2 = this.d;
        aMapLocation2 = hVar2 != null ? hVar2.a(aMapLocation, this.A) : aMapLocation;
        a(aMapLocation2, eiVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        try {
            Bundle data = message.getData();
            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("loc");
            String string = data.getString("lastLocNb");
            e(aMapLocation);
            if (this.j.a(aMapLocation, string)) {
                this.j.d();
            }
        } catch (Throwable th) {
            fj.a(th, "ALManager", "doSaveLastLocation");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AMapLocation aMapLocation) {
        try {
            if (aMapLocation.getErrorCode() != 0) {
                aMapLocation.setLocationType(0);
            }
            if (aMapLocation.getErrorCode() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if ((latitude == 0.0d && longitude == 0.0d) || latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                    fo.a("errorLatLng", aMapLocation.toStr());
                    aMapLocation.setLocationType(0);
                    aMapLocation.setErrorCode(8);
                    aMapLocation.setLocationDetail("LatLng is error#0802");
                }
            }
            if ("gps".equalsIgnoreCase(aMapLocation.getProvider()) || !this.d.b()) {
                aMapLocation.setAltitude(fq.c(aMapLocation.getAltitude()));
                aMapLocation.setBearing(fq.a(aMapLocation.getBearing()));
                aMapLocation.setSpeed(fq.a(aMapLocation.getSpeed()));
                b(aMapLocation);
                Iterator<AMapLocationListener> it = this.e.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onLocationChanged(aMapLocation);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    private synchronized void a(AMapLocation aMapLocation, ei eiVar) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("amapLocation is null#0801");
            } catch (Throwable th) {
                fj.a(th, "ALManager", "handlerLocation part3");
                return;
            }
        }
        if (!"gps".equalsIgnoreCase(aMapLocation.getProvider())) {
            aMapLocation.setProvider("lbs");
        }
        if (this.w == null) {
            this.w = new AMapLocationQualityReport();
        }
        this.w.setLocationMode(this.b.getLocationMode());
        h hVar = this.d;
        if (hVar != null) {
            this.w.setGPSSatellites(hVar.e());
            this.w.setGpsStatus(this.d.d());
        }
        this.w.setWifiAble(fq.g(this.C));
        this.w.setNetworkType(fq.h(this.C));
        if (aMapLocation.getLocationType() == 1 || "gps".equalsIgnoreCase(aMapLocation.getProvider())) {
            this.w.setNetUseTime(0L);
        }
        if (eiVar != null) {
            this.w.setNetUseTime(eiVar.a());
        }
        this.w.setInstallHighDangerMockApp(I);
        aMapLocation.setLocationQualityReport(this.w);
        if (this.F) {
            a(aMapLocation, this.A);
            if (eiVar != null) {
                eiVar.d(fq.b());
            }
            fo.a(this.C, aMapLocation, eiVar);
            fo.a(this.C, aMapLocation);
            c(aMapLocation.clone());
            fn.a(this.C).a(aMapLocation);
            fn.a(this.C).b();
        }
        if (this.p) {
            return;
        }
        if (this.b.isOnceLocation()) {
            l();
            a(14, (Bundle) null);
        }
    }

    private void a(AMapLocation aMapLocation, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("lastLocNb", str);
        a(AnalyticsListener.EVENT_AUDIO_DISABLED, bundle, 0L);
    }

    private static void a(ej ejVar) {
        try {
            ejVar.d();
            ejVar.a(new AMapLocationClientOption().setNeedAddress(false));
            ejVar.a(true, new ei());
        } catch (Throwable th) {
            fj.a(th, "ALManager", "apsLocation:doFirstNetLocate 2");
        }
    }

    private void a(ej ejVar, ei eiVar) {
        try {
            ejVar.a(this.C);
            ejVar.a(this.b);
            ejVar.b(eiVar);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "initApsBase");
        }
    }

    private static void a(ej ejVar, eo eoVar) {
        if (eoVar != null) {
            try {
                if (eoVar.getErrorCode() == 0) {
                    ejVar.b(eoVar);
                }
            } catch (Throwable th) {
                fj.a(th, "ALManager", "apsLocation:doFirstAddCache");
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:1|(11:2|3|4|(1:6)|7|(1:9)|10|11|12|(3:14|(2:16|(2:86|(2:88|(1:92)))(1:18))|93)(1:94)|19)|(4:(18:(1:22)(1:84)|23|24|(2:26|(1:28))|30|(3:73|74|75)(1:32)|33|(1:37)|38|39|(1:43)|45|(1:47)|48|(1:50)|(1:55)|68|69)(1:85)|68|69|(2:(0)|(1:70)))|80|(0)(0)|33|(2:35|37)|38|39|(2:41|43)|45|(0)|48|(0)|(2:53|55)) */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0107 A[Catch: all -> 0x0123, TryCatch #7 {all -> 0x00ce, blocks: (B:56:0x00c2, B:85:0x012d, B:87:0x0131, B:74:0x0100, B:76:0x0107, B:77:0x011a, B:79:0x011f, B:61:0x00d2, B:63:0x00da, B:65:0x00de), top: B:108:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011f A[Catch: all -> 0x0123, TRY_LEAVE, TryCatch #7 {all -> 0x00ce, blocks: (B:56:0x00c2, B:85:0x012d, B:87:0x0131, B:74:0x0100, B:76:0x0107, B:77:0x011a, B:79:0x011f, B:61:0x00d2, B:63:0x00da, B:65:0x00de), top: B:108:0x00c2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private eo b(ej ejVar) {
        eo eoVar;
        Throwable th;
        boolean l;
        boolean z;
        eo a2;
        boolean z2;
        String k;
        c cVar;
        j jVar;
        AMapLocation aMapLocation = null;
        this.a = null;
        ei eiVar = new ei();
        try {
            eiVar.c(fq.b());
            String apikey = AMapLocationClientOption.getAPIKEY();
            if (!TextUtils.isEmpty(apikey)) {
                m.a(this.C, apikey);
            }
            String umidtoken = UmidtokenInfo.getUmidtoken();
            if (!TextUtils.isEmpty(umidtoken)) {
                o.a(umidtoken);
            }
            a(ejVar, eiVar);
            l = fi.l();
            z = false;
            if (this.K.getCacheCallBack()) {
                a2 = a(ejVar, this.K.getCacheCallBack());
                if (a2 != null) {
                    if (!fi.a(a2.getTime())) {
                        if (this.K.getCacheCallBack()) {
                            int cacheTimeOut = this.K.getCacheTimeOut();
                            long a3 = fq.a() - a2.getTime();
                            if (a3 > 0 && a3 < cacheTimeOut) {
                                this.a = a2;
                                a2.setLocationType(10);
                            }
                        }
                    }
                }
                a2 = null;
            } else {
                a2 = a(ejVar, false);
            }
        } catch (Throwable th2) {
            eoVar = null;
            th = th2;
        }
        try {
            if (a2 == null) {
                try {
                    a2 = ejVar.a(!l, eiVar);
                    if (a2 != null) {
                        if (a2.getErrorCode() == 0) {
                            z = true;
                        }
                    }
                    eoVar = a2;
                    z2 = z;
                    z = true;
                } catch (Throwable th3) {
                    try {
                        fj.a(th3, "ALManager", "apsLocation:doFirstNetLocate");
                        eoVar = a2;
                        z = true;
                    } catch (Throwable th4) {
                        th = th4;
                        eoVar = a2;
                        try {
                            fj.a(th, "ALManager", "apsLocation");
                        } finally {
                            try {
                                ejVar.e();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                if (eoVar == null) {
                    try {
                        k = eoVar.k();
                        aMapLocation = eoVar.clone();
                    } catch (Throwable th5) {
                        th = th5;
                        fj.a(th, "ALManager", "apsLocation");
                    }
                } else {
                    k = null;
                }
                if (this.b.isLocationCacheEnable() && (jVar = this.j) != null) {
                    aMapLocation = jVar.a(aMapLocation, k, this.b.getLastLocationLifeCycle());
                }
                if (this.K.getCacheCallBack() && (cVar = this.c) != null) {
                    cVar.removeMessages(13);
                }
                Bundle bundle = new Bundle();
                if (aMapLocation != null) {
                    bundle.putParcelable("loc", aMapLocation);
                    bundle.putString("nb", eoVar.k());
                    bundle.putParcelable("statics", eiVar);
                }
                a(bundle);
                if (z2) {
                    a(ejVar, eoVar);
                }
                if (z && l && !g) {
                    g = true;
                    a(ejVar);
                }
            } else {
                eoVar = a2;
            }
        } catch (Throwable unused2) {
            return eoVar;
        }
        z2 = false;
        if (eoVar == null) {
        }
        if (this.b.isLocationCacheEnable()) {
            aMapLocation = jVar.a(aMapLocation, k, this.b.getLastLocationLifeCycle());
        }
        if (this.K.getCacheCallBack()) {
            cVar.removeMessages(13);
        }
        Bundle bundle2 = new Bundle();
        if (aMapLocation != null) {
        }
        a(bundle2);
        if (z2) {
        }
        if (z) {
            g = true;
            a(ejVar);
        }
    }

    private void b(Looper looper) {
        try {
            if (looper == null) {
                this.c = Looper.myLooper() == null ? new c(this.C.getMainLooper()) : new c();
            } else {
                this.c = new c(looper);
            }
        } catch (Throwable th) {
            fj.a(th, "ALManager", "init 1");
        }
        try {
            this.j = new j(this.C);
            b bVar = new b("amapLocManagerThread", this);
            this.o = bVar;
            bVar.setPriority(5);
            this.o.start();
            this.z = a(this.o.getLooper());
            try {
                this.d = new h(this.C, this.c);
                this.D = new g(this.C, this.c);
            } catch (Throwable th2) {
                fj.a(th2, "ALManager", "init 3");
            }
            if (this.s == null) {
                this.s = new fo();
            }
            a(this.C);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            if (this.h && this.k != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fj.a(this.b));
                a(0, bundle);
                if (this.F) {
                    a(13, (Bundle) null);
                }
                this.h = false;
            }
            a(aMapLocation, (ei) null);
            a(1025);
            a(1025, (Object) null, 300000L);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    private void b(AMapLocation aMapLocation) {
        if (aMapLocation != null) {
            try {
                String locationDetail = aMapLocation.getLocationDetail();
                StringBuilder sb = TextUtils.isEmpty(locationDetail) ? new StringBuilder() : new StringBuilder(locationDetail);
                boolean c2 = fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF");
                boolean c3 = fq.c(this.C, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF");
                boolean c4 = fq.c(this.C, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==");
                boolean c5 = fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=");
                boolean c6 = fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O");
                boolean c7 = fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=");
                sb.append(c2 ? "#pm1" : "#pm0");
                String str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                sb.append(c3 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : "0");
                sb.append(c4 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : "0");
                sb.append(c5 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : "0");
                sb.append(c6 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : "0");
                if (!c7) {
                    str = "0";
                }
                sb.append(str);
                aMapLocation.setLocationDetail(sb.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            int i = data.getInt("i", 0);
            Intent q = q();
            q.putExtra("i", i);
            q.putExtra(al.g, (Notification) data.getParcelable(al.g));
            q.putExtra(al.f, 1);
            a(q, true);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "doEnableBackgroundLocation");
        }
    }

    private void c(AMapLocation aMapLocation) {
        Message obtainMessage = this.c.obtainMessage();
        obtainMessage.what = 10;
        obtainMessage.obj = aMapLocation;
        this.c.sendMessage(obtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(AMapLocationListener aMapLocationListener) {
        if (aMapLocationListener == null) {
            throw new IllegalArgumentException("listener参数不能为null");
        }
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        if (this.e.contains(aMapLocationListener)) {
            return;
        }
        this.e.add(aMapLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            boolean z = data.getBoolean(al.j, true);
            Intent q = q();
            q.putExtra(al.j, z);
            q.putExtra(al.f, 2);
            a(q, false);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "doDisableBackgroundLocation");
        }
    }

    private synchronized void d(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("coarse amapLocation is null#2005");
            } catch (Throwable th) {
                fj.a(th, "ALManager", "handlerCoarseLocation part2");
                return;
            }
        }
        if (this.w == null) {
            this.w = new AMapLocationQualityReport();
        }
        this.w.setLocationMode(this.b.getLocationMode());
        if (this.D != null) {
            this.w.setGPSSatellites(aMapLocation.getSatellites());
            this.w.setGpsStatus(this.D.b());
        }
        this.w.setWifiAble(fq.g(this.C));
        this.w.setNetworkType(fq.h(this.C));
        this.w.setNetUseTime(0L);
        this.w.setInstallHighDangerMockApp(I);
        aMapLocation.setLocationQualityReport(this.w);
        if (this.F) {
            fo.a(this.C, aMapLocation);
            c(aMapLocation.clone());
            fn.a(this.C).a(aMapLocation);
            fn.a(this.C).b();
        }
        if (this.p) {
            return;
        }
        if (this.D != null) {
            l();
        }
        a(14, (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(AMapLocationListener aMapLocationListener) {
        if (!this.e.isEmpty() && this.e.contains(aMapLocationListener)) {
            this.e.remove(aMapLocationListener);
        }
        if (this.e.isEmpty()) {
            l();
        }
    }

    private void e(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        AMapLocation aMapLocation2 = null;
        try {
            if (j.b == null) {
                j jVar = this.j;
                if (jVar != null) {
                    aMapLocation2 = jVar.b();
                }
            } else {
                aMapLocation2 = j.b.a();
            }
            fo.a(aMapLocation2, aMapLocation);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(AMapLocation aMapLocation) {
        try {
            if (this.i && this.k != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fj.a(this.b));
                a(0, bundle);
                if (this.F) {
                    a(13, (Bundle) null);
                }
                this.i = false;
            }
            d(aMapLocation);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    private void h() {
        synchronized (this.r) {
            a aVar = this.z;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
            }
            this.z = null;
        }
    }

    private boolean i() {
        boolean z = false;
        int i = 0;
        do {
            try {
                if (this.k != null) {
                    break;
                }
                Thread.sleep(100L);
                i++;
            } catch (Throwable th) {
                fj.a(th, "ALManager", "checkAPSManager");
            }
        } while (i < 50);
        if (this.k == null) {
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setErrorCode(10);
            aMapLocation.setLocationDetail(!fq.k(this.C.getApplicationContext()) ? "请检查配置文件是否配置服务，并且manifest中service标签是否配置在application标签内#1003" : "启动ApsServcie失败#1001");
            bundle.putParcelable("loc", aMapLocation);
            obtain.setData(bundle);
            obtain.what = 1;
            this.c.sendMessage(obtain);
        } else {
            z = true;
        }
        if (!z) {
            fo.a((String) null, !fq.k(this.C.getApplicationContext()) ? HCNetSDKByJNA.NET_DVR_SET_DOOR_STATUS_HOLIDAY_PLAN : HCNetSDKByJNA.NET_DVR_SET_WEEK_PLAN_CFG);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j() {
        if ((Build.VERSION.SDK_INT < 29 && Build.VERSION.SDK_INT >= 23 && !fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") && !fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) || ((Build.VERSION.SDK_INT < 31 && Build.VERSION.SDK_INT >= 29 && !fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) || (Build.VERSION.SDK_INT >= 31 && !fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") && !fq.c(this.C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")))) {
            k();
            return;
        }
        if (this.b == null) {
            this.b = new AMapLocationClientOption();
        }
        if (this.F) {
            return;
        }
        this.F = true;
        int i = AnonymousClass3.a[this.b.getLocationMode().ordinal()];
        long j = 0;
        if (i == 1) {
            a(1027, (Object) null, 0L);
            a(AnalyticsListener.EVENT_SKIP_SILENCE_ENABLED_CHANGED, (Object) null, 0L);
            a(AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED, (Object) null, 0L);
        } else if (i == 2) {
            if (fq.m(this.C)) {
                a(AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED);
                a(AnalyticsListener.EVENT_SKIP_SILENCE_ENABLED_CHANGED, (Object) null, 0L);
                a(1026, (Object) null, 0L);
                return;
            }
            a(AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED);
            a(1027, (Object) null, 0L);
            a(AnalyticsListener.EVENT_AUDIO_SESSION_ID, (Object) null, 0L);
        } else {
            if (i == 3) {
                if (fq.m(this.C)) {
                    a(AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED);
                    a(AnalyticsListener.EVENT_SKIP_SILENCE_ENABLED_CHANGED, (Object) null, 0L);
                    a(1026, (Object) null, 0L);
                    return;
                }
                a(1027, (Object) null, 0L);
                a(AnalyticsListener.EVENT_AUDIO_SESSION_ID, (Object) null, 0L);
                if (this.b.isGpsFirst() && this.b.isOnceLocation()) {
                    j = this.b.getGpsFirstTimeout();
                }
                a(AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED, (Object) null, j);
            }
        }
    }

    private void k() {
        AMapLocation aMapLocation = new AMapLocation("");
        aMapLocation.setErrorCode(12);
        aMapLocation.setLocationDetail("定位权限被禁用,请授予应用定位权限 #1201");
        if (this.w == null) {
            this.w = new AMapLocationQualityReport();
        }
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        this.w = aMapLocationQualityReport;
        aMapLocationQualityReport.setGpsStatus(4);
        this.w.setGPSSatellites(0);
        this.w.setLocationMode(this.b.getLocationMode());
        this.w.setWifiAble(fq.g(this.C));
        this.w.setNetworkType(fq.h(this.C));
        this.w.setNetUseTime(0L);
        aMapLocation.setLocationQualityReport(this.w);
        fo.a((String) null, 2121);
        c(aMapLocation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            a(1025);
            h hVar = this.d;
            if (hVar != null) {
                hVar.a();
            }
            g gVar = this.D;
            if (gVar != null) {
                gVar.a();
            }
            a(AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED);
            this.F = false;
            this.n = 0;
        } catch (Throwable th) {
            fj.a(th, "ALManager", "stopLocation");
        }
    }

    private void m() {
        eo b2 = b(new ej(true));
        if (i()) {
            Bundle bundle = new Bundle();
            String str = (b2 == null || !(b2.getLocationType() == 2 || b2.getLocationType() == 4)) ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            bundle.putBundle("optBundle", fj.a(this.b));
            bundle.putString("isCacheLoc", str);
            a(0, bundle);
            if (this.F) {
                a(13, (Bundle) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            if (G || !(this.t || this.N)) {
                G = false;
                this.N = true;
                m();
            } else {
                if (this.t && !a() && !this.y) {
                    this.y = true;
                    p();
                }
                if (i()) {
                    this.y = false;
                    Bundle bundle = new Bundle();
                    bundle.putBundle("optBundle", fj.a(this.b));
                    bundle.putString("d", UmidtokenInfo.getUmidtoken());
                    if (!this.d.b()) {
                        a(1, bundle);
                    }
                }
            }
        } catch (Throwable th) {
            try {
                fj.a(th, "ALManager", "doLBSLocation");
                try {
                    if (this.b.isOnceLocation()) {
                        return;
                    }
                    o();
                } catch (Throwable unused) {
                }
            } finally {
                try {
                    if (!this.b.isOnceLocation()) {
                        o();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    private void o() {
        if (this.b.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
            a(AnalyticsListener.EVENT_AUDIO_ATTRIBUTES_CHANGED, (Object) null, this.b.getInterval() >= 1000 ? this.b.getInterval() : 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        try {
            if (this.l == null) {
                this.l = new Messenger(this.c);
            }
            a(q());
        } catch (Throwable unused) {
        }
    }

    private Intent q() {
        String str;
        if (this.m == null) {
            this.m = new Intent(this.C, APSService.class);
        }
        try {
            str = !TextUtils.isEmpty(AMapLocationClientOption.getAPIKEY()) ? AMapLocationClientOption.getAPIKEY() : l.f(this.C);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "startServiceImpl p2");
            str = "";
        }
        this.m.putExtra("a", str);
        this.m.putExtra("b", l.c(this.C));
        this.m.putExtra("d", UmidtokenInfo.getUmidtoken());
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        try {
            StringBuilder sb = new StringBuilder();
            new ei().f("#2001");
            sb.append("模糊权限下不支持低功耗定位#2001");
            fo.a((String) null, 2153);
            eo eoVar = new eo("");
            eoVar.setErrorCode(20);
            eoVar.setLocationDetail(sb.toString());
            f(eoVar);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "apsLocation:callback");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        fo foVar;
        Context context;
        int i;
        this.d.b(this.b);
        this.D.b(this.b);
        if (this.F && !this.b.getLocationMode().equals(this.q)) {
            l();
            j();
        }
        this.q = this.b.getLocationMode();
        if (this.s != null) {
            if (this.b.isOnceLocation()) {
                foVar = this.s;
                context = this.C;
                i = 0;
            } else {
                foVar = this.s;
                context = this.C;
                i = 1;
            }
            foVar.a(context, i);
            this.s.a(this.C, this.b);
        }
    }

    private boolean t() {
        if (fq.j(this.C)) {
            int i = -1;
            try {
                i = fm.b(((Application) this.C.getApplicationContext()).getBaseContext(), "checkSelfPermission", "android.permission.FOREGROUND_SERVICE");
            } catch (Throwable unused) {
            }
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    public final void a(int i, Notification notification) {
        if (i == 0 || notification == null) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("i", i);
            bundle.putParcelable(al.g, notification);
            a(AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES, bundle, 0L);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    public final void a(WebView webView) {
        if (this.L == null) {
            this.L = new i(this.C, webView);
        }
        this.L.a();
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.K = aMapLocationClientOption.clone();
            a(AnalyticsListener.EVENT_AUDIO_SINK_ERROR, aMapLocationClientOption.clone(), 0L);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "setLocationOption");
        }
    }

    public final void a(AMapLocationListener aMapLocationListener) {
        try {
            a(1002, aMapLocationListener, 0L);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "setLocationListener");
        }
    }

    public final void a(boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean(al.j, z);
            a(1024, bundle, 0L);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    public final boolean a() {
        return this.E;
    }

    public final void b() {
        c cVar;
        try {
            if (this.K.getCacheCallBack() && (cVar = this.c) != null) {
                cVar.sendEmptyMessageDelayed(13, this.K.getCacheCallBackTime());
            }
        } catch (Throwable unused) {
        }
        try {
            a(1003, (Object) null, 0L);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "startLocation");
        }
    }

    public final void b(AMapLocationListener aMapLocationListener) {
        try {
            a(1005, aMapLocationListener, 0L);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "unRegisterLocationListener");
        }
    }

    public final void c() {
        try {
            a(1004, (Object) null, 0L);
        } catch (Throwable th) {
            fj.a(th, "ALManager", "stopLocation");
        }
    }

    public final void d() {
        try {
            i iVar = this.L;
            if (iVar != null) {
                iVar.b();
                this.L = null;
            }
            a(1011, (Object) null, 0L);
            this.p = true;
        } catch (Throwable th) {
            fj.a(th, "ALManager", "onDestroy");
        }
    }

    public final AMapLocation e() {
        AMapLocation aMapLocation = null;
        try {
            j jVar = this.j;
            if (jVar != null && (aMapLocation = jVar.b()) != null) {
                aMapLocation.setTrustedLevel(3);
            }
        } catch (Throwable th) {
            fj.a(th, "ALManager", "getLastKnownLocation");
        }
        return aMapLocation;
    }

    public final void f() {
        try {
            i iVar = this.L;
            if (iVar != null) {
                iVar.b();
                this.L = null;
            }
        } catch (Throwable th) {
            fj.a(th, "ALManager", "stopAssistantLocation");
        }
    }

    final void g() {
        a(12, (Bundle) null);
        this.h = true;
        this.i = true;
        this.E = false;
        this.t = false;
        l();
        fo foVar = this.s;
        if (foVar != null) {
            foVar.b(this.C);
        }
        fn.a(this.C).a();
        fo.a(this.C);
        e eVar = this.u;
        if (eVar != null) {
            eVar.b().sendEmptyMessage(11);
        } else {
            ServiceConnection serviceConnection = this.M;
            if (serviceConnection != null) {
                this.C.unbindService(serviceConnection);
            }
        }
        try {
            if (this.B) {
                this.C.stopService(q());
            }
        } catch (Throwable unused) {
        }
        this.B = false;
        ArrayList<AMapLocationListener> arrayList = this.e;
        if (arrayList != null) {
            arrayList.clear();
            this.e = null;
        }
        this.M = null;
        h();
        if (this.o != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                try {
                    fm.a(this.o, HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused2) {
                }
            }
            this.o.quit();
        }
        this.o = null;
        c cVar = this.c;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        j jVar = this.j;
        if (jVar != null) {
            jVar.c();
            this.j = null;
        }
    }
}