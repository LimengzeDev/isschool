package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;

/* JADX INFO: Access modifiers changed from: package-private */
public class ai implements aj {
    private static boolean a;

    /* renamed from: a  reason: collision with other field name */
    private Context f129a;

    /* renamed from: a  reason: collision with other field name */
    private ServiceConnection f130a;

    /* renamed from: a  reason: collision with other field name */
    private volatile int f128a = 0;

    /* renamed from: a  reason: collision with other field name */
    private volatile String f132a = null;

    /* renamed from: b  reason: collision with other field name */
    private volatile boolean f133b = false;
    private volatile String b = null;

    /* renamed from: a  reason: collision with other field name */
    private final Object f131a = new Object();

    public ai(Context context) {
        this.f129a = context;
        a();
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo103a() {
        return a;
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a  reason: collision with other method in class */
    public String mo102a() {
        a("getOAID");
        return this.f132a;
    }

    private void a() {
        boolean z;
        this.f130a = new a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            z = this.f129a.bindService(intent, this.f130a, 1);
        } catch (Exception unused) {
            z = false;
        }
        this.f128a = z ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ServiceConnection serviceConnection = this.f130a;
        if (serviceConnection != null) {
            try {
                this.f129a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    private void a(String str) {
        if (this.f128a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f131a) {
            try {
                com.xiaomi.channel.commonutils.logger.b.m14a("huawei's " + str + " wait...");
                this.f131a.wait(3000L);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        private a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            new Thread(new Runnable() { // from class: com.xiaomi.push.ai.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ai.this.f132a = b.a(iBinder);
                        ai.this.f133b = b.m104a(iBinder);
                        ai.this.b();
                        ai.this.f128a = 2;
                        synchronized (ai.this.f131a) {
                            try {
                                ai.this.f131a.notifyAll();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                        ai.this.b();
                        ai.this.f128a = 2;
                        synchronized (ai.this.f131a) {
                            try {
                                ai.this.f131a.notifyAll();
                            } catch (Exception unused3) {
                            }
                        }
                    } catch (Throwable th) {
                        ai.this.b();
                        ai.this.f128a = 2;
                        synchronized (ai.this.f131a) {
                            try {
                                ai.this.f131a.notifyAll();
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
    private static class b {
        static String a(IBinder iBinder) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: a  reason: collision with other method in class */
        static boolean m104a(IBinder iBinder) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readInt() != 0;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public static boolean a(Context context) {
        boolean z;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 128);
            z = (packageInfo.applicationInfo.flags & 1) != 0;
            a = packageInfo.versionCode >= 20602000;
        } catch (Exception unused) {
        }
        return z;
    }
}