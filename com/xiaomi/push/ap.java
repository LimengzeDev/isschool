package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import java.security.MessageDigest;

/* JADX INFO: Access modifiers changed from: package-private */
public class ap implements aj {
    private static boolean a;

    /* renamed from: a  reason: collision with other field name */
    private Context f152a;

    /* renamed from: a  reason: collision with other field name */
    private ServiceConnection f153a;

    /* renamed from: a  reason: collision with other field name */
    private volatile int f151a = 0;

    /* renamed from: a  reason: collision with other field name */
    private volatile a f154a = null;

    /* renamed from: a  reason: collision with other field name */
    private final Object f155a = new Object();

    public ap(Context context) {
        this.f152a = context;
        a();
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public boolean mo103a() {
        return a;
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public String mo102a() {
        a("getOAID");
        if (this.f154a == null) {
            return null;
        }
        return this.f154a.b;
    }

    private void a() {
        boolean z;
        this.f153a = new b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        try {
            z = this.f152a.bindService(intent, this.f153a, 1);
        } catch (Exception unused) {
            z = false;
        }
        this.f151a = z ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b  reason: collision with other method in class */
    public void m109b() {
        ServiceConnection serviceConnection = this.f153a;
        if (serviceConnection != null) {
            try {
                this.f152a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    private void a(String str) {
        if (this.f151a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f155a) {
            try {
                com.xiaomi.channel.commonutils.logger.b.m14a("oppo's " + str + " wait...");
                this.f155a.wait(3000L);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class b implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        private b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            if (ap.this.f154a != null) {
                return;
            }
            new Thread(new Runnable() { // from class: com.xiaomi.push.ap.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String packageName = ap.this.f152a.getPackageName();
                        String b = ap.this.b();
                        a aVar = new a();
                        aVar.b = c.a(iBinder, packageName, b, "OUID");
                        ap.this.f154a = aVar;
                        ap.this.m109b();
                        ap.this.f151a = 2;
                        synchronized (ap.this.f155a) {
                            try {
                                ap.this.f155a.notifyAll();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                        ap.this.m109b();
                        ap.this.f151a = 2;
                        synchronized (ap.this.f155a) {
                            try {
                                ap.this.f155a.notifyAll();
                            } catch (Exception unused3) {
                            }
                        }
                    } catch (Throwable th) {
                        ap.this.m109b();
                        ap.this.f151a = 2;
                        synchronized (ap.this.f155a) {
                            try {
                                ap.this.f155a.notifyAll();
                            } catch (Exception unused4) {
                            }
                            throw th;
                        }
                    }
                }
            }).start();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class a {

        /* renamed from: a  reason: collision with other field name */
        String f156a;
        String b;
        String c;
        String d;

        private a() {
            this.f156a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() {
        try {
            Signature[] signatureArr = this.f152a.getPackageManager().getPackageInfo(this.f152a.getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            StringBuilder sb = new StringBuilder();
            for (byte b2 : messageDigest.digest(signatureArr[0].toByteArray())) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class c {
        static String a(IBinder iBinder, String str, String str2, String str3) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                obtain.writeString(str);
                obtain.writeString(str2);
                obtain.writeString(str3);
                iBinder.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public static boolean a(Context context) {
        long j;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 128);
            if (packageInfo != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    j = packageInfo.getLongVersionCode();
                } else {
                    j = packageInfo.versionCode;
                }
                boolean z = (packageInfo.applicationInfo.flags & 1) != 0;
                a = j >= 1;
                if (z) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}