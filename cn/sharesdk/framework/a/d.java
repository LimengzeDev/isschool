package cn.sharesdk.framework.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.a.b.e;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.f;
import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.commons.SHARESDK;
import com.mob.commons.authorize.DeviceAuthorizer;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.FileLocker;
import java.io.File;
import java.util.Calendar;

/* compiled from: StatisticsLogger.java */
public class d extends f {
    private static d b;
    private Handler d;
    private boolean e;
    private long f;
    private File g;
    private a c = a.a();
    private FileLocker h = new FileLocker();

    public static synchronized d a() {
        d dVar;
        synchronized (d.class) {
            if (b == null) {
                b = new d();
            }
            dVar = b;
        }
        return dVar;
    }

    private d() {
        File file = new File(MobSDK.getContext().getFilesDir(), ".statistics");
        this.g = file;
        if (file.exists()) {
            return;
        }
        try {
            this.g.createNewFile();
        } catch (Exception e) {
            SSDKLog.b().a(e);
        }
    }

    public void a(Handler handler) {
        this.d = handler;
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void a(Message message) {
        if (this.e) {
            return;
        }
        this.e = true;
        try {
            this.h.setLockFile(this.g.getAbsolutePath());
            if (this.h.lock(false)) {
                new Thread(new Runnable() { // from class: cn.sharesdk.framework.a.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            d.this.c.a(DeviceAuthorizer.authorize(new SHARESDK()));
                        } catch (Exception e) {
                            SSDKLog.b().a(e);
                        }
                    }
                }).start();
                this.c.a(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.a.d.2
                    @Override // cn.sharesdk.framework.ShareSDKCallback
                    /* renamed from: a */
                    public void onCallback(Boolean bool) {
                        if (bool == null || !bool.booleanValue()) {
                            return;
                        }
                        d.this.c.a(d.this.a);
                    }
                });
            }
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void c(Message message) {
        if (this.e) {
            e eVar = new e();
            eVar.a = System.currentTimeMillis() - this.f;
            a(eVar);
            this.e = false;
            try {
                this.d.sendEmptyMessage(1);
            } catch (Throwable th) {
                SSDKLog.b().a(th);
            }
            b = null;
            this.a.getLooper().quit();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [cn.sharesdk.framework.a.d$3] */
    public void a(final cn.sharesdk.framework.a.b.c cVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread() { // from class: cn.sharesdk.framework.a.d.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    d.this.b(cVar);
                }
            }.start();
        } else {
            b(cVar);
        }
    }

    public void b(cn.sharesdk.framework.a.b.c cVar) {
        try {
            if (MobSDK.isMob() && this.e) {
                a(cVar, new ShareSDKCallback<cn.sharesdk.framework.a.b.c>() { // from class: cn.sharesdk.framework.a.d.4
                    @Override // cn.sharesdk.framework.ShareSDKCallback
                    /* renamed from: a */
                    public void onCallback(cn.sharesdk.framework.a.b.c cVar2) {
                        if (cVar2.g()) {
                            Message message = new Message();
                            message.what = 3;
                            message.obj = cVar2;
                            try {
                                d.this.a.sendMessage(message);
                                return;
                            } catch (Throwable th) {
                                SSDKLog.b().a(th);
                                return;
                            }
                        }
                        SSDKLog b2 = SSDKLog.b();
                        b2.a("Drop event: " + cVar2.toString(), new Object[0]);
                    }
                });
            }
        } catch (Throwable th) {
            SSDKLog b2 = SSDKLog.b();
            b2.a("logStart " + th, new Object[0]);
        }
    }

    private void a(final cn.sharesdk.framework.a.b.c cVar, final ShareSDKCallback<cn.sharesdk.framework.a.b.c> shareSDKCallback) {
        DH.requester(MobSDK.getContext()).getDeviceData().getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.a.d.5
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    cVar.f = DeviceAuthorizer.authorize(new SHARESDK());
                    cVar.g = DH.SyncMtd.getPackageName();
                    cVar.h = DH.SyncMtd.getAppVersion();
                    cVar.i = String.valueOf(ShareSDK.SDK_VERSION_CODE);
                    cVar.j = DH.SyncMtd.getPlatformCode();
                    cVar.k = dHResponse.getDetailNetworkTypeForStatic();
                    if (TextUtils.isEmpty(MobSDK.getAppkey())) {
                        SSDKLog.b().b("ShareSDKCore", "Your appKey of ShareSDK is null , this will cause its data won't be count!");
                    } else if (!"cn.sharesdk.demo".equals(cVar.g) && ("api20".equals(MobSDK.getAppkey()) || "androidv1101".equals(MobSDK.getAppkey()))) {
                        SSDKLog.b().b("ShareSDKCore", "Your app is using the appkey of ShareSDK Demo, this will cause its data won't be count!");
                    }
                    cVar.l = dHResponse.getDeviceData();
                    shareSDKCallback.onCallback(cVar);
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
            }
        });
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void b(Message message) {
        int i = message.what;
        if (i == 2) {
            try {
                DH.requester(MobSDK.getContext()).getNetworkType().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.a.d.6
                    public void onResponse(DH.DHResponse dHResponse) {
                        String networkType = dHResponse.getNetworkType();
                        if ("none".equals(networkType) || TextUtils.isEmpty(networkType)) {
                            return;
                        }
                        d.this.c.b();
                    }
                });
            } catch (Throwable th) {
                SSDKLog.b().a(th);
            }
        } else if (i == 3) {
            if (message.obj != null) {
                c((cn.sharesdk.framework.a.b.c) message.obj);
                this.a.removeMessages(2);
                this.a.sendEmptyMessageDelayed(2, 2000L);
            }
        } else if (i != 4) {
        } else {
            long longValue = cn.sharesdk.framework.a.a.e.a().h().longValue();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(longValue);
            int i2 = calendar.get(1);
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i5 = calendar.get(1);
            int i6 = calendar.get(2);
            int i7 = calendar.get(5);
            if (i2 == i5 && i3 == i6 && i4 == i7) {
                return;
            }
            this.c.a(this.a);
        }
    }

    private boolean b() {
        try {
            boolean isSocietyPlatformDataEnable = CSCenter.getInstance().isSocietyPlatformDataEnable();
            SSDKLog b2 = SSDKLog.b();
            b2.a("platformDataEnable:" + isSocietyPlatformDataEnable, new Object[0]);
            return isSocietyPlatformDataEnable;
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            return true;
        }
    }

    private void c(cn.sharesdk.framework.a.b.c cVar) {
        try {
            boolean b2 = b();
            if (((cVar instanceof cn.sharesdk.framework.a.b.f) || (cVar instanceof cn.sharesdk.framework.a.b.b)) && !b2) {
                SSDKLog.b().b("SH AU LOG FALSE");
                return;
            }
            this.c.a(cVar);
            cVar.h();
        }
    }
}