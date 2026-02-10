package cn.jiguang.common.n;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.ah.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

public class c {
    private static volatile c a;
    private List<String> b;
    private AtomicLong c = new AtomicLong(0);
    private AtomicLong d = new AtomicLong(0);
    private HashMap<String, cn.jiguang.common.m.c> e = null;

    private cn.jiguang.at.a a(int i) {
        return i != 1001 ? i != 1003 ? new cn.jiguang.at.b() : new cn.jiguang.at.c() : new cn.jiguang.at.d();
    }

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    private void a(Context context, HashMap<String, cn.jiguang.common.m.c> hashMap, HashMap<String, String> hashMap2) {
        int size;
        int size2;
        try {
            for (cn.jiguang.common.m.c cVar : hashMap.values()) {
                cn.jiguang.common.m.c cVar2 = this.e.get(cVar.a);
                if (cVar2 == null) {
                    cVar2 = new cn.jiguang.common.m.c();
                }
                int size3 = cVar2.e.size();
                boolean z = cVar.e.size() > 0 && cVar.e.get(0).longValue() > 0;
                if (z) {
                    long longValue = cVar.e.get(0).longValue();
                    if (size3 <= 0 || longValue > cVar2.e.get(size3 - 1).longValue()) {
                        cVar2.e.add(Long.valueOf(longValue));
                        cVar2.d.add(cVar.d.get(0));
                    }
                }
                if (cVar.g.size() > 0) {
                    long longValue2 = cVar.g.get(0).longValue();
                    if (longValue2 > 0 && ((size2 = cVar2.g.size()) == 0 || (!z && cVar2.g.get(size2 - 1).longValue() != longValue2))) {
                        long currentTimeMillis = System.currentTimeMillis();
                        cVar2.g.add(Long.valueOf(longValue2));
                        cVar2.e.add(Long.valueOf(currentTimeMillis));
                        cVar2.d.add(2);
                    }
                }
                if (hashMap2 != null && hashMap2.containsKey(cVar.a)) {
                    String str = hashMap2.get(cVar.a);
                    if (!TextUtils.isEmpty(str) && ((size = cVar2.f.size()) == 0 || !cVar2.f.get(size - 1).equals(str))) {
                        cVar2.f.add(str);
                    }
                }
                cVar2.a = cVar.a;
                cVar2.b = cVar.b;
                cVar2.c = cVar.c;
                this.e.put(cVar.a, cVar2);
            }
            f(context);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JAppActiveHelper", "updateAppActiveData error, " + th.getMessage());
        }
    }

    private boolean b() {
        return System.currentTimeMillis() - this.c.get() >= 108000000;
    }

    private void c() {
        this.c.set(System.currentTimeMillis());
    }

    private void d() {
        this.d.set(System.currentTimeMillis());
    }

