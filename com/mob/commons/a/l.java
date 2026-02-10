package com.mob.commons.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mob.commons.c;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobHandlerThread;
import com.mob.tools.MobLog;
import com.neutral.netsdk.HCNetSDK;
import com.vivo.push.util.VivoPushException;

public class l implements Handler.Callback {
    private static l a = new l();
    private Handler b;

    private l() {
        String str;
        if (TextUtils.isEmpty("M-")) {
            str = null;
        } else {
            str = z.a + a("004?gdidilig");
        }
        this.b = MobHandlerThread.newHandler(str, this);
    }

    public static l a() {
        return a;
    }

    public Handler b() {
        return this.b;
    }

    public Looper c() {
        Handler handler = this.b;
        if (handler != null) {
            return handler.getLooper();
        }
        return null;
    }

    public <T extends c> void a(long j, T t, int i) {
        int a2 = a((l) t);
        if (i == 1) {
            this.b.removeMessages(a2);
        } else if (i == 2 && this.b.hasMessages(a2)) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = a2;
        obtain.obj = t;
        a(obtain, j * 1000);
    }

    public boolean a(long j, Runnable runnable) {
        return a(1003, j * 1000, runnable);
    }

    public boolean b(long j, Runnable runnable) {
        return a(1004, j * 1000, runnable);
    }

    public boolean c(long j, Runnable runnable) {
        return a(HCNetSDK.NET_DVR_GET_USERCFG_V30, j * 1000, runnable);
    }

    public boolean d(long j, Runnable runnable) {
        return b(HCNetSDK.NET_DVR_SET_RECORDCFG_V30, j, runnable);
    }

    public void e(long j, Runnable runnable) {
        if (this.b.hasMessages(HCNetSDK.NET_DVR_SET_USERCFG_V30)) {
            return;
        }
        b(HCNetSDK.NET_DVR_SET_USERCFG_V30, j, runnable);
    }

    public void a(long j, int i, c.b bVar) {
        Message obtain = Message.obtain();
        obtain.what = 1002;
        obtain.arg1 = i;
        obtain.obj = bVar;
        a(obtain, j * 1000);
    }

    public void d() {
        this.b.removeMessages(1002);
    }

    private boolean a(int i, long j, Runnable runnable) {
        if (this.b.hasMessages(i)) {
            return false;
        }
        b(i, j, runnable);
        return true;
    }

    private boolean b(int i, long j, Runnable runnable) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = runnable;
        a(obtain, j);
        return true;
    }

    private <T extends c> int a(T t) {
        int k = t.k();
        return k > 0 ? k + VivoPushException.REASON_CODE_ACCESS : k - 10000;
    }

    private void a(Message message, long j) {
        if (j > 0) {
            this.b.sendMessageDelayed(message, j);
        } else {
            this.b.sendMessage(message);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        c cVar;
        try {
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        if (!com.mob.commons.b.d()) {
            Message obtain = Message.obtain();
            obtain.copyFrom(message);
            this.b.sendMessageDelayed(obtain, 60000L);
            return false;
        }
        if (message.what != 1003 && message.what != 1004 && message.what != 1006) {
            if (message.what == 1002) {
                c.b bVar = (c.b) message.obj;
                if (bVar != null) {
                    if (!bVar.a) {
                        bVar.a = true;
                    }
                    z.d.execute(bVar);
                    int i = message.arg1;
                    Message obtain2 = Message.obtain();
                    obtain2.what = 1002;
                    obtain2.obj = bVar;
                    obtain2.arg1 = i;
                    a(obtain2, i * 1000);
                }
            } else {
                if (message.what != 1005 && message.what != 1007) {
                    if ((message.what >= 10000 || message.what < -10000) && (cVar = (c) message.obj) != null) {
                        cVar.h();
                    }
                }
                Runnable runnable = (Runnable) message.obj;
                if (runnable != null) {
                    z.c.execute(runnable);
                }
            }
            return false;
        }
        Runnable runnable2 = (Runnable) message.obj;
        if (runnable2 != null) {
            z.d.execute(runnable2);
        }
        return false;
    }

    public static String a(String str) {
        return v.a(str, 100);
    }
}