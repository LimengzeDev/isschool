package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class b {
    private static volatile b a;

    /* renamed from: a  reason: collision with other field name */
    private Context f72a;

    /* renamed from: a  reason: collision with other field name */
    private a f73a;

    /* renamed from: a  reason: collision with other field name */
    String f74a;

    /* renamed from: a  reason: collision with other field name */
    private Map<String, a> f75a;

    /* renamed from: a  reason: collision with other method in class */
    public static b m41a(Context context) {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b(context);
                }
            }
        }
        return a;
    }

    private b(Context context) {
        this.f72a = context;
        c();
    }

    private void c() {
        this.f73a = new a(this.f72a);
        this.f75a = new HashMap();
        SharedPreferences a2 = a(this.f72a);
        this.f73a.f77a = a2.getString("appId", null);
        this.f73a.b = a2.getString("appToken", null);
        this.f73a.c = a2.getString("regId", null);
        this.f73a.d = a2.getString("regSec", null);
        this.f73a.e = a2.getString("vName", null);
        this.f73a.f78a = a2.getBoolean("valid", true);
        this.f73a.f79b = a2.getBoolean("paused", false);
        this.f73a.a = a2.getInt("envType", 1);
        this.f73a.f = a2.getString("regResource", null);
        this.f73a.g = a2.getString("appRegion", null);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m45a() {
        Context context = this.f72a;
        return !TextUtils.equals(com.xiaomi.push.g.m412a(context, context.getPackageName()), this.f73a.e);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m44a(String str) {
        SharedPreferences.Editor edit = a(this.f72a).edit();
        edit.putString("vName", str);
        edit.commit();
        this.f73a.e = str;
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m48b() {
        if (this.f73a.m55a()) {
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("Don't send message before initialization succeeded!");
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m42a() {
        return this.f73a.f77a;
    }

    public String b() {
        return this.f73a.b;
    }

    /* renamed from: c  reason: collision with other method in class */
    public String m49c() {
        return this.f73a.c;
    }

    public String d() {
        return this.f73a.d;
    }

    public String e() {
        return this.f73a.f;
    }

    public boolean a(String str, String str2) {
        return this.f73a.m56a(str, str2);
    }

    public String f() {
        return this.f73a.g;
    }

    public void a(String str, String str2, String str3) {
        this.f73a.a(str, str2, str3);
    }

    public void b(String str, String str2, String str3) {
        this.f73a.b(str, str2, str3);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m43a() {
        this.f73a.m54a();
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m50c() {
        return this.f73a.m55a();
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m51d() {
        return (TextUtils.isEmpty(this.f73a.f77a) || TextUtils.isEmpty(this.f73a.b) || TextUtils.isEmpty(this.f73a.c) || TextUtils.isEmpty(this.f73a.d)) ? false : true;
    }

    public a a(String str) {
        if (this.f75a.containsKey(str)) {
            return this.f75a.get(str);
        }
        String str2 = "hybrid_app_info_" + str;
        SharedPreferences a2 = a(this.f72a);
        if (a2.contains(str2)) {
            a a3 = a.a(this.f72a, a2.getString(str2, ""));
            this.f75a.put(str2, a3);
            return a3;
        }
        return null;
    }

    public void a(String str, a aVar) {
        this.f75a.put(str, aVar);
        String a2 = a.a(aVar);
        a(this.f72a).edit().putString("hybrid_app_info_" + str, a2).commit();
    }

    public void b(String str) {
        this.f75a.remove(str);
        a(this.f72a).edit().remove("hybrid_app_info_" + str).commit();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m46a(String str, String str2, String str3) {
        a a2 = a(str3);
        return a2 != null && TextUtils.equals(str, a2.f77a) && TextUtils.equals(str2, a2.b);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {

        /* renamed from: a  reason: collision with other field name */
        private Context f76a;

        /* renamed from: a  reason: collision with other field name */
        public String f77a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;

        /* renamed from: a  reason: collision with other field name */
        public boolean f78a = true;

        /* renamed from: b  reason: collision with other field name */
        public boolean f79b = false;
        public int a = 1;

        public a(Context context) {
            this.f76a = context;
        }

        public void a(String str, String str2, String str3) {
            this.f77a = str;
            this.b = str2;
            this.f = str3;
            SharedPreferences.Editor edit = b.a(this.f76a).edit();
            edit.putString("appId", this.f77a);
            edit.putString("appToken", str2);
            edit.putString("regResource", str3);
            edit.commit();
        }

        public void b(String str, String str2, String str3) {
            this.c = str;
            this.d = str2;
            this.e = a();
            this.f78a = true;
            this.g = str3;
            SharedPreferences.Editor edit = b.a(this.f76a).edit();
            edit.putString("regId", str);
            edit.putString("regSec", str2);
            edit.putString("vName", a());
            edit.putBoolean("valid", true);
            edit.putString("appRegion", str3);
            edit.commit();
        }

        public void c(String str, String str2, String str3) {
            this.f77a = str;
            this.b = str2;
            this.f = str3;
        }

        public void a(String str, String str2) {
            this.c = str;
            this.d = str2;
            this.e = a();
            this.f78a = true;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m56a(String str, String str2) {
            boolean equals = TextUtils.equals(this.f77a, str);
            boolean equals2 = TextUtils.equals(this.b, str2);
            boolean z = !TextUtils.isEmpty(this.c);
            boolean z2 = !TextUtils.isEmpty(this.d);
            boolean z3 = equals && equals2 && z && z2;
            if (!z3) {
                com.xiaomi.channel.commonutils.logger.b.e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s", Boolean.valueOf(equals), Boolean.valueOf(equals2), Boolean.valueOf(z), Boolean.valueOf(z2)));
            }
            return z3;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m55a() {
            return m56a(this.f77a, this.b);
        }

        private String a() {
            Context context = this.f76a;
            return com.xiaomi.push.g.m412a(context, context.getPackageName());
        }

        /* renamed from: a  reason: collision with other method in class */
        public void m54a() {
            b.a(this.f76a).edit().clear().commit();
            this.f77a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f78a = false;
            this.f79b = false;
            this.g = null;
            this.a = 1;
        }

        public void a(boolean z) {
            this.f79b = z;
        }

        public void a(int i) {
            this.a = i;
        }

        public void b() {
            this.f78a = false;
            b.a(this.f76a).edit().putBoolean("valid", this.f78a).commit();
        }

        public static a a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(context);
                aVar.f77a = jSONObject.getString("appId");
                aVar.b = jSONObject.getString("appToken");
                aVar.c = jSONObject.getString("regId");
                aVar.d = jSONObject.getString("regSec");
                aVar.e = jSONObject.getString("vName");
                aVar.f78a = jSONObject.getBoolean("valid");
                aVar.f79b = jSONObject.getBoolean("paused");
                aVar.a = jSONObject.getInt("envType");
                aVar.f = jSONObject.getString("regResource");
                return aVar;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        public static String a(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", aVar.f77a);
                jSONObject.put("appToken", aVar.b);
                jSONObject.put("regId", aVar.c);
                jSONObject.put("regSec", aVar.d);
                jSONObject.put("vName", aVar.e);
                jSONObject.put("valid", aVar.f78a);
                jSONObject.put("paused", aVar.f79b);
                jSONObject.put("envType", aVar.a);
                jSONObject.put("regResource", aVar.f);
                return jSONObject.toString();
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }
    }

    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m47b() {
        this.f73a.b();
    }

    /* renamed from: e  reason: collision with other method in class */
    public boolean m52e() {
        return this.f73a.f79b;
    }

    public int a() {
        return this.f73a.a;
    }

    public void a(boolean z) {
        this.f73a.a(z);
        a(this.f72a).edit().putBoolean("paused", z).commit();
    }

    public void a(int i) {
        this.f73a.a(i);
        a(this.f72a).edit().putInt("envType", i).commit();
    }

    /* renamed from: f  reason: collision with other method in class */
    public boolean m53f() {
        return !this.f73a.f78a;
    }
}