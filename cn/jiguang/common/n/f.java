package cn.jiguang.common.n;

import android.content.Context;
import android.text.TextUtils;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class f {
    private static final String a = cn.jiguang.ao.c.b(new byte[]{107, 121, 124, 30, 84, 124, 102, 117, 116, 94, 84, 55, 101, 123});
    private static final String b = cn.jiguang.ao.c.b(new byte[]{69, Byte.MAX_VALUE, 114, 66, 79, 84, 123, 113});
    private static final String c = cn.jiguang.ao.c.b(new byte[]{Byte.MAX_VALUE, 110, 112, 86, 73, 117, 109, 101});
    private static volatile f d;
    private HashMap<String, cn.jiguang.common.m.c> e;

    private long a(String str) {
        File[] listFiles;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        File file = new File(str);
        if (file.exists()) {
            j = Math.max(file.lastModified(), 0L);
            if (file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length != 0) {
                for (File file2 : listFiles) {
                    j = Math.max(a(file2.getAbsolutePath()), j);
                }
            }
            return j;
        }
        return 0L;
    }

    private cn.jiguang.common.m.c a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String d2 = d(context);
        if (TextUtils.isEmpty(d2)) {
            return null;
        }
        long a2 = a(d2 + File.separator + str);
        if (a2 > 0) {
            cn.jiguang.common.m.c cVar = new cn.jiguang.common.m.c();
            cVar.a = str;
            cVar.e.add(Long.valueOf(a2));
            cVar.d.add(8);
            return cVar;
        }
        return null;
    }

    public static f a() {
        if (d == null) {
            synchronized (f.class) {
                if (d == null) {
                    d = new f();
                }
            }
        }
        return d;
    }

    private String d(Context context) {
        String v = cn.jiguang.ah.d.v(context);
        if (TextUtils.isEmpty(v)) {
            return "";
        }
        return v + File.separator + a + File.separator + b + File.separator + c;
    }

    private List<String> e(Context context) {
        String[] list;
        ArrayList arrayList = new ArrayList();
        if (cn.jiguang.at.e.d(context)) {
            String d2 = d(context);
            if (!TextUtils.isEmpty(d2)) {
                File file = new File(d2);
                if (file.exists() && (list = file.list(new FilenameFilter() { // from class: cn.jiguang.common.n.f.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file2, String str) {
                        return !TextUtils.isEmpty(str) && str.matches("^wx(?=.*\\d)(?=.*[a-z])[\\da-z]{16}$");
                    }
                })) != null && list.length > 0) {
                    arrayList.addAll(Arrays.asList(list));
                }
            }
        }
        if (arrayList.isEmpty()) {
            String c2 = cn.jiguang.at.e.c(context);
            return !TextUtils.isEmpty(c2) ? cn.jiguang.at.e.b(c2) : arrayList;
        }
        return arrayList;
    }

    private void f(Context context) {
        HashMap<String, cn.jiguang.common.m.c> hashMap = this.e;
        if (hashMap == null || hashMap.size() <= 0) {
            this.e = new LinkedHashMap();
            String c2 = cn.jiguang.ao.e.c(context, "wxatv.cache");
            if (TextUtils.isEmpty(c2)) {
                cn.jiguang.w.a.b("MiniActiveHelper", "recoverActiveFromCache cache is empty");
                return;
            }
            JSONObject jSONObject = new JSONObject(c2);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                cn.jiguang.common.m.c a2 = cn.jiguang.common.m.c.a(jSONObject.getJSONObject(keys.next()).toString());
                this.e.put(a2.a, a2);
            }
        }
    }

    private void g(Context context) {
        HashMap<String, cn.jiguang.common.m.c> hashMap = this.e;
        if (hashMap == null || hashMap.isEmpty()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, cn.jiguang.common.m.c> entry : this.e.entrySet()) {
            cn.jiguang.common.m.c value = entry.getValue();
            String key = entry.getKey();
            if (value != null) {
                jSONObject.put(key, value.a(128));
            }
        }
        cn.jiguang.ao.e.e(context, "wxatv.cache");
        cn.jiguang.ao.e.a(context, "wxatv.cache", jSONObject.toString());
    }

    public HashMap<String, cn.jiguang.common.m.c> a(Context context) {
        HashMap<String, cn.jiguang.common.m.c> hashMap = this.e;
        if (hashMap == null || hashMap.isEmpty()) {
            try {
                f(context);
            } catch (Throwable unused) {
                this.e = new HashMap<>();
            }
        }
        return this.e;
    }

    public void b(Context context) {
        try {
            if (cn.jiguang.ar.a.a().g(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_SNAPTIME)) {
                cn.jiguang.y.a.a(context, "app_active", -3);
                return;
            }
            List<String> e = e(context);
            if (e.isEmpty()) {
                cn.jiguang.w.a.b("MiniActiveHelper", "it can't collect active, because no wx ids");
                cn.jiguang.y.a.a(context, "app_active", 3);
                return;
            }
            HashMap hashMap = new HashMap();
            for (String str : e) {
                cn.jiguang.common.m.c a2 = a(context, str);
                if (a2 != null) {
                    hashMap.put(str, a2);
                }
            }
            if (hashMap.isEmpty()) {
                cn.jiguang.y.a.a(context, "app_active", 4);
                cn.jiguang.w.a.b("MiniActiveHelper", "it doesn't collect active data");
                return;
            }
            f(context);
            for (String str2 : hashMap.keySet()) {
                cn.jiguang.common.m.c cVar = (cn.jiguang.common.m.c) hashMap.get(str2);
                cn.jiguang.common.m.c cVar2 = this.e.get(str2);
                if (cVar2 != null) {
                    if (cVar != null && cVar.e.size() > 0 && cVar.e.get(0).longValue() > 0) {
                        int size = cVar2.e.size();
                        long longValue = cVar.e.get(0).longValue();
                        if (size <= 0 || longValue > cVar2.e.get(size - 1).longValue()) {
                            cVar2.e.add(Long.valueOf(longValue));
                            cVar = cVar2;
                        }
                    }
                }
                this.e.put(str2, cVar);
            }
            g(context);
            cn.jiguang.y.a.a(context, "app_active", 0);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("MiniActiveHelper", "doCollectActive failed, error: " + th.getMessage());
            cn.jiguang.y.a.a(context, "app_active", 5);
        }
    }

    public void c(Context context) {
        HashMap<String, cn.jiguang.common.m.c> hashMap = this.e;
        if (hashMap != null) {
            hashMap.clear();
        }
        cn.jiguang.ao.e.e(context, "wxatv.cache");
        cn.jiguang.w.a.b("MiniActiveHelper", "after active report, reset old wx active data");
    }
}