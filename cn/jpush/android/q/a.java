package cn.jpush.android.q;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.c;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.o.a;
import cn.jpush.android.p.b;

public class a {
    private static volatile a a;
    private HandlerC0030a b;
    private String c;
    private d d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jpush.android.q.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class HandlerC0030a extends Handler {
        public HandlerC0030a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x003e A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0005, B:5:0x0023, B:7:0x002f, B:9:0x0035, B:10:0x0039, B:12:0x003e, B:13:0x0046, B:15:0x004c, B:17:0x0056, B:19:0x0067, B:21:0x006e, B:22:0x0076, B:23:0x007e, B:24:0x0086, B:25:0x008e), top: B:30:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0005, B:5:0x0023, B:7:0x002f, B:9:0x0035, B:10:0x0039, B:12:0x003e, B:13:0x0046, B:15:0x004c, B:17:0x0056, B:19:0x0067, B:21:0x006e, B:22:0x0076, B:23:0x007e, B:24:0x0086, B:25:0x008e), top: B:30:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x006e A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0005, B:5:0x0023, B:7:0x002f, B:9:0x0035, B:10:0x0039, B:12:0x003e, B:13:0x0046, B:15:0x004c, B:17:0x0056, B:19:0x0067, B:21:0x006e, B:22:0x0076, B:23:0x007e, B:24:0x0086, B:25:0x008e), top: B:30:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0005, B:5:0x0023, B:7:0x002f, B:9:0x0035, B:10:0x0039, B:12:0x003e, B:13:0x0046, B:15:0x004c, B:17:0x0056, B:19:0x0067, B:21:0x006e, B:22:0x0076, B:23:0x007e, B:24:0x0086, B:25:0x008e), top: B:30:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007e A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0005, B:5:0x0023, B:7:0x002f, B:9:0x0035, B:10:0x0039, B:12:0x003e, B:13:0x0046, B:15:0x004c, B:17:0x0056, B:19:0x0067, B:21:0x006e, B:22:0x0076, B:23:0x007e, B:24:0x0086, B:25:0x008e), top: B:30:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0005, B:5:0x0023, B:7:0x002f, B:9:0x0035, B:10:0x0039, B:12:0x003e, B:13:0x0046, B:15:0x004c, B:17:0x0056, B:19:0x0067, B:21:0x006e, B:22:0x0076, B:23:0x007e, B:24:0x0086, B:25:0x008e), top: B:30:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x008e A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0005, B:5:0x0023, B:7:0x002f, B:9:0x0035, B:10:0x0039, B:12:0x003e, B:13:0x0046, B:15:0x004c, B:17:0x0056, B:19:0x0067, B:21:0x006e, B:22:0x0076, B:23:0x007e, B:24:0x0086, B:25:0x008e), top: B:30:0x0005 }] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void handleMessage(Message message) {
            d dVar;
            String str;
            super.handleMessage(message);
            try {
                Logger.d("InAppConnect", "send message to handle, what: " + message.what);
                Bundle data = message.getData();
                if (data != null) {
                    String string = data.getString("n_content");
                    if (!TextUtils.isEmpty(string)) {
                        dVar = d.b(string);
                        Context context = JPushConstants.mApplicationContext;
                        switch (message.what) {
                            case 1001:
                                cn.jpush.android.o.a.a().a(context, dVar);
                                return;
                            case 1002:
                                cn.jpush.android.o.a.a().b(context, dVar);
                                return;
                            case 1003:
                                cn.jpush.android.o.a.a().a(context);
                                return;
                            case 1004:
                                cn.jpush.android.o.a.a().c(context, dVar);
                                return;
                            case 1005:
                                cn.jpush.android.o.a.a().g(context, dVar);
                                return;
                            case 1006:
                                if (!cn.jpush.android.ad.a.i(context)) {
                                    str = " inapp message do not show in background,do nothing";
                                } else if (!cn.jpush.android.o.a.a().c()) {
                                    Logger.d("InAppConnect", "no message is showing,start to handle cache message");
                                    a.a().a(context, (Bundle) null, "handle_cache_message");
                                    return;
                                } else {
                                    str = "inapp message is showing,do nothing ";
                                }
                                Logger.d("InAppConnect", str);
                                return;
                            case 1007:
                                cn.jpush.android.o.a.a().e(context, dVar);
                                return;
                            default:
                                return;
                        }
                    }
                }
                dVar = null;
                Context context2 = JPushConstants.mApplicationContext;
                switch (message.what) {
                }
            } catch (Throwable th) {
                Logger.w("InAppConnect", "handleMessage failed, " + th.getMessage());
            }
        }
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x0037
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    private synchronized android.os.Handler b() {
        /*
            r4 = this;
            monitor-enter(r4)
            cn.jpush.android.q.a$a r0 = r4.b     // Catch: java.lang.Throwable -> L3b
            if (r0 != 0) goto L37
            cn.jpush.android.q.a$a r0 = new cn.jpush.android.q.a$a     // Catch: java.lang.Throwable -> L11
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L11
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L11
            r4.b = r0     // Catch: java.lang.Throwable -> L11
            goto L37
        L11:
            r0 = move-exception
            java.lang.String r1 = "InAppConnect"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3b
            r2.<init>()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = "build handle failed, "
            r2.append(r3)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L3b
            r2.append(r0)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L3b
            cn.jpush.android.helper.Logger.w(r1, r0)     // Catch: java.lang.Throwable -> L3b
            cn.jpush.android.q.a$a r0 = new cn.jpush.android.q.a$a     // Catch: java.lang.Throwable -> L37
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L37
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L37
            r4.b = r0     // Catch: java.lang.Throwable -> L37
        L37:
            cn.jpush.android.q.a$a r0 = r4.b     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r4)
            return r0
        L3b:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.q.a.b():android.os.Handler");
    }

    public void a(int i) {
        if (b().hasMessages(i)) {
            Logger.d("InAppConnect", "removeHandler remove waht=" + i);
            b().removeMessages(i);
        }
    }

    public void a(Context context) {
        if (b.a().b() <= 0) {
            Logger.d("InAppConnect", "no notify inapp cache to deal");
            return;
        }
        Logger.d("InAppConnect", "checkCacheOnRemoteProcess target=" + this.c);
        d b = b.a().b(this.c);
        this.d = b;
        if (b == null) {
            Logger.d("InAppConnect", "no find  message match target");
            return;
        }
        Logger.d("InAppConnect", "start to deal cache notify inapp message");
        JCoreHelper.majorExecutor(context, "InAppConnect", new a.C0029a(context, this.d));
    }

    public void a(Context context, Bundle bundle, String str) {
        if (context != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, str, bundle);
        }
    }

    public void a(Context context, d dVar) {
        if (context == null || dVar == null) {
            return;
        }
        Logger.d("InAppConnect", "start to process notify message");
        cn.jpush.android.d.b.a(context, dVar);
    }

    public void a(Context context, d dVar, int i) {
        b(context, dVar, i);
    }

    public void a(Context context, d dVar, String str) {
        Logger.d("InAppConnect", "processOnRemoteProcess mCurrentTarget=" + this.c);
        if (dVar == null) {
            Logger.d("InAppConnect", "parsing json failed");
            c.a(context, str, 2004L, 4);
            return;
        }
        if (40 != dVar.bs) {
            c.a(context, dVar.d, 2005L, 4);
        }
        b.a().a(dVar);
        a().b(context, dVar, "check_can_show_message");
    }

    public void a(Context context, String str) {
        cn.jpush.android.o.a.a().b(context, str);
    }

    public void a(Context context, boolean z) {
        if (z) {
            cn.jpush.android.ad.c.d(context, this.d.d);
            b.a().b(this.d);
        }
        b.a().c(this.d.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
        if (r12 != 1002) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context, d dVar, int i) {
        long b;
        if (i == 1003 || i == 1002) {
            try {
                a(1002);
            } catch (Throwable th) {
                Logger.w("InAppConnect", "sendToMainHandler failed, " + th.getMessage());
                return;
            }
        }
        long j = 0;
        if (1 == dVar.bt) {
            long j2 = dVar == null ? 0L : dVar.aQ;
            if (i == 1002) {
                j = cn.jpush.android.r.b.a(context, j2, true);
            }
        } else if (4 == dVar.bt) {
            b = (dVar != null && cn.jpush.android.o.a.a().b()) ? cn.jpush.android.r.b.b(context, dVar.bQ) : 0L;
            if (i != 1002) {
            }
            j = cn.jpush.android.r.b.a(context, b, false);
        } else {
            b = dVar == null ? 0L : cn.jpush.android.o.a.a().b() ? cn.jpush.android.r.b.b(context, dVar.bQ) : dVar.bP;
        }
        if (i == 1005) {
            j = 1000;
        }
        Bundle bundle = new Bundle();
        bundle.putString("n_content", dVar != null ? dVar.c() : "");
        Message message = new Message();
        message.what = i;
        message.arg1 = (int) j;
        message.setData(bundle);
        b().sendMessageDelayed(message, j);
        Logger.dd("InAppConnect", "notify inapp send to handler succeed, delayTime: " + j + ", what: " + i);
    }

    public void b(Context context, d dVar, String str) {
        cn.jpush.android.x.b.a(context, str, dVar, (Intent) null);
    }

    public void b(Context context, String str) {
        Logger.d("InAppConnect", "onTargetChange localTarget=" + this.c + " newTarget=" + str);
        this.c = str;
        b.a().c();
    }
}