    private void e(Context context) {
        HashMap<String, cn.jiguang.common.m.c> hashMap = this.e;
        if (hashMap == null || hashMap.size() <= 0) {
            try {
                this.e = new LinkedHashMap();
                String c = cn.jiguang.ao.e.c(context, "atv.cache");
                if (!TextUtils.isEmpty(c)) {
                    JSONObject jSONObject = new JSONObject(c);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        cn.jiguang.common.m.c a2 = cn.jiguang.common.m.c.a(jSONObject.getJSONObject(keys.next()).toString());
                        this.e.put(a2.a, a2);
                    }
                }
                cn.jiguang.w.a.b("JAppActiveHelper", "read app active from cache file, file size: " + this.e.size());
            } catch (Throwable th) {
                cn.jiguang.w.a.b("JAppActiveHelper", "read app active data from cache file failed, " + th.getMessage());
            }
        }
    }

    private void f(Context context) {
        HashMap<String, cn.jiguang.common.m.c> hashMap = this.e;
        if (hashMap == null || hashMap.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, cn.jiguang.common.m.c> entry : this.e.entrySet()) {
                cn.jiguang.common.m.c value = entry.getValue();
                String key = entry.getKey();
                if (value != null) {
                    jSONObject.put(key, value.a(128));
                }
            }
            cn.jiguang.ao.e.d(context, "atv.cache");
            cn.jiguang.ao.e.a(context, "atv.cache", jSONObject.toString());
        } catch (Throwable th) {
            cn.jiguang.w.a.b("JAppActiveHelper", "app active date cache to file failed, " + th.getMessage());
        }
    }

    private void g(Context context) {
        int size;
        try {
            d();
            e(context);
            long currentTimeMillis = System.currentTimeMillis();
            HashMap<String, cn.jiguang.common.m.c> a2 = a(1001).a(context, null);
            if (a2.size() > 0) {
                cn.jiguang.y.a.a(context, "app_active", 0);
                cn.jiguang.w.a.b("JAppActiveHelper", "collect active by usage state manager, size: " + a2.size());
                a(context, a2, null);
                return;
            }
            List<String> d = d(context);
            HashMap<String, cn.jiguang.common.m.c> a3 = a(1003).a(context, d);
            HashMap<String, cn.jiguang.common.m.c> a4 = a(1002).a(context, d);
            for (cn.jiguang.common.m.c cVar : a3.values()) {
                if (!TextUtils.isEmpty(cVar.a)) {
                    cn.jiguang.common.m.c cVar2 = a4.get(cVar.a);
                    if (cVar2 == null) {
                        cVar2 = new cn.jiguang.common.m.c();
                    }
                    if (cVar.g.size() > 0) {
                        cVar2.g = cVar.g;
                    }
                    if (cVar.e.size() > 0) {
                        long longValue = cVar.e.get(0).longValue();
                        if (longValue > 0 && ((size = cVar2.e.size()) == 0 || cVar2.e.get(size - 1).longValue() < longValue)) {
                            cVar2.e.add(Long.valueOf(longValue));
                            cVar2.d.add(cVar.d.get(0));
                        }
                    }
                    cVar2.a = cVar.a;
                    a4.put(cVar.a, cVar2);
                }
            }
            if (a4.size() > 0) {
                a(context, a4, h(context));
                cn.jiguang.y.a.a(context, "app_active", 0);
            } else {
                cn.jiguang.y.a.a(context, "app_active", 2);
            }
            if (a.C0008a.a) {
                cn.jiguang.w.a.b("JAppActiveHelper", "collect app active done, cost_time: " + (System.currentTimeMillis() - currentTimeMillis));
            }
        } catch (Throwable th) {
            cn.jiguang.y.a.a(context, "app_active", -1);
            cn.jiguang.w.a.f("JAppActiveHelper", "collect app active failed: " + th.getMessage());
        }
    }

    private HashMap<String, String> h(Context context) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (Build.VERSION.SDK_INT < 21 && context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                String packageName = activityManager.getRunningTasks(1).get(0).baseActivity.getPackageName();
                String className = activityManager.getRunningTasks(1).get(0).topActivity.getClassName();
                if (!TextUtils.isEmpty(packageName) && !TextUtils.isEmpty(className)) {
                    hashMap.put(packageName, className);
                }
            } catch (Throwable th) {
                cn.jiguang.w.a.b("JAppActiveHelper", "get running app top activity failed." + th.getMessage());
            }
        }
        return hashMap;
    }

    public void a(Context context) {
        cn.jiguang.w.a.b("JAppActiveHelper", "start app active collect business");
        g(context);
    }

    public HashMap<String, cn.jiguang.common.m.c> b(Context context) {
        HashMap<String, cn.jiguang.common.m.c> hashMap = this.e;
        if (hashMap == null || hashMap.isEmpty()) {
            e(context);
        }
        return this.e;
    }

    public void c(Context context) {
        HashMap<String, cn.jiguang.common.m.c> hashMap = this.e;
        if (hashMap != null) {
            hashMap.clear();
        }
        cn.jiguang.ao.e.e(context, "atv.cache");
        cn.jiguang.w.a.b("JAppActiveHelper", "after app list report, reset old app active data");
    }

    public synchronized List<String> d(Context context) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.b.size() > 0 && !b()) {
            return this.b;
        }
        ArrayList arrayList = new ArrayList();
        if (d.a(context, false, (Object) arrayList) instanceof List) {
            c();
            this.b.clear();
            this.b.addAll(arrayList);
        }
        return this.b;
    }
}