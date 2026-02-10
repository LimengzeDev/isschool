package com.tencent.tbs.one.impl.common;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.tbs.one.TBSOneException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class e {
    public int a;
    public String b;
    public String[] c;
    public String d;
    public a[] e;
    public Pair<String, String>[] f;
    public String g;
    public boolean h;
    public boolean i;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        public String a;
        public String b;
        public String[] c;
        public b d;
        public String e;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class b {
        public String a;
        public String b;
    }

    private e(JSONObject jSONObject) {
        this.h = false;
        this.i = false;
        try {
            this.h = jSONObject.optBoolean("NO_SEALED");
        } catch (Exception unused) {
        }
        try {
            this.i = jSONObject.optBoolean("DEX_SOFT_LINK_DISABLED");
        } catch (Throwable unused2) {
        }
        this.a = jSONObject.optInt("VERSIONCODE");
        this.g = jSONObject.optString("BUILD_TYPE");
        this.b = jSONObject.optString("RESOURCE");
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                JSONObject optJSONObject = jSONObject.optJSONObject("ENTRY2");
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("DEX_LIST");
                    com.tencent.tbs.one.impl.a.g.a("ManifestConfig ENTRY2 dexListStr=" + optString, new Object[0]);
                    if (!TextUtils.isEmpty(optString)) {
                        String[] split = optString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        this.c = split;
                        if (split.length > 1) {
                            com.tencent.tbs.one.impl.a.g.a("ManifestConfig mEntryDexPath[0]:%s  mEntryDexPath[1]:%s", split[0], split[1]);
                        }
                    }
                    String optString2 = optJSONObject.optString("ENTRY_CLASS");
                    this.d = optString2;
                    if (!TextUtils.isEmpty(optString2)) {
                        com.tencent.tbs.one.impl.a.g.a("ManifestConfig mEntryClassName:%s", this.d);
                    }
                } else {
                    com.tencent.tbs.one.impl.a.g.a("ManifestConfig ENTRY2 NULL", new Object[0]);
                }
            }
        } catch (Exception e) {
            com.tencent.tbs.one.impl.a.g.a("ManifestConfig ENTRY2 Exception", new Object[0]);
            e.printStackTrace();
        }
        String[] strArr = this.c;
        if (strArr == null || TextUtils.isEmpty(strArr[0]) || TextUtils.isEmpty(this.d)) {
            String optString3 = jSONObject.optString("ENTRY");
            if (!TextUtils.isEmpty(optString3)) {
                this.c = new String[1];
                String[] split2 = optString3.split(Constants.COLON_SEPARATOR);
                if (split2.length == 1) {
                    this.c[0] = split2[0];
                } else if (split2.length >= 2) {
                    this.c[0] = split2[0];
                    this.d = split2[1];
                }
            }
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("FILES");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            int length = optJSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                a a2 = a(optJSONArray.optJSONObject(i));
                if (a2 != null) {
                    arrayList.add(a2);
                }
            }
            this.e = (a[]) arrayList.toArray(new a[0]);
        }
        a(jSONObject.optJSONArray("RECEIVERS"));
    }

    private static a a(JSONObject jSONObject) {
        String str;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("PATH");
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        a aVar = new a();
        aVar.a = optString;
        aVar.b = jSONObject.optString("MD5");
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("UNSEALED");
            if (jSONArray != null && jSONArray.length() > 0) {
                int length = jSONArray.length();
                String[] strArr = new String[length];
                for (int i = 0; i < length; i++) {
                    strArr[i] = jSONArray.optString(i);
                }
                aVar.c = strArr;
            }
        } catch (JSONException e) {
            e.getMessage();
        }
        aVar.e = jSONObject.optString("URL");
        String optString2 = jSONObject.optString("PARENT");
        if (!TextUtils.isEmpty(optString2)) {
            b bVar = new b();
            String[] split = optString2.split(Constants.COLON_SEPARATOR);
            if (split.length == 1) {
                str = split[0];
            } else {
                bVar.a = split[0];
                str = split[1];
            }
            bVar.b = str;
            aVar.d = bVar;
        }
        return aVar;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00a1: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:30:0x00a1 */
    public static e a(File file) {
        JSONException e;
        IOException e2;
        FileNotFoundException e3;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
                fileInputStream3 = fileInputStream2;
                fileInputStream = fileInputStream3;
                com.tencent.tbs.one.impl.a.d.a(fileInputStream);
                throw th;
            }
        } catch (FileNotFoundException e4) {
            e3 = e4;
        } catch (IOException e5) {
            e2 = e5;
        } catch (JSONException e6) {
            e = e6;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = fileInputStream3;
            com.tencent.tbs.one.impl.a.d.a(fileInputStream);
            throw th;
        }
        try {
            e eVar = new e(new JSONObject(com.tencent.tbs.one.impl.a.d.a(fileInputStream, "utf-8")));
            com.tencent.tbs.one.impl.a.d.a(fileInputStream);
            return eVar;
        } catch (FileNotFoundException e7) {
            e3 = e7;
            throw new TBSOneException(401, "Failed to open MANIFEST file " + file.getAbsolutePath() + ", error: " + e3.getMessage(), e3);
        } catch (IOException e8) {
            e2 = e8;
            throw new TBSOneException(402, "Failed to read MANIFEST file " + file.getAbsolutePath() + ", error: " + e2.getMessage(), e2);
        } catch (JSONException e9) {
            e = e9;
            throw new TBSOneException(403, "Failed to parse MANIFEST json from file " + file.getAbsolutePath() + ", error: " + e.getMessage(), e);
        } catch (Throwable th3) {
            th = th3;
            com.tencent.tbs.one.impl.a.d.a(fileInputStream);
            throw th;
        }
    }

    private void a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            String optString = optJSONObject.optString("CLASS");
            JSONArray optJSONArray = optJSONObject.optJSONArray("EVENTS");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                int length2 = optJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList.add(new Pair(optJSONArray.optString(i2), optString));
                }
            }
        }
        this.f = (Pair[]) arrayList.toArray(new Pair[0]);
    }

    public final a a(String str) {
        a[] aVarArr;
        for (a aVar : this.e) {
            if (aVar.a.equals(str)) {
                return aVar;
            }
        }
        return null;
    }
}