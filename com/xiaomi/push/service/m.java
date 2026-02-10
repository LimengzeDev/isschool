package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.fh;
import com.xiaomi.push.ge;
import com.xiaomi.push.gk;
import com.xiaomi.push.gl;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class m {
    private static volatile m a;

    /* renamed from: a  reason: collision with other field name */
    private long f1009a;

    /* renamed from: a  reason: collision with other field name */
    private final Context f1010a;

    /* renamed from: a  reason: collision with other field name */
    private final SharedPreferences f1011a;

    /* renamed from: b  reason: collision with other field name */
    private final boolean f1017b;

    /* renamed from: c  reason: collision with other field name */
    private final boolean f1018c;

    /* renamed from: a  reason: collision with other field name */
    private final AtomicInteger f1013a = new AtomicInteger(0);

    /* renamed from: a  reason: collision with other field name */
    private String f1012a = null;

    /* renamed from: a  reason: collision with other field name */
    private volatile boolean f1014a = false;

    /* renamed from: b  reason: collision with other field name */
    private String f1015b = null;

    /* renamed from: b  reason: collision with other field name */
    private final AtomicInteger f1016b = new AtomicInteger(0);
    private final AtomicInteger c = new AtomicInteger(0);

    /* renamed from: a  reason: collision with other field name */
    private int f1008a = -1;
    private long b = -1;
    private final boolean d = m689g();

    /* renamed from: a  reason: collision with other method in class */
    public void m691a() {
    }

    private m(Context context) {
        this.f1010a = context;
        this.f1018c = com.xiaomi.push.j.m591a(context);
        this.f1017b = ah.a(context).a(gl.IntelligentHeartbeatSwitchBoolean.a(), true);
        SharedPreferences sharedPreferences = context.getSharedPreferences("hb_record", 0);
        this.f1011a = sharedPreferences;
        long currentTimeMillis = System.currentTimeMillis();
        if (sharedPreferences.getLong(a.c(), -1L) == -1) {
            sharedPreferences.edit().putLong(a.c(), currentTimeMillis).apply();
        }
        long j = sharedPreferences.getLong(a.i(), -1L);
        this.f1009a = j;
        if (j == -1) {
            this.f1009a = currentTimeMillis;
            sharedPreferences.edit().putLong(a.i(), currentTimeMillis).apply();
        }
    }

    public static m a(Context context) {
        if (a == null) {
            synchronized (m.class) {
                if (a == null) {
                    a = new m(context);
                }
            }
        }
        return a;
    }

    public synchronized void a(com.xiaomi.push.aw awVar) {
        if (m686d()) {
            String str = null;
            if (awVar != null) {
                if (awVar.a() == 0) {
                    String m122b = awVar.m122b();
                    if (!TextUtils.isEmpty(m122b) && !"UNKNOWN".equalsIgnoreCase(m122b)) {
                        str = "M-" + m122b;
                    }
                    b(str);
                    this.f1008a = 0;
                } else {
                    if (awVar.a() != 1 && awVar.a() != 6) {
                        b(null);
                        this.f1008a = -1;
                    }
                    b("WIFI-ID-UNKNOWN");
                    this.f1008a = 1;
                }
            } else {
                b(null);
                this.f1008a = -1;
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m692a(String str) {
        if (!TextUtils.isEmpty(str)) {
            e();
        }
        if (m686d() && !TextUtils.isEmpty(str)) {
            b("W-" + str);
        }
    }

    private void b(String str) {
        if ("WIFI-ID-UNKNOWN".equals(str)) {
            String str2 = this.f1012a;
            if (str2 == null || !str2.startsWith("W-")) {
                if (this.d) {
                    this.f1012a = "W-NETWORK_ID_WIFI_DEFAULT";
                } else {
                    this.f1012a = null;
                }
            }
        } else {
            this.f1012a = str;
        }
        int i = this.f1011a.getInt(a.a(this.f1012a), -1);
        long j = this.f1011a.getLong(a.b(this.f1012a), -1L);
        long currentTimeMillis = System.currentTimeMillis();
        if (i != -1) {
            if (j == -1) {
                this.f1011a.edit().putLong(a.b(this.f1012a), currentTimeMillis + d()).apply();
            } else if (currentTimeMillis > j) {
                this.f1011a.edit().remove(a.a(this.f1012a)).remove(a.b(this.f1012a)).apply();
            }
        }
        this.f1013a.getAndSet(0);
        if (TextUtils.isEmpty(this.f1012a) || a() != -1) {
            this.f1014a = false;
        } else {
            this.f1014a = true;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a(String.format("[HB] network changed, netid:%s, %s", this.f1012a, Boolean.valueOf(this.f1014a)));
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m694b() {
        if (m686d()) {
            f();
            if (this.f1014a && !TextUtils.isEmpty(this.f1012a) && this.f1012a.equals(this.f1015b)) {
                this.f1013a.getAndIncrement();
                com.xiaomi.channel.commonutils.logger.b.m14a("[HB] ping timeout count:" + this.f1013a);
                if (m684a()) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("[HB] change hb interval for net:" + this.f1012a);
                    c(this.f1012a);
                    this.f1014a = false;
                    this.f1013a.getAndSet(0);
                    d(this.f1012a);
                }
            }
        }
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m695c() {
        if (m686d()) {
            this.f1015b = this.f1012a;
        }
    }

    /* renamed from: d  reason: collision with other method in class */
    public void m696d() {
        if (m686d()) {
            g();
            if (this.f1014a) {
                this.f1013a.getAndSet(0);
            }
        }
    }

    public void a(int i) {
        this.f1011a.edit().putLong(a.j(), System.currentTimeMillis() + (i * 1000)).apply();
    }

    private long c() {
        return this.f1011a.getLong(a.j(), -1L);
    }

    /* renamed from: a  reason: collision with other method in class */
    private boolean m684a() {
        return this.f1013a.get() >= Math.max(ah.a(this.f1010a).a(gl.IntelligentHeartbeatNATCountInt.a(), 3), 3);
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m690a() {
        int a2;
        long b = fh.b();
        if (this.f1018c && !b() && ((ah.a(this.f1010a).a(gl.IntelligentHeartbeatSwitchBoolean.a(), true) || c() >= System.currentTimeMillis()) && (a2 = a()) != -1)) {
            b = a2;
        }
        if (!TextUtils.isEmpty(this.f1012a) && !"WIFI-ID-UNKNOWN".equals(this.f1012a) && this.f1008a == 1) {
            a(b < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        this.b = b;
        com.xiaomi.channel.commonutils.logger.b.m14a("[HB] ping interval:" + b);
        return b;
    }

    /* renamed from: b  reason: collision with other method in class */
    public long m693b() {
        return this.b;
    }

    private boolean b() {
        if (!TextUtils.isEmpty(this.f1012a)) {
            if (this.f1012a.startsWith("M-")) {
                if (!ah.a(this.f1010a).a(gl.IntelligentHeartbeatUseInMobileNetworkBoolean.a(), false)) {
                    return true;
                }
            } else if (this.f1012a.equals("W-NETWORK_ID_WIFI_DEFAULT") && !m689g()) {
                return true;
            }
        }
        return false;
    }

    private int a() {
        if (TextUtils.isEmpty(this.f1012a)) {
            return -1;
        }
        try {
            return this.f1011a.getInt(a.a(this.f1012a), -1);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private void c(String str) {
        if (a(str)) {
            this.f1011a.edit().putInt(a.a(str), 235000).apply();
            this.f1011a.edit().putLong(a.b(this.f1012a), System.currentTimeMillis() + d()).apply();
        }
    }

    private long d() {
        return ah.a(this.f1010a).a(gl.ShortHeartbeatEffectivePeriodMsLong.a(), 7776000000L);
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("W-") || str.startsWith("M-");
    }

    private void d(String str) {
        String str2;
        String str3;
        if (m685c() && !TextUtils.isEmpty(str)) {
            if (str.startsWith("W-")) {
                str2 = "W";
            } else if (!str.startsWith("M-")) {
                return;
            } else {
                str2 = "M";
            }
            String valueOf = String.valueOf(235000);
            String valueOf2 = String.valueOf(System.currentTimeMillis() / 1000);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(":::");
            sb.append(str2);
            sb.append(":::");
            sb.append(valueOf);
            sb.append(":::");
            sb.append(valueOf2);
            String string = this.f1011a.getString(a.f(), null);
            if (TextUtils.isEmpty(string)) {
                str3 = sb.toString();
            } else {
                str3 = string + "###" + sb.toString();
            }
            this.f1011a.edit().putString(a.f(), str3).apply();
        }
    }

    private void a(boolean z) {
        String e;
        if (m685c()) {
            int incrementAndGet = (z ? this.f1016b : this.c).incrementAndGet();
            Object[] objArr = new Object[2];
            objArr[0] = z ? "short" : "long";
            objArr[1] = Integer.valueOf(incrementAndGet);
            com.xiaomi.channel.commonutils.logger.b.b(String.format("[HB] %s ping interval count: %s", objArr));
            if (incrementAndGet >= 5) {
                if (z) {
                    e = a.d();
                } else {
                    e = a.e();
                }
                int i = this.f1011a.getInt(e, 0) + incrementAndGet;
                this.f1011a.edit().putInt(e, i).apply();
                Object[] objArr2 = new Object[2];
                objArr2[0] = z ? "short" : "long";
                objArr2[1] = Integer.valueOf(i);
                com.xiaomi.channel.commonutils.logger.b.m14a(String.format("[HB] accumulate %s hb count(%s) and write to file. ", objArr2));
                if (z) {
                    this.f1016b.set(0);
                } else {
                    this.c.set(0);
                }
            }
        }
    }

    private void e() {
        if (this.f1011a.getBoolean(a.a(), false)) {
            return;
        }
        this.f1011a.edit().putBoolean(a.a(), true).apply();
    }

    private void f() {
        String g;
        int i = this.f1008a;
        if (i == 0) {
            g = a.g();
        } else {
            g = i != 1 ? null : a.h();
        }
        if (TextUtils.isEmpty(g)) {
            return;
        }
        if (this.f1011a.getLong(a.i(), -1L) == -1) {
            this.f1009a = System.currentTimeMillis();
            this.f1011a.edit().putLong(a.i(), this.f1009a).apply();
        }
        this.f1011a.edit().putInt(g, this.f1011a.getInt(g, 0) + 1).apply();
    }

    private void g() {
        int i;
        String[] split;
        String[] split2;
        if (m685c()) {
            String string = this.f1011a.getString(a.f(), null);
            char c = 1;
            char c2 = 0;
            if (!TextUtils.isEmpty(string) && (split = string.split("###")) != null) {
                int i2 = 0;
                while (i2 < split.length) {
                    if (!TextUtils.isEmpty(split[i2]) && (split2 = split[i2].split(":::")) != null && split2.length >= 4) {
                        String str = split2[c2];
                        String str2 = split2[c];
                        String str3 = split2[2];
                        String str4 = split2[3];
                        HashMap hashMap = new HashMap();
                        hashMap.put("event", "change");
                        hashMap.put("model", com.xiaomi.push.k.a());
                        hashMap.put("net_type", str2);
                        hashMap.put("net_name", str);
                        hashMap.put("interval", str3);
                        hashMap.put("timestamp", str4);
                        a("category_hb_change", null, hashMap);
                        com.xiaomi.channel.commonutils.logger.b.m14a("[HB] report hb changed events.");
                    }
                    i2++;
                    c = 1;
                    c2 = 0;
                }
                this.f1011a.edit().remove(a.f()).apply();
            }
            if (this.f1011a.getBoolean(a.a(), false)) {
                long j = this.f1011a.getLong(a.b(), 0L);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - j > 1296000000) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("event", "support");
                    hashMap2.put("model", com.xiaomi.push.k.a());
                    hashMap2.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
                    a("category_hb_change", null, hashMap2);
                    com.xiaomi.channel.commonutils.logger.b.m14a("[HB] report support wifi digest events.");
                    this.f1011a.edit().putLong(a.b(), currentTimeMillis).apply();
                }
            }
            if (m687e()) {
                int i3 = this.f1011a.getInt(a.d(), 0);
                int i4 = this.f1011a.getInt(a.e(), 0);
                if (i3 > 0 || i4 > 0) {
                    long j2 = this.f1011a.getLong(a.c(), -1L);
                    String valueOf = String.valueOf(235000);
                    String valueOf2 = String.valueOf(j2);
                    String valueOf3 = String.valueOf(System.currentTimeMillis());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("interval", valueOf);
                        jSONObject.put("c_short", String.valueOf(i3));
                        jSONObject.put("c_long", String.valueOf(i4));
                        jSONObject.put(ISKeyConstant.CHAT_KEY_HONGBAO_COUNT, String.valueOf(i3 + i4));
                        jSONObject.put("start_time", valueOf2);
                        jSONObject.put("end_time", valueOf3);
                        String jSONObject2 = jSONObject.toString();
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put("event", "long_and_short_hb_count");
                        a("category_hb_count", jSONObject2, hashMap3);
                        com.xiaomi.channel.commonutils.logger.b.m14a("[HB] report short/long hb count events.");
                    } catch (Throwable unused) {
                    }
                }
                this.f1011a.edit().putInt(a.d(), 0).putInt(a.e(), 0).putLong(a.c(), System.currentTimeMillis()).apply();
            }
            if (m688f()) {
                String valueOf4 = String.valueOf(this.f1009a);
                String valueOf5 = String.valueOf(System.currentTimeMillis());
                int i5 = this.f1011a.getInt(a.g(), 0);
                if (i5 > 0) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("net_type", "M");
                        jSONObject3.put("ptc", i5);
                        jSONObject3.put("start_time", valueOf4);
                        jSONObject3.put("end_time", valueOf5);
                        String jSONObject4 = jSONObject3.toString();
                        HashMap hashMap4 = new HashMap();
                        hashMap4.put("event", "ptc_event");
                        a("category_lc_ptc", jSONObject4, hashMap4);
                        com.xiaomi.channel.commonutils.logger.b.m14a("[HB] report ping timeout count events of mobile network.");
                        this.f1011a.edit().putInt(a.g(), 0).apply();
                    } catch (Throwable unused2) {
                        i = 0;
                        this.f1011a.edit().putInt(a.g(), 0).apply();
                    }
                }
                i = 0;
                int i6 = this.f1011a.getInt(a.h(), i);
                if (i6 > 0) {
                    try {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("net_type", "W");
                        jSONObject5.put("ptc", i6);
                        jSONObject5.put("start_time", valueOf4);
                        jSONObject5.put("end_time", valueOf5);
                        String jSONObject6 = jSONObject5.toString();
                        HashMap hashMap5 = new HashMap();
                        hashMap5.put("event", "ptc_event");
                        a("category_lc_ptc", jSONObject6, hashMap5);
                        com.xiaomi.channel.commonutils.logger.b.m14a("[HB] report ping timeout count events of wifi network.");
                    } catch (Throwable unused3) {
                    }
                    this.f1011a.edit().putInt(a.h(), 0).apply();
                }
                this.f1009a = System.currentTimeMillis();
                this.f1011a.edit().putLong(a.i(), this.f1009a).apply();
            }
        }
    }

    private void a(String str, String str2, Map<String, String> map) {
        gk gkVar = new gk();
        gkVar.d(str);
        gkVar.c("hb_name");
        gkVar.a("hb_channel");
        gkVar.a(1L);
        gkVar.b(str2);
        gkVar.a(false);
        gkVar.b(System.currentTimeMillis());
        gkVar.g(this.f1010a.getPackageName());
        gkVar.e("com.xiaomi.xmsf");
        if (map == null) {
            map = new HashMap<>();
        }
        String str3 = null;
        p m708a = q.m708a(this.f1010a);
        if (m708a != null && !TextUtils.isEmpty(m708a.f1031a)) {
            String[] split = m708a.f1031a.split("@");
            if (split.length > 0) {
                str3 = split[0];
            }
        }
        map.put("uuid", str3);
        map.put("model", com.xiaomi.push.k.a());
        Context context = this.f1010a;
        map.put("avc", String.valueOf(com.xiaomi.push.g.a(context, context.getPackageName())));
        map.put("pvc", String.valueOf((int) BuildConfig.VERSION_CODE));
        map.put("cvc", String.valueOf(48));
        gkVar.a(map);
        ge a2 = ge.a(this.f1010a);
        if (a2 != null) {
            a2.a(gkVar, this.f1010a.getPackageName());
        }
    }

    /* renamed from: c  reason: collision with other method in class */
    private boolean m685c() {
        return m686d() && ah.a(this.f1010a).a(gl.IntelligentHeartbeatDataCollectSwitchBoolean.a(), true) && com.xiaomi.push.n.China.name().equals(b.a(this.f1010a).a());
    }

    /* renamed from: d  reason: collision with other method in class */
    private boolean m686d() {
        return this.f1018c && (this.f1017b || this.d || ((c() > System.currentTimeMillis() ? 1 : (c() == System.currentTimeMillis() ? 0 : -1)) >= 0));
    }

    /* renamed from: e  reason: collision with other method in class */
    private boolean m687e() {
        long j = this.f1011a.getLong(a.c(), -1L);
        if (j == -1) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        return j > currentTimeMillis || currentTimeMillis - j >= 259200000;
    }

    /* renamed from: f  reason: collision with other method in class */
    private boolean m688f() {
        if (this.f1009a == -1) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f1009a;
        return j > currentTimeMillis || currentTimeMillis - j >= 259200000;
    }

    /* renamed from: g  reason: collision with other method in class */
    private boolean m689g() {
        return ah.a(this.f1010a).a(gl.IntelligentHeartbeatForUnsupportWifiDigestBoolean.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        public static String a() {
            return "support_wifi_digest";
        }

        public static String b() {
            return "record_support_wifi_digest_reported_time";
        }

        public static String c() {
            return "record_hb_count_start";
        }

        public static String d() {
            return "record_short_hb_count";
        }

        public static String e() {
            return "record_long_hb_count";
        }

        public static String f() {
            return "record_hb_change";
        }

        public static String g() {
            return "record_mobile_ptc";
        }

        public static String h() {
            return "record_wifi_ptc";
        }

        public static String i() {
            return "record_ptc_start";
        }

        public static String j() {
            return "keep_short_hb_effective_time";
        }

        public static String a(String str) {
            return String.format("HB_%s", str);
        }

        public static String b(String str) {
            return String.format("HB_dead_time_%s", str);
        }
    }
}