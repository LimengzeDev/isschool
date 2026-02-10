package com.mob.tools.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import com.mob.commons.CSCenter;
import com.mob.commons.s;
import com.mob.commons.x;
import com.mob.commons.y;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.FileUtils;
import com.mob.tools.utils.MobPersistence;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class i implements com.mob.tools.b.a {
    private Context d;
    private b e;
    private volatile Set<String> f = new HashSet();
    private ConcurrentHashMap<String, Object> a = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Integer> b = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Long> c = new ConcurrentHashMap<>();

    private void h(String str) {
    }

    public i(Context context) {
        this.d = context;
        this.e = b.a(context);
        com.mob.tools.utils.h.a();
    }

    @Override // com.mob.tools.b.a
    public boolean a() {
        return ((Boolean) b("ird", new a<Boolean>(false) { // from class: com.mob.tools.b.i.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return (bool == null || !bool.booleanValue()) ? 180000L : 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.a());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean b() {
        return ((Boolean) b("cx0", new a<Boolean>(false) { // from class: com.mob.tools.b.i.12
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return (bool == null || !bool.booleanValue()) ? 180000L : 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.H());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean c() {
        return ((Boolean) b("pd0", new a<Boolean>(false) { // from class: com.mob.tools.b.i.23
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.I());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean d() {
        return ((Boolean) a("dee", new a<Boolean>(false) { // from class: com.mob.tools.b.i.34
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.N());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean e() {
        return this.e.M();
    }

    @Override // com.mob.tools.b.a
    public boolean f() {
        return ((Boolean) a("ua0", new a<Boolean>(false) { // from class: com.mob.tools.b.i.45
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.L());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean g() {
        return ((Boolean) a("dee1", new a<Boolean>(false) { // from class: com.mob.tools.b.i.56
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.K());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean h() {
        return ((Boolean) a("uee", new a<Boolean>(false) { // from class: com.mob.tools.b.i.66
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.J());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean i() {
        return ((Boolean) a("wpy", new a<Boolean>(false) { // from class: com.mob.tools.b.i.67
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.O());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String j() {
        return (String) b("agi", new a<String>(null) { // from class: com.mob.tools.b.i.68
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.u();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String a(boolean z) {
        HashMap<String, Object> e = e(z);
        if (e != null) {
            return (String) e.get("ssmt");
        }
        return null;
    }

    @Override // com.mob.tools.b.a
    public String b(boolean z) {
        HashMap<String, Object> e = e(z);
        if (e != null) {
            return (String) e.get("bsmt");
        }
        return null;
    }

    @Override // com.mob.tools.b.a
    public String c(boolean z) {
        return (String) b("car", new a<String>(null) { // from class: com.mob.tools.b.i.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.l();
            }
        }, z);
    }

    @Override // com.mob.tools.b.a
    public String d(boolean z) {
        return (String) b("cne", new a<String>(null) { // from class: com.mob.tools.b.i.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.m();
            }
        }, z);
    }

    @Override // com.mob.tools.b.a
    public String k() {
        return (String) b("mvn", new a<String>(null) { // from class: com.mob.tools.b.i.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.G();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String l() {
        return (String) b("mol", new a<String>(null) { // from class: com.mob.tools.b.i.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.b();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String m() {
        return (String) b("mar", new a<String>(null) { // from class: com.mob.tools.b.i.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.c();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String n() {
        return (String) b("brd", new a<String>(null) { // from class: com.mob.tools.b.i.7
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.W();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String o() {
        return (String) b("dte", new a<String>(null) { // from class: com.mob.tools.b.i.8
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.w();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public Object p() {
        return b("gtecloc", new a<Object>(null) { // from class: com.mob.tools.b.i.9
            @Override // com.mob.tools.b.i.a
            protected long a(Object obj) {
                return 180000L;
            }

            @Override // com.mob.tools.b.i.a
            protected Object b() throws Throwable {
                return i.this.e.an();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> q() {
        return (ArrayList) b("bsnbcl", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: com.mob.tools.b.i.10
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public ArrayList<HashMap<String, Object>> b() throws Throwable {
                return i.this.e.v();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> r() {
        return e(false);
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> e(boolean z) {
        return (HashMap) b("crtwfo", new a<HashMap<String, Object>>(null) { // from class: com.mob.tools.b.i.11
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(HashMap<String, Object> hashMap) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public HashMap<String, Object> b() throws Throwable {
                return i.this.e.y();
            }
        }, z);
    }

    @Override // com.mob.tools.b.a
    public int s() {
        return ((Integer) b("ovit", new a<Integer>(-1) { // from class: com.mob.tools.b.i.13
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Integer num) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.f());
            }
        })).intValue();
    }

    @Override // com.mob.tools.b.a
    public String t() {
        return (String) b("ovne", new a<String>(null) { // from class: com.mob.tools.b.i.14
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.g();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String u() {
        return (String) b("ole", new a<String>(null) { // from class: com.mob.tools.b.i.15
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.h();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String v() {
        return (String) b("ocy", new a<String>(null) { // from class: com.mob.tools.b.i.16
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.j();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> w() {
        return (HashMap) b("cio0", new a<HashMap<String, Object>>(null) { // from class: com.mob.tools.b.i.17
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(HashMap<String, Object> hashMap) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public HashMap<String, Object> b() throws Throwable {
                return i.this.e.B();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public ArrayList<ArrayList<String>> x() {
        return (ArrayList) b("tdio", new a<ArrayList<ArrayList<String>>>(null) { // from class: com.mob.tools.b.i.18
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(ArrayList<ArrayList<String>> arrayList) {
                return 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public ArrayList<ArrayList<String>> b() throws Throwable {
                return i.this.e.C();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String y() {
        return (String) b("qkl", new a<String>(null) { // from class: com.mob.tools.b.i.19
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return "0".equals(str) ? 86400000L : 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.D();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, HashMap<String, Long>> z() {
        return (HashMap) b("siio", new a<HashMap<String, HashMap<String, Long>>>(null) { // from class: com.mob.tools.b.i.20
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(HashMap<String, HashMap<String, Long>> hashMap) {
                return 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public HashMap<String, HashMap<String, Long>> b() throws Throwable {
                return i.this.e.E();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Long> A() {
        return (HashMap) b("meio", new a<HashMap<String, Long>>(null) { // from class: com.mob.tools.b.i.21
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(HashMap<String, Long> hashMap) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public HashMap<String, Long> b() throws Throwable {
                return i.this.e.F();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String B() {
        return (String) b("ale", new a<String>(null) { // from class: com.mob.tools.b.i.22
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.i();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String C() {
        return (String) b("sse", new a<String>(null) { // from class: com.mob.tools.b.i.24
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.k();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String D() {
        return com.mob.commons.d.i() ? f(false) : "forbid";
    }

    @Override // com.mob.tools.b.a
    public String f(boolean z) {
        return (String) b("nte", new a<String>(null) { // from class: com.mob.tools.b.i.25
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.n();
            }
        }, z);
    }

    @Override // com.mob.tools.b.a
    public String E() {
        String lowerCase = D().toLowerCase();
        if (TextUtils.isEmpty(lowerCase) || s.a("004e)dk+ef").equals(lowerCase)) {
            return s.a("004eWdk,ef");
        }
        if (lowerCase.startsWith(s.a("002Ohiej")) || lowerCase.startsWith(s.a("002Bhlej")) || lowerCase.startsWith(s.a("0023jfej")) || lowerCase.startsWith(s.a("002<heej"))) {
            return s.a("004cfgg");
        }
        if (lowerCase.startsWith(s.a("004[fgdiefdi")) || "forbid".equals(lowerCase)) {
            return s.a("004Bfgdiefdi");
        }
        return s.a("005=dk;ihf$dj");
    }

    @Override // com.mob.tools.b.a
    public String F() {
        String lowerCase = D().toLowerCase();
        if (TextUtils.isEmpty(lowerCase) || s.a("004e=dkJef").equals(lowerCase)) {
            return s.a("004eZdk[ef");
        }
        if (lowerCase.startsWith(s.a("004)fgdiefdi"))) {
            return s.a("004=fgdiefdi");
        }
        if (lowerCase.startsWith(s.a("002Zhiej"))) {
            return s.a("002>hiej");
        }
        if (lowerCase.startsWith(s.a("002Yhlej"))) {
            return s.a("002Ihlej");
        }
        if (lowerCase.startsWith(s.a("0024jfej"))) {
            return s.a("002Ojfej");
        }
        if (lowerCase.startsWith(s.a("002!heej"))) {
            return s.a("002Rheej");
        }
        return lowerCase.startsWith(s.a("009TffFgZdg5fiQdkdk(ih")) ? s.a("009VffGg5dg$fiMdkdkRih") : lowerCase;
    }

    @Override // com.mob.tools.b.a
    public boolean G() {
        String E = E();
        return s.a("004Yfgdiefdi").equals(E) || s.a("004cfgg").equals(E);
    }

    @Override // com.mob.tools.b.a
    public int H() {
        return ((Integer) b("dtnttp", new a<Integer>(-1) { // from class: com.mob.tools.b.i.26
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Integer num) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.V());
            }
        })).intValue();
    }

    @Override // com.mob.tools.b.a
    public String I() {
        return (String) b("tize", new a<String>(null) { // from class: com.mob.tools.b.i.27
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.Q();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String J() {
        return (String) b("flvr", new a<String>(null) { // from class: com.mob.tools.b.i.28
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.R();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String K() {
        return (String) b("babd", new a<String>(null) { // from class: com.mob.tools.b.i.29
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.S();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String L() {
        return (String) b("bfsp", new a<String>(null) { // from class: com.mob.tools.b.i.30
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.T();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String M() {
        return (String) b("bopm", new a<String>(null) { // from class: com.mob.tools.b.i.31
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.U();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String N() {
        if (CSCenter.getInstance().isIpAddressEnable()) {
            if (com.mob.commons.d.i()) {
                try {
                    Enumeration<NetworkInterface> a2 = e.a(this.d).a();
                    while (a2.hasMoreElements()) {
                        Enumeration<InetAddress> a3 = e.a(this.d).a(a2.nextElement());
                        while (a3.hasMoreElements()) {
                            InetAddress nextElement = a3.nextElement();
                            if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                                return nextElement.getHostAddress();
                            }
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    MobLog.getInstance().w(th);
                    return null;
                }
            }
            return "0.0.0.0";
        }
        return CSCenter.getInstance().getIpAddress();
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> a(boolean z, boolean z2) {
        synchronized ("giafce") {
            ArrayList<HashMap<String, String>> i = i(z2);
            if (z) {
                return this.e.a(i, 0);
            }
            return this.e.a(i, 1);
        }
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> O() {
        return i(false);
    }

    private ArrayList<HashMap<String, String>> i(boolean z) {
        ArrayList<HashMap<String, String>> arrayList;
        synchronized ("gal") {
            arrayList = (ArrayList) b("gal", new a<ArrayList<HashMap<String, String>>>(null) { // from class: com.mob.tools.b.i.32
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.mob.tools.b.i.a
                public long a(ArrayList<HashMap<String, String>> arrayList2) {
                    Calendar calendar = Calendar.getInstance();
                    long a2 = i.this.a(calendar) - calendar.getTimeInMillis();
                    if (a2 > 0) {
                        return a2;
                    }
                    return 86400000L;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.mob.tools.b.i.a
                /* renamed from: a */
                public ArrayList<HashMap<String, String>> b() throws Throwable {
                    return i.this.e.s();
                }
            }, z);
        }
        return arrayList;
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> P() {
        ArrayList<HashMap<String, String>> a2;
        synchronized ("gsl") {
            a2 = this.e.a(i(false), 2);
        }
        return a2;
    }

    @Override // com.mob.tools.b.a
    public Location a(int i, int i2, boolean z) {
        List a2 = a(i, i2, z, false);
        if (a2 == null || a2.isEmpty()) {
            return null;
        }
        return (Location) a2.get(a2.size() - 1);
    }

    @Override // com.mob.tools.b.a
    public String a(String str) {
        return this.e.a(str);
    }

    @Override // com.mob.tools.b.a
    public String Q() {
        return (String) b("deky", new a<String>(null) { // from class: com.mob.tools.b.i.33
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.a(false);
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String g(boolean z) {
        return this.e.a(z);
    }

    @Override // com.mob.tools.b.a
    public boolean b(String str) {
        return this.e.e(str);
    }

    @Override // com.mob.tools.b.a
    public String R() {
        return (String) b("scph", new a<String>(null) { // from class: com.mob.tools.b.i.35
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.t();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String S() {
        return this.e.b(T());
    }

    @Override // com.mob.tools.b.a
    public String c(String str) {
        return this.e.b(str);
    }

    @Override // com.mob.tools.b.a
    public String T() {
        return (String) b("pne", new a<String>(null) { // from class: com.mob.tools.b.i.36
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.o();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String U() {
        return this.e.p();
    }

    @Override // com.mob.tools.b.a
    public String d(String str) {
        return this.e.c(str);
    }

    @Override // com.mob.tools.b.a
    public int V() {
        return this.e.q();
    }

    @Override // com.mob.tools.b.a
    public String W() {
        return this.e.r();
    }

    @Override // com.mob.tools.b.a
    public boolean X() {
        return ((Boolean) a("imp", new a<Boolean>(false) { // from class: com.mob.tools.b.i.37
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() throws Throwable {
                return Boolean.valueOf(i.this.e.X());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String Y() {
        return (String) a("cpne", new a<String>(null) { // from class: com.mob.tools.b.i.38
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.Y();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public boolean Z() {
        return x.a();
    }

    @Override // com.mob.tools.b.a
    public boolean e(String str) {
        try {
            return this.e.d(str);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return false;
        }
    }

    @Override // com.mob.tools.b.a
    public Context aa() {
        return (Context) a("galct", new a<Context>(null) { // from class: com.mob.tools.b.i.39
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Context b() throws Throwable {
                if (i.this.d != null) {
                    return i.this.d;
                }
                Context x = b.x();
                if (x != null) {
                    i.this.d = x;
                }
                return x;
            }
        });
    }

    @Override // com.mob.tools.b.a
    public List<ResolveInfo> a(Intent intent, int i) {
        return e.a(this.d).a(intent, i);
    }

    @Override // com.mob.tools.b.a
    public ResolveInfo b(Intent intent, int i) {
        return e.a(this.d).b(intent, i);
    }

    @Override // com.mob.tools.b.a
    public PackageInfo a(boolean z, int i, String str, int i2) {
        return b(z, i, str, i2, true);
    }

    private PackageInfo a(boolean z, final int i, final String str, final int i2, final boolean z2) {
        boolean z3;
        final boolean a2 = com.mob.tools.c.a("1009", str);
        String str2 = "gpi-" + i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + z2;
        a<PackageInfo> aVar = new a<PackageInfo>(null) { // from class: com.mob.tools.b.i.40
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(PackageInfo packageInfo) {
                if (a2) {
                    return i;
                }
                return 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public PackageInfo b() throws Throwable {
                return (PackageInfo) e.a(i.this.d).a(str, i2, z2);
            }
        };
        if (!z) {
            if (!a(a2, "gpi-" + i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + z2, str)) {
                z3 = false;
                return (PackageInfo) b(str2, aVar, z3);
            }
        }
        z3 = true;
        return (PackageInfo) b(str2, aVar, z3);
    }

    @Override // com.mob.tools.b.a
    public String ab() {
        return this.e.d();
    }

    @Override // com.mob.tools.b.a
    public String ac() {
        return this.e.e();
    }

    @Override // com.mob.tools.b.a
    public long ad() {
        return this.e.Z();
    }

    @Override // com.mob.tools.b.a
    public String ae() {
        return (String) b("dvcnm", new a<String>(null) { // from class: com.mob.tools.b.i.41
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.aa();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String af() {
        return (String) b("cgrp", new a<String>(null) { // from class: com.mob.tools.b.i.42
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.ab();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String ag() {
        return (String) b("cinfo", new a<String>(null) { // from class: com.mob.tools.b.i.43
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.ac();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String ah() {
        if (CSCenter.getInstance().isOaidEnable()) {
            if (com.mob.commons.d.a()) {
                return (String) b("odmt", new a<String>(null) { // from class: com.mob.tools.b.i.44
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.mob.tools.b.i.a
                    public long a(String str) {
                        return TextUtils.isEmpty(str) ? -1L : 604800000L;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.mob.tools.b.i.a
                    /* renamed from: a */
                    public String b() throws Throwable {
                        return i.this.e.ad();
                    }
                });
            }
            return null;
        }
        return CSCenter.getInstance().getOaid();
    }

    @Override // com.mob.tools.b.a
    public String ai() {
        String ah = c.a(this.d).d().ah();
        if (!TextUtils.isEmpty(ah)) {
            try {
                return Base64.encodeToString(Data.AES128Encode(Data.MD5(DH.SyncMtd.getManufacturer()), ah), 2);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return ah;
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> aj() {
        return (HashMap) b("alldmt", new a<HashMap<String, Object>>(null) { // from class: com.mob.tools.b.i.46
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(HashMap<String, Object> hashMap) {
                return 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public HashMap<String, Object> b() throws Throwable {
                return i.this.e.ae();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo ak() {
        final boolean a2 = com.mob.tools.c.a("1009", this.d.getPackageName());
        return (ApplicationInfo) b("gtaif", new a<ApplicationInfo>(null) { // from class: com.mob.tools.b.i.47
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(ApplicationInfo applicationInfo) {
                return a2 ? 0L : 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public ApplicationInfo b() throws Throwable {
                return e.a(i.this.d).d();
            }
        }, a(a2, "gtaif", T()));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> al() {
        return (ArrayList) b("gtwflok", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: com.mob.tools.b.i.48
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public ArrayList<HashMap<String, Object>> b() throws Throwable {
                Boolean bool;
                if (com.mob.commons.d.d() && i.this.e(s.a("036de1dcdjdkdidcdlDjf6djdfdififididk*e=dledfkfdegidgidhgfeegceedhelfcfdfcgi")) && i.this.e(s.a("036de$dcdjdkdidcdlCjfNdjdfdififididk8eRdlfdededgieleldhgfeegceedhelfcfdfcgi"))) {
                    LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    i.this.e.a((BlockingQueue<Boolean>) linkedBlockingQueue);
                    i.this.e.A();
                    try {
                        bool = (Boolean) linkedBlockingQueue.poll(20000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                        bool = null;
                    }
                    if (bool == null || !bool.booleanValue()) {
                        return null;
                    }
                    return i.this.e.z();
                }
                return null;
            }
        });
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo a(String str, int i) {
        return a(false, str, i);
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo a(boolean z, final String str, final int i) {
        boolean z2;
        final boolean a2 = com.mob.tools.c.a("1009", str);
        String str2 = "gtaiffce-" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i;
        a<ApplicationInfo> aVar = new a<ApplicationInfo>(null) { // from class: com.mob.tools.b.i.49
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(ApplicationInfo applicationInfo) {
                return a2 ? 0L : 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public ApplicationInfo b() throws Throwable {
                return e.a(i.this.d).a(str, i);
            }
        };
        if (!z) {
            if (!a(a2, "gtaiffce-" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i, str)) {
                z2 = false;
                return (ApplicationInfo) b(str2, aVar, z2);
            }
        }
        z2 = true;
        return (ApplicationInfo) b(str2, aVar, z2);
    }

    @Override // com.mob.tools.b.a
    public long am() {
        return ((Long) b("gtbdt", new a<Long>(0L) { // from class: com.mob.tools.b.i.50
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Long l) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Long b() throws Throwable {
                return Long.valueOf(i.this.e.af());
            }
        })).longValue();
    }

    @Override // com.mob.tools.b.a
    public double an() {
        return ((Double) b("gtscnin", new a<Double>(Double.valueOf(0.0d)) { // from class: com.mob.tools.b.i.51
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Double d) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Double b() throws Throwable {
                return Double.valueOf(i.this.e.ag());
            }
        })).doubleValue();
    }

    @Override // com.mob.tools.b.a
    public int ao() {
        return ((Integer) b("gtscnppi", new a<Integer>(0) { // from class: com.mob.tools.b.i.52
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Integer num) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.ah());
            }
        })).intValue();
    }

    @Override // com.mob.tools.b.a
    public boolean ap() {
        return ((Boolean) b("ishmos", new a<Boolean>(false) { // from class: com.mob.tools.b.i.53
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() throws Throwable {
                return Boolean.valueOf(i.this.e.ai());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String aq() {
        return (String) b("gthmosv", new a<String>(null) { // from class: com.mob.tools.b.i.54
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.aj();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String ar() {
        return (String) b("gthmosdtlv", new a<String>(null) { // from class: com.mob.tools.b.i.55
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.ak();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public int as() {
        return ((Integer) b("hmpmst", new a<Integer>(-1) { // from class: com.mob.tools.b.i.57
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Integer num) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.al());
            }
        })).intValue();
    }

    @Override // com.mob.tools.b.a
    public int at() {
        return ((Integer) b("hmepmst", new a<Integer>(-1) { // from class: com.mob.tools.b.i.58
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Integer num) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.am());
            }
        })).intValue();
    }

    @Override // com.mob.tools.b.a
    public String au() {
        return (String) b("gtinnerlangmt", new a<String>(null) { // from class: com.mob.tools.b.i.59
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return i.this.e.ao();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public int av() {
        return ((Integer) b("gtgramgendt", new a<Integer>(0) { // from class: com.mob.tools.b.i.60
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Integer num) {
                return 86400000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.ap());
            }
        })).intValue();
    }

    @Override // com.mob.tools.b.a
    public Object b(boolean z, int i, String str, int i2) {
        return b(z, i, str, i2, false);
    }

    @Override // com.mob.tools.b.a
    public boolean aw() {
        return ((Boolean) a("debbing", new a<Boolean>(false) { // from class: com.mob.tools.b.i.61
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Boolean bool) {
                return 60000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Boolean b() throws Throwable {
                return Boolean.valueOf(i.this.e.as());
            }
        })).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public List a(final int i, final int i2, final boolean z, final boolean z2) {
        return (List) b("gtelcmefce-" + i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + z, new a<List<Location>>(null) { // from class: com.mob.tools.b.i.62
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(List<Location> list) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public List<Location> b() throws Throwable {
                return i.this.e.a(i, i2, z, z2);
            }
        }, z2);
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> ax() {
        return (ArrayList) b("gteacifo", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: com.mob.tools.b.i.63
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public ArrayList<HashMap<String, Object>> b() throws Throwable {
                return i.this.e.ar();
            }
        });
    }

    @Override // com.mob.tools.b.a
    public String h(boolean z) {
        return (String) b("gtdm", new a<String>(null) { // from class: com.mob.tools.b.i.64
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public String b() throws Throwable {
                return y.a().h();
            }
        }, z);
    }

    @Override // com.mob.tools.b.a
    public long f(final String str) {
        return ((Long) b("gtlstact-" + str, new a<Long>(-1L) { // from class: com.mob.tools.b.i.65
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            public long a(Long l) {
                return 604800000L;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.mob.tools.b.i.a
            /* renamed from: a */
            public Long b() throws Throwable {
                return Long.valueOf(FileUtils.getLATime(str));
            }
        })).longValue();
    }

    private PackageInfo b(boolean z, int i, String str, int i2, boolean z2) {
        if (str.equals(DH.SyncMtd.getPackageName())) {
            int i3 = (i2 == 0 || i2 == 1 || i2 == 128 || i2 == 64) ? 193 : i2;
            PackageInfo a2 = a(z, i, str, i3, z2);
            return (a2 == null && i3 == 193) ? a(z, i, str, i2, z2) : a2;
        }
        return a(z, i, str, i2, z2);
    }

    private boolean a(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof Integer) {
            if (((Integer) obj).intValue() == -1) {
                return true;
            }
        } else if (obj instanceof Long) {
            if (((Long) obj).longValue() == -1) {
                return true;
            }
        } else if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        } else {
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
        }
        return false;
    }

    private <T> T a(String str, a<T> aVar) {
        return (T) a(str, (a<Object>) aVar, false);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00f8: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:51:0x00f8 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> T a(String str, a<T> aVar, boolean z) {
        T t;
        T t2;
        Object obj;
        T t3 = null;
        String str2 = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (str == null) {
            h("M|A, key: " + str);
            t = aVar.b();
        } else {
            Integer num = this.b.get(str);
            try {
                if (num != null) {
                    obj = this.a.get(str);
                    if (obj == null && !z) {
                        return aVar.g;
                    }
                } else {
                    obj = null;
                }
                Long l = this.c.get(str);
                boolean z2 = false;
                boolean z3 = l != null && System.currentTimeMillis() >= l.longValue();
                if (!z3 && a(obj) && !this.f.contains(str)) {
                    z2 = true;
                }
                if (!z && obj != null && !z3 && !z2) {
                    h("M|C, key: " + str);
                    t = (T) obj;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("M|A, key: ");
                sb.append(str);
                sb.append("|");
                if (z) {
                    str2 = "FC";
                } else {
                    if (obj != null && !z3) {
                        if (z2) {
                            str2 = s.a("002@eggj");
                        }
                    }
                    str2 = "NVC";
                }
                sb.append(str2);
                h(sb.toString());
                t3 = aVar.b();
                this.f.add(str);
                if (t3 != null) {
                    this.a.put(str, t3);
                    if (aVar.a(t3) > 0) {
                        this.c.put(str, Long.valueOf(System.currentTimeMillis() + aVar.a(t3)));
                    }
                }
                if (num == null) {
                    this.b.put(str, 1);
                } else {
                    this.b.put(str, Integer.valueOf(num.intValue() + 1));
                }
            } catch (Throwable th2) {
                th = th2;
                t3 = t2;
                if (th instanceof PackageManager.NameNotFoundException) {
                    MobLog.getInstance().w("Exception: " + th.getClass().getName() + ": " + th.getMessage());
                } else {
                    MobLog.getInstance().w(th);
                }
                t = t3;
                if (t != null) {
                }
            }
            t = t3;
        }
        return t != null ? aVar.g : t;
    }

    private <T> T b(String str, a<T> aVar) {
        return (T) b(str, aVar, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
        if (r11.f.contains(r12) == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> T b(String str, a<T> aVar, boolean z) {
        T t;
        Object obj;
        T t2;
        int i;
        Object obj2;
        T t3 = null;
        String a2 = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (TextUtils.isEmpty(str)) {
            h("F|A, key: " + str);
            t = aVar.b();
        } else {
            boolean z2 = true;
            boolean z3 = false;
            if (z) {
                obj2 = null;
            } else {
                try {
                    obj = c(str, aVar);
                    try {
                        if (a(obj)) {
                        }
                        z2 = false;
                        z3 = z2;
                        obj2 = obj;
                    } catch (MobPersistence.NoValidDataException unused) {
                        t2 = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            MobLog.getInstance().d(th);
                            obj2 = obj;
                            z2 = false;
                            t2 = obj2;
                        } catch (Throwable th3) {
                            th = th3;
                            t3 = obj;
                            if (th instanceof InvocationTargetException) {
                                String name = th.getClass().getName();
                                String message = th.getMessage();
                                Throwable cause = th.getCause();
                                if (cause != null) {
                                    name = cause.getClass().getName();
                                    message = cause.getMessage();
                                }
                                MobLog.getInstance().w("Exception: " + name + ": " + message);
                            } else if (th instanceof PackageManager.NameNotFoundException) {
                                MobLog.getInstance().w("Exception: " + th.getClass().getName() + ": " + th.getMessage());
                            } else {
                                MobLog.getInstance().w(th);
                            }
                            t = t3;
                            if (t != null) {
                            }
                        }
                        if (!z) {
                            h("F|C, key: " + str);
                            t = t2;
                            if (t != null) {
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("F|A, key: ");
                        sb.append(str);
                        sb.append("|");
                        if (!z) {
                        }
                        sb.append(a2);
                        h(sb.toString());
                        t3 = aVar.b();
                        this.f.add(str);
                        long a3 = aVar.a(t3);
                        i = (a3 > 0L ? 1 : (a3 == 0L ? 0 : -1));
                        if (i >= 0) {
                        }
                        t = t3;
                        if (t != null) {
                        }
                    }
                } catch (MobPersistence.NoValidDataException unused2) {
                    t2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    obj = null;
                }
            }
            z2 = false;
            t2 = obj2;
            if (!z && !z2 && !z3) {
                h("F|C, key: " + str);
                t = t2;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("F|A, key: ");
            sb2.append(str);
            sb2.append("|");
            if (!z) {
                a2 = "FC";
            } else if (z2) {
                a2 = "NVC";
            } else if (z3) {
                a2 = s.a("002Neggj");
            }
            sb2.append(a2);
            h(sb2.toString());
            t3 = aVar.b();
            this.f.add(str);
            long a32 = aVar.a(t3);
            i = (a32 > 0L ? 1 : (a32 == 0L ? 0 : -1));
            if (i >= 0) {
                a(str, (String) t3, i > 0 ? System.currentTimeMillis() + a32 : 0L, (a<String>) aVar);
            }
            t = t3;
        }
        return t != null ? aVar.g : t;
    }

    private <T> T c(String str, a<T> aVar) throws MobPersistence.NoValidDataException {
        Object b;
        Type a2 = a((a) aVar);
        int a3 = a(a2);
        try {
            if (a3 == 1) {
                b = com.mob.tools.utils.h.a().a(str, (Class) ((GenericArrayType) a2).getGenericComponentType(), (Parcelable[]) aVar.g);
            } else {
                if (a3 != 2 && a3 != 4) {
                    if (a3 == 3) {
                        ParameterizedType parameterizedType = (ParameterizedType) a2;
                        Class cls = (Class) parameterizedType.getRawType();
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        Type type = actualTypeArguments[0];
                        if (actualTypeArguments.length == 2) {
                            type = actualTypeArguments[1];
                        }
                        if (type instanceof Class) {
                            Class cls2 = (Class) type;
                            if (Parcelable.class.isAssignableFrom(cls2)) {
                                if (cls != List.class && cls != LinkedList.class && cls != ArrayList.class) {
                                    if (cls == Map.class || cls == HashMap.class || cls == TreeMap.class || cls == Hashtable.class) {
                                        return (T) com.mob.tools.utils.h.a().b(str, cls2);
                                    }
                                    return null;
                                }
                                return (T) com.mob.tools.utils.h.a().c(str, cls2);
                            }
                            return null;
                        }
                        return null;
                    } else if (a3 == 9) {
                        Class<T> cls3 = (Class) a2;
                        if (cls3 != null) {
                            if (cls3 == Integer.class) {
                                return (T) Integer.valueOf(com.mob.tools.utils.h.a().b(str, ((Integer) aVar.g).intValue()));
                            }
                            if (cls3 == Long.class) {
                                return (T) Long.valueOf(com.mob.tools.utils.h.a().a(str, ((Long) aVar.g).longValue()));
                            }
                            if (cls3 == Double.class) {
                                return (T) Double.valueOf(com.mob.tools.utils.h.a().a(str, ((Double) aVar.g).doubleValue()));
                            }
                            if (cls3 == Boolean.class) {
                                return (T) Boolean.valueOf(com.mob.tools.utils.h.a().a(str, ((Boolean) aVar.g).booleanValue()));
                            }
                            if (cls3 == String.class) {
                                return (T) com.mob.tools.utils.h.a().b(str, (String) aVar.g);
                            }
                            if (Parcelable.class.isAssignableFrom(cls3)) {
                                return (T) com.mob.tools.utils.h.a().a(str, (Class<Class<T>>) cls3, (Class<T>) aVar.g);
                            }
                            return (T) com.mob.tools.utils.h.a().b(str, aVar.g);
                        }
                        return null;
                    } else {
                        b = com.mob.tools.utils.h.a().b(str, aVar.g);
                    }
                }
                b = com.mob.tools.utils.h.a().b(str, aVar.g);
            }
            return (T) b;
        } catch (MobPersistence.NoValidDataException e) {
            throw e;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private <T> void a(String str, T t, long j, a<T> aVar) {
        try {
            Type a2 = a((a) aVar);
            int a3 = a(a2);
            if (a3 == 1) {
                com.mob.tools.utils.h.a().a(str, (Parcelable[]) t, j);
            } else {
                if (a3 != 2 && a3 != 4) {
                    if (a3 == 3) {
                        Class cls = (Class) ((ParameterizedType) a2).getRawType();
                        if (cls != List.class && cls != LinkedList.class && cls != ArrayList.class) {
                            if (cls == Map.class || cls == HashMap.class || cls == TreeMap.class || cls == Hashtable.class) {
                                com.mob.tools.utils.h.a().a(str, (Map) t, j);
                            }
                        }
                        com.mob.tools.utils.h.a().a(str, (List) t, j);
                    } else if (a3 == 9) {
                        Class cls2 = (Class) a2;
                        if (cls2 != null) {
                            if (cls2 == Integer.class) {
                                com.mob.tools.utils.h.a().a(str, (Integer) t, j);
                            } else if (cls2 == Long.class) {
                                com.mob.tools.utils.h.a().a(str, (Long) t, j);
                            } else if (cls2 == Double.class) {
                                com.mob.tools.utils.h.a().a(str, (Double) t, j);
                            } else if (cls2 == Boolean.class) {
                                com.mob.tools.utils.h.a().a(str, (Boolean) t, j);
                            } else if (cls2 == String.class) {
                                com.mob.tools.utils.h.a().a(str, (String) t, j);
                            } else if (Parcelable.class.isAssignableFrom(cls2)) {
                                com.mob.tools.utils.h.a().a(str, (Parcelable) t, j);
                            } else {
                                com.mob.tools.utils.h.a().a(str, t, j);
                            }
                        }
                    } else {
                        com.mob.tools.utils.h.a().a(str, t, j);
                    }
                }
                com.mob.tools.utils.h.a().a(str, t, j);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    private <T> Type a(a<T> aVar) {
        try {
            return ((ParameterizedType) aVar.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private int a(Type type) {
        if (type instanceof GenericArrayType) {
            return Parcelable.class.isAssignableFrom((Class) ((GenericArrayType) type).getGenericComponentType()) ? 1 : 2;
        } else if (type instanceof ParameterizedType) {
            try {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class cls = (Class) parameterizedType.getRawType();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                Type type2 = actualTypeArguments[0];
                if (actualTypeArguments.length == 2) {
                    type2 = actualTypeArguments[1];
                }
                if (type2 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                    Class cls2 = (Class) parameterizedType2.getRawType();
                    Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                    Type type3 = actualTypeArguments2[0];
                    if (actualTypeArguments2.length == 2) {
                        type3 = actualTypeArguments2[1];
                    }
                    if (type3 instanceof Class) {
                        Class cls3 = (Class) type3;
                    }
                    return 4;
                } else if (type2 instanceof Class) {
                    return Parcelable.class.isAssignableFrom((Class) type2) ? 3 : 4;
                } else {
                    return -1;
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                return -1;
            }
        } else {
            return 9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(Calendar calendar) {
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    private boolean a(boolean z, String str, String str2) {
        String str3 = "sdir_able_" + (TextUtils.equals(str2, DH.SyncMtd.getPackageName()) ? 1 : 0);
        if (com.mob.tools.utils.h.a().a(str3, -1) != z) {
            com.mob.tools.utils.h.a().a(str3, Integer.valueOf(z ? 1 : 0));
            if (!z) {
                return true;
            }
        }
        if (!z || TextUtils.isEmpty(str2)) {
            return false;
        }
        String str4 = "key_almdf-" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2;
        long c = com.mob.tools.utils.h.a().c(str4);
        long g = g(str2);
        if (g != c) {
            com.mob.tools.utils.h.a().a(str4, Long.valueOf(g));
            return true;
        }
        return false;
    }

    private long g(String str) {
        if (!TextUtils.isEmpty(str)) {
            ApplicationInfo a2 = a(true, str, 0);
            String str2 = a2 != null ? a2.sourceDir : null;
            if (!TextUtils.isEmpty(str2)) {
                return new File(str2).lastModified();
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class a<T> {
        public T g;

        protected long a(T t) {
            return 0L;
        }

        protected abstract T b() throws Throwable;

        public a(T t) {
            this.g = t;
        }
    }
}