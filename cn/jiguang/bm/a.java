package cn.jiguang.bm;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    public static int a = 0;
    public static int b = 1;
    public static int c = 2;
    private static a d;
    private Set<String> e = new HashSet();
    private Map<String, cn.jiguang.bn.a> f = new HashMap();

    private a() {
    }

    public static a a(Context context) {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                    cn.jiguang.bp.g.c(context);
                    String c2 = c(context);
                    if (c2 != null) {
                        d.a(a(new JSONArray(c2)));
                    }
                    String b2 = b(context);
                    if (b2 != null) {
                        d.a(b(new JSONArray(b2)));
                    }
                }
            }
        }
        return d;
    }

    private static cn.jiguang.bn.a a(JSONObject jSONObject) {
        return new cn.jiguang.bn.a(jSONObject);
    }

    public static Set<String> a(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.optString(i));
        }
        return hashSet;
    }

    private static String b(Context context) {
        return cn.jiguang.bp.f.d(context);
    }

    public static Map<String, cn.jiguang.bn.a> b(JSONArray jSONArray) {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            cn.jiguang.bn.a a2 = a(jSONArray.optJSONObject(i));
            hashMap.put(a2.a(), a2);
        }
        return hashMap;
    }

    private static String c(Context context) {
        return cn.jiguang.bp.f.c(context);
    }

    public synchronized JSONArray a() {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        for (String str : this.e) {
            jSONArray.put(str);
        }
        return jSONArray;
    }

    public synchronized void a(Map<String, cn.jiguang.bn.a> map) {
        this.f.clear();
        this.f.putAll(map);
    }

    public synchronized void a(Set<String> set) {
        this.e.clear();
        this.e.addAll(set);
    }

    public synchronized boolean a(String str) {
        return this.e.contains(str);
    }

    public synchronized Set<Map.Entry<String, cn.jiguang.bn.a>> b() {
        return this.f.entrySet();
    }

    public synchronized JSONArray c() {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        for (Map.Entry<String, cn.jiguang.bn.a> entry : this.f.entrySet()) {
            jSONArray.put(entry.getValue().c());
        }
        return jSONArray;
    }
}