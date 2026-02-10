package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.neutral.netsdk.HCNetSDK;
import com.xckj.base.Constant.ISMsgConstant;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.bc;
import com.xiaomi.push.bo;
import com.xiaomi.push.ct;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.ee;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.gs;
import com.xiaomi.push.gt;
import com.xiaomi.push.gu;
import com.xiaomi.push.gw;
import com.xiaomi.push.gx;
import com.xiaomi.push.hb;
import com.xiaomi.push.hc;
import com.xiaomi.push.hd;
import com.xiaomi.push.he;
import com.xiaomi.push.hf;
import com.xiaomi.push.hh;
import com.xiaomi.push.hj;
import com.xiaomi.push.hl;
import com.xiaomi.push.hn;
import com.xiaomi.push.hp;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.hv;
import com.xiaomi.push.service.ag;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.ai;
import com.xiaomi.push.service.an;
import com.xiaomi.push.service.au;
import com.xiaomi.push.service.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

public class t {
    private static t a;

    /* renamed from: a  reason: collision with other field name */
    private static Object f96a = new Object();

    /* renamed from: a  reason: collision with other field name */
    private static Queue<String> f97a;

    /* renamed from: a  reason: collision with other field name */
    private Context f98a;

    public static t a(Context context) {
        if (a == null) {
            a = new t(context);
        }
        return a;
    }

    private t(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f98a = applicationContext;
        if (applicationContext == null) {
            this.f98a = context;
        }
    }

