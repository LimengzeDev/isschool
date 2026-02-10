package cn.jiguang.bs;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.jiguang.ah.a;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.bx.i;
import cn.jiguang.f.h;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class f {
    public static final String e;
    public static final String f;
    public static String g;
    public static String h;
    public static boolean i;
    private static LinkedList<String> o;
    private static boolean p;
    private static final String j = cn.jiguang.cn.d.b(new byte[]{62, 82, 38, 113, 19, 93, 73, 85, 84, 2, 23, 92, 58, 34, 40, 115, 19, 47, 78, 84, 32, 3, 19, 40, 57, 83, 32, 114, 23, 93, 49, 82});
    private static String k = "";
    private static String l = "/v3/report";
    public static final String a = cn.jiguang.cn.d.b(new byte[]{33, 1, 16, 43, 56, 37, 33, 4, 16, 44, 56, 32, 33, 7, 16, 33});
    public static final String b = cn.jiguang.cn.d.b(new byte[]{120, 95, 80, 43, 56, 37, 33, 4, 16, 44, 56, 32, 112, 96, 75, 56});
    public static JSONObject c = null;
    public static boolean d = true;
    private static ConcurrentHashMap<String, a> m = new ConcurrentHashMap<>();
    private static Handler n = new Handler(b());

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a extends cn.jiguang.cm.b {
        public Context a;
        public String b;
        public String c;
        public JSONObject d;
        public File e;
        public long f = SystemClock.elapsedRealtime();

        public a(Context context, String str, String str2, JSONObject jSONObject) {
            this.a = context;
            this.b = str;
            this.c = str2;
            this.d = jSONObject;
        }

        @Override // cn.jiguang.cm.b
        public void a() {
            cn.jiguang.bq.d.c("ReportUtils", "task id is : " + this.b + " running save file");
            File a = d.a(this.a, this.c, this.d, true);
            this.e = a;
            if (a != null) {
                a aVar = (a) f.m.get(this.b);
                if (aVar != null) {
                    aVar.e = this.e;
                    f.m.replace(this.b, aVar);
                }
                cn.jiguang.bq.d.c("ReportUtils", "task id is : " + this.b + ", save file : " + this.c + ", file is : " + this.e.getAbsolutePath());
            }
        }
    }

    static {
        String b2 = cn.jiguang.cn.d.b(new byte[]{123, 98, 112, 68, 83, 55, 98, 102, 100, 67, 72, 55, 107, 120});
        e = b2;
        String b3 = cn.jiguang.cn.d.b(new byte[]{106, 124, 119, 101, 67, 13, 112, 120, 96, 39, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        f = b3;
        g = "";
        h = "";
        LinkedList<String> linkedList = new LinkedList<>();
        o = linkedList;
        linkedList.clear();
        o.add(b2);
        o.add(b3);
        p = false;
        i = true;
    }

    public static int a(Context context, Set<String> set, JSONObject jSONObject, File file, ReportCallBack reportCallBack) {
        return a(context, set, jSONObject, file, reportCallBack, "");
    }

    public static int a(Context context, Set<String> set, JSONObject jSONObject, File file, ReportCallBack reportCallBack, String str) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() != 0) {
                    if (!cn.jiguang.f.a.e(context)) {
                        cn.jiguang.bq.d.i("ReportUtils", "no network, give up upload");
                        if (TextUtils.isEmpty(str)) {
                            d.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-2);
                        }
                        return -2;
                    }
                    Pair<byte[], Integer> a2 = a(jSONObject.toString(), true, 2);
                    if (a2 != null && a2.first != null && ((byte[]) a2.first).length != 0) {
                        byte[] bArr = (byte[]) a2.first;
                        int intValue = ((Integer) a2.second).intValue();
                        cn.jiguang.bq.d.c("ReportUtils", "will upload length=" + bArr.length);
                        if (a(context, set, bArr.length, cn.jiguang.bv.c.d(context))) {
                            i.a().a(context, i.a().a(context, jSONObject, bArr, intValue, file, set, reportCallBack, str));
                            return 1;
                        }
                        int a3 = a(context, bArr, intValue, set);
                        if (a3 == 0) {
                            cn.jiguang.bq.d.c("ReportUtils", "http upload success json=" + cn.jiguang.f.d.a(jSONObject));
                            if (TextUtils.isEmpty(str)) {
                                cn.jiguang.f.c.a(file);
                            } else {
                                c(str);
                            }
                        }
                        if (a3 != 1) {
                            if (TextUtils.isEmpty(str)) {
                                d.a(file);
                            }
                            if (reportCallBack != null) {
                                reportCallBack.onFinish(a3);
                            }
                        }
                        return a3;
                    }
                    cn.jiguang.bq.d.i("ReportUtils", "package body failed, give up upload");
                    if (TextUtils.isEmpty(str)) {
                        d.a(file);
                    }
                    if (reportCallBack != null) {
                        reportCallBack.onFinish(-1);
                    }
                    return -1;
                }
            } catch (Throwable th) {
                try {
                    cn.jiguang.bq.d.i("ReportUtils", "upload failed, error:" + th);
                    if (TextUtils.isEmpty(str)) {
                        d.a(file);
                    }
                    if (reportCallBack != null) {
                        reportCallBack.onFinish(-1);
                    }
                    return -1;
                } catch (Throwable th2) {
                    if (0 != 1) {
                        if (TextUtils.isEmpty(str)) {
                            d.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(0);
                        }
                    }
                    throw th2;
                }
            }
        }
        cn.jiguang.bq.d.i("ReportUtils", "upload content is empty, do nothing");
        if (TextUtils.isEmpty(str)) {
            d.a(file);
        }
        if (reportCallBack != null) {
            reportCallBack.onFinish(-1);
        }
        return -1;
    }

    private static int a(Context context, byte[] bArr, int i2, Set<String> set) {
        g a2;
        String str;
        LinkedHashSet<String> a3 = a(context, set);
        if (a3 == null || a3.isEmpty()) {
            cn.jiguang.bq.d.i("ReportUtils", "can't get url, give up upload");
            return -2;
        } else if (c(set)) {
            cn.jiguang.bq.d.c("ReportUtils", "types=" + set + " support tcp report only");
            return -2;
        } else {
            String str2 = " type=" + set;
            for (String str3 : a3) {
                if (TextUtils.isEmpty(str3)) {
                    cn.jiguang.bq.d.i("ReportUtils", "can't get url, give up upload");
                } else if (Build.VERSION.SDK_INT < 28 || str3.startsWith(a.C0008a.d)) {
                    if (!str3.endsWith(l)) {
                        str3 = str3 + l;
                    }
                    String str4 = str3;
                    cn.jiguang.bq.d.c("ReportUtils", "upload" + str2 + " to url:" + str4);
                    int a4 = b.a(context, str4, bArr, i2, 3, 1).a();
                    if (a4 == -3) {
                        d.a(context, cn.jiguang.d.a.e(context));
                        return -2;
                    }
                    if (a4 == -1) {
                        str = "upload" + str2 + " error:" + a2.b();
                    } else if (a4 == 0) {
                        return 0;
                    } else {
                        str = "upload" + str2 + " failed";
                    }
                    cn.jiguang.bq.d.c("ReportUtils", str);
                } else {
                    cn.jiguang.bq.d.i("ReportUtils", "won't use http at device since 28");
                }
            }
            return -1;
        }
    }

    private static Pair<byte[], Integer> a(String str, boolean z, int i2) {
        String str2;
        try {
            byte[] bytes = str.getBytes("UTF-8");
            if (z) {
                try {
                    bytes = cn.jiguang.f.i.a(bytes);
                } catch (IOException unused) {
                    return null;
                }
            }
            int a2 = cn.jiguang.cn.g.a();
            String a3 = cn.jiguang.cn.g.a(a2);
            if (i2 == 1) {
                str2 = a;
            } else if (i2 != 2) {
                return null;
            } else {
                str2 = b;
            }
            return new Pair<>(cn.jiguang.cn.g.a(bytes, a3, str2, true), Integer.valueOf(a2));
        } catch (UnsupportedEncodingException | Exception unused2) {
            return null;
        }
    }

    public static String a(Context context, String str, String str2) {
        return a(context, str, str2, false);
    }

    public static String a(Context context, String str, String str2, boolean z) {
        String e2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.k())).longValue();
        if (longValue == 0) {
            cn.jiguang.bq.d.c("ReportUtils", " miss uid,generate report token failed");
            return null;
        }
        if (z) {
            e2 = j;
        } else {
            String str3 = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.n());
            if (TextUtils.isEmpty(str3)) {
                str3 = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.o());
            }
            e2 = cn.jiguang.f.g.e(str3);
        }
        String k2 = cn.jiguang.f.g.k(longValue + e2 + str);
        if (cn.jiguang.f.g.a(k2)) {
            return null;
        }
        try {
            return Base64.encodeToString((longValue + ":" + k2 + ":" + str2).getBytes(), 10);
        } catch (Exception unused) {
            cn.jiguang.bq.d.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    public static String a(String str) {
        try {
            return cn.jiguang.cn.g.b(str, cn.jiguang.cn.b.a(), cn.jiguang.cn.b.a);
        } catch (Throwable unused) {
            cn.jiguang.bq.d.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    private static ArrayList<JSONArray> a(JSONArray jSONArray, int i2, int i3) {
        ArrayList<JSONArray> arrayList = new ArrayList<>();
        if (jSONArray != null && jSONArray.length() != 0) {
            if (jSONArray.length() == 1) {
                arrayList.add(jSONArray);
                return arrayList;
            }
            JSONArray jSONArray2 = new JSONArray();
            int i4 = 0;
            int i5 = 0;
            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                JSONObject optJSONObject = jSONArray.optJSONObject(length);
                try {
                    int b2 = cn.jiguang.f.d.b(optJSONObject);
                    if (b2 != 0) {
                        int i6 = i4 + b2;
                        if (i6 > i3) {
                            break;
                        }
                        int i7 = i5 + b2;
                        if (i7 > i2) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            JSONArray jSONArray3 = new JSONArray();
                            try {
                                jSONArray3.put(optJSONObject);
                                jSONArray2 = jSONArray3;
                            } catch (Throwable th) {
                                th = th;
                                jSONArray2 = jSONArray3;
                                cn.jiguang.bq.d.i("ReportUtils", "partition exception:" + th);
                            }
                        } else {
                            jSONArray2.put(optJSONObject);
                            b2 = i7;
                        }
                        i5 = b2;
                        i4 = i6;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (jSONArray2.length() > 0) {
                arrayList.add(jSONArray2);
            }
        }
        return arrayList;
    }

    public static LinkedHashSet<String> a(Context context, Set<String> set) {
        String[] split;
        StringBuilder sb;
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        LinkedList<String> c2 = c();
        if (JCoreManager.isTestEnv() && c2 != null) {
            linkedHashSet.addAll(c2);
            return linkedHashSet;
        }
        Set<String> b2 = cn.jiguang.bs.a.a().b(context).b(set);
        if (b2 != null) {
            for (String str : b2) {
                if (!TextUtils.isEmpty(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        String str2 = a.C0008a.d;
        Iterator<String> it = c2.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                linkedHashSet.add(str2 + next);
            }
        }
        String str3 = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.a(true));
        if (!TextUtils.isEmpty(str3)) {
            for (String str4 : str3.split(",")) {
                if (!cn.jiguang.f.g.f(str4)) {
                    if (!cn.jiguang.f.g.g(str4)) {
                        sb = new StringBuilder();
                    } else if (!i) {
                        sb = new StringBuilder();
                    }
                    sb.append(str2);
                    sb.append(str4);
                    linkedHashSet.add(sb.toString());
                } else if (i) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(str4);
                    linkedHashSet.add(sb.toString());
                }
            }
        }
        LinkedHashSet<String> a2 = cn.jiguang.f.i.a(context, linkedHashSet);
        cn.jiguang.bq.d.c("ReportUtils", "types=" + set + " find after urls=" + a2);
        return a2;
    }

    public static Set<String> a(JSONObject jSONObject) {
        return jSONObject == null ? new HashSet() : c(jSONObject.optJSONArray("content"));
    }

    public static JSONObject a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
            long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.k())).longValue();
            if (longValue == 0) {
                cn.jiguang.bq.d.i("ReportUtils", "miss uid when wrap container info");
                return null;
            }
            jSONObject.put("uid", longValue);
            String e2 = cn.jiguang.d.a.e(context);
            if (cn.jiguang.f.g.a(e2)) {
                cn.jiguang.bq.d.l("ReportUtils", "miss app_key when wrap container info");
                return null;
            }
            jSONObject.put(com.alipay.sdk.cons.b.h, e2);
            ActionManager.getInstance().wrapSdkVersionInfo(jSONObject);
            jSONObject.put("core_sdk_ver", cn.jiguang.a.a.b);
            String g2 = cn.jiguang.d.a.g(context);
            if (cn.jiguang.f.g.a(g2)) {
                cn.jiguang.bq.d.j("ReportUtils", "miss channel when wrap container info,but continue report...");
            } else {
                jSONObject.put("channel", g2);
            }
            Pair<String, Long> c2 = cn.jiguang.c.b.c(context);
            if (c2 == null || cn.jiguang.f.g.a((String) c2.first)) {
                cn.jiguang.bq.d.j("ReportUtils", "miss app version when wrap container info,but continue report...");
            } else {
                jSONObject.put("app_version", c2.first);
            }
            String m2 = cn.jiguang.f.a.m(context);
            if (TextUtils.isEmpty(m2)) {
                m2 = h.c(context);
            }
            if (!TextUtils.isEmpty(m2)) {
                jSONObject.put("network_type", m2);
            }
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("ReportUtils", "wrapContainerInfo exception:" + th);
            return null;
        }
    }

    private static JSONObject a(JSONArray jSONArray, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("content", jSONArray);
        } catch (JSONException unused) {
        }
        cn.jiguang.f.d.a(jSONObject2, jSONObject);
        return jSONObject2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
        if (android.text.TextUtils.isEmpty(r10) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, int i2, JSONObject jSONObject, byte[] bArr, int i3, File file, Set<String> set, ReportCallBack reportCallBack, String str) {
        try {
            cn.jiguang.bq.d.c("ReportUtils", "onTcpReportResult, types=" + set + " code=" + i2);
            if (i2 == -3) {
                d.a(context, cn.jiguang.d.a.e(context));
            } else if (i2 != 0) {
                i2 = a(context, bArr, i3, set);
                if (i2 == 0) {
                    boolean z = JConstants.DEBUG_MODE;
                }
            } else {
                boolean z2 = JConstants.DEBUG_MODE;
                if (TextUtils.isEmpty(str)) {
                    cn.jiguang.f.c.a(file);
                }
                c(str);
            }
            if (reportCallBack != null) {
                reportCallBack.onFinish(i2);
            }
            if (!TextUtils.isEmpty(str)) {
                return;
            }
        } catch (Throwable unused) {
            if (reportCallBack != null) {
                reportCallBack.onFinish(i2);
            }
            if (!TextUtils.isEmpty(str)) {
                return;
            }
        }
        d.a(file);
    }

    public static void a(final Context context, final Object obj) {
        try {
            if (b(obj)) {
                cn.jiguang.cm.d.a("UPLOAD_REPORT", new cn.jiguang.cm.b("ReportUtils#report") { // from class: cn.jiguang.bs.f.1
                    @Override // cn.jiguang.cm.b
                    public void a() {
                        cn.jiguang.bq.d.c("ReportUtils", "push queue report");
                        try {
                            JSONArray c2 = f.c(obj);
                            if (c2 != null) {
                                Set c3 = f.c(c2);
                                if (f.b((Set<String>) c3)) {
                                    f.c(context, c2, c3);
                                } else {
                                    f.d(context, c2, c3);
                                }
                            } else {
                                cn.jiguang.bq.d.c("ReportUtils", "data" + obj + " is empty");
                            }
                        } catch (Throwable unused) {
                        }
                        cn.jiguang.bq.d.c("ReportUtils", "pop queue report");
                    }
                });
            } else {
                cn.jiguang.bq.d.c("ReportUtils", "data is invalid or empty");
            }
            d.b(context);
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("ReportUtils", "report e:" + th);
        }
    }

    public static void a(Context context, String str, Object obj) {
        try {
            cn.jiguang.bq.d.c("ReportUtils", "going to report data at push service");
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("sdk_type", str);
            }
            if (b(obj)) {
                bundle.putString("report_data", obj.toString());
            }
            cn.jiguang.a.a.a(context, "a1", bundle);
        } catch (Throwable th) {
            try {
                cn.jiguang.bq.d.d("ReportUtils", "reportAtPushService", th);
            } catch (Throwable th2) {
                cn.jiguang.bq.d.d("ReportUtils", "reportAtPushService", th2);
            }
        }
    }

    public static void a(Context context, JSONObject jSONObject, ReportCallBack reportCallBack) {
        b(context, jSONObject, reportCallBack);
    }

    private static void a(String str, JSONObject jSONObject, String str2) {
        Context appContext = JConstants.getAppContext(null);
        if (appContext == null) {
            return;
        }
        try {
            a aVar = new a(appContext, str2, str, jSONObject);
            n.postDelayed(aVar, 500L);
            m.put(aVar.b, aVar);
            cn.jiguang.bq.d.c("ReportUtils", "start timer lastTime is : " + aVar.f + ", task id is : " + aVar.b);
        } catch (Throwable unused) {
        }
    }

    public static boolean a(Context context, String str, JSONObject jSONObject) {
        try {
            if (cn.jiguang.f.g.a(str)) {
                cn.jiguang.bq.d.c("ReportUtils", "file_name is null , give up save ");
                return false;
            } else if (context != null) {
                return cn.jiguang.f.c.c(cn.jiguang.f.c.a(context, str), jSONObject != null ? jSONObject.toString() : "");
            } else {
                cn.jiguang.bq.d.c("ReportUtils", "context is null , give up save " + str);
                return false;
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.c("ReportUtils", "writeLogFile e:" + th);
            return false;
        }
    }

    private static boolean a(Context context, Set<String> set, int i2, boolean z) {
        return d && ((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.j())).booleanValue() && i2 < (z ? 30650 : 30680) && set != null && !set.contains("crash_log") && !set.contains("operate_event");
    }

    private static Looper b() {
        HandlerThread handlerThread = new HandlerThread("jg_timer") { // from class: cn.jiguang.bs.f.2
            @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        };
        handlerThread.start();
        return handlerThread.getLooper();
    }

    public static String b(String str) {
        try {
            return cn.jiguang.cn.g.b(str, cn.jiguang.cn.b.b(), cn.jiguang.cn.b.b);
        } catch (Throwable unused) {
            cn.jiguang.bq.d.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    private static String b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString(com.alipay.sdk.packet.e.p);
        }
        return null;
    }

    private static JSONArray b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            if (optJSONObject != null && optJSONObject.length() > 0) {
                jSONArray2.put(optJSONObject);
            }
        }
        return jSONArray2;
    }

    private static void b(Context context, JSONObject jSONObject, ReportCallBack reportCallBack) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() > 0) {
                    JSONObject a2 = a(context);
                    if (a2 == null) {
                        cn.jiguang.bq.d.l("ReportUtils", "wrap data failed");
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-1);
                        }
                    } else {
                        String b2 = b(jSONObject);
                        JSONObject a3 = a(new JSONArray().put(jSONObject), a2);
                        HashSet hashSet = new HashSet();
                        hashSet.add(b2);
                        cn.jiguang.bq.d.c("ReportUtils", "reportWithoutStore type=" + b2);
                        a(context, hashSet, a3, null, reportCallBack);
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.bq.d.l("ReportUtils", "reportWithoutStore exception:" + th);
            }
        }
        d.b(context);
    }

    private static boolean b(Object obj) {
        return obj instanceof String ? ((String) obj).length() > 2 : obj instanceof JSONObject ? ((JSONObject) obj).length() > 0 : (obj instanceof JSONArray) && b((JSONArray) obj).length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Set<String> set) {
        if (set == null) {
            return false;
        }
        return set.contains(PushSA.REPORT_ACTIVE_LAUNCH) || set.contains(PushSA.REPORT_ACTIVE_TERMINATE) || set.contains("sdk_type") || set.contains("android_notification_state") || set.contains("operate_event");
    }

    private static LinkedList<String> c() {
        return o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<String> c(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String b2 = b(jSONArray.optJSONObject(i2));
                if (b2 == null) {
                    b2 = "";
                }
                hashSet.add(b2);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0001, B:16:0x0037, B:18:0x003d, B:9:0x0020, B:11:0x0024, B:12:0x002e, B:14:0x0032), top: B:25:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONArray c(Object obj) {
        JSONArray put;
        JSONArray b2;
        try {
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("ReportUtils", "adapt JSONArray e:" + th);
        }
        if (obj instanceof String) {
            try {
                try {
                    put = new JSONArray((String) obj);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                put = new JSONArray().put(new JSONObject((String) obj));
            }
            b2 = b(put);
            if (b2 != null) {
                if (b2.length() > 0) {
                    return b2;
                }
            }
            return null;
        }
        if (obj instanceof JSONObject) {
            put = new JSONArray().put(obj);
        } else {
            if (obj instanceof JSONArray) {
                put = (JSONArray) obj;
            }
            put = null;
        }
        b2 = b(put);
        if (b2 != null) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, JSONArray jSONArray, Set<String> set) {
        try {
            String a2 = cn.jiguang.bs.a.a().a(context).a(set);
            JSONObject a3 = a(context);
            boolean z = a3 != null;
            StringBuilder sb = new StringBuilder();
            sb.append(File.separator);
            sb.append(a2);
            sb.append(File.separator);
            sb.append(z ? "tmp" : "nowrap");
            String sb2 = sb.toString();
            Iterator<JSONArray> it = a(jSONArray, 40960, 204800).iterator();
            while (it.hasNext()) {
                JSONObject a4 = a(it.next(), a3);
                File a5 = d.a(context, sb2, a4, z);
                cn.jiguang.bq.d.c("ReportUtils", "save report types=" + set + " at " + sb2 + File.separator + a5.getName());
                if (z) {
                    a(context, set, a4, a5, null);
                }
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.l("ReportUtils", "report exception:" + th);
        }
    }

    private static void c(String str) {
        a aVar;
        cn.jiguang.bq.d.c("ReportUtils", "cancelTimer, task id is : " + str);
        if (TextUtils.isEmpty(str) || (aVar = m.get(str)) == null) {
            return;
        }
        if (SystemClock.elapsedRealtime() - aVar.f > 500) {
            if (aVar.e != null) {
                cn.jiguang.f.c.a(aVar.e);
            }
            d.a(aVar.e);
        } else if (aVar != null) {
            n.removeCallbacks(aVar);
        }
        m.remove(aVar.b);
    }

    private static boolean c(Set<String> set) {
        return set.contains("sdk_jid") && set.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context, JSONArray jSONArray, Set<String> set) {
        try {
            String a2 = cn.jiguang.bs.a.a().a(context).a(set);
            JSONObject a3 = a(context);
            boolean z = a3 != null;
            StringBuilder sb = new StringBuilder();
            sb.append(File.separator);
            sb.append(a2);
            sb.append(File.separator);
            sb.append(z ? "tmp" : "nowrap");
            String sb2 = sb.toString();
            Iterator<JSONArray> it = a(jSONArray, 40960, 204800).iterator();
            while (it.hasNext()) {
                JSONObject a4 = a(it.next(), a3);
                if (z) {
                    String uuid = UUID.randomUUID().toString();
                    a(sb2, a4, uuid);
                    a(context, set, a4, null, null, uuid);
                } else {
                    File a5 = d.a(context, sb2, a4, false);
                    cn.jiguang.bq.d.c("ReportUtils", "save report types=" + set + " at " + sb2 + File.separator + a5.getName());
                }
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.l("ReportUtils", "report exception:" + th);
        }
    }
}