package com.xiaomi.push;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;

public class bi implements Runnable {
    private bi() {
    }

    public static void a(Context context) {
        if (context == null || !"com.xiaomi.xmsf".equals(context.getPackageName())) {
            return;
        }
        a aVar = new a(context);
        if (aVar.m148a()) {
            new Thread(new bi()).start();
            aVar.m147a();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class a {
        public SharedPreferences a;

        /* renamed from: a  reason: collision with other field name */
        private final String f178a = "dc_job_result_time_26";

        public a(Context context) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
            this.a = sharedPreferences;
            long j = sharedPreferences.getLong("dc_job_result_time_26", 0L);
            if (j <= 0 || j - System.currentTimeMillis() > 259200000) {
                this.a.edit().putLong("dc_job_result_time_26", a()).apply();
            }
        }

        private a() {
        }

        private long a() {
            long currentTimeMillis = System.currentTimeMillis();
            Random random = new Random(currentTimeMillis);
            return (((currentTimeMillis / 86400000) + 1) * 86400000) + (random.nextInt(3) * 86400000) + random.nextInt(46800000);
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m148a() {
            return System.currentTimeMillis() - this.a.getLong("dc_job_result_time_26", 0L) > 0;
        }

        /* renamed from: a  reason: collision with other method in class */
        public void m147a() {
            long j = this.a.getLong("dc_job_result_time_26", 0L);
            long currentTimeMillis = System.currentTimeMillis() - j;
            if (currentTimeMillis >= 0) {
                this.a.edit().putLong("dc_job_result_time_26", j + (((currentTimeMillis / 259200000) + 1) * 259200000)).apply();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01a1 A[Catch: Exception -> 0x01d1, TRY_LEAVE, TryCatch #4 {Exception -> 0x01d1, blocks: (B:52:0x0199, B:54:0x01a1), top: B:82:0x0199 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        be beVar;
        Exception exc;
        int size;
        String str;
        String str2;
        be beVar2;
        Iterator<Map.Entry<String, ?>> it;
        bg bgVar;
        bh bhVar;
        List<NotificationChannel> m652a;
        String str3;
        bg bgVar2;
        String str4 = "mipush_";
        String str5 = "com.xiaomi.xmsf";
        final Context m603a = s.m603a();
        if (m603a != null) {
            be beVar3 = new be();
            bd bdVar = new bd(50L, 1000L);
            try {
                Map<String, ?> all = s.m603a().getSharedPreferences("pref_registered_pkg_names", 0).getAll();
                if (all == null || all.isEmpty()) {
                    beVar = beVar3;
                } else {
                    Set<String> keySet = all.keySet();
                    if (keySet.contains("com.xiaomi.xmsf")) {
                        try {
                            size = keySet.size() - 1;
                        } catch (Exception e) {
                            exc = e;
                            beVar = beVar3;
                        }
                    } else {
                        size = keySet.size();
                    }
                    beVar3.a(size);
                    bh bhVar2 = new bh();
                    bhVar2.put("c", beVar3.m145a());
                    Set<Map.Entry<String, ?>> entrySet = all.entrySet();
                    bg bgVar3 = new bg();
                    Iterator<Map.Entry<String, ?>> it2 = entrySet.iterator();
                    bg bgVar4 = bgVar3;
                    while (it2.hasNext()) {
                        Map.Entry<String, ?> next = it2.next();
                        final String key = next.getKey();
                        String str6 = (String) next.getValue();
                        try {
                            if (!TextUtils.isEmpty(key)) {
                                if (!str5.equals(key) && !TextUtils.isEmpty(str6)) {
                                    bh bhVar3 = new bh();
                                    bhVar3.put("a", str6);
                                    bhVar3.put(NotifyType.SOUND, (String) bdVar.a(new Callable<String>() { // from class: com.xiaomi.push.bi.1
                                        @Override // java.util.concurrent.Callable
                                        /* renamed from: a */
                                        public String call() {
                                            return String.valueOf(com.xiaomi.push.service.a.a(m603a, key));
                                        }
                                    }));
                                    if (Build.VERSION.SDK_INT < 26 || (m652a = com.xiaomi.push.service.af.a(m603a, key).m652a()) == null || m652a.isEmpty()) {
                                        str = str4;
                                        str2 = str5;
                                        beVar2 = beVar3;
                                        it = it2;
                                        bhVar = bhVar2;
                                    } else {
                                        bg bgVar5 = new bg();
                                        str2 = str5;
                                        it = it2;
                                        bhVar = bhVar2;
                                        beVar3.b(m652a.size());
                                        Iterator<NotificationChannel> it3 = m652a.iterator();
                                        while (it3.hasNext()) {
                                            final NotificationChannel next2 = it3.next();
                                            String id = next2.getId();
                                            bh bhVar4 = new bh();
                                            Iterator<NotificationChannel> it4 = it3;
                                            be beVar4 = beVar3;
                                            if (id.startsWith(str4)) {
                                                bgVar2 = bgVar4;
                                                try {
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(str4);
                                                    sb.append(key);
                                                    str3 = str4;
                                                    sb.append("_");
                                                    String replace = id.replace(sb.toString(), "");
                                                    bhVar4.put("t", 1);
                                                    bhVar4.put("c", replace);
                                                    continue;
                                                } catch (Exception e2) {
                                                    exc = e2;
                                                    beVar = beVar4;
                                                }
                                            } else {
                                                str3 = str4;
                                                bgVar2 = bgVar4;
                                                if (id.startsWith("mipush|")) {
                                                    String replace2 = id.replace("mipush|" + key + "|", "");
                                                    bhVar4.put("t", 2);
                                                    bhVar4.put("c", replace2);
                                                    continue;
                                                } else {
                                                    continue;
                                                }
                                            }
                                            bhVar4.put(NotifyType.SOUND, (String) bdVar.a(new Callable() { // from class: com.xiaomi.push.bi.2
                                                @Override // java.util.concurrent.Callable
                                                /* renamed from: a */
                                                public String call() {
                                                    return String.valueOf(com.xiaomi.push.service.f.a(m603a, key, next2));
                                                }
                                            }));
                                            bgVar5.put(bhVar4);
                                            bgVar4 = bgVar2;
                                            it3 = it4;
                                            beVar3 = beVar4;
                                            str4 = str3;
                                        }
                                        str = str4;
                                        beVar2 = beVar3;
                                        bhVar3.put("c", bgVar5);
                                        bgVar4 = bgVar4;
                                    }
                                    bgVar4.put(bhVar3);
                                    bhVar2 = bhVar;
                                    bhVar2.put("d", bgVar4);
                                    bgVar = bgVar4;
                                    if (bhVar2.a() <= 30720) {
                                        beVar2.m146a();
                                        beVar = beVar2;
                                        try {
                                            beVar.c(bhVar2.a());
                                            a(m603a, bhVar2, beVar);
                                            bh bhVar5 = new bh();
                                            bhVar5.put("c", beVar.m145a());
                                            bhVar2 = bhVar5;
                                            bgVar = new bg();
                                        } catch (Exception e3) {
                                            e = e3;
                                            exc = e;
                                            a(beVar, bdVar, exc);
                                        }
                                    } else {
                                        beVar = beVar2;
                                    }
                                    beVar3 = beVar;
                                    str5 = str2;
                                    it2 = it;
                                    str4 = str;
                                    bgVar4 = bgVar;
                                }
                            }
                            if (bhVar2.a() <= 30720) {
                            }
                            beVar3 = beVar;
                            str5 = str2;
                            it2 = it;
                            str4 = str;
                            bgVar4 = bgVar;
                        } catch (Exception e4) {
                            e = e4;
                            beVar = beVar2;
                            exc = e;
                            a(beVar, bdVar, exc);
                        }
                        str = str4;
                        str2 = str5;
                        beVar2 = beVar3;
                        it = it2;
                        bgVar = bgVar4;
                    }
                    beVar = beVar3;
                    if (bgVar4.length() > 0) {
                        beVar.m146a();
                        beVar.c(bhVar2.a());
                        a(m603a, bhVar2, beVar);
                    }
                }
                exc = null;
            } catch (Exception e5) {
                e = e5;
                beVar = beVar3;
            }
            a(beVar, bdVar, exc);
        }
    }

    private void a(be beVar, bd bdVar, Exception exc) {
        HashMap hashMap = new HashMap();
        String m709a = com.xiaomi.push.service.q.m709a(s.m603a());
        if (!TextUtils.isEmpty(m709a)) {
            hashMap.put("uuid", m709a);
        }
        hashMap.put("appCount", Long.valueOf(beVar.m145a()));
        hashMap.put("channels", Long.valueOf(beVar.b()));
        hashMap.put("packCount", Long.valueOf(beVar.c()));
        hashMap.put("totalSize", Long.valueOf(beVar.d()));
        hashMap.put("isBatch", Integer.valueOf(beVar.a()));
        hashMap.put("maxCallTime", Long.valueOf(bdVar.a()));
        hashMap.put("minCallTime", Long.valueOf(bdVar.b()));
        hashMap.put("callAvg", Long.valueOf(bdVar.c()));
        hashMap.put("duration", Long.valueOf(bdVar.d()));
        if (exc != null) {
            hashMap.put("exception", exc.toString());
        }
        ei.a().a("app_switch_upload", hashMap);
    }

    private void a(Context context, bh bhVar, be beVar) {
        gk gkVar = new gk();
        gkVar.d("category_app_channel_info");
        gkVar.c("app_channel_info");
        gkVar.b(bhVar.toString());
        gkVar.a(false);
        gkVar.a(1L);
        gkVar.a("xmsf_channel");
        gkVar.b(System.currentTimeMillis());
        gkVar.g("com.xiaomi.xmsf");
        gkVar.e("com.xiaomi.xmsf");
        gkVar.f(com.xiaomi.push.service.az.a());
        com.xiaomi.push.service.ba.a(context, gkVar);
    }
}