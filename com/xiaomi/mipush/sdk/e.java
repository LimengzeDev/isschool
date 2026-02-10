package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.gl;
import com.xiaomi.push.service.ah;
import java.util.HashMap;
import java.util.Map;

public class e implements AbstractPushManager {
    private static volatile e a;

    /* renamed from: a  reason: collision with other field name */
    private Context f82a;

    /* renamed from: a  reason: collision with other field name */
    private PushConfiguration f83a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f85a = false;

    /* renamed from: a  reason: collision with other field name */
    private Map<d, AbstractPushManager> f84a = new HashMap();

    private e(Context context) {
        this.f82a = context.getApplicationContext();
    }

    public static e a(Context context) {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e(context);
                }
            }
        }
        return a;
    }

    public void a(PushConfiguration pushConfiguration) {
        this.f83a = pushConfiguration;
        this.f85a = ah.a(this.f82a).a(gl.AggregatePushSwitch.a(), true);
        if (this.f83a.getOpenHmsPush() || this.f83a.getOpenFCMPush() || this.f83a.getOpenCOSPush() || this.f83a.getOpenFTOSPush()) {
            ah.a(this.f82a).a(new ah.a(101, "assemblePush") { // from class: com.xiaomi.mipush.sdk.e.1
                @Override // com.xiaomi.push.service.ah.a
                protected void onCallback() {
                    boolean a2 = ah.a(e.this.f82a).a(gl.AggregatePushSwitch.a(), true);
                    if (e.this.f85a != a2) {
                        e.this.f85a = a2;
                        f.b(e.this.f82a);
                    }
                }
            });
        }
    }

    public void a(d dVar, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f84a.containsKey(dVar)) {
                this.f84a.remove(dVar);
            }
            this.f84a.put(dVar, abstractPushManager);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m58a(d dVar) {
        this.f84a.remove(dVar);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m59a(d dVar) {
        return this.f84a.containsKey(dVar);
    }

    public AbstractPushManager a(d dVar) {
        return this.f84a.get(dVar);
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        com.xiaomi.channel.commonutils.logger.b.m14a("ASSEMBLE_PUSH : assemble push register");
        if (this.f84a.size() <= 0) {
            a();
        }
        if (this.f84a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f84a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            f.m61a(this.f82a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        com.xiaomi.channel.commonutils.logger.b.m14a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f84a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f84a.clear();
    }

    private void a() {
        AbstractPushManager a2;
        AbstractPushManager a3;
        AbstractPushManager a4;
        AbstractPushManager a5;
        PushConfiguration pushConfiguration = this.f83a;
        if (pushConfiguration != null) {
            if (pushConfiguration.getOpenHmsPush()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ASSEMBLE_PUSH : ");
                sb.append(" HW user switch : " + this.f83a.getOpenHmsPush() + " HW online switch : " + f.m65a(this.f82a, d.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + h.m69a(this.f82a));
                com.xiaomi.channel.commonutils.logger.b.m14a(sb.toString());
            }
            if (this.f83a.getOpenHmsPush() && f.m65a(this.f82a, d.ASSEMBLE_PUSH_HUAWEI) && h.m69a(this.f82a)) {
                if (!m59a(d.ASSEMBLE_PUSH_HUAWEI)) {
                    a(d.ASSEMBLE_PUSH_HUAWEI, s.a(this.f82a, d.ASSEMBLE_PUSH_HUAWEI));
                }
                com.xiaomi.channel.commonutils.logger.b.c("hw manager add to list");
            } else if (m59a(d.ASSEMBLE_PUSH_HUAWEI) && (a2 = a(d.ASSEMBLE_PUSH_HUAWEI)) != null) {
                m58a(d.ASSEMBLE_PUSH_HUAWEI);
                a2.unregister();
            }
            if (this.f83a.getOpenFCMPush()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ASSEMBLE_PUSH : ");
                sb2.append(" FCM user switch : " + this.f83a.getOpenFCMPush() + " FCM online switch : " + f.m65a(this.f82a, d.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + h.b(this.f82a));
                com.xiaomi.channel.commonutils.logger.b.m14a(sb2.toString());
            }
            if (this.f83a.getOpenFCMPush() && f.m65a(this.f82a, d.ASSEMBLE_PUSH_FCM) && h.b(this.f82a)) {
                if (!m59a(d.ASSEMBLE_PUSH_FCM)) {
                    a(d.ASSEMBLE_PUSH_FCM, s.a(this.f82a, d.ASSEMBLE_PUSH_FCM));
                }
                com.xiaomi.channel.commonutils.logger.b.c("fcm manager add to list");
            } else if (m59a(d.ASSEMBLE_PUSH_FCM) && (a3 = a(d.ASSEMBLE_PUSH_FCM)) != null) {
                m58a(d.ASSEMBLE_PUSH_FCM);
                a3.unregister();
            }
            if (this.f83a.getOpenCOSPush()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ASSEMBLE_PUSH : ");
                sb3.append(" COS user switch : " + this.f83a.getOpenCOSPush() + " COS online switch : " + f.m65a(this.f82a, d.ASSEMBLE_PUSH_COS) + " COS isSupport : " + h.c(this.f82a));
                com.xiaomi.channel.commonutils.logger.b.m14a(sb3.toString());
            }
            if (this.f83a.getOpenCOSPush() && f.m65a(this.f82a, d.ASSEMBLE_PUSH_COS) && h.c(this.f82a)) {
                a(d.ASSEMBLE_PUSH_COS, s.a(this.f82a, d.ASSEMBLE_PUSH_COS));
            } else if (m59a(d.ASSEMBLE_PUSH_COS) && (a4 = a(d.ASSEMBLE_PUSH_COS)) != null) {
                m58a(d.ASSEMBLE_PUSH_COS);
                a4.unregister();
            }
            if (this.f83a.getOpenFTOSPush() && f.m65a(this.f82a, d.ASSEMBLE_PUSH_FTOS) && h.d(this.f82a)) {
                a(d.ASSEMBLE_PUSH_FTOS, s.a(this.f82a, d.ASSEMBLE_PUSH_FTOS));
            } else if (!m59a(d.ASSEMBLE_PUSH_FTOS) || (a5 = a(d.ASSEMBLE_PUSH_FTOS)) == null) {
            } else {
                m58a(d.ASSEMBLE_PUSH_FTOS);
                a5.unregister();
            }
        }
    }

    /* renamed from: com.xiaomi.mipush.sdk.e$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.ASSEMBLE_PUSH_HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.ASSEMBLE_PUSH_FCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.ASSEMBLE_PUSH_COS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[d.ASSEMBLE_PUSH_FTOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public boolean b(d dVar) {
        int i = AnonymousClass2.a[dVar.ordinal()];
        boolean z = false;
        if (i == 1) {
            PushConfiguration pushConfiguration = this.f83a;
            if (pushConfiguration != null) {
                return pushConfiguration.getOpenHmsPush();
            }
            return false;
        } else if (i == 2) {
            PushConfiguration pushConfiguration2 = this.f83a;
            if (pushConfiguration2 != null) {
                return pushConfiguration2.getOpenFCMPush();
            }
            return false;
        } else {
            if (i == 3) {
                PushConfiguration pushConfiguration3 = this.f83a;
                if (pushConfiguration3 != null) {
                    z = pushConfiguration3.getOpenCOSPush();
                }
            } else if (i != 4) {
                return false;
            }
            PushConfiguration pushConfiguration4 = this.f83a;
            return pushConfiguration4 != null ? pushConfiguration4.getOpenFTOSPush() : z;
        }
    }
}