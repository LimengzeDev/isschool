package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.neutral.netsdk.HCNetSDK;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.hf;
import com.xiaomi.push.service.an;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with other field name */
    private final ConcurrentHashMap<String, ConcurrentHashMap<String, String>> f64a = new ConcurrentHashMap<>();
    private final Set<String> a = new HashSet();

    /* renamed from: a  reason: collision with other field name */
    private final ScheduledExecutorService f65a = Executors.newScheduledThreadPool(0);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public static void a(Context context) {
        a((Application) context.getApplicationContext());
    }

    private static void a(Application application) {
        application.registerActivityLifecycleCallbacks(new a());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        a(activity, "10");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        a(activity, "32");
    }

    private void a(Activity activity, final String str) {
        final long currentTimeMillis = System.currentTimeMillis();
        if (activity == null || TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("activity|type is null when record lifecycle");
            return;
        }
        final Context applicationContext = activity.getApplicationContext();
        final Intent intent = activity.getIntent();
        final ComponentName componentName = activity.getComponentName();
        if (applicationContext == null || intent == null || componentName == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("ctx|intent|componentName is null when record lifecycle");
        } else {
            this.f65a.submit(new Runnable() { // from class: com.xiaomi.mipush.sdk.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (a.this.m40a(applicationContext)) {
                            final String stringExtra = intent.getStringExtra("messageId");
                            if (TextUtils.isEmpty(stringExtra)) {
                                return;
                            }
                            if (intent.getBooleanExtra("mipush_notified", false)) {
                                boolean booleanExtra = intent.getBooleanExtra("pushTargetComponent", false);
                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) a.this.f64a.get(stringExtra);
                                if (concurrentHashMap == null) {
                                    concurrentHashMap = new ConcurrentHashMap();
                                    a.this.f64a.put(stringExtra, concurrentHashMap);
                                }
                                String a = a.this.a(componentName, str);
                                if (TextUtils.isEmpty(a)) {
                                    com.xiaomi.channel.commonutils.logger.b.m14a("component Key is null when record lifecycle");
                                    return;
                                }
                                concurrentHashMap.put(a, String.valueOf(currentTimeMillis));
                                boolean equals = TextUtils.equals("10", str);
                                int i = 5;
                                if (booleanExtra) {
                                    i = equals ? 3 : 0;
                                }
                                a.this.f65a.schedule(new Runnable() { // from class: com.xiaomi.mipush.sdk.a.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        a.this.a(applicationContext, stringExtra);
                                    }
                                }, i, TimeUnit.SECONDS);
                            }
                        }
                    } catch (Throwable th) {
                        com.xiaomi.channel.commonutils.logger.b.d("an error occurred in lifecycle event: " + th);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(ComponentName componentName, String str) {
        if (componentName == null || TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("component｜type is null when create component key");
            return null;
        }
        return componentName.hashCode() + "|" + str;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            Intent intent = activity.getIntent();
            if (intent == null) {
                return;
            }
            String stringExtra = intent.getStringExtra("messageId");
            int intExtra = intent.getIntExtra("eventMessageType", -1);
            if (!TextUtils.isEmpty(stringExtra) && intExtra > 0 && !this.a.contains(stringExtra)) {
                this.a.add(stringExtra);
                if (intExtra == 3000) {
                    du.a(activity.getApplicationContext()).a(activity.getPackageName(), dt.m323a(intExtra), stringExtra, 3008, null);
                } else if (intExtra == 1000) {
                    du.a(activity.getApplicationContext()).a(activity.getPackageName(), dt.m323a(intExtra), stringExtra, HCNetSDK.NET_DVR_GET_RECORDCFG_V40, null);
                }
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d("An error occurred in onActivityResumed method: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str) {
        try {
            if (context == null) {
                com.xiaomi.channel.commonutils.logger.b.m14a("ctx is null when report activity lifecycle");
            } else if (TextUtils.isEmpty(str)) {
                com.xiaomi.channel.commonutils.logger.b.m14a("msgId is null when report activity lifecycle");
            } else {
                String packageName = context.getPackageName();
                if (TextUtils.isEmpty(packageName)) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("pkg is null when report activity lifecycle");
                    return;
                }
                ConcurrentHashMap<String, String> remove = this.f64a.remove(str);
                if (remove != null && !remove.isEmpty()) {
                    String m42a = b.m41a(context).m42a();
                    hf hfVar = new hf(str, false);
                    hfVar.c(gq.SDK_START_ACTIVITY_LIFECYCLE.f561a);
                    hfVar.b(m42a);
                    hfVar.d(packageName);
                    hfVar.f700a = new HashMap();
                    hfVar.f700a.putAll(remove);
                    u.a(context).a(hfVar, gg.Notification, false, false, null, true, packageName, m42a, true, false, an.p);
                }
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d("an error occurred in send lifecycle event : " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a  reason: collision with other method in class */
    public boolean m40a(Context context) {
        return !com.xiaomi.push.j.m591a(context) && com.xiaomi.push.j.m590a();
    }
}