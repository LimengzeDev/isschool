package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.az;
import com.xiaomi.push.gg;
import com.xiaomi.push.gv;
import com.xiaomi.push.gw;
import com.xiaomi.push.gx;
import com.xiaomi.push.hb;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hh;
import com.xiaomi.push.hi;
import com.xiaomi.push.hj;
import com.xiaomi.push.hl;
import com.xiaomi.push.hn;
import com.xiaomi.push.hp;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import java.nio.ByteBuffer;

public class r {
    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends hr<T, ?>> hc a(Context context, T t, gg ggVar) {
        return a(context, t, ggVar, !ggVar.equals(gg.Registration), context.getPackageName(), b.m41a(context).m42a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends hr<T, ?>> hc a(Context context, T t, gg ggVar, boolean z, String str, String str2) {
        return a(context, t, ggVar, z, str, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends hr<T, ?>> hc b(Context context, T t, gg ggVar, boolean z, String str, String str2) {
        return a(context, t, ggVar, z, str, str2, false);
    }

    protected static <T extends hr<T, ?>> hc a(Context context, T t, gg ggVar, boolean z, String str, String str2, boolean z2) {
        byte[] a = hq.a(t);
        if (a == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("invoke convertThriftObjectToBytes method, return null.");
            return null;
        }
        hc hcVar = new hc();
        if (z) {
            String d = b.m41a(context).d();
            if (TextUtils.isEmpty(d)) {
                com.xiaomi.channel.commonutils.logger.b.m14a("regSecret is empty, return null");
                return null;
            }
            try {
                a = com.xiaomi.push.h.b(az.m127a(d), a);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.d("encryption error. ");
            }
        }
        gv gvVar = new gv();
        gvVar.f609a = 5L;
        gvVar.f610a = "fakeid";
        hcVar.a(gvVar);
        hcVar.a(ByteBuffer.wrap(a));
        hcVar.a(ggVar);
        hcVar.b(z2);
        hcVar.b(str);
        hcVar.a(z);
        hcVar.a(str2);
        return hcVar;
    }

    public static hr a(Context context, hc hcVar) {
        byte[] m500a;
        if (hcVar.m502b()) {
            byte[] a = f.a(context, hcVar, d.ASSEMBLE_PUSH_FCM);
            if (a == null) {
                a = az.m127a(b.m41a(context).d());
            }
            try {
                m500a = com.xiaomi.push.h.a(a, hcVar.m500a());
            } catch (Exception e) {
                throw new l("the aes decrypt failed.", e);
            }
        } else {
            m500a = hcVar.m500a();
        }
        hr a2 = a(hcVar.a(), hcVar.f689b);
        if (a2 != null) {
            hq.a(a2, m500a);
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.r$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gg.values().length];
            a = iArr;
            try {
                iArr[gg.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gg.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[gg.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[gg.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[gg.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[gg.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[gg.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[gg.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[gg.Notification.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[gg.Command.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private static hr a(gg ggVar, boolean z) {
        switch (AnonymousClass1.a[ggVar.ordinal()]) {
            case 1:
                return new hh();
            case 2:
                return new hn();
            case 3:
                return new hl();
            case 4:
                return new hp();
            case 5:
                return new hj();
            case 6:
                return new gw();
            case 7:
                return new hb();
            case 8:
                return new hi();
            case 9:
                if (z) {
                    return new hf();
                }
                gx gxVar = new gx();
                gxVar.a(true);
                return gxVar;
            case 10:
                return new hb();
            default:
                return null;
        }
    }
}