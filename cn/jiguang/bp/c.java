package cn.jiguang.bp;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public class c {
    private static c c;
    private Map<String, b> a = new ConcurrentHashMap();
    private Map<String, String> b = new ConcurrentHashMap();

    public static c a() {
        if (c == null) {
            synchronized (c.class) {
                if (c == null) {
                    c = new c();
                }
            }
        }
        return c;
    }

    public void a(Context context, boolean z, String str, JSONObject jSONObject) {
        b bVar = this.a.get(str);
        if (bVar != null) {
            String str2 = this.b.get(str);
            this.a.remove(str);
            this.b.remove(str);
            bVar.a(true, SystemClock.elapsedRealtime());
            long a = bVar.a();
            if (jSONObject == null) {
                try {
                    jSONObject = new JSONObject();
                } catch (Throwable unused) {
                    return;
                }
            }
            jSONObject.put("jg_duration", a);
            Bundle bundle = new Bundle();
            bundle.putString("event_id", str2);
            bundle.putString("event_property", jSONObject.toString());
            if (!z) {
                cn.jiguang.bm.i.c(context, bundle);
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add("jg_duration");
            cn.jiguang.bm.i.a(context, bundle, hashSet);
        }
    }

    public void a(String str) {
        b bVar = this.a.get(str);
        if (bVar != null) {
            bVar.a(true, SystemClock.elapsedRealtime());
        }
    }

    public void a(String str, String str2) {
        b bVar = new b(SystemClock.elapsedRealtime());
        this.b.put(str2, str);
        this.a.put(str2, bVar);
    }

    public void b() {
        this.a.clear();
    }

    public void b(String str) {
        b bVar = this.a.get(str);
        if (bVar != null) {
            bVar.a(false, SystemClock.elapsedRealtime());
        }
    }

    public void c(String str) {
        this.a.remove(str);
    }
}