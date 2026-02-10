package com.mob.commons.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.neutral.netsdk.NET_DVR_LOG_TYPE;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public abstract class h {
    protected final Context a;
    protected final String b;
    private boolean c = false;
    private String d = null;
    private int e = 0;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class b {
        String a;
    }

    protected Intent a() {
        return null;
    }

    protected b a(IBinder iBinder) {
        return null;
    }

    protected b b() {
        return null;
    }

    public h(Context context) {
        this.a = context;
        this.b = context.getPackageName();
    }

    protected long c() {
        return (((this.e - 1) * 2) + 2) * 1000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void a(String str) {
        if (str != null) {
            if (!Pattern.compile("^[0fF\\-]+").matcher(str).matches()) {
                this.d = str;
            }
        }
    }

    private synchronized void e() {
        if (this.c) {
            return;
        }
        if (!a(a())) {
            if (this.e >= 4) {
                this.c = true;
            }
        } else {
            this.c = true;
        }
    }

    private synchronized boolean a(Intent intent) {
        boolean z;
        z = true;
        this.e++;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        b b2 = b();
        if (b2 == null) {
            b2 = a(this.a, intent);
        }
        if (b2 != null) {
            this.d = b2.a;
        } else {
            z = false;
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        MobLog.getInstance().d("oa use time: " + elapsedRealtime2, new Object[0]);
        return z;
    }

    public synchronized String d() {
        e();
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a(String str, IBinder iBinder, String str2, int i, String... strArr) {
        Parcel parcel;
        Parcel parcel2;
        try {
            parcel = Parcel.obtain();
            try {
                parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken(str2);
                    if (strArr != null && strArr.length > 0) {
                        for (String str3 : strArr) {
                            parcel.writeString(str3);
                        }
                    }
                    iBinder.transact(i, parcel, parcel2, 0);
                    parcel2.readException();
                    String readString = parcel2.readString();
                    if (parcel2 != null) {
                        try {
                            parcel2.recycle();
                        } catch (Throwable unused) {
                        }
                    }
                    return readString;
                } catch (Throwable th) {
                    th = th;
                    try {
                        MobLog.getInstance().d("getStringValue: " + str + " failed! " + th.getMessage(), new Object[0]);
                        if (parcel2 != null) {
                            try {
                                parcel2.recycle();
                            } catch (Throwable unused2) {
                                return null;
                            }
                        }
                        if (parcel != null) {
                            parcel.recycle();
                        }
                        return null;
                    } finally {
                        if (parcel2 != null) {
                            try {
                                parcel2.recycle();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (parcel != null) {
                            parcel.recycle();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                parcel2 = null;
            }
        } catch (Throwable th3) {
            th = th3;
            parcel = null;
            parcel2 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #1 {all -> 0x0062, blocks: (B:25:0x005a, B:27:0x005f), top: B:34:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int a(String str, IBinder iBinder, String str2, int i) {
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3 = null;
        try {
            parcel = Parcel.obtain();
            try {
                parcel3 = Parcel.obtain();
                parcel.writeInterfaceToken(str2);
                iBinder.transact(i, parcel, parcel3, 0);
                parcel3.readException();
                int readInt = parcel3.readInt();
                if (parcel3 != null) {
                    try {
                        parcel3.recycle();
                    } catch (Throwable unused) {
                    }
                }
                if (parcel != null) {
                    parcel.recycle();
                }
                return readInt;
            } catch (RemoteException unused2) {
                parcel2 = parcel3;
                parcel3 = parcel;
                try {
                    MobLog.getInstance().d("getIntValue: " + str + " failed! (remoteException)", new Object[0]);
                    if (parcel2 != null) {
                        try {
                            parcel2.recycle();
                        } catch (Throwable unused3) {
                            return 0;
                        }
                    }
                    if (parcel3 != null) {
                        parcel3.recycle();
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    parcel = parcel3;
                    parcel3 = parcel2;
                    if (parcel3 != null) {
                        try {
                            parcel3.recycle();
                        } catch (Throwable unused4) {
                            throw th;
                        }
                    }
                    if (parcel != null) {
                        parcel.recycle();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (parcel3 != null) {
                }
                if (parcel != null) {
                }
                throw th;
            }
        } catch (RemoteException unused5) {
            parcel2 = null;
        } catch (Throwable th3) {
            th = th3;
            parcel = null;
        }
    }

    private b a(Context context, Intent intent) throws Throwable {
        boolean bindService;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new Throwable("unable to invoke in main thread!");
        }
        a aVar = new a();
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                bindService = context.bindService(intent, aVar, NET_DVR_LOG_TYPE.MINOR_SET_MULTI_MASTER);
            } else {
                bindService = context.bindService(intent, aVar, 1);
            }
            if (intent != null && bindService) {
                long c = c();
                NLog mobLog = MobLog.getInstance();
                mobLog.d("wte " + c, new Object[0]);
                IBinder a2 = aVar.a(c());
                if (a2 != null) {
                    return a(a2);
                }
                throw new Throwable("get binder " + intent.getComponent() + " failed!");
            }
            StringBuilder sb = new StringBuilder();
            sb.append("bind service ");
            sb.append(intent == null ? "null" : intent.getComponent());
            sb.append(" failed!");
            throw new Throwable(sb.toString());
        } finally {
            try {
                context.unbindService(aVar);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class a implements ServiceConnection {
        boolean a;
        private final BlockingQueue<IBinder> c;

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        private a() {
            this.a = false;
            this.c = new LinkedBlockingQueue();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.c.put(iBinder);
            } catch (Throwable unused) {
            }
        }

        public IBinder a(long j) throws InterruptedException {
            if (this.a) {
                throw new IllegalStateException();
            }
            this.a = true;
            BlockingQueue<IBinder> blockingQueue = this.c;
            if (j <= 0) {
                j = 1500;
            }
            return blockingQueue.poll(j, TimeUnit.MILLISECONDS);
        }
    }
}