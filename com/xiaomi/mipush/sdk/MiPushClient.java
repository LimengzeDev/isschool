package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.sun.jna.Callback;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.manager.ClientReportClient;
import com.xiaomi.mipush.sdk.MiTinyDataClient;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.af;
import com.xiaomi.push.ao;
import com.xiaomi.push.av;
import com.xiaomi.push.bc;
import com.xiaomi.push.cy;
import com.xiaomi.push.dh;
import com.xiaomi.push.di;
import com.xiaomi.push.dr;
import com.xiaomi.push.ds;
import com.xiaomi.push.dt;
import com.xiaomi.push.ee;
import com.xiaomi.push.gg;
import com.xiaomi.push.gk;
import com.xiaomi.push.gl;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.gu;
import com.xiaomi.push.ha;
import com.xiaomi.push.hf;
import com.xiaomi.push.hg;
import com.xiaomi.push.hk;
import com.xiaomi.push.hm;
import com.xiaomi.push.ho;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

public abstract class MiPushClient {
    public static final String COMMAND_REGISTER = "register";
    public static final String COMMAND_SET_ACCEPT_TIME = "accept-time";
    public static final String COMMAND_SET_ACCOUNT = "set-account";
    public static final String COMMAND_SET_ALIAS = "set-alias";
    public static final String COMMAND_SUBSCRIBE_TOPIC = "subscribe-topic";
    public static final String COMMAND_UNREGISTER = "unregister";
    public static final String COMMAND_UNSET_ACCOUNT = "unset-account";
    public static final String COMMAND_UNSET_ALIAS = "unset-alias";
    public static final String COMMAND_UNSUBSCRIBE_TOPIC = "unsubscibe-topic";
    public static final String PREF_EXTRA = "mipush_extra";
    private static Context sContext;
    private static long sCurMsgId = System.currentTimeMillis();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface ICallbackResult<R> {
        void onResult(R r);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface UPSRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface UPSTurnCallBack extends ICallbackResult<CodeResult> {
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface UPSUnRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    @Deprecated
    public static void syncAssembleCOSPushToken(Context context) {
    }

    @Deprecated
    public static void syncAssembleFTOSPushToken(Context context) {
    }

    @Deprecated
    public static void syncAssemblePushToken(Context context) {
    }

    public static boolean shouldUseMIUIPush(Context context) {
        return u.a(context).m86a();
    }

    public static void registerPush(Context context, String str, String str2) {
        registerPush(context, str, str2, new PushConfiguration());
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        registerPush(context, str, str2, new PushConfiguration(), str3, null);
    }

    public static void registerPush(Context context, String str, String str2, PushConfiguration pushConfiguration) {
        registerPush(context, str, str2, pushConfiguration, null, null);
    }

    private static void registerPush(Context context, final String str, final String str2, PushConfiguration pushConfiguration, final String str3, final ICallbackResult iCallbackResult) {
        checkNotNull(context, ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_CONTEXT);
        checkNotNull(str, "appID");
        checkNotNull(str2, "appToken");
        Context applicationContext = context.getApplicationContext();
        sContext = applicationContext;
        if (applicationContext == null) {
            sContext = context;
        }
        Context context2 = sContext;
        com.xiaomi.push.s.a(context2);
        if (!NetworkStatusReceiver.a()) {
            registerNetworkReceiver(sContext);
        }
        e.a(sContext).a(pushConfiguration);
        af.a(context2).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.1
            @Override // java.lang.Runnable
            public void run() {
                MiPushClient.initialize(MiPushClient.sContext, str, str2, null, str3, iCallbackResult);
            }
        });
    }

