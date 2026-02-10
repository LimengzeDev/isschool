package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.neutral.netsdk.HCNetSDK;
import com.neutral.netsdk.SDKError;
import com.xckj.base.Constant.ISMsgConstant;
import com.xiaomi.push.ct;
import com.xiaomi.push.du;
import com.xiaomi.push.es;
import com.xiaomi.push.fj;
import com.xiaomi.push.fm;
import com.xiaomi.push.fo;
import com.xiaomi.push.fp;
import com.xiaomi.push.ga;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.gw;
import com.xiaomi.push.gx;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hh;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.hv;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.x;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class u {
    public void a(Context context, am.b bVar, boolean z, int i, String str) {
        p m708a;
        if (z || (m708a = q.m708a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        q.a(context, m708a.f, m708a.d, m708a.e);
    }

    public void a(XMPushService xMPushService, fp fpVar, am.b bVar) {
        if (fpVar instanceof fo) {
            fo foVar = (fo) fpVar;
            fm a = foVar.a(NotifyType.SOUND);
            if (a != null) {
                try {
                    a(xMPushService, ar.a(ar.a(bVar.h, foVar.j()), a.c()), ga.a(fpVar.mo397a()));
                    return;
                } catch (IllegalArgumentException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    return;
                }
            }
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("not a mipush message");
    }

    public void a(XMPushService xMPushService, es esVar, am.b bVar) {
        try {
            byte[] m361a = esVar.m361a(bVar.h);
            HashMap hashMap = null;
            if (e.b(esVar)) {
                hashMap = new HashMap();
                hashMap.put("t_im", String.valueOf(esVar.m362b()));
                hashMap.put("t_rt", String.valueOf(esVar.m355a()));
            }
            a(xMPushService, m361a, esVar.c(), hashMap);
        } catch (IllegalArgumentException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private static void a(XMPushService xMPushService, byte[] bArr, long j) {
        a(xMPushService, bArr, j, (Map<String, String>) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(XMPushService xMPushService, byte[] bArr, long j, Map<String, String> map) {
        byte[] bArr2;
        String a;
        String str;
        Map<String, String> m461a;
        Map<String, String> m461a2;
        byte[] a2;
        hc a3 = a(bArr);
        if (a3 == null) {
            return;
        }
        if (TextUtils.isEmpty(a3.f688b)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("receive a mipush message without package name");
            return;
        }
        gt m494a = a3.m494a();
        if (m494a != null && map != null && !map.isEmpty() && (m461a2 = m494a.m461a()) != null && !m461a2.isEmpty()) {
            boolean z = false;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (m461a2.containsKey(entry.getKey())) {
                    m461a2.put(entry.getKey(), entry.getValue());
                    z = true;
                }
            }
            if (z && (a2 = hq.a(a3)) != null && a2.length > 0) {
                bArr2 = a2;
                Long valueOf = Long.valueOf(System.currentTimeMillis());
                Intent a4 = a(bArr2, valueOf.longValue());
                a = x.a(a3);
                ga.a(xMPushService, a, j, true, true, System.currentTimeMillis());
                if (m494a != null && m494a.m460a() != null) {
                    com.xiaomi.channel.commonutils.logger.b.e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", a3.m495a(), aj.a(m494a.m460a()), a3.a()));
                }
                if (m494a != null) {
                    m494a.a("mrt", Long.toString(valueOf.longValue()));
                }
                String str2 = "";
                if (gg.SendMessage != a3.a() && r.a(xMPushService).m712a(a3.f688b) && !x.m724a(a3)) {
                    if (m494a != null) {
                        str2 = m494a.m460a();
                        if (x.e(a3)) {
                            du.a(xMPushService.getApplicationContext()).a(a3.b(), x.b(a3), str2, "1");
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.m14a("Drop a message for unregistered, msgid=" + str2);
                    a(xMPushService, a3, a3.f688b);
                    return;
                } else if (gg.SendMessage != a3.a() && r.a(xMPushService).m714c(a3.f688b) && !x.m724a(a3)) {
                    if (m494a != null) {
                        str2 = m494a.m460a();
                        if (x.e(a3)) {
                            du.a(xMPushService.getApplicationContext()).a(a3.b(), x.b(a3), str2, ISMsgConstant.CHAT_TYPE_CHARGE_NO);
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.m14a("Drop a message for push closed, msgid=" + str2);
                    a(xMPushService, a3, a3.f688b);
                    return;
                } else if (gg.SendMessage != a3.a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), a3.f688b)) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + a3.f688b);
                    a(xMPushService, a3, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + a3.f688b);
                    if (m494a == null || !x.e(a3)) {
                        return;
                    }
                    du.a(xMPushService.getApplicationContext()).a(a3.b(), x.b(a3), m494a.m460a(), ISMsgConstant.CHAT_TYPE_CHARGE_YES);
                    return;
                } else {
                    if (gg.SendMessage == a3.a() || com.xiaomi.push.i.a() != 999) {
                        str = a;
                    } else {
                        str = a;
                        if (com.xiaomi.push.i.m583a((Context) xMPushService, str)) {
                            com.xiaomi.channel.commonutils.logger.b.m14a("Receive the uninstalled dual app message");
                            try {
                                w.a(xMPushService, w.a(str, a3.m495a()));
                                com.xiaomi.channel.commonutils.logger.b.m14a("uninstall " + str + " msg sent");
                            } catch (fj e) {
                                com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e.getMessage());
                                xMPushService.a(10, e);
                            }
                            x.m721a((Context) xMPushService, str);
                            return;
                        }
                    }
                    if (m494a == null && (m461a = m494a.m461a()) != null && m461a.containsKey("hide") && "true".equalsIgnoreCase(m461a.get("hide"))) {
                        b(xMPushService, a3);
                        return;
                    }
                    a(xMPushService, str, bArr2, a4);
                }
            }
        }
        bArr2 = bArr;
        Long valueOf2 = Long.valueOf(System.currentTimeMillis());
        Intent a42 = a(bArr2, valueOf2.longValue());
        a = x.a(a3);
        ga.a(xMPushService, a, j, true, true, System.currentTimeMillis());
        if (m494a != null) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", a3.m495a(), aj.a(m494a.m460a()), a3.a()));
        }
        if (m494a != null) {
        }
        String str22 = "";
        if (gg.SendMessage != a3.a()) {
        }
        if (gg.SendMessage != a3.a()) {
        }
        if (gg.SendMessage != a3.a()) {
        }
        if (gg.SendMessage == a3.a()) {
        }
        str = a;
        if (m494a == null) {
        }
        a(xMPushService, str, bArr2, a42);
    }

    public static Intent a(byte[] bArr, long j) {
        hc a = a(bArr);
        if (a == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(a.f688b);
        return intent;
    }

    public static hc a(byte[] bArr) {
        hc hcVar = new hc();
        try {
            hq.a(hcVar, bArr);
            return hcVar;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x044d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(XMPushService xMPushService, String str, byte[] bArr, Intent intent) {
        boolean z;
        hf hfVar;
        hc a = a(bArr);
        gt m494a = a.m494a();
        hr hrVar = null;
        String str2 = null;
        if (bArr != null) {
            ct.a(a.b(), xMPushService.getApplicationContext(), null, a.a(), bArr.length);
        }
        if (c(a) && a(xMPushService, str)) {
            if (x.e(a)) {
                du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), "5");
            }
            c(xMPushService, a);
        } else if (a(a) && !a(xMPushService, str) && !b(a)) {
            if (x.e(a)) {
                du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), "6");
            }
            d(xMPushService, a);
        } else if ((x.m724a(a) && com.xiaomi.push.g.c(xMPushService, a.f688b)) || a(xMPushService, intent)) {
            boolean z2 = false;
            if (gg.Registration == a.a()) {
                String b = a.b();
                SharedPreferences.Editor edit = xMPushService.getSharedPreferences("pref_registered_pkg_names", 0).edit();
                edit.putString(b, a.f684a);
                edit.commit();
                hh a2 = l.a(a);
                if (a2.a() == 0 && !TextUtils.isEmpty(a2.b())) {
                    l.a(xMPushService, b, a2.b());
                } else {
                    com.xiaomi.channel.commonutils.logger.b.d("read regSecret failed");
                }
                r.a(xMPushService).e(b);
                r.a(xMPushService).f(b);
                du.a(xMPushService.getApplicationContext()).a(b, "E100003", m494a.m460a(), SDKError.NET_DVR_EZVIZ_OPEN_PLAYFORM_ACCESSTOCKEN_OVERDUE, null);
                if (!TextUtils.isEmpty(m494a.m460a())) {
                    intent.putExtra("messageId", m494a.m460a());
                    intent.putExtra("eventMessageType", 6000);
                }
            }
            if (x.c(a)) {
                du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), 1001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(m494a.m460a())) {
                    intent.putExtra("messageId", m494a.m460a());
                    intent.putExtra("eventMessageType", 1000);
                }
            }
            if (x.m728b(a)) {
                du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), 2001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(m494a.m460a())) {
                    intent.putExtra("messageId", m494a.m460a());
                    intent.putExtra("eventMessageType", 2000);
                }
            }
            if (x.m724a(a)) {
                du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), 3001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(m494a.m460a())) {
                    intent.putExtra("messageId", m494a.m460a());
                    intent.putExtra("eventMessageType", 3000);
                }
            }
            if (m494a == null || TextUtils.isEmpty(m494a.m468c()) || TextUtils.isEmpty(m494a.d()) || m494a.f598b == 1 || x.m723a((Context) xMPushService, a.f688b, x.m725a(m494a.m461a()))) {
                if ("com.xiaomi.xmsf".contains(a.f688b) && !a.m502b() && m494a != null && m494a.m461a() != null && m494a.m461a().containsKey("ab")) {
                    b(xMPushService, a);
                    com.xiaomi.channel.commonutils.logger.b.c("receive abtest message. ack it." + m494a.m460a());
                } else if (a(xMPushService, str, a, m494a)) {
                    if (m494a != null && !TextUtils.isEmpty(m494a.m460a())) {
                        if (x.m728b(a)) {
                            du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), HCNetSDK.NET_DVR_SET_ALARMHOSTSUBSYSTEM_CFG, null);
                        } else if (x.m724a(a)) {
                            du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), "7");
                        } else if (x.c(a)) {
                            du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), "8");
                        } else if (x.d(a)) {
                            du.a(xMPushService.getApplicationContext()).a(a.b(), "E100003", m494a.m460a(), 6004, null);
                        }
                    }
                    if (gg.Notification == a.f681a) {
                        try {
                            hrVar = bc.a(xMPushService, a);
                        } catch (hv e) {
                            com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. " + e);
                        }
                        if (hrVar == null) {
                            com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized notification message. " + a.f681a);
                            z = false;
                            if (z && (hrVar instanceof hf)) {
                                hfVar = (hf) hrVar;
                                if (!gq.CancelPushMessage.f561a.equals(hfVar.f705d) && hfVar.m510a() != null) {
                                    String str3 = hfVar.m510a().get(an.R);
                                    int i = -2;
                                    if (!TextUtils.isEmpty(str3)) {
                                        try {
                                            i = Integer.parseInt(str3);
                                        } catch (NumberFormatException e2) {
                                            com.xiaomi.channel.commonutils.logger.b.m14a("parse notifyId from STRING to INT failed: " + e2);
                                        }
                                    }
                                    if (i >= -1) {
                                        com.xiaomi.channel.commonutils.logger.b.m14a("try to retract a message by notifyId=" + i);
                                        x.a(xMPushService, a.f688b, i);
                                    } else {
                                        com.xiaomi.channel.commonutils.logger.b.m14a("try to retract a message by title&description.");
                                        x.a(xMPushService, a.f688b, hfVar.m510a().get(an.P), hfVar.m510a().get(an.Q));
                                    }
                                    if (m494a != null && m494a.m461a() != null && com.xiaomi.push.j.m591a((Context) xMPushService) && "pulldown".equals(ag.a((Object) m494a.m461a()))) {
                                        v.a(a);
                                    }
                                    a(xMPushService, a, hfVar);
                                } else if (gq.SettingAppNotificationPermission.f561a.equals(hfVar.c())) {
                                    if (com.xiaomi.push.j.m591a((Context) xMPushService)) {
                                        v.a(xMPushService, a, hfVar);
                                    }
                                }
                                if (z2) {
                                    com.xiaomi.channel.commonutils.logger.b.m14a("broadcast passthrough message.");
                                    xMPushService.sendBroadcast(intent, w.a(a.f688b));
                                }
                            }
                        } else {
                            z = true;
                            if (z) {
                                hfVar = (hf) hrVar;
                                if (!gq.CancelPushMessage.f561a.equals(hfVar.f705d)) {
                                }
                                if (gq.SettingAppNotificationPermission.f561a.equals(hfVar.c())) {
                                }
                            }
                        }
                    }
                    z2 = true;
                    if (z2) {
                    }
                } else {
                    du.a(xMPushService.getApplicationContext()).a(a.b(), x.b(a), m494a.m460a(), "9");
                }
            } else {
                if (m494a != null) {
                    str2 = m494a.f596a != null ? m494a.f596a.get("jobkey") : null;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = m494a.m460a();
                    }
                    z2 = y.a(xMPushService, a.f688b, str2);
                }
                if (z2) {
                    du a3 = du.a(xMPushService.getApplicationContext());
                    String b2 = a.b();
                    String b3 = x.b(a);
                    String m460a = m494a.m460a();
                    a3.c(b2, b3, m460a, "1:" + str2);
                    com.xiaomi.channel.commonutils.logger.b.m14a("drop a duplicate message, key=" + str2);
                } else if (com.xiaomi.push.j.m591a((Context) xMPushService) && v.m716a(a)) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("receive pull down message");
                } else {
                    a(xMPushService, a, bArr);
                }
                b(xMPushService, a);
            }
            if (a.a() != gg.UnRegistration || "com.xiaomi.xmsf".equals(xMPushService.getPackageName())) {
                return;
            }
            xMPushService.stopSelf();
        } else if (!com.xiaomi.push.g.c(xMPushService, a.f688b)) {
            if (x.e(a)) {
                du.a(xMPushService.getApplicationContext()).b(a.b(), x.b(a), m494a.m460a(), ISMsgConstant.CHAT_TYPE_CHARGE_NO);
            }
            a(xMPushService, a);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m14a("receive a mipush message, we can see the app, but we can't see the receiver.");
            if (x.e(a)) {
                du.a(xMPushService.getApplicationContext()).b(a.b(), x.b(a), m494a.m460a(), ISMsgConstant.CHAT_TYPE_CHARGE_YES);
            }
        }
    }

    public static void a(Context context, hc hcVar, byte[] bArr) {
        try {
            x.c m720a = x.m720a(context, hcVar, bArr);
            if (m720a.a > 0 && !TextUtils.isEmpty(m720a.f1059a)) {
                ga.a(context, m720a.f1059a, m720a.a, true, false, System.currentTimeMillis());
            }
            if (com.xiaomi.push.j.m591a(context) && v.a(context, hcVar, m720a.f1060a)) {
                v.m715a(context, hcVar);
                com.xiaomi.channel.commonutils.logger.b.m14a("consume this broadcast by tts");
                return;
            }
            b(context, hcVar, bArr);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("notify push msg error " + e);
            e.printStackTrace();
        }
    }

    private static void b(Context context, hc hcVar, byte[] bArr) {
        if (x.m724a(hcVar)) {
            return;
        }
        String a = x.a(hcVar);
        if (TextUtils.isEmpty(a) || a(context, a, bArr)) {
            return;
        }
        du.a(context).b(a, x.b(hcVar), hcVar.m494a().m460a(), "1");
    }

    public static boolean a(Context context, String str, byte[] bArr) {
        if (com.xiaomi.push.g.m414a(context, str)) {
            Intent intent = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
            intent.putExtra("mipush_payload", bArr);
            intent.setPackage(str);
            try {
                if (context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty()) {
                    return false;
                }
                com.xiaomi.channel.commonutils.logger.b.m14a("broadcast message arrived.");
                context.sendBroadcast(intent, w.a(str));
                return true;
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.m14a("meet error when broadcast message arrived. " + e);
                return false;
            }
        }
        return false;
    }

    private static boolean a(XMPushService xMPushService, String str, hc hcVar, gt gtVar) {
        boolean z = true;
        if (gtVar != null && gtVar.m461a() != null && gtVar.m461a().containsKey("__check_alive") && gtVar.m461a().containsKey("__awake")) {
            hf hfVar = new hf();
            hfVar.b(hcVar.m495a());
            hfVar.d(str);
            hfVar.c(gq.AwakeSystemApp.f561a);
            hfVar.a(gtVar.m460a());
            hfVar.f700a = new HashMap();
            boolean m414a = com.xiaomi.push.g.m414a(xMPushService.getApplicationContext(), str);
            hfVar.f700a.put("app_running", Boolean.toString(m414a));
            if (!m414a) {
                boolean parseBoolean = Boolean.parseBoolean(gtVar.m461a().get("__awake"));
                hfVar.f700a.put("awaked", Boolean.toString(parseBoolean));
                if (!parseBoolean) {
                    z = false;
                }
            }
            try {
                w.a(xMPushService, w.a(hcVar.b(), hcVar.m495a(), hfVar, gg.Notification));
            } catch (fj e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        return z;
    }

    private static void a(final XMPushService xMPushService, final hc hcVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.1
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send app absent message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                try {
                    w.a(xMPushService, w.a(hcVar.b(), hcVar.m495a()));
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static boolean a(hc hcVar) {
        return "com.xiaomi.xmsf".equals(hcVar.f688b) && hcVar.m494a() != null && hcVar.m494a().m461a() != null && hcVar.m494a().m461a().containsKey("miui_package_name");
    }

    private static boolean b(hc hcVar) {
        Map<String, String> m461a = hcVar.m494a().m461a();
        return m461a != null && m461a.containsKey("notify_effect");
    }

    private static boolean a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 32);
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 32);
            if (queryBroadcastReceivers.isEmpty()) {
                if (queryIntentServices.isEmpty()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    private static boolean c(hc hcVar) {
        if (hcVar.m494a() == null || hcVar.m494a().m461a() == null) {
            return false;
        }
        return "1".equals(hcVar.m494a().m461a().get("obslete_ads_message"));
    }

    private static void b(final XMPushService xMPushService, final hc hcVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.2
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send ack message for message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                try {
                    w.a(xMPushService, u.a(xMPushService, hcVar, com.xiaomi.push.j.m591a((Context) xMPushService) ? v.a((Context) xMPushService, hcVar) : null));
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.d("error sending ack message :" + e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void c(final XMPushService xMPushService, final hc hcVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.3
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send ack message for obsleted message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                try {
                    hc a = u.a((Context) xMPushService, hcVar);
                    a.m494a().a("message_obsleted", "1");
                    w.a(xMPushService, a);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void d(final XMPushService xMPushService, final hc hcVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.4
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send ack message for unrecognized new miui message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                try {
                    hc a = u.a((Context) xMPushService, hcVar);
                    a.m494a().a("miui_message_unrecognized", "1");
                    w.a(xMPushService, a);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void a(final XMPushService xMPushService, final hc hcVar, final String str) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.5
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send app absent ack message for message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                try {
                    hc a = u.a((Context) xMPushService, hcVar);
                    a.m494a().a("absent_target_package", str);
                    w.a(xMPushService, a);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void a(final XMPushService xMPushService, final hc hcVar, final String str, final String str2) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.6
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send wrong message ack for message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                try {
                    hc a = u.a((Context) xMPushService, hcVar);
                    a.f682a.a("error", str);
                    a.f682a.a("reason", str2);
                    w.a(xMPushService, a);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void a(final XMPushService xMPushService, final hc hcVar, final hf hfVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.7
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send ack message for clear push message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                try {
                    gx gxVar = new gx();
                    gxVar.c(gq.CancelPushMessageACK.f561a);
                    gxVar.a(hfVar.m509a());
                    gxVar.a(hfVar.a());
                    gxVar.b(hfVar.b());
                    gxVar.e(hfVar.d());
                    gxVar.a(0L);
                    gxVar.d("success clear push message.");
                    w.a(xMPushService, w.b(hcVar.b(), hcVar.m495a(), gxVar, gg.Notification));
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.d("clear push message. " + e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static hc a(Context context, hc hcVar) {
        return a(context, hcVar, (Map<String, String>) null);
    }

    public static hc a(Context context, hc hcVar, Map<String, String> map) {
        gw gwVar = new gw();
        gwVar.b(hcVar.m495a());
        gt m494a = hcVar.m494a();
        if (m494a != null) {
            gwVar.a(m494a.m460a());
            gwVar.a(m494a.m458a());
            if (!TextUtils.isEmpty(m494a.m465b())) {
                gwVar.c(m494a.m465b());
            }
        }
        gwVar.a(hq.a(context, hcVar));
        hc a = w.a(hcVar.b(), hcVar.m495a(), gwVar, gg.AckMessage);
        gt m494a2 = hcVar.m494a();
        if (m494a2 != null) {
            m494a2 = au.a(m494a2.m459a());
            Map<String, String> m461a = m494a2.m461a();
            String str = m461a != null ? m461a.get("channel_id") : null;
            m494a2.a("mat", Long.toString(System.currentTimeMillis()));
            m494a2.a("cs", String.valueOf(f.a(context, hcVar.f688b, str)));
        }
        if (map != null) {
            try {
                if (map.size() > 0) {
                    for (String str2 : map.keySet()) {
                        m494a2.a(str2, map.get(str2));
                    }
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.d("error adding params to ack message :" + th);
            }
        }
        a.a(m494a2);
        return a;
    }

    private static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (queryBroadcastReceivers != null) {
                if (!queryBroadcastReceivers.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }
}