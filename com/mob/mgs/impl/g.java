package com.mob.mgs.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mob.mgs.OnAppActiveListener;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.UIHandler;

public class g {
    private static OnAppActiveListener a = null;
    private static int b = 1;
    private static volatile boolean c = false;

    /* renamed from: com.mob.mgs.impl.g$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class AnonymousClass1 extends h {
        final /* synthetic */ Intent a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Context c;

        AnonymousClass1(Intent intent, boolean z, Context context) {
            this.a = intent;
            this.b = z;
            this.c = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x00c2 A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:3:0x0002, B:12:0x00a3, B:14:0x00a9, B:16:0x00af, B:19:0x00be, B:21:0x00c2, B:23:0x00c8, B:24:0x00cb, B:26:0x00d1, B:27:0x00d9, B:29:0x00df, B:17:0x00b5, B:18:0x00ba), top: B:34:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00d1 A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:3:0x0002, B:12:0x00a3, B:14:0x00a9, B:16:0x00af, B:19:0x00be, B:21:0x00c2, B:23:0x00c8, B:24:0x00cb, B:26:0x00d1, B:27:0x00d9, B:29:0x00df, B:17:0x00b5, B:18:0x00ba), top: B:34:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00df A[Catch: all -> 0x00f5, TRY_LEAVE, TryCatch #0 {all -> 0x00f5, blocks: (B:3:0x0002, B:12:0x00a3, B:14:0x00a9, B:16:0x00af, B:19:0x00be, B:21:0x00c2, B:23:0x00c8, B:24:0x00cb, B:26:0x00d1, B:27:0x00d9, B:29:0x00df, B:17:0x00b5, B:18:0x00ba), top: B:34:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.mob.mgs.impl.g$1$2] */
        @Override // com.mob.tools.utils.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected void a() throws Throwable {
            try {
                e a = e.a();
                a.a("[GD][R]intent: " + this.a);
                final String stringExtra = this.a.getStringExtra("data");
                final String stringExtra2 = this.a.getStringExtra("workId");
                final String stringExtra3 = this.a.getStringExtra("appkey");
                final String stringExtra4 = this.a.getStringExtra("pkg");
                final String stringExtra5 = this.a.getStringExtra("duid");
                final String stringExtra6 = this.a.getStringExtra("guardId");
                int intExtra = this.a.getIntExtra("acServiceType", 0);
                int intExtra2 = this.a.getIntExtra("busType", 0);
                e a2 = e.a();
                a2.a("[GD][R]acSvcType: " + intExtra + ", busType: " + intExtra2 + ", fmAct: " + this.b + ", uld: " + g.c);
                if (intExtra != 1 && intExtra2 != 2001) {
                    if (intExtra != 2 && intExtra2 != 2002) {
                        if ("selfpush000".equals(stringExtra2) && "selfpush000".equals(stringExtra6)) {
                            int unused = g.b = 100;
                        }
                        if (!this.b && g.b == 1) {
                            int unused2 = g.b = 2;
                        }
                        if (!TextUtils.isEmpty(stringExtra)) {
                            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mgs.impl.g.1.1
                                @Override // android.os.Handler.Callback
                                public boolean handleMessage(Message message) {
                                    ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow("com.mob.pushsdk.MobPush", null), "addGuardMessage", null, stringExtra);
                                    return false;
                                }
                            });
                        }
                        if (g.c) {
                            return;
                        }
                        boolean unused3 = g.c = true;
                        new h() { // from class: com.mob.mgs.impl.g.1.2
                            @Override // com.mob.tools.utils.j
                            public void a() throws Throwable {
                                Thread.sleep(1000L);
                                d.a(stringExtra5, stringExtra3, stringExtra4, stringExtra6, com.mob.mcl.b.a.a(), stringExtra2, g.b);
                            }
                        }.start();
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mgs.impl.g.1.3
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                try {
                                    e.a().a("Pd succ. Callback now");
                                    DH.requester(AnonymousClass1.this.c).getAInfoForPkg(AnonymousClass1.this.c.getPackageName(), 128).request(new DH.DHResponder() { // from class: com.mob.mgs.impl.g.1.3.1
                                        @Override // com.mob.tools.utils.DH.DHResponder
                                        public void onResponse(DH.DHResponse dHResponse) {
                                            ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                                            if (aInfoForPkg != null) {
                                                String string = aInfoForPkg.metaData.getString("guard_listener");
                                                if (!TextUtils.isEmpty(string)) {
                                                    try {
                                                        ((OnAppActiveListener) Class.forName(string).newInstance()).onAppActive(AnonymousClass1.this.c, g.b);
                                                        e a3 = e.a();
                                                        a3.a("Pd succ. Callback[mnf] " + string);
                                                    } catch (Throwable th) {
                                                        e.a().b(th);
                                                    }
                                                }
                                            }
                                            if (g.a != null) {
                                                e.a().a("Pd succ. Callback[setter]");
                                                g.a.onAppActive(AnonymousClass1.this.c, g.b);
                                            }
                                        }
                                    });
                                    return false;
                                } catch (Throwable th) {
                                    e.a().a(th);
                                    if (g.a != null) {
                                        g.a.onAppActive(AnonymousClass1.this.c, g.b);
                                        return false;
                                    }
                                    return false;
                                }
                            }
                        });
                        return;
                    }
                    int unused4 = g.b = 4;
                    if (!this.b) {
                        int unused22 = g.b = 2;
                    }
                    if (!TextUtils.isEmpty(stringExtra)) {
                    }
                    if (g.c) {
                    }
                }
                int unused5 = g.b = 3;
                if (!this.b) {
                }
                if (!TextUtils.isEmpty(stringExtra)) {
                }
                if (g.c) {
                }
            } catch (Throwable th) {
                e.a().a(th);
            }
        }
    }

    public static void a(Context context, Intent intent, boolean z) {
        new AnonymousClass1(intent, z, context).start();
    }

    public static void a(OnAppActiveListener onAppActiveListener) {
        a = onAppActiveListener;
    }
}