    public PushMessageHandler.a a(Intent intent) {
        String action = intent.getAction();
        com.xiaomi.channel.commonutils.logger.b.m14a("receive an intent from server, action=" + action);
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
            if (byteArrayExtra == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an empty message, drop");
                du.a(this.f98a).a(this.f98a.getPackageName(), intent, "12");
                return null;
            }
            hc hcVar = new hc();
            try {
                hq.a(hcVar, byteArrayExtra);
                b m41a = b.m41a(this.f98a);
                gt m494a = hcVar.m494a();
                if (hcVar.a() == gg.SendMessage && m494a != null && !m41a.m52e() && !booleanExtra) {
                    m494a.a("mrt", stringExtra);
                    m494a.a("mat", Long.toString(System.currentTimeMillis()));
                    if (!m73a(hcVar)) {
                        b(hcVar);
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.b("this is a mina's message, ack later");
                        m494a.a(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS, String.valueOf(m494a.m458a()));
                        m494a.a(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS, String.valueOf((int) hq.a(this.f98a, hcVar)));
                    }
                }
                if (hcVar.a() == gg.SendMessage && !hcVar.m502b()) {
                    if (x.m724a(hcVar)) {
                        Object[] objArr = new Object[2];
                        objArr[0] = hcVar.b();
                        objArr[1] = m494a != null ? m494a.m460a() : "";
                        com.xiaomi.channel.commonutils.logger.b.m14a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", objArr));
                        du.a(this.f98a).a(this.f98a.getPackageName(), intent, String.format("13: %1$s", hcVar.b()));
                    } else {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = hcVar.b();
                        objArr2[1] = m494a != null ? m494a.m460a() : "";
                        com.xiaomi.channel.commonutils.logger.b.m14a(String.format("drop an un-encrypted messages. %1$s, %2$s", objArr2));
                        du.a(this.f98a).a(this.f98a.getPackageName(), intent, String.format("14: %1$s", hcVar.b()));
                    }
                    j.a(this.f98a, hcVar, intent, booleanExtra);
                    return null;
                }
                if (hcVar.a() == gg.SendMessage && hcVar.m502b() && x.m724a(hcVar) && (!booleanExtra || m494a == null || m494a.m461a() == null || !m494a.m461a().containsKey("notify_effect"))) {
                    Object[] objArr3 = new Object[2];
                    objArr3[0] = hcVar.b();
                    objArr3[1] = m494a != null ? m494a.m460a() : "";
                    com.xiaomi.channel.commonutils.logger.b.m14a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", objArr3));
                    du.a(this.f98a).a(this.f98a.getPackageName(), intent, String.format("25: %1$s", hcVar.b()));
                    j.b(this.f98a, hcVar, intent, booleanExtra);
                    return null;
                }
                if (!m41a.m50c() && hcVar.f681a != gg.Registration) {
                    if (x.m724a(hcVar)) {
                        return a(hcVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                    j.f(this.f98a, hcVar, intent, booleanExtra);
                    boolean m51d = m41a.m51d();
                    com.xiaomi.channel.commonutils.logger.b.d("receive message without registration. need re-register!registered?" + m51d);
                    du.a(this.f98a).a(this.f98a.getPackageName(), intent, "15");
                    if (m51d) {
                        a();
                    }
                } else if (m41a.m50c() && m41a.m53f()) {
                    if (hcVar.f681a == gg.UnRegistration) {
                        if (hcVar.m502b()) {
                            m41a.m43a();
                            MiPushClient.clearExtras(this.f98a);
                            PushMessageHandler.a();
                        } else {
                            com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt unregistration message");
                        }
                    } else {
                        j.f(this.f98a, hcVar, intent, booleanExtra);
                        MiPushClient.unregisterPush(this.f98a);
                    }
                } else {
                    return a(hcVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                }
            } catch (hv e) {
                du.a(this.f98a).a(this.f98a.getPackageName(), intent, "16");
                com.xiaomi.channel.commonutils.logger.b.a(e);
            } catch (Exception e2) {
                du.a(this.f98a).a(this.f98a.getPackageName(), intent, "17");
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        } else if ("com.xiaomi.mipush.ERROR".equals(action)) {
            MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
            hc hcVar2 = new hc();
            try {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra2 != null) {
                    hq.a(hcVar2, byteArrayExtra2);
                }
            } catch (hv unused) {
            }
            miPushCommandMessage.setCommand(String.valueOf(hcVar2.a()));
            miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
            miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
            com.xiaomi.channel.commonutils.logger.b.d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
            return miPushCommandMessage;
        } else if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
            byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra3 == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an empty message, drop");
                return null;
            }
            hc hcVar3 = new hc();
            try {
                hq.a(hcVar3, byteArrayExtra3);
                b m41a2 = b.m41a(this.f98a);
                if (x.m724a(hcVar3)) {
                    com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive ignore reg message, ignore!");
                } else if (!m41a2.m50c()) {
                    com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive message without registration. need unregister or re-register!");
                } else if (m41a2.m50c() && m41a2.m53f()) {
                    com.xiaomi.channel.commonutils.logger.b.d("message arrived: app info is invalidated");
                } else {
                    return a(hcVar3, byteArrayExtra3);
                }
            } catch (Exception e3) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to deal with arrived message. " + e3);
            }
        }
        return null;
    }

    private PushMessageHandler.a a(hc hcVar, byte[] bArr) {
        String str = null;
        try {
            hr a2 = r.a(this.f98a, hcVar);
            if (a2 == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-recognized message. " + hcVar.f681a);
                return null;
            }
            gg a3 = hcVar.a();
            com.xiaomi.channel.commonutils.logger.b.m14a("message arrived: processing an arrived message, action=" + a3);
            if (AnonymousClass1.a[a3.ordinal()] != 1) {
                return null;
            }
            if (!hcVar.m502b()) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-encrypt message(SendMessage).");
                return null;
            }
            hj hjVar = (hj) a2;
            gs a4 = hjVar.a();
            if (a4 == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive an empty message without push content, drop it");
                return null;
            }
            if (hcVar.f682a != null && hcVar.f682a.m461a() != null) {
                str = hcVar.f682a.f596a.get("jobkey");
            }
            MiPushMessage generateMessage = PushMessageHelper.generateMessage(hjVar, hcVar.m494a(), false);
            generateMessage.setArrivedMessage(true);
            com.xiaomi.channel.commonutils.logger.b.m14a("message arrived: receive a message, msgid=" + a4.m452a() + ", jobkey=" + str);
            return generateMessage;
        } catch (l e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive a message but decrypt failed. report when click.");
            return null;
        } catch (hv e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive a message which action string is not valid. is the reg expired?");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.t$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gg.values().length];
            a = iArr;
            try {
                iArr[gg.SendMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gg.Registration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[gg.UnRegistration.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[gg.Subscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[gg.UnSubscription.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[gg.Command.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[gg.Notification.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private PushMessageHandler.a a(hc hcVar, boolean z, byte[] bArr, String str, int i, Intent intent) {
        boolean z2;
        boolean z3;
        gt gtVar;
        MiPushMessage miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        miPushMessage = null;
        ArrayList arrayList3 = null;
        miPushMessage = null;
        try {
            hr a2 = r.a(this.f98a, hcVar);
            if (a2 == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized message. " + hcVar.f681a);
                du.a(this.f98a).b(this.f98a.getPackageName(), dt.m323a(i), str, "18");
                j.c(this.f98a, hcVar, intent, z);
                return null;
            }
            gg a3 = hcVar.a();
            com.xiaomi.channel.commonutils.logger.b.m16a("processing a message, action=", a3, ", hasNotified=", Boolean.valueOf(z));
            switch (AnonymousClass1.a[a3.ordinal()]) {
                case 1:
                    if (!hcVar.m502b()) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    } else if (b.m41a(this.f98a).m52e() && !z) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("receive a message in pause state. drop it");
                        du.a(this.f98a).a(this.f98a.getPackageName(), dt.m323a(i), str, "12");
                        return null;
                    } else {
                        hj hjVar = (hj) a2;
                        gs a4 = hjVar.a();
                        if (a4 == null) {
                            com.xiaomi.channel.commonutils.logger.b.d("receive an empty message without push content, drop it");
                            du.a(this.f98a).b(this.f98a.getPackageName(), dt.m323a(i), str, "22");
                            j.d(this.f98a, hcVar, intent, z);
                            return null;
                        }
                        int intExtra = intent.getIntExtra("notification_click_button", 0);
                        if (z) {
                            if (x.m724a(hcVar)) {
                                MiPushClient.reportIgnoreRegMessageClicked(this.f98a, a4.m452a(), hcVar.m494a(), hcVar.f688b, a4.b());
                            } else {
                                if (hcVar.m494a() != null) {
                                    gtVar = new gt(hcVar.m494a());
                                } else {
                                    gtVar = new gt();
                                }
                                if (gtVar.m461a() == null) {
                                    gtVar.a(new HashMap());
                                }
                                gtVar.m461a().put("notification_click_button", String.valueOf(intExtra));
                                MiPushClient.reportMessageClicked(this.f98a, a4.m452a(), gtVar, a4.b());
                            }
                        }
                        if (!z) {
                            if (!TextUtils.isEmpty(hjVar.d()) && MiPushClient.aliasSetTime(this.f98a, hjVar.d()) < 0) {
                                MiPushClient.addAlias(this.f98a, hjVar.d());
                            } else if (!TextUtils.isEmpty(hjVar.c()) && MiPushClient.topicSubscribedTime(this.f98a, hjVar.c()) < 0) {
                                MiPushClient.addTopic(this.f98a, hjVar.c());
                            }
                        }
                        String str2 = (hcVar.f682a == null || hcVar.f682a.m461a() == null) ? null : hcVar.f682a.f596a.get("jobkey");
                        String str3 = str2;
                        if (TextUtils.isEmpty(str2)) {
                            str2 = a4.m452a();
                        }
                        if (!z && m72a(this.f98a, str2)) {
                            com.xiaomi.channel.commonutils.logger.b.m14a("drop a duplicate message, key=" + str2);
                            du a5 = du.a(this.f98a);
                            String packageName = this.f98a.getPackageName();
                            String m323a = dt.m323a(i);
                            a5.c(packageName, m323a, str, "2:" + str2);
                        } else {
                            MiPushMessage generateMessage = PushMessageHelper.generateMessage(hjVar, hcVar.m494a(), z);
                            if (generateMessage.getPassThrough() == 0 && !z && x.m725a(generateMessage.getExtra())) {
                                x.m720a(this.f98a, hcVar, bArr);
                                return null;
                            }
                            String a6 = x.a(generateMessage.getExtra(), intExtra);
                            com.xiaomi.channel.commonutils.logger.b.m16a("receive a message, msgid=", a4.m452a(), ", jobkey=", str2, ", btn=", Integer.valueOf(intExtra), ", typeId=", a6, ", hasNotified=", Boolean.valueOf(z));
                            if (z && generateMessage.getExtra() != null && !TextUtils.isEmpty(a6)) {
                                Map<String, String> extra = generateMessage.getExtra();
                                if (intExtra != 0 && hcVar.m494a() != null) {
                                    u.a(this.f98a).a(hcVar.m494a().c(), intExtra);
                                }
                                if (x.m724a(hcVar)) {
                                    Intent a7 = a(this.f98a, hcVar.f688b, extra, intExtra);
                                    if (a7 == null) {
                                        j.e(this.f98a, hcVar, intent, true);
                                        com.xiaomi.channel.commonutils.logger.b.m14a("Getting Intent fail from ignore reg message. ");
                                        du.a(this.f98a).b(this.f98a.getPackageName(), dt.m323a(i), str, "23");
                                        return null;
                                    }
                                    a7.putExtra("eventMessageType", i);
                                    a7.putExtra("messageId", str);
                                    a7.putExtra("jobkey", str3);
                                    Bundle extras = a7.getExtras();
                                    if (a(extras, "pushTargetComponent")) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        a7.putExtra("pushTargetComponent", true);
                                    }
                                    if (!a(extras, "mipush_notified")) {
                                        a7.putExtra("mipush_notified", z3);
                                    }
                                    String c = a4.c();
                                    if (!TextUtils.isEmpty(c)) {
                                        a7.putExtra("payload", c);
                                    }
                                    long currentTimeMillis = System.currentTimeMillis();
                                    this.f98a.startActivity(a7);
                                    j.a(this.f98a, hcVar, intent, currentTimeMillis);
                                    du.a(this.f98a).a(this.f98a.getPackageName(), dt.m323a(i), str, 3006, a6);
                                    com.xiaomi.channel.commonutils.logger.b.m15a("PushMessageProcessor", "start business activity succ");
                                } else {
                                    Context context = this.f98a;
                                    Intent a8 = a(context, context.getPackageName(), extra, intExtra);
                                    if (a8 != null) {
                                        if (!a6.equals(an.c)) {
                                            a8.putExtra(PushMessageHelper.KEY_MESSAGE, generateMessage);
                                            a8.putExtra("eventMessageType", i);
                                            a8.putExtra("messageId", str);
                                            a8.putExtra("jobkey", str3);
                                            Bundle extras2 = a8.getExtras();
                                            if (a(extras2, "pushTargetComponent")) {
                                                z2 = true;
                                            } else {
                                                z2 = true;
                                                a8.putExtra("pushTargetComponent", true);
                                            }
                                            if (!a(extras2, "mipush_notified")) {
                                                a8.putExtra("mipush_notified", z2);
                                            }
                                        }
                                        long currentTimeMillis2 = System.currentTimeMillis();
                                        this.f98a.startActivity(a8);
                                        j.a(this.f98a, hcVar, intent, currentTimeMillis2);
                                        com.xiaomi.channel.commonutils.logger.b.m15a("PushMessageProcessor", "start activity succ");
                                        du.a(this.f98a).a(this.f98a.getPackageName(), dt.m323a(i), str, HCNetSDK.NET_DVR_GET_USERCFG_V30, a6);
                                        if (a6.equals(an.c)) {
                                            du.a(this.f98a).a(this.f98a.getPackageName(), dt.m323a(i), str, "13");
                                        }
                                    } else {
                                        j.e(this.f98a, hcVar, intent, true);
                                        com.xiaomi.channel.commonutils.logger.b.d("PushMessageProcessor", "missing target intent for message: " + a4.m452a() + ", typeId=" + a6);
                                    }
                                }
                                com.xiaomi.channel.commonutils.logger.b.m15a("PushMessageProcessor", "pre-def msg process done.");
                                return null;
                            }
                            miPushMessage = generateMessage;
                        }
                        if (hcVar.m494a() == null && !z) {
                            a(hjVar, hcVar);
                            break;
                        }
                    }
                    break;
                case 2:
                    hh hhVar = (hh) a2;
                    String str4 = b.m41a(this.f98a).f74a;
                    if (TextUtils.isEmpty(str4) || !TextUtils.equals(str4, hhVar.m524a())) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("bad Registration result:");
                        du.a(this.f98a).b(this.f98a.getPackageName(), dt.m323a(i), str, "21");
                        return null;
                    }
                    long m82a = u.a(this.f98a).m82a();
                    if (m82a > 0 && SystemClock.elapsedRealtime() - m82a > 900000) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("The received registration result has expired.");
                        du.a(this.f98a).b(this.f98a.getPackageName(), dt.m323a(i), str, "26");
                        return null;
                    }
                    b.m41a(this.f98a).f74a = null;
                    if (hhVar.f744a == 0) {
                        b.m41a(this.f98a).b(hhVar.f756e, hhVar.f757f, hhVar.f763l);
                        FCMPushHelper.persistIfXmsfSupDecrypt(this.f98a);
                        du.a(this.f98a).a(this.f98a.getPackageName(), dt.m323a(i), str, 6006, "1");
                    } else {
                        du.a(this.f98a).a(this.f98a.getPackageName(), dt.m323a(i), str, 6006, ISMsgConstant.CHAT_TYPE_CHARGE_NO);
                    }
                    if (!TextUtils.isEmpty(hhVar.f756e)) {
                        arrayList3 = new ArrayList();
                        arrayList3.add(hhVar.f756e);
                    }
                    MiPushCommandMessage generateCommandMessage = PushMessageHelper.generateCommandMessage(ee.COMMAND_REGISTER.f388a, arrayList3, hhVar.f744a, hhVar.f755d, null, hhVar.m525a());
                    u.a(this.f98a).m91d();
                    return generateCommandMessage;
                case 3:
                    if (!hcVar.m502b()) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(UnRegistration).");
                        return null;
                    }
                    if (((hn) a2).f822a == 0) {
                        b.m41a(this.f98a).m43a();
                        MiPushClient.clearExtras(this.f98a);
                    }
                    PushMessageHandler.a();
                    break;
                case 4:
                    hl hlVar = (hl) a2;
                    if (hlVar.f797a == 0) {
                        MiPushClient.addTopic(this.f98a, hlVar.b());
                    }
                    if (!TextUtils.isEmpty(hlVar.b())) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(hlVar.b());
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + ee.COMMAND_SUBSCRIBE_TOPIC + ", " + hlVar.a());
                    return PushMessageHelper.generateCommandMessage(ee.COMMAND_SUBSCRIBE_TOPIC.f388a, arrayList2, hlVar.f797a, hlVar.f803d, hlVar.c(), null);
                case 5:
                    hp hpVar = (hp) a2;
                    if (hpVar.f842a == 0) {
                        MiPushClient.removeTopic(this.f98a, hpVar.b());
                    }
                    if (!TextUtils.isEmpty(hpVar.b())) {
                        arrayList = new ArrayList();
                        arrayList.add(hpVar.b());
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + ee.COMMAND_UNSUBSCRIBE_TOPIC + ", " + hpVar.a());
                    return PushMessageHelper.generateCommandMessage(ee.COMMAND_UNSUBSCRIBE_TOPIC.f388a, arrayList, hpVar.f842a, hpVar.f848d, hpVar.c(), null);
                case 6:
                    ct.a(this.f98a.getPackageName(), this.f98a, a2, gg.Command, bArr.length);
                    hb hbVar = (hb) a2;
                    String b = hbVar.b();
                    List<String> m488a = hbVar.m488a();
                    if (hbVar.f669a == 0) {
                        if (TextUtils.equals(b, ee.COMMAND_SET_ACCEPT_TIME.f388a) && m488a != null && m488a.size() > 1) {
                            MiPushClient.addAcceptTime(this.f98a, m488a.get(0), m488a.get(1));
                            if ("00:00".equals(m488a.get(0)) && "00:00".equals(m488a.get(1))) {
                                b.m41a(this.f98a).a(true);
                            } else {
                                b.m41a(this.f98a).a(false);
                            }
                            m488a = a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), m488a);
                        } else if (TextUtils.equals(b, ee.COMMAND_SET_ALIAS.f388a) && m488a != null && m488a.size() > 0) {
                            MiPushClient.addAlias(this.f98a, m488a.get(0));
                        } else if (TextUtils.equals(b, ee.COMMAND_UNSET_ALIAS.f388a) && m488a != null && m488a.size() > 0) {
                            MiPushClient.removeAlias(this.f98a, m488a.get(0));
                        } else if (TextUtils.equals(b, ee.COMMAND_SET_ACCOUNT.f388a) && m488a != null && m488a.size() > 0) {
                            MiPushClient.addAccount(this.f98a, m488a.get(0));
                        } else if (TextUtils.equals(b, ee.COMMAND_UNSET_ACCOUNT.f388a) && m488a != null && m488a.size() > 0) {
                            MiPushClient.removeAccount(this.f98a, m488a.get(0));
                        } else if (TextUtils.equals(b, ee.COMMAND_CHK_VDEVID.f388a)) {
                            return null;
                        }
                    }
                    List<String> list = m488a;
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + b + ", " + hbVar.a());
                    return PushMessageHelper.generateCommandMessage(b, list, hbVar.f669a, hbVar.f677d, hbVar.c(), null);
                case 7:
                    ct.a(this.f98a.getPackageName(), this.f98a, a2, gg.Notification, bArr.length);
                    if (a2 instanceof gx) {
                        gx gxVar = (gx) a2;
                        String a9 = gxVar.a();
                        com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + gxVar.b() + ", code:" + gxVar.f639a + ", " + a9);
                        if (gq.DisablePushMessage.f561a.equalsIgnoreCase(gxVar.f646d)) {
                            if (gxVar.f639a == 0) {
                                synchronized (p.class) {
                                    if (p.a(this.f98a).m71a(a9)) {
                                        p.a(this.f98a).c(a9);
                                        if ("syncing".equals(p.a(this.f98a).a(v.DISABLE_PUSH))) {
                                            p.a(this.f98a).a(v.DISABLE_PUSH, "synced");
                                            MiPushClient.clearNotification(this.f98a);
                                            MiPushClient.clearLocalNotificationType(this.f98a);
                                            PushMessageHandler.a();
                                            u.a(this.f98a).m88b();
                                        }
                                    }
                                }
                                break;
                            } else if ("syncing".equals(p.a(this.f98a).a(v.DISABLE_PUSH))) {
                                synchronized (p.class) {
                                    if (p.a(this.f98a).m71a(a9)) {
                                        if (p.a(this.f98a).a(a9) < 10) {
                                            p.a(this.f98a).b(a9);
                                            u.a(this.f98a).a(true, a9);
                                        } else {
                                            p.a(this.f98a).c(a9);
                                        }
                                    }
                                }
                                break;
                            } else {
                                p.a(this.f98a).c(a9);
                                break;
                            }
                        } else if (gq.EnablePushMessage.f561a.equalsIgnoreCase(gxVar.f646d)) {
                            if (gxVar.f639a == 0) {
                                synchronized (p.class) {
                                    if (p.a(this.f98a).m71a(a9)) {
                                        p.a(this.f98a).c(a9);
                                        if ("syncing".equals(p.a(this.f98a).a(v.ENABLE_PUSH))) {
                                            p.a(this.f98a).a(v.ENABLE_PUSH, "synced");
                                        }
                                    }
                                }
                                break;
                            } else if ("syncing".equals(p.a(this.f98a).a(v.ENABLE_PUSH))) {
                                synchronized (p.class) {
                                    if (p.a(this.f98a).m71a(a9)) {
                                        if (p.a(this.f98a).a(a9) < 10) {
                                            p.a(this.f98a).b(a9);
                                            u.a(this.f98a).a(false, a9);
                                        } else {
                                            p.a(this.f98a).c(a9);
                                        }
                                    }
                                }
                                break;
                            } else {
                                p.a(this.f98a).c(a9);
                                break;
                            }
                        } else if (gq.ThirdPartyRegUpdate.f561a.equalsIgnoreCase(gxVar.f646d)) {
                            b(gxVar);
                            break;
                        } else if (gq.UploadTinyData.f561a.equalsIgnoreCase(gxVar.f646d)) {
                            a(gxVar);
                            break;
                        }
                    } else if (a2 instanceof hf) {
                        hf hfVar = (hf) a2;
                        if ("registration id expired".equalsIgnoreCase(hfVar.f705d)) {
                            List<String> allAlias = MiPushClient.getAllAlias(this.f98a);
                            List<String> allTopic = MiPushClient.getAllTopic(this.f98a);
                            List<String> allUserAccount = MiPushClient.getAllUserAccount(this.f98a);
                            String acceptTime = MiPushClient.getAcceptTime(this.f98a);
                            com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + hfVar.f705d + ", " + hfVar.m509a());
                            MiPushClient.reInitialize(this.f98a, gu.RegIdExpired);
                            for (String str5 : allAlias) {
                                MiPushClient.removeAlias(this.f98a, str5);
                                MiPushClient.setAlias(this.f98a, str5, null);
                            }
                            for (String str6 : allTopic) {
                                MiPushClient.removeTopic(this.f98a, str6);
                                MiPushClient.subscribe(this.f98a, str6, null);
                            }
                            for (String str7 : allUserAccount) {
                                MiPushClient.removeAccount(this.f98a, str7);
                                MiPushClient.setUserAccount(this.f98a, str7, null);
                            }
                            String[] split = acceptTime.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            if (split.length == 2) {
                                MiPushClient.removeAcceptTime(this.f98a);
                                MiPushClient.addAcceptTime(this.f98a, split[0], split[1]);
                                break;
                            }
                        } else if (gq.ClientInfoUpdateOk.f561a.equalsIgnoreCase(hfVar.f705d)) {
                            if (hfVar.m510a() != null && hfVar.m510a().containsKey(Constants.EXTRA_KEY_APP_VERSION)) {
                                b.m41a(this.f98a).m44a(hfVar.m510a().get(Constants.EXTRA_KEY_APP_VERSION));
                                break;
                            }
                        } else {
                            try {
                                if (gq.NormalClientConfigUpdate.f561a.equalsIgnoreCase(hfVar.f705d)) {
                                    he heVar = new he();
                                    hq.a(heVar, hfVar.m515a());
                                    ai.a(ah.a(this.f98a), heVar);
                                } else if (gq.CustomClientConfigUpdate.f561a.equalsIgnoreCase(hfVar.f705d)) {
                                    hd hdVar = new hd();
                                    hq.a(hdVar, hfVar.m515a());
                                    ai.a(ah.a(this.f98a), hdVar);
                                } else if (gq.SyncInfoResult.f561a.equalsIgnoreCase(hfVar.f705d)) {
                                    w.a(this.f98a, hfVar);
                                    break;
                                } else if (gq.ForceSync.f561a.equalsIgnoreCase(hfVar.f705d)) {
                                    com.xiaomi.channel.commonutils.logger.b.m14a("receive force sync notification");
                                    w.a(this.f98a, false);
                                    break;
                                } else if (gq.CancelPushMessage.f561a.equals(hfVar.f705d)) {
                                    com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + hfVar.f705d + ", " + hfVar.m509a());
                                    if (hfVar.m510a() != null) {
                                        int i2 = -2;
                                        if (hfVar.m510a().containsKey(an.R)) {
                                            String str8 = hfVar.m510a().get(an.R);
                                            if (!TextUtils.isEmpty(str8)) {
                                                try {
                                                    i2 = Integer.parseInt(str8);
                                                } catch (NumberFormatException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
                                        if (i2 >= -1) {
                                            MiPushClient.clearNotification(this.f98a, i2);
                                        } else {
                                            MiPushClient.clearNotification(this.f98a, hfVar.m510a().containsKey(an.P) ? hfVar.m510a().get(an.P) : "", hfVar.m510a().containsKey(an.Q) ? hfVar.m510a().get(an.Q) : "");
                                        }
                                    }
                                    a(hfVar);
                                    break;
                                } else if (gq.HybridRegisterResult.f561a.equals(hfVar.f705d)) {
                                    try {
                                        hh hhVar2 = new hh();
                                        hq.a(hhVar2, hfVar.m515a());
                                        MiPushClient4Hybrid.onReceiveRegisterResult(this.f98a, hhVar2);
                                        break;
                                    } catch (hv e2) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                                        break;
                                    }
                                } else if (gq.HybridUnregisterResult.f561a.equals(hfVar.f705d)) {
                                    try {
                                        hn hnVar = new hn();
                                        hq.a(hnVar, hfVar.m515a());
                                        MiPushClient4Hybrid.onReceiveUnregisterResult(this.f98a, hnVar);
                                        break;
                                    } catch (hv e3) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e3);
                                        break;
                                    }
                                } else if (!gq.PushLogUpload.f561a.equals(hfVar.f705d)) {
                                    if (gq.DetectAppAlive.f561a.equals(hfVar.f705d)) {
                                        com.xiaomi.channel.commonutils.logger.b.b("receive detect msg");
                                        b(hfVar);
                                        break;
                                    } else if (com.xiaomi.push.service.g.a(hfVar)) {
                                        com.xiaomi.channel.commonutils.logger.b.b("receive notification handle by cpra");
                                        break;
                                    }
                                }
                                break;
                            } catch (hv unused) {
                                break;
                            }
                        }
                    }
                    break;
            }
            return miPushMessage;
        } catch (l e4) {
            com.xiaomi.channel.commonutils.logger.b.a(e4);
            a(hcVar);
            du.a(this.f98a).b(this.f98a.getPackageName(), dt.m323a(i), str, "19");
            j.c(this.f98a, hcVar, intent, z);
            return null;
        } catch (hv e5) {
            com.xiaomi.channel.commonutils.logger.b.a(e5);
            com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. is the reg expired?");
            du.a(this.f98a).b(this.f98a.getPackageName(), dt.m323a(i), str, "20");
            j.c(this.f98a, hcVar, intent, z);
            return null;
        }
    }

    private boolean a(Bundle bundle, String str) {
        if (bundle == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return bundle.containsKey(str);
    }

    private void a(String str, long j, d dVar) {
        v m67a = g.m67a(dVar);
        if (m67a == null) {
            return;
        }
        if (j == 0) {
            synchronized (p.class) {
                if (p.a(this.f98a).m71a(str)) {
                    p.a(this.f98a).c(str);
                    if ("syncing".equals(p.a(this.f98a).a(m67a))) {
                        p.a(this.f98a).a(m67a, "synced");
                    }
                }
            }
        } else if ("syncing".equals(p.a(this.f98a).a(m67a))) {
            synchronized (p.class) {
                if (p.a(this.f98a).m71a(str)) {
                    if (p.a(this.f98a).a(str) < 10) {
                        p.a(this.f98a).b(str);
                        u.a(this.f98a).a(str, m67a, dVar, "retry");
                    } else {
                        p.a(this.f98a).c(str);
                    }
                }
            }
        } else {
            p.a(this.f98a).c(str);
        }
    }

    private void a(gx gxVar) {
        String a2 = gxVar.a();
        com.xiaomi.channel.commonutils.logger.b.b("receive ack " + a2);
        Map<String, String> m475a = gxVar.m475a();
        if (m475a != null) {
            String str = m475a.get("real_source");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.b("receive ack : messageId = " + a2 + "  realSource = " + str);
            bo.a(this.f98a).a(a2, str, Boolean.valueOf(gxVar.f639a == 0));
        }
    }

    private void b(gx gxVar) {
        com.xiaomi.channel.commonutils.logger.b.c("ASSEMBLE_PUSH : " + gxVar.toString());
        String a2 = gxVar.a();
        Map<String, String> m475a = gxVar.m475a();
        if (m475a != null) {
            String str = m475a.get(Constants.ASSEMBLE_PUSH_REG_INFO);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("brand:" + q.FCM.name())) {
                com.xiaomi.channel.commonutils.logger.b.m14a("ASSEMBLE_PUSH : receive fcm token sync ack");
                f.b(this.f98a, d.ASSEMBLE_PUSH_FCM, str);
                a(a2, gxVar.f639a, d.ASSEMBLE_PUSH_FCM);
                return;
            }
            if (!str.contains("brand:" + q.HUAWEI.name())) {
                if (!str.contains("channel:" + q.HUAWEI.name())) {
                    if (!str.contains("brand:" + q.OPPO.name())) {
                        if (!str.contains("channel:" + q.OPPO.name())) {
                            if (!str.contains("brand:" + q.VIVO.name())) {
                                if (!str.contains("channel:" + q.VIVO.name())) {
                                    return;
                                }
                            }
                            com.xiaomi.channel.commonutils.logger.b.m14a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                            f.b(this.f98a, d.ASSEMBLE_PUSH_FTOS, str);
                            a(a2, gxVar.f639a, d.ASSEMBLE_PUSH_FTOS);
                            return;
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.m14a("ASSEMBLE_PUSH : receive COS token sync ack");
                    f.b(this.f98a, d.ASSEMBLE_PUSH_COS, str);
                    a(a2, gxVar.f639a, d.ASSEMBLE_PUSH_COS);
                    return;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("ASSEMBLE_PUSH : receive hw token sync ack");
            f.b(this.f98a, d.ASSEMBLE_PUSH_HUAWEI, str);
            a(a2, gxVar.f639a, d.ASSEMBLE_PUSH_HUAWEI);
        }
    }

    public List<String> a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long parseLong = ((((Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        long parseLong2 = ((((Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(parseLong / 60), Long.valueOf(parseLong % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(parseLong2 / 60), Long.valueOf(parseLong2 % 60)));
        return arrayList;
    }

    private void a() {
        SharedPreferences sharedPreferences = this.f98a.getSharedPreferences("mipush_extra", 0);
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - sharedPreferences.getLong(Constants.SP_KEY_LAST_REINITIALIZE, 0L)) > 1800000) {
            MiPushClient.reInitialize(this.f98a, gu.PackageUnregistered);
            sharedPreferences.edit().putLong(Constants.SP_KEY_LAST_REINITIALIZE, currentTimeMillis).commit();
        }
    }

    private void a(hc hcVar) {
        com.xiaomi.channel.commonutils.logger.b.m14a("receive a message but decrypt failed. report now.");
        hf hfVar = new hf(hcVar.m494a().f594a, false);
        hfVar.c(gq.DecryptMessageFail.f561a);
        hfVar.b(hcVar.m495a());
        hfVar.d(hcVar.f688b);
        hfVar.f700a = new HashMap();
        hfVar.f700a.put("regid", MiPushClient.getRegId(this.f98a));
        u.a(this.f98a).a((u) hfVar, gg.Notification, false, (gt) null);
    }

    private void b(hc hcVar) {
        gt m494a = hcVar.m494a();
        if (m494a != null) {
            m494a = au.a(m494a.m459a());
        }
        gw gwVar = new gw();
        gwVar.b(hcVar.m495a());
        gwVar.a(m494a.m460a());
        gwVar.a(m494a.m458a());
        if (!TextUtils.isEmpty(m494a.m465b())) {
            gwVar.c(m494a.m465b());
        }
        gwVar.a(hq.a(this.f98a, hcVar));
        u.a(this.f98a).a((u) gwVar, gg.AckMessage, false, m494a);
    }

    private void a(hj hjVar, hc hcVar) {
        gt m494a = hcVar.m494a();
        if (m494a != null) {
            m494a = au.a(m494a.m459a());
        }
        gw gwVar = new gw();
        gwVar.b(hjVar.b());
        gwVar.a(hjVar.m533a());
        gwVar.a(hjVar.a().a());
        if (!TextUtils.isEmpty(hjVar.c())) {
            gwVar.c(hjVar.c());
        }
        if (!TextUtils.isEmpty(hjVar.d())) {
            gwVar.d(hjVar.d());
        }
        gwVar.a(hq.a(this.f98a, hcVar));
        u.a(this.f98a).a((u) gwVar, gg.AckMessage, m494a);
    }

    private void a(hf hfVar) {
        gx gxVar = new gx();
        gxVar.c(gq.CancelPushMessageACK.f561a);
        gxVar.a(hfVar.m509a());
        gxVar.a(hfVar.a());
        gxVar.b(hfVar.b());
        gxVar.e(hfVar.d());
        gxVar.a(0L);
        gxVar.d("success clear push message.");
        u.a(this.f98a).a(gxVar, gg.Notification, false, true, null, false, this.f98a.getPackageName(), b.m41a(this.f98a).m42a(), false);
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m72a(Context context, String str) {
        synchronized (f96a) {
            b.m41a(context);
            SharedPreferences a2 = b.a(context);
            if (f97a == null) {
                String[] split = a2.getString("pref_msg_ids", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                f97a = new LinkedList();
                for (String str2 : split) {
                    f97a.add(str2);
                }
            }
            if (f97a.contains(str)) {
                return true;
            }
            f97a.add(str);
            if (f97a.size() > 25) {
                f97a.poll();
            }
            String a3 = bc.a(f97a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor edit = a2.edit();
            edit.putString("pref_msg_ids", a3);
            com.xiaomi.push.p.a(edit);
            return false;
        }
    }

    public static void a(Context context, String str) {
        synchronized (f96a) {
            f97a.remove(str);
            b.m41a(context);
            SharedPreferences a2 = b.a(context);
            String a3 = bc.a(f97a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor edit = a2.edit();
            edit.putString("pref_msg_ids", a3);
            com.xiaomi.push.p.a(edit);
        }
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        return x.a(context, str, map, i);
    }

    /* renamed from: a  reason: collision with other method in class */
    private boolean m73a(hc hcVar) {
        Map<String, String> m461a = hcVar.m494a() == null ? null : hcVar.m494a().m461a();
        if (m461a == null) {
            return false;
        }
        String str = m461a.get(Constants.EXTRA_KEY_PUSH_SERVER_ACTION);
        return TextUtils.equals(str, Constants.EXTRA_VALUE_HYBRID_MESSAGE) || TextUtils.equals(str, Constants.EXTRA_VALUE_PLATFORM_MESSAGE);
    }

    private void b(hf hfVar) {
        Map<String, String> m510a = hfVar.m510a();
        if (m510a == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("detect failed because null");
            return;
        }
        String str = (String) ag.a(m510a, "pkgList", (Object) null);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("detect failed because empty");
            return;
        }
        Map<String, String> m413a = com.xiaomi.push.g.m413a(this.f98a, str);
        if (m413a != null) {
            String str2 = m413a.get("alive");
            String str3 = m413a.get("notAlive");
            if (!TextUtils.isEmpty(str2)) {
                hf hfVar2 = new hf();
                hfVar2.a(hfVar.m509a());
                hfVar2.b(hfVar.b());
                hfVar2.d(hfVar.d());
                hfVar2.c(gq.DetectAppAliveResult.f561a);
                hfVar2.f700a = new HashMap();
                hfVar2.f700a.put("alive", str2);
                if (Boolean.parseBoolean((String) ag.a(m510a, "reportNotAliveApp", "false")) && !TextUtils.isEmpty(str3)) {
                    hfVar2.f700a.put("notAlive", str3);
                }
                u.a(this.f98a).a((u) hfVar2, gg.Notification, false, (gt) null);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.b("detect failed because no alive process");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("detect failed because get status illegal");
    }
}