    private static void registerNetworkReceiver(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            com.xiaomi.push.m.a(context.getApplicationContext(), new NetworkStatusReceiver(null), intentFilter, 2);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m14a("dynamic register network status receiver failed:" + th);
        }
        av.m112a(sContext);
    }

    @Deprecated
    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback) {
        initialize(context, str, str2, miPushClientCallback, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback, String str3, ICallbackResult iCallbackResult) {
        try {
            com.xiaomi.channel.commonutils.logger.b.a(context.getApplicationContext());
            com.xiaomi.channel.commonutils.logger.b.e("sdk_version = 6_0_1-C");
            ao.a(context).a();
            cy.a(context);
            if (miPushClientCallback != null) {
                PushMessageHandler.a(miPushClientCallback);
            }
            if (iCallbackResult != null) {
                PushMessageHandler.a(iCallbackResult);
            }
            if (com.xiaomi.push.s.m606a(sContext)) {
                m.a(sContext);
            }
            boolean z = b.m41a(sContext).a() != Constants.a();
            if (!z && !shouldSendRegRequest(sContext)) {
                u.a(sContext).m83a();
                com.xiaomi.channel.commonutils.logger.b.m14a("Could not send  register message within 5s repeatly .");
                return;
            }
            if (!z && b.m41a(sContext).a(str, str2) && !b.m41a(sContext).m53f()) {
                if (1 == PushMessageHelper.getPushMode(sContext)) {
                    checkNotNull(miPushClientCallback, Callback.METHOD_NAME);
                    miPushClientCallback.onInitializeResult(0L, null, b.m41a(sContext).m49c());
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b.m41a(sContext).m49c());
                    PushMessageHelper.sendCommandMessageBroadcast(sContext, PushMessageHelper.generateCommandMessage(ee.COMMAND_REGISTER.f388a, arrayList, 0L, null, null, null));
                }
                u.a(sContext).m83a();
                if (b.m41a(sContext).m45a()) {
                    hf hfVar = new hf();
                    hfVar.b(b.m41a(sContext).m42a());
                    hfVar.c(gq.ClientInfoUpdate.f561a);
                    hfVar.a(aj.a());
                    hfVar.f700a = new HashMap();
                    Map<String, String> map = hfVar.f700a;
                    Context context2 = sContext;
                    map.put(Constants.EXTRA_KEY_APP_VERSION, com.xiaomi.push.g.m412a(context2, context2.getPackageName()));
                    Map<String, String> map2 = hfVar.f700a;
                    Context context3 = sContext;
                    map2.put(Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(context3, context3.getPackageName())));
                    hfVar.f700a.put("push_sdk_vn", BuildConfig.VERSION_NAME);
                    hfVar.f700a.put("push_sdk_vc", Integer.toString(BuildConfig.VERSION_CODE));
                    String e = b.m41a(sContext).e();
                    if (!TextUtils.isEmpty(e)) {
                        hfVar.f700a.put("deviceid", e);
                    }
                    u.a(sContext).a((u) hfVar, gg.Notification, false, (gt) null);
                    u.a(sContext).m84a(sContext);
                }
                if (!com.xiaomi.push.l.m600a(sContext, "update_devId", false)) {
                    updateImeiOrOaid();
                    com.xiaomi.push.l.a(sContext, "update_devId", true);
                }
                if (shouldUseMIUIPush(sContext) && shouldPullNotification(sContext)) {
                    hf hfVar2 = new hf();
                    hfVar2.b(b.m41a(sContext).m42a());
                    hfVar2.c(gq.PullOfflineMessage.f561a);
                    hfVar2.a(aj.a());
                    hfVar2.a(false);
                    u.a(sContext).a((u) hfVar2, gg.Notification, false, (gt) null, false);
                    addPullNotificationTime(sContext);
                }
            } else {
                String a = bc.a(6);
                b.m41a(sContext).m43a();
                b.m41a(sContext).a(Constants.a());
                b.m41a(sContext).a(str, str2, a);
                MiTinyDataClient.a.a().b(MiTinyDataClient.PENDING_REASON_APPID);
                clearExtras(sContext);
                clearNotification(context);
                hg hgVar = new hg();
                hgVar.a(aj.b());
                hgVar.b(str);
                hgVar.e(str2);
                hgVar.d(sContext.getPackageName());
                hgVar.f(a);
                Context context4 = sContext;
                hgVar.c(com.xiaomi.push.g.m412a(context4, context4.getPackageName()));
                Context context5 = sContext;
                hgVar.b(com.xiaomi.push.g.a(context5, context5.getPackageName()));
                hgVar.h(BuildConfig.VERSION_NAME);
                hgVar.a(BuildConfig.VERSION_CODE);
                hgVar.a(gu.Init);
                if (!TextUtils.isEmpty(str3)) {
                    hgVar.g(str3);
                }
                if (!com.xiaomi.push.j.m597d()) {
                    String c = com.xiaomi.push.i.c(sContext);
                    if (!TextUtils.isEmpty(c)) {
                        hgVar.i(bc.a(c) + Constants.ACCEPT_TIME_SEPARATOR_SP + com.xiaomi.push.i.e(sContext));
                    }
                }
                int a2 = com.xiaomi.push.i.a();
                if (a2 >= 0) {
                    hgVar.c(a2);
                }
                u.a(sContext).a(hgVar, z);
                sContext.getSharedPreferences("mipush_extra", 4).getBoolean("mipush_registed", true);
            }
            addRegRequestTime(sContext);
            scheduleOcVersionCheckJob();
            scheduleDataCollectionJobs(sContext);
            initEventPerfLogic(sContext);
            w.a(sContext);
            if (!sContext.getPackageName().equals("com.xiaomi.xmsf")) {
                if (Logger.getUserLogger() != null) {
                    Logger.setLogger(sContext, Logger.getUserLogger());
                }
                com.xiaomi.channel.commonutils.logger.b.a(2);
            }
            operateSyncAction(context);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
        }
    }

    private static void scheduleOcVersionCheckJob() {
        af.a(sContext).a(new o(sContext), ah.a(sContext).a(gl.OcVersionCheckFrequency.a(), 86400), 5);
    }

    private static void scheduleDataCollectionJobs(Context context) {
        if (ah.a(sContext).a(gl.DataCollectionSwitch.a(), getDefaultSwitch())) {
            dh.a().a(new i(context));
            af.a(sContext).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.2
                @Override // java.lang.Runnable
                public void run() {
                    di.a(MiPushClient.sContext);
                }
            }, 10);
        }
    }

    private static boolean getDefaultSwitch() {
        return com.xiaomi.push.j.m595b();
    }

    private static void updateImeiOrOaid() {
        new Thread(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.3
            @Override // java.lang.Runnable
            public void run() {
                String b;
                if (com.xiaomi.push.j.m597d()) {
                    return;
                }
                if (com.xiaomi.push.i.b(MiPushClient.sContext) != null || ao.a(MiPushClient.sContext).mo103a()) {
                    hf hfVar = new hf();
                    hfVar.b(b.m41a(MiPushClient.sContext).m42a());
                    hfVar.c(gq.ClientInfoUpdate.f561a);
                    hfVar.a(aj.a());
                    hfVar.a(new HashMap());
                    String str = "";
                    if (!TextUtils.isEmpty(com.xiaomi.push.i.b(MiPushClient.sContext))) {
                        str = "" + bc.a(b);
                    }
                    String d = com.xiaomi.push.i.d(MiPushClient.sContext);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(d)) {
                        str = str + Constants.ACCEPT_TIME_SEPARATOR_SP + d;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        hfVar.m510a().put(Constants.EXTRA_KEY_IMEI_MD5, str);
                    }
                    ao.a(MiPushClient.sContext).a(hfVar.m510a());
                    int a = com.xiaomi.push.i.a();
                    if (a >= 0) {
                        hfVar.m510a().put("space_id", Integer.toString(a));
                    }
                    u.a(MiPushClient.sContext).a((u) hfVar, gg.Notification, false, (gt) null);
                }
            }
        }).start();
    }

    public static void awakeApps(final Context context, final String[] strArr) {
        af.a(context).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.4
            @Override // java.lang.Runnable
            public void run() {
                String[] strArr2;
                PackageInfo packageInfo;
                try {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str) && (packageInfo = context.getPackageManager().getPackageInfo(str, 4)) != null) {
                            MiPushClient.awakePushServiceByPackageInfo(context, packageInfo);
                        }
                    }
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.a(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void awakePushServiceByPackageInfo(Context context, PackageInfo packageInfo) {
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (serviceInfo.exported && serviceInfo.enabled && "com.xiaomi.mipush.sdk.PushMessageHandler".equals(serviceInfo.name) && !context.getPackageName().equals(serviceInfo.packageName)) {
                    try {
                        Thread.sleep(((long) ((Math.random() * 2.0d) + 1.0d)) * 1000);
                        Intent intent = new Intent();
                        intent.setClassName(serviceInfo.packageName, serviceInfo.name);
                        intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
                        intent.putExtra("waker_pkgname", context.getPackageName());
                        PushMessageHandler.a(context, intent);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
        }
    }

    public static List<String> getAllAlias(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("alias_")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllTopic(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("topic_") && !str.contains("**ALL**")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllUserAccount(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("account_")) {
                arrayList.add(str.substring(8));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void clearExtras(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.clear();
        edit.commit();
    }

    private static void clearExtrasForInitialize(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            edit.remove("alias_" + it.next());
        }
        Iterator<String> it2 = getAllUserAccount(context).iterator();
        while (it2.hasNext()) {
            edit.remove("account_" + it2.next());
        }
        Iterator<String> it3 = getAllTopic(context).iterator();
        while (it3.hasNext()) {
            edit.remove("topic_" + it3.next());
        }
        edit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void reInitialize(Context context, gu guVar) {
        com.xiaomi.channel.commonutils.logger.b.e("re-register reason: " + guVar);
        String a = bc.a(6);
        String m42a = b.m41a(context).m42a();
        String b = b.m41a(context).b();
        b.m41a(context).m43a();
        clearExtrasForInitialize(context);
        clearNotification(context);
        b.m41a(context).a(Constants.a());
        b.m41a(context).a(m42a, b, a);
        hg hgVar = new hg();
        hgVar.a(aj.b());
        hgVar.b(m42a);
        hgVar.e(b);
        hgVar.f(a);
        hgVar.d(context.getPackageName());
        hgVar.c(com.xiaomi.push.g.m412a(context, context.getPackageName()));
        hgVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        hgVar.h(BuildConfig.VERSION_NAME);
        hgVar.a(BuildConfig.VERSION_CODE);
        hgVar.a(guVar);
        int a2 = com.xiaomi.push.i.a();
        if (a2 >= 0) {
            hgVar.c(a2);
        }
        u.a(context).a(hgVar, false);
    }

    @Deprecated
    public static void reportMessageClicked(Context context, String str) {
        reportMessageClicked(context, str, null, null);
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        gt gtVar = new gt();
        gtVar.a(miPushMessage.getMessageId());
        gtVar.b(miPushMessage.getTopic());
        gtVar.d(miPushMessage.getDescription());
        gtVar.c(miPushMessage.getTitle());
        gtVar.c(miPushMessage.getNotifyId());
        gtVar.a(miPushMessage.getNotifyType());
        gtVar.b(miPushMessage.getPassThrough());
        gtVar.a(miPushMessage.getExtra());
        reportMessageClicked(context, miPushMessage.getMessageId(), gtVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void reportMessageClicked(Context context, String str, gt gtVar, String str2) {
        hf hfVar = new hf();
        if (TextUtils.isEmpty(str2)) {
            if (b.m41a(context).m48b()) {
                hfVar.b(b.m41a(context).m42a());
            } else {
                com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
                return;
            }
        } else {
            hfVar.b(str2);
        }
        hfVar.c("bar:click");
        hfVar.a(str);
        hfVar.a(false);
        u.a(context).a((u) hfVar, gg.Notification, false, gtVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void reportIgnoreRegMessageClicked(Context context, String str, gt gtVar, String str2, String str3) {
        hf hfVar = new hf();
        if (TextUtils.isEmpty(str3)) {
            com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
            return;
        }
        hfVar.b(str3);
        hfVar.c("bar:click");
        hfVar.a(str);
        hfVar.a(false);
        u.a(context).a(hfVar, gg.Notification, false, true, gtVar, true, str2, str3);
    }

    public static void setLocalNotificationType(Context context, int i) {
        u.a(context).b(i & (-1));
    }

    public static void clearLocalNotificationType(Context context) {
        u.a(context).f();
    }

    public static void unregisterPush(Context context) {
        f.c(context);
        ah.a(context).a();
        if (b.m41a(context).m48b()) {
            hm hmVar = new hm();
            hmVar.a(aj.a());
            hmVar.b(b.m41a(context).m42a());
            hmVar.c(b.m41a(context).m49c());
            hmVar.e(b.m41a(context).b());
            hmVar.d(context.getPackageName());
            u.a(context).a(hmVar);
            PushMessageHandler.a();
            PushMessageHandler.b();
            b.m41a(context).m47b();
            clearLocalNotificationType(context);
            clearNotification(context);
            clearExtras(context);
        }
    }

    public static void disablePush(Context context) {
        u.a(context).a(true);
    }

    public static void enablePush(Context context) {
        u.a(context).a(false);
    }

    public static void syncAssembleFCMPushToken(Context context) {
        u.a(context).a((String) null, v.UPLOAD_FCM_TOKEN, d.ASSEMBLE_PUSH_FCM, "");
    }

    public static void setAlias(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setCommand(context, ee.COMMAND_SET_ALIAS.f388a, str, str2);
    }

    public static void unsetAlias(Context context, String str, String str2) {
        setCommand(context, ee.COMMAND_UNSET_ALIAS.f388a, str, str2);
    }

    public static void setUserAccount(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setCommand(context, ee.COMMAND_SET_ACCOUNT.f388a, str, str2);
    }

    public static void unsetUserAccount(Context context, String str, String str2) {
        setCommand(context, ee.COMMAND_UNSET_ACCOUNT.f388a, str, str2);
    }

    public static void subscribe(Context context, String str, String str2) {
        if (TextUtils.isEmpty(b.m41a(context).m42a()) || TextUtils.isEmpty(str)) {
            return;
        }
        if (Math.abs(System.currentTimeMillis() - topicSubscribedTime(context, str)) > 86400000) {
            hk hkVar = new hk();
            String a = aj.a();
            hkVar.a(a);
            hkVar.b(b.m41a(context).m42a());
            hkVar.c(str);
            hkVar.d(context.getPackageName());
            hkVar.e(str2);
            com.xiaomi.channel.commonutils.logger.b.e("cmd:" + ee.COMMAND_SUBSCRIBE_TOPIC + ", " + a);
            u.a(context).a((u) hkVar, gg.Subscription, (gt) null);
        } else if (1 == PushMessageHelper.getPushMode(context)) {
            PushMessageHandler.a(context, str2, 0L, null, str);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(ee.COMMAND_SUBSCRIBE_TOPIC.f388a, arrayList, 0L, null, null, null));
        }
    }

    public static void unsubscribe(Context context, String str, String str2) {
        if (b.m41a(context).m48b()) {
            if (topicSubscribedTime(context, str) < 0) {
                com.xiaomi.channel.commonutils.logger.b.m14a("Don't cancel subscribe for " + bc.a(str, 3) + " is unsubscribed");
                return;
            }
            ho hoVar = new ho();
            String a = aj.a();
            hoVar.a(a);
            hoVar.b(b.m41a(context).m42a());
            hoVar.c(str);
            hoVar.d(context.getPackageName());
            hoVar.e(str2);
            com.xiaomi.channel.commonutils.logger.b.e("cmd:" + ee.COMMAND_UNSUBSCRIBE_TOPIC + ", " + a);
            u.a(context).a((u) hoVar, gg.UnSubscription, (gt) null);
        }
    }

    public static void pausePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 0, 0, str);
    }

    public static void resumePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 23, 59, str);
    }

    public static void clearNotification(Context context, int i) {
        u.a(context).a(i);
    }

    public static void clearNotification(Context context, String str, String str2) {
        u.a(context).a(str, str2);
    }

    public static void removeWindow(Context context) {
        u.a(context).m92e();
    }

    public static void clearNotification(Context context) {
        u.a(context).a(-1);
    }

    public static void reportAppRunInBackground(Context context, boolean z) {
        if (b.m41a(context).m48b()) {
            gq gqVar = z ? gq.APP_SLEEP : gq.APP_WAKEUP;
            hf hfVar = new hf();
            hfVar.b(b.m41a(context).m42a());
            hfVar.c(gqVar.f561a);
            hfVar.d(context.getPackageName());
            hfVar.a(aj.a());
            hfVar.a(false);
            u.a(context).a((u) hfVar, gg.Notification, false, (gt) null, false);
        }
    }

    public static String getRegId(Context context) {
        if (b.m41a(context).m50c()) {
            return b.m41a(context).m49c();
        }
        return null;
    }

    public static String getAppRegion(Context context) {
        if (b.m41a(context).m50c()) {
            return b.m41a(context).f();
        }
        return null;
    }

    protected static void setCommand(Context context, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        if (ee.COMMAND_SET_ALIAS.f388a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - aliasSetTime(context, str2)) < 86400000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.a(context, str3, str, 0L, null, arrayList);
            } else {
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(ee.COMMAND_SET_ALIAS.f388a, arrayList, 0L, null, str3, null));
            }
        } else if (ee.COMMAND_UNSET_ALIAS.f388a.equalsIgnoreCase(str) && aliasSetTime(context, str2) < 0) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Don't cancel alias for " + bc.a(arrayList.toString(), 3) + " is unseted");
        } else if (ee.COMMAND_SET_ACCOUNT.f388a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - accountSetTime(context, str2)) < 3600000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.a(context, str3, str, 0L, null, arrayList);
            } else {
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(ee.COMMAND_SET_ACCOUNT.f388a, arrayList, 0L, null, str3, null));
            }
        } else if (ee.COMMAND_UNSET_ACCOUNT.f388a.equalsIgnoreCase(str) && accountSetTime(context, str2) < 0) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Don't cancel account for " + bc.a(arrayList.toString(), 3) + " is unseted");
        } else {
            setCommand(context, str, arrayList, str3);
        }
    }

    protected static void setCommand(Context context, String str, ArrayList<String> arrayList, String str2) {
        if (TextUtils.isEmpty(b.m41a(context).m42a())) {
            return;
        }
        ha haVar = new ha();
        String a = aj.a();
        haVar.a(a);
        haVar.b(b.m41a(context).m42a());
        haVar.c(str);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            haVar.m485a(it.next());
        }
        haVar.e(str2);
        haVar.d(context.getPackageName());
        com.xiaomi.channel.commonutils.logger.b.e("cmd:" + str + ", " + a);
        u.a(context).a((u) haVar, gg.Command, (gt) null);
    }

    public static void setAcceptTime(Context context, int i, int i2, int i3, int i4, String str) {
        if (i < 0 || i >= 24 || i3 < 0 || i3 >= 24 || i2 < 0 || i2 >= 60 || i4 < 0 || i4 >= 60) {
            throw new IllegalArgumentException("the input parameter is not valid.");
        }
        long rawOffset = ((TimeZone.getTimeZone("GMT+08").getRawOffset() - TimeZone.getDefault().getRawOffset()) / 1000) / 60;
        long j = ((((i * 60) + i2) + rawOffset) + 1440) % 1440;
        long j2 = ((((i3 * 60) + i4) + rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i), Integer.valueOf(i2)));
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i3), Integer.valueOf(i4)));
        if (acceptTimeSet(context, (String) arrayList.get(0), (String) arrayList.get(1))) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.a(context, str, ee.COMMAND_SET_ACCEPT_TIME.f388a, 0L, null, arrayList2);
                return;
            } else {
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(ee.COMMAND_SET_ACCEPT_TIME.f388a, arrayList2, 0L, null, null, null));
                return;
            }
        }
        setCommand(context, ee.COMMAND_SET_ACCEPT_TIME.f388a, arrayList, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean getOpenHmsPush(Context context) {
        checkNotNull(context, ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_CONTEXT);
        return e.a(context).b(d.ASSEMBLE_PUSH_HUAWEI);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean getOpenFCMPush(Context context) {
        checkNotNull(context, ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_CONTEXT);
        return e.a(context).b(d.ASSEMBLE_PUSH_FCM);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean getOpenOPPOPush(Context context) {
        checkNotNull(context, ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_CONTEXT);
        return e.a(context).b(d.ASSEMBLE_PUSH_COS);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean getOpenVIVOPush(Context context) {
        return e.a(context).b(d.ASSEMBLE_PUSH_FTOS);
    }

    private static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalArgumentException("param " + str + " is not nullable");
    }

    @Deprecated
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class MiPushClientCallback {
        private String category;

        public void onCommandResult(String str, long j, String str2, List<String> list) {
        }

        public void onInitializeResult(long j, String str, String str2) {
        }

        public void onReceiveMessage(MiPushMessage miPushMessage) {
        }

        public void onReceiveMessage(String str, String str2, String str3, boolean z) {
        }

        public void onSubscribeResult(long j, String str, String str2) {
        }

        public void onUnsubscribeResult(long j, String str, String str2) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public String getCategory() {
            return this.category;
        }

        protected void setCategory(String str) {
            this.category = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void addAlias(Context context, String str) {
        synchronized (MiPushClient.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("alias_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void removeAlias(Context context, String str) {
        synchronized (MiPushClient.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("alias_" + str).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void removeAllAliases(Context context) {
        synchronized (MiPushClient.class) {
            for (String str : getAllAlias(context)) {
                removeAlias(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void addAccount(Context context, String str) {
        synchronized (MiPushClient.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("account_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void removeAccount(Context context, String str) {
        synchronized (MiPushClient.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("account_" + str).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void removeAllAccounts(Context context) {
        synchronized (MiPushClient.class) {
            for (String str : getAllUserAccount(context)) {
                removeAccount(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void addTopic(Context context, String str) {
        synchronized (MiPushClient.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("topic_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void removeTopic(Context context, String str) {
        synchronized (MiPushClient.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("topic_" + str).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void removeAllTopics(Context context) {
        synchronized (MiPushClient.class) {
            for (String str : getAllTopic(context)) {
                removeTopic(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void addAcceptTime(Context context, String str, String str2) {
        synchronized (MiPushClient.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putString(Constants.EXTRA_KEY_ACCEPT_TIME, str + Constants.ACCEPT_TIME_SEPARATOR_SP + str2);
            com.xiaomi.push.p.a(edit);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void removeAcceptTime(Context context) {
        synchronized (MiPushClient.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
            com.xiaomi.push.p.a(edit);
        }
    }

    public static long topicSubscribedTime(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("topic_" + str, -1L);
    }

    public static long accountSetTime(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("account_" + str, -1L);
    }

    public static long aliasSetTime(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("alias_" + str, -1L);
    }

    private static boolean acceptTimeSet(Context context, String str, String str2) {
        String acceptTime = getAcceptTime(context);
        return TextUtils.equals(acceptTime, str + Constants.ACCEPT_TIME_SEPARATOR_SP + str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String getAcceptTime(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getString(Constants.EXTRA_KEY_ACCEPT_TIME, "00:00-23:59");
    }

    private static void addPullNotificationTime(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.putLong("last_pull_notification", System.currentTimeMillis());
        com.xiaomi.push.p.a(edit);
    }

    private static boolean shouldPullNotification(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification", -1L)) > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    private static void addRegRequestTime(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.putLong("last_reg_request", System.currentTimeMillis());
        com.xiaomi.push.p.a(edit);
    }

    private static boolean shouldSendRegRequest(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_reg_request", -1L)) > 5000;
    }

    private static void initEventPerfLogic(final Context context) {
        dt.a(new dt.a() { // from class: com.xiaomi.mipush.sdk.MiPushClient.5
            @Override // com.xiaomi.push.dt.a
            public void uploader(Context context2, gk gkVar) {
                MiTinyDataClient.upload(context2, gkVar);
            }
        });
        Config a = dt.a(context);
        com.xiaomi.clientreport.manager.a.a(context).a(BuildConfig.VERSION_NAME);
        ClientReportClient.init(context, a, new dr(context), new ds(context));
        a.a(context);
        k.a(context, a);
        ah.a(context).a(new ah.a(100, "perf event job update") { // from class: com.xiaomi.mipush.sdk.MiPushClient.6
            @Override // com.xiaomi.push.service.ah.a
            protected void onCallback() {
                dt.m324a(context);
            }
        });
    }

    @Deprecated
    public static void registerCrashHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
    }

    private static void operateSyncAction(Context context) {
        if ("syncing".equals(p.a(sContext).a(v.DISABLE_PUSH))) {
            disablePush(sContext);
        }
        if ("syncing".equals(p.a(sContext).a(v.ENABLE_PUSH))) {
            enablePush(sContext);
        }
        if ("syncing".equals(p.a(sContext).a(v.UPLOAD_HUAWEI_TOKEN))) {
            u.a(sContext).a((String) null, v.UPLOAD_HUAWEI_TOKEN, d.ASSEMBLE_PUSH_HUAWEI, "init");
        }
        if ("syncing".equals(p.a(sContext).a(v.UPLOAD_FCM_TOKEN))) {
            syncAssembleFCMPushToken(sContext);
        }
        if ("syncing".equals(p.a(sContext).a(v.UPLOAD_COS_TOKEN))) {
            u.a(sContext).a((String) null, v.UPLOAD_COS_TOKEN, d.ASSEMBLE_PUSH_COS, "init");
        }
        if ("syncing".equals(p.a(sContext).a(v.UPLOAD_FTOS_TOKEN))) {
            u.a(context).a((String) null, v.UPLOAD_FTOS_TOKEN, d.ASSEMBLE_PUSH_FTOS, "init");
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class TokenResult {
        private String token = null;
        private long resultCode = -1;

        /* JADX INFO: Access modifiers changed from: protected */
        public void setToken(String str) {
            this.token = str;
        }

        public String getToken() {
            return this.token;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void setResultCode(long j) {
            this.resultCode = j;
        }

        public long getResultCode() {
            return this.resultCode;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class CodeResult {
        private long resultCode = -1;

        protected void setResultCode(long j) {
            this.resultCode = j;
        }

        public long getResultCode() {
            return this.resultCode;
        }
    }

    public static void registerToken(Context context, String str, String str2, String str3, UPSRegisterCallBack uPSRegisterCallBack) {
        registerPush(context, str, str2, new PushConfiguration(), null, uPSRegisterCallBack);
    }

    public static void unRegisterToken(Context context, UPSUnRegisterCallBack uPSUnRegisterCallBack) {
        unregisterPush(context);
        if (uPSUnRegisterCallBack != null) {
            TokenResult tokenResult = new TokenResult();
            tokenResult.setToken(null);
            tokenResult.getToken();
            tokenResult.setResultCode(0L);
            tokenResult.getResultCode();
            uPSUnRegisterCallBack.onResult(tokenResult);
        }
    }

    public static void turnOnPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        enablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void turnOffPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        disablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }
}