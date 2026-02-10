package com.mob.mcl.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import com.mob.MobSDK;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.UIHandler;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class b {
    private static volatile b a;
    private ScheduledExecutorService d;
    private ScheduledFuture e;
    private int c = -1;
    private Context b = MobSDK.getContext();

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    private b() {
        v.a(d(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.d = Executors.newSingleThreadScheduledExecutor();
    }

    public void b() {
        try {
            c();
            this.e = this.d.scheduleWithFixedDelay(new Runnable() { // from class: com.mob.mcl.c.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (!h.b().c() || !h.b().a(2000, 0)) {
                            b.this.a(new com.mob.tools.utils.e<Void>() { // from class: com.mob.mcl.c.b.1.1
                                @Override // com.mob.tools.utils.e
                                public void a(Void r1) {
                                }
                            });
                        } else {
                            com.mob.mcl.d.b.a().b("TP HB tcp send ping success");
                        }
                    } catch (Throwable unused) {
                    }
                }
            }, 0L, h.b().e, TimeUnit.SECONDS);
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a("TP HB timer error", th);
        }
    }

    public boolean c() {
        boolean z = false;
        try {
            ScheduledFuture scheduledFuture = this.e;
            if (scheduledFuture != null) {
                z = scheduledFuture.cancel(true);
                com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
                a2.b("TP HB cancel: " + z);
                return z;
            }
            return false;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
        a2.b("TP HB onNetworkChanged: " + i + ", last: " + this.c);
        if (this.c == -1) {
            this.c = i;
            return;
        }
        this.c = i;
        if (i != 0) {
            if (h.b().c()) {
                com.mob.mcl.d.b.a().b("TP HB tcp status: true");
            } else {
                UIHandler.sendEmptyMessageDelayed(0, 200L, new Handler.Callback() { // from class: com.mob.mcl.c.b.2
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        com.mob.mcl.b.a.a.execute(new Runnable() { // from class: com.mob.mcl.c.b.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (h.b().c()) {
                                        return;
                                    }
                                    if (!h.b().d()) {
                                        h.b().f();
                                    }
                                    com.mob.mcl.d.b.a().b("TP HB reg tcp");
                                    h.b().a(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mcl.c.b.2.1.1
                                        @Override // com.mob.tools.utils.e
                                        public void a(Boolean bool) {
                                        }
                                    });
                                } catch (Throwable unused) {
                                }
                            }
                        });
                        return false;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mob.mcl.c.b$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class AnonymousClass3 extends BroadcastReceiver {
        AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, final Intent intent) {
            try {
                z.c.execute(new Runnable() { // from class: com.mob.mcl.c.b.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                                DH.requester(context).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.mcl.c.b.3.1.1
                                    @Override // com.mob.tools.utils.DH.DHResponder
                                    public void onResponse(DH.DHResponse dHResponse) {
                                        int i;
                                        String detailNetworkTypeForStatic = dHResponse.getDetailNetworkTypeForStatic();
                                        com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
                                        a.b("TP HB receive network: " + detailNetworkTypeForStatic);
                                        if ("wifi".equalsIgnoreCase(detailNetworkTypeForStatic)) {
                                            i = 1;
                                        } else if ("5G".equalsIgnoreCase(detailNetworkTypeForStatic)) {
                                            i = 5;
                                        } else if ("4G".equalsIgnoreCase(detailNetworkTypeForStatic)) {
                                            i = 4;
                                        } else if ("3G".equalsIgnoreCase(detailNetworkTypeForStatic)) {
                                            i = 3;
                                        } else {
                                            i = "2G".equalsIgnoreCase(detailNetworkTypeForStatic) ? 2 : 0;
                                        }
                                        b.this.a(i);
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            com.mob.mcl.d.b.a().a(th);
                        }
                    }
                });
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().a(th);
            }
        }
    }

    private BroadcastReceiver d() {
        return new AnonymousClass3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.mob.tools.utils.e<Void> eVar) {
        if (!h.b().d()) {
            h.b().f();
        }
        h.b().a(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mcl.c.b.4
            @Override // com.mob.tools.utils.e
            public void a(Boolean bool) {
                com.mob.tools.utils.e eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.a(null);
                }
            }
        });
    }
}