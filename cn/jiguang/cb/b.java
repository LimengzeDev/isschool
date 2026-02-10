package cn.jiguang.cb;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import cn.jiguang.bq.d;
import cn.jiguang.bx.h;
import java.util.concurrent.ConcurrentHashMap;

public class b {
    private static volatile b a;
    private static final Object b = new Object();
    private boolean c = false;
    private ConcurrentHashMap<Integer, cn.jiguang.cb.a> d = new ConcurrentHashMap<>();
    private Handler e;
    private HandlerThread f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                cn.jiguang.cb.a aVar = (cn.jiguang.cb.a) b.this.d.get(Integer.valueOf(message.what));
                if (aVar != null) {
                    aVar.a(message);
                    if (aVar.c == 1) {
                        sendEmptyMessageDelayed(message.what, h.a().f() * 1000);
                    } else if (aVar.c != 3) {
                        b.this.d.remove(Integer.valueOf(message.what));
                    }
                } else {
                    d.i("TaskHandlerManager_xxx", "miss task:" + message.what);
                }
            } catch (Throwable th) {
                d.i("TaskHandlerManager_xxx", "handleMessage,e:" + th);
            }
        }
    }

    private b() {
    }

    public static b a() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    private void a(int i, int i2, long j, cn.jiguang.cb.a aVar) {
        if (this.e == null) {
            return;
        }
        aVar.b = j;
        aVar.c = i;
        this.d.put(Integer.valueOf(i2), aVar);
        if (this.e.hasMessages(i2)) {
            d.i("TaskHandlerManager_xxx", "register,same action in handler,will replace " + i2);
            this.e.removeMessages(i2);
        }
        this.e.sendEmptyMessageDelayed(i2, j);
    }

    public void a(int i, long j, cn.jiguang.cb.a aVar) {
        a(1, i, j, aVar);
    }

    public synchronized void a(Context context) {
        if (this.c) {
            return;
        }
        if (context == null) {
            d.c("TaskHandlerManager_xxx", "init context is null");
            return;
        }
        d.c("TaskHandlerManager_xxx", "init task manager...");
        try {
            HandlerThread handlerThread = this.f;
            if (handlerThread == null || !handlerThread.isAlive()) {
                HandlerThread handlerThread2 = new HandlerThread("jg_tsk_thread") { // from class: cn.jiguang.cb.b.1
                    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            super.run();
                        } catch (RuntimeException e) {
                            d.l("TaskHandlerManager_xxx", "handler thread run e:" + e + "  t=" + Thread.currentThread().getName() + "_" + Thread.currentThread().getId());
                        }
                    }
                };
                this.f = handlerThread2;
                handlerThread2.start();
            }
            this.e = new a(this.f.getLooper() == null ? Looper.getMainLooper() : this.f.getLooper());
        } catch (Exception unused) {
            this.e = new a(Looper.getMainLooper());
        }
        this.c = true;
    }

    public boolean a(int i) {
        Handler handler = this.e;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(i);
    }

    public void b(int i) {
        if (this.e == null) {
            return;
        }
        this.d.remove(Integer.valueOf(i));
        this.e.removeMessages(i);
    }

    public void b(int i, long j, cn.jiguang.cb.a aVar) {
        if (this.e == null) {
            return;
        }
        aVar.c = 2;
        this.d.put(Integer.valueOf(i), aVar);
        if (this.e.hasMessages(i)) {
            d.c("TaskHandlerManager_xxx", "sendMsg,replace:" + i);
            this.e.removeMessages(i);
        } else {
            d.c("TaskHandlerManager_xxx", "sendMsg,action=" + i);
        }
        this.e.sendEmptyMessageDelayed(i, j);
    }
}