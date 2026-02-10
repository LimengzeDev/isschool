package cn.jiguang.common.m;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    public String a;
    public long b;
    public int c;
    public List<Long> e = new ArrayList();
    public List<Integer> d = new ArrayList();
    public List<String> f = new ArrayList();
    public List<Long> g = new ArrayList();

    public static c a(String str) {
        c cVar = new c();
        try {
            JSONObject jSONObject = new JSONObject(str);
            cVar.a = jSONObject.optString("pkg");
            cVar.c = jSONObject.optInt("launch_cnt");
            cVar.b = jSONObject.optLong("active_duration");
            cVar.e = c(jSONObject.optString("active_time"));
            cVar.d = d(jSONObject.optString("source"));
            cVar.g = c(jSONObject.optString("traffic_usage"));
            cVar.f = b(jSONObject.optString("page_name"));
        } catch (Throwable unused) {
        }
        return cVar;
    }

    private static CharSequence a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }

    private static String a(Collection<?> collection, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(str);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private static List<String> b(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        Collections.addAll(arrayList, str.split(com.alipay.sdk.sys.a.b));
        return arrayList;
    }

    private static List<Long> c(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : str.split(com.alipay.sdk.sys.a.b)) {
            arrayList.add(Long.valueOf(Long.parseLong(str2)));
        }
        return arrayList;
    }

    private static List<Integer> d(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : str.split(com.alipay.sdk.sys.a.b)) {
            arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
        }
        return arrayList;
    }

    public JSONObject a(int i) {
        try {
            return new JSONObject().put("pkg", a(this.a, i)).put("active_time", a(this.e, com.alipay.sdk.sys.a.b)).put("source", a(this.d, com.alipay.sdk.sys.a.b)).put("active_duration", this.b).put("launch_cnt", this.c).put("page_name", a(this.f, com.alipay.sdk.sys.a.b)).put("traffic_usage", a(this.g, com.alipay.sdk.sys.a.b));
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONObject b(int i) {
        try {
            if (this.b == 0 && this.e.isEmpty() && this.f.isEmpty()) {
                return null;
            }
            JSONObject put = new JSONObject().put("pkg", a(this.a, i));
            long j = this.b;
            if (j > 0) {
                put.put("active_duration", j);
            }
            if (this.e.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (Long l : this.e) {
                    long longValue = l.longValue();
                    if (longValue > 0) {
                        jSONArray.put(longValue);
                    }
                }
                put.put("active_time", jSONArray);
            }
            if (this.d.size() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                for (Integer num : this.d) {
                    if (num.intValue() > 0) {
                        jSONArray2.put(num);
                    }
                }
                put.put("source", jSONArray2);
            }
            if (this.f.size() > 0) {
                JSONArray jSONArray3 = new JSONArray();
                for (String str : this.f) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray3.put(str);
                    }
                }
                put.put("page_name", jSONArray3);
            }
            put.put("launch_count", this.c);
            return put;
        } catch (Throwable unused) {
            return null;
        }
    }
}