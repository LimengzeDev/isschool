package cn.jiguang.at;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.ag.h;
import cn.jiguang.ah.a;
import cn.jiguang.ao.i;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

public class e {
    public static String a;
    private static final String b;
    private static final String c;
    private static long d;
    private static long e;
    private static String f;
    private static String g;
    private static String h;
    private static String i;
    private static LinkedList<String> j;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a extends cn.jiguang.ah.e {
        private Context a;

        a(Context context) {
            this.a = context;
            this.d = "FolderMapConfAction";
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00f7 A[Catch: all -> 0x0125, TryCatch #0 {all -> 0x0125, blocks: (B:3:0x0004, B:5:0x0008, B:7:0x000f, B:9:0x0015, B:11:0x001b, B:14:0x0028, B:16:0x0030, B:19:0x005f, B:22:0x006c, B:24:0x0072, B:27:0x007f, B:30:0x008c, B:32:0x009d, B:34:0x00a7, B:36:0x00ad, B:39:0x00b8, B:41:0x00c5, B:43:0x00cf, B:45:0x00d5, B:48:0x00e0, B:50:0x00ed, B:52:0x00f7, B:53:0x0106, B:55:0x0110, B:56:0x011f, B:49:0x00ea, B:40:0x00c2, B:26:0x0078, B:21:0x0065), top: B:61:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0110 A[Catch: all -> 0x0125, TryCatch #0 {all -> 0x0125, blocks: (B:3:0x0004, B:5:0x0008, B:7:0x000f, B:9:0x0015, B:11:0x001b, B:14:0x0028, B:16:0x0030, B:19:0x005f, B:22:0x006c, B:24:0x0072, B:27:0x007f, B:30:0x008c, B:32:0x009d, B:34:0x00a7, B:36:0x00ad, B:39:0x00b8, B:41:0x00c5, B:43:0x00cf, B:45:0x00d5, B:48:0x00e0, B:50:0x00ed, B:52:0x00f7, B:53:0x0106, B:55:0x0110, B:56:0x011f, B:49:0x00ea, B:40:0x00c2, B:26:0x0078, B:21:0x0065), top: B:61:0x0004 }] */
        @Override // cn.jiguang.ah.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a() {
            JSONObject b;
            try {
                Context context = this.a;
                if (context == null) {
                    cn.jiguang.w.a.f("JActFolderConfManager", "request folder map config, context is null");
                } else if (!e.g(context)) {
                    cn.jiguang.w.a.b("JActFolderConfManager", "not config request business time.");
                } else {
                    String h = e.h(this.a);
                    if (TextUtils.isEmpty(h) || (b = e.b(this.a, h)) == null) {
                        return;
                    }
                    long optLong = b.optLong("req_gap");
                    String optString = b.optString("af");
                    String optString2 = b.optString("sign", "");
                    String optString3 = b.optString("wx_sign", "");
                    String optString4 = b.optString("wx_ids", "");
                    e.b(this.a, optLong);
                    if (TextUtils.isEmpty(optString) || "null".equalsIgnoreCase(optString)) {
                        cn.jiguang.w.a.b("JActFolderConfManager", "recv package folder data is empty");
                        optString = "";
                    }
                    if (TextUtils.isEmpty(optString4) || "null".equalsIgnoreCase(optString4)) {
                        cn.jiguang.w.a.b("JActFolderConfManager", "recv wxIds data is empty");
                        optString4 = "";
                    }
                    if ("-1".equals(optString)) {
                        cn.jiguang.ao.e.d(this.a, "afm.cache");
                        cn.jiguang.ao.e.d(this.a, "wxids.cache");
                        String unused = e.f = "";
                        String unused2 = e.i = "";
                        return;
                    }
                    if (!TextUtils.isEmpty(e.g) && (TextUtils.isEmpty(optString2) || TextUtils.equals(e.g, optString2))) {
                        String unused3 = e.f = e.b(this.a);
                        if (!TextUtils.isEmpty(e.h) && (TextUtils.isEmpty(optString3) || TextUtils.equals(e.h, optString3))) {
                            String unused4 = e.i = e.c(this.a);
                            if (!TextUtils.isEmpty(e.f)) {
                                cn.jiguang.ao.e.a(this.a, "afm.cache", cn.jiguang.ap.b.a(e.f, a.C0008a.l));
                            }
                            if (!TextUtils.isEmpty(e.i)) {
                                cn.jiguang.ao.e.a(this.a, "wxids.cache", cn.jiguang.ap.b.a(e.i, a.C0008a.l));
                            }
                            e.b(this.a, optString2, optString3);
                        }
                        String unused5 = e.i = optString4;
                        if (!TextUtils.isEmpty(e.f)) {
                        }
                        if (!TextUtils.isEmpty(e.i)) {
                        }
                        e.b(this.a, optString2, optString3);
                    }
                    String unused6 = e.f = optString;
                    if (!TextUtils.isEmpty(e.h)) {
                        String unused42 = e.i = e.c(this.a);
                        if (!TextUtils.isEmpty(e.f)) {
                        }
                        if (!TextUtils.isEmpty(e.i)) {
                        }
                        e.b(this.a, optString2, optString3);
                    }
                    String unused52 = e.i = optString4;
                    if (!TextUtils.isEmpty(e.f)) {
                    }
                    if (!TextUtils.isEmpty(e.i)) {
                    }
                    e.b(this.a, optString2, optString3);
                }
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JActFolderConfManager", "action config request failed, error: " + th.getMessage());
            }
        }
    }

    static {
        String b2 = cn.jiguang.ao.c.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 110, 97, 57, 96, 90, 17, 33, 103, 102});
        b = b2;
        String b3 = cn.jiguang.ao.c.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 37, Byte.MAX_VALUE, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120, 62, 71, 73, 54, 121, 124, 32, 8, 79, 105});
        c = b3;
        a = "";
        d = 0L;
        e = 43200L;
        f = "";
        i = "";
        LinkedList<String> linkedList = new LinkedList<>();
        j = linkedList;
        linkedList.clear();
        j.add(b2);
        j.add(b3);
    }

    public static HashMap<String, List<String>> a(String str) {
        HashMap<String, List<String>> hashMap = new HashMap<>();
        try {
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JActFolderConfManager", "parse package folder map data config failed, " + th.getMessage());
        }
        if (TextUtils.isEmpty(str)) {
            return hashMap;
        }
        for (String str2 : str.split("&&")) {
            String[] split = str2.split(com.alipay.sdk.sys.a.b);
            String str3 = split[0];
            String str4 = split[1];
            if (!TextUtils.isEmpty(str3)) {
                hashMap.put(str4, Arrays.asList(str3.split("@")));
            }
        }
        cn.jiguang.w.a.b("JActFolderConfManager", "parse package folder config\n data: " + str + "\n folder size: " + hashMap.size());
        return hashMap;
    }

    private static JSONObject a(Context context, String str, long j2) {
        try {
            i(context);
            List<String> d2 = cn.jiguang.common.n.c.a().d(context);
            boolean f2 = cn.jiguang.ar.a.a().f(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_SNAPTIME);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.alipay.sdk.sys.a.f, str);
            jSONObject.put("uid", j2);
            jSONObject.put("sign", g);
            jSONObject.put("al", "");
            jSONObject.put("ver", 3);
            int i2 = 1;
            jSONObject.put("can_read", d2.isEmpty() ? 1 : 0);
            jSONObject.put("wx_sign", h);
            if (!f2) {
                i2 = 0;
            }
            jSONObject.put("use_wl", i2);
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JActFolderConfManager", "package app list probe req data failed, " + th.getMessage());
            return null;
        }
    }

    public static void a(Context context) {
        cn.jiguang.ah.d.b(new a(context));
    }

    public static void a(LinkedList<String> linkedList) {
        if (!a.C0008a.a || linkedList == null || linkedList.size() <= 0) {
            return;
        }
        cn.jiguang.w.a.b("JActFolderConfManager", "setTestUrls use folder data config url :" + linkedList);
        j.clear();
        j.addAll(linkedList);
    }

    public static synchronized String b(Context context) {
        synchronized (e.class) {
            if (!TextUtils.isEmpty(f)) {
                return f;
            }
            String c2 = cn.jiguang.ao.e.c(context, "afm.cache");
            if (!TextUtils.isEmpty(c2)) {
                f = cn.jiguang.ap.b.b(c2, a.C0008a.l);
            }
            return f;
        }
    }

    public static List<String> b(String str) {
        List<String> arrayList = new ArrayList<>();
        try {
            if (TextUtils.isEmpty(str)) {
                return arrayList;
            }
            arrayList = Arrays.asList(str.split(com.alipay.sdk.sys.a.b));
            cn.jiguang.w.a.b("JActFolderConfManager", "parse wx ids config\n wxIds list size: " + arrayList.size() + "\n data: " + str);
            return arrayList;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JActFolderConfManager", "parseWxIdsConfig failed, error: " + th.getMessage());
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject b(Context context, String str) {
        JSONObject jSONObject;
        int optInt;
        String optString;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String a2 = i.a(str, true);
            jSONObject = new JSONObject(a2);
            cn.jiguang.w.a.b("JActFolderConfManager", "decode success, server active config:" + a2);
            optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
            optString = jSONObject.optString("message");
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JActFolderConfManager", "refreshConfigData failed, errMsg: " + th.getMessage());
        }
        if (optInt != 2000) {
            cn.jiguang.w.a.f("JActFolderConfManager", "request active config failed, code: " + optInt + ", msg: " + optString);
            return null;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("data");
        if (optJSONObject != null) {
            long optLong = optJSONObject.optLong("req_gap");
            String optString2 = optJSONObject.optString("af");
            String optString3 = optJSONObject.optString("sign", "");
            String optString4 = optJSONObject.optString("wx_sign", "");
            String optString5 = optJSONObject.optString("wx_ids", "");
            cn.jiguang.w.a.b("JActFolderConfManager", "server active config\n internal: " + optLong + "\n sign: " + optString3 + "\n content: " + optString2 + "\n wx_sign: " + optString4 + "\n wx_ids: " + optString5);
            return optJSONObject;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, long j2) {
        d = System.currentTimeMillis();
        long max = Math.max(600L, j2);
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.common", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("fd_last_time", d).putLong("fd_internal_time", max).apply();
        }
        e = max;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.common", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("req_sign", str).apply();
            sharedPreferences.edit().putString("req_wx_sign", str2).apply();
        }
        g = str;
        h = str2;
    }

    public static synchronized String c(Context context) {
        synchronized (e.class) {
            if (!TextUtils.isEmpty(i)) {
                return i;
            }
            String c2 = cn.jiguang.ao.e.c(context, "wxids.cache");
            if (!TextUtils.isEmpty(c2)) {
                i = cn.jiguang.ap.b.b(c2, a.C0008a.l);
            }
            return i;
        }
    }

    public static boolean d(Context context) {
        return Build.VERSION.SDK_INT <= 28 && (cn.jiguang.ah.d.a(context, "android.permission.READ_EXTERNAL_STORAGE") || cn.jiguang.ah.d.a(context, "android.permission.WRITE_EXTERNAL_STORAGE"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(Context context) {
        SharedPreferences sharedPreferences;
        if (d == 0 && (sharedPreferences = context.getSharedPreferences("cn.jiguang.common", 0)) != null) {
            d = sharedPreferences.getLong("fd_last_time", 0L);
            e = sharedPreferences.getLong("fd_internal_time", 43200L);
        }
        return System.currentTimeMillis() - d >= e * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String h(Context context) {
        String b2;
        try {
            b2 = cn.jiguang.ah.d.b(context);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JActFolderConfManager", "request folder data config exception:" + th.getMessage());
        }
        if (TextUtils.isEmpty(b2)) {
            cn.jiguang.w.a.f("JActFolderConfManager", "request folder data config failed because can't get appKey");
            return null;
        }
        long c2 = cn.jiguang.ah.d.c(context);
        if (c2 == 0) {
            cn.jiguang.w.a.f("JActFolderConfManager", "request folder data config failed because can't get uid");
            return null;
        } else if (cn.jiguang.ah.d.t(context)) {
            cn.jiguang.w.a.b("JActFolderConfManager", "sdk is banned, not request data config");
            return null;
        } else if (d(context)) {
            cn.jiguang.w.a.b("JActFolderConfManager", "it can get packages, so need not to request folder config");
            return null;
        } else {
            JSONObject a2 = a(context, b2, c2);
            if (a2 == null) {
                cn.jiguang.w.a.f("JActFolderConfManager", "package request data failed.");
                return null;
            }
            h.a(context, j);
            Iterator<String> it = j.iterator();
            while (it.hasNext()) {
                String next = it.next();
                cn.jiguang.w.a.b("JActFolderConfManager", "url:" + next + ", param json:" + a2.toString());
                cn.jiguang.ak.a aVar = new cn.jiguang.ak.a(next);
                aVar.a("Content-Type", "text/plain");
                aVar.a("Accept", "application/json");
                aVar.a("Charset", "UTF-8");
                aVar.a(i.b(a2.toString(), true));
                cn.jiguang.ak.b a3 = cn.jiguang.ak.c.a(context, aVar);
                int b3 = a3.b();
                String a4 = a3.a();
                cn.jiguang.w.a.b("JActFolderConfManager", "request folder data config code:" + b3 + ", body:" + a4);
                if (200 == b3 && !TextUtils.isEmpty(a4)) {
                    return a4;
                }
            }
            return null;
        }
    }

    private static void i(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.common", 0);
        if (sharedPreferences != null) {
            g = sharedPreferences.getString("req_sign", "");
            h = sharedPreferences.getString("req_wx_sign", "");
        }
    }
}