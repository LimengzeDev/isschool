package com.tencent.tbs.one.impl.common;

import android.text.TextUtils;
import com.tencent.tbs.one.TBSOneException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class d implements Serializable {
    public String a;
    public int b;
    private Map<String, a> c;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        public String a;
        public String b;
        public int c;
        public String d;
        public String e;
        public String[] f;
    }

    private d(JSONObject jSONObject) {
        this.a = jSONObject.optString("VERSIONNAME");
        this.b = jSONObject.optInt("VERSIONCODE");
        JSONArray optJSONArray = jSONObject.optJSONArray("COMPONENTS");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return;
        }
        int length = optJSONArray.length();
        this.c = new HashMap(length);
        for (int i = 0; i < length; i++) {
            a a2 = a(optJSONArray.optJSONObject(i));
            if (a2 != null) {
                this.c.put(a2.a, a2);
            }
        }
    }

    private static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("NAME");
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        a aVar = new a();
        aVar.a = optString;
        aVar.b = jSONObject.optString("VERSIONNAME");
        aVar.c = jSONObject.optInt("VERSIONCODE");
        aVar.d = jSONObject.optString("URL");
        aVar.e = jSONObject.optString("MD5");
        JSONArray optJSONArray = jSONObject.optJSONArray("DEPENDENCIES");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            int length = optJSONArray.length();
            aVar.f = new String[length];
            for (int i = 0; i < length; i++) {
                aVar.f[i] = optJSONArray.optString(i);
            }
        }
        return aVar;
    }

    public static d a(File file) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (FileNotFoundException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            d a2 = a(fileInputStream);
            com.tencent.tbs.one.impl.a.d.a(fileInputStream);
            return a2;
        } catch (FileNotFoundException e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            throw new TBSOneException(306, "Failed to open DEPS file, error: " + e.getMessage(), e);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            com.tencent.tbs.one.impl.a.d.a(fileInputStream2);
            throw th;
        }
    }

    public static d a(InputStream inputStream) {
        try {
            return a(com.tencent.tbs.one.impl.a.d.a(inputStream, "utf-8"));
        } catch (IOException e) {
            throw new TBSOneException(307, "Failed to read DEPS contents, error: " + e.getMessage(), e);
        }
    }

    public static d a(String str) {
        try {
            return new d(new JSONObject(str));
        } catch (JSONException e) {
            throw new TBSOneException(308, "Failed to parse DEPS " + str + ", error: " + e.getMessage(), e);
        }
    }

    public final a b(String str) {
        Map<String, a> map = this.c;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }
}