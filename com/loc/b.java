package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.net.HttpHeaders;
import java.util.HashMap;
import java.util.Map;

/* compiled from: GeoFenceNetManager.java */
public final class b {
    bg a;

    public b(Context context) {
        this.a = null;
        try {
            q.a().a(context);
        } catch (Throwable unused) {
        }
        this.a = bg.a();
    }

    private String a(Context context, String str, Map<String, String> map) {
        try {
            HashMap hashMap = new HashMap(16);
            fd fdVar = new fd();
            hashMap.clear();
            hashMap.put(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
            hashMap.put(HttpHeaders.CONNECTION, "Keep-Alive");
            hashMap.put(HttpHeaders.USER_AGENT, "AMAP_Location_SDK_Android 6.1.0");
            String a = n.a();
            String a2 = n.a(context, a, x.b(map));
            map.put("ts", a);
            map.put("scode", a2);
            fdVar.b(map);
            fdVar.a((Map<String, String>) hashMap);
            fdVar.b(str);
            fdVar.a(v.a(context));
            fdVar.a(fj.i);
            fdVar.b(fj.i);
            return new String(bg.a(fdVar).a, "utf-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Map<String, String> b(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap hashMap = new HashMap(16);
        hashMap.put("key", l.f(context));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("keywords", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("types", str2);
        }
        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            hashMap.put("location", str6 + "," + str5);
        }
        if (!TextUtils.isEmpty(str3)) {
            hashMap.put("city", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            hashMap.put("offset", str4);
        }
        if (!TextUtils.isEmpty(str7)) {
            hashMap.put("radius", str7);
        }
        return hashMap;
    }

    public final String a(Context context, String str, String str2) {
        Map<String, String> b = b(context, str2, null, null, null, null, null, null);
        b.put("extensions", TtmlNode.COMBINE_ALL);
        b.put("subdistrict", "0");
        return a(context, str, b);
    }

    public final String a(Context context, String str, String str2, String str3, String str4, String str5) {
        Map<String, String> b = b(context, str2, str3, str4, str5, null, null, null);
        b.put("children", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        b.put("page", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        b.put("extensions", TtmlNode.RUBY_BASE);
        return a(context, str, b);
    }

    public final String a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Map<String, String> b = b(context, str2, str3, null, str4, str5, str6, str7);
        b.put("children", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        b.put("page", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        b.put("extensions", TtmlNode.RUBY_BASE);
        return a(context, str, b);
    }
}