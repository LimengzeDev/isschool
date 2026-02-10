package cn.jiguang.e;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.jiguang.bq.d;
import cn.jiguang.bx.e;
import cn.jiguang.bx.h;
import cn.jiguang.bx.j;
import cn.jiguang.cm.b;
import cn.jiguang.cn.g;
import cn.jiguang.f.c;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.service.DownloadProvider;
import com.coremedia.iso.boxes.UserBox;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.io.File;
import java.io.LineNumberReader;
import java.io.StringReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

public class a extends b {
    private static Boolean g;
    private static Boolean i;
    private static a k;
    Context a;
    private int c;
    private long[] d;
    private String e;
    private volatile boolean j;
    private boolean m;
    private static final String b = ".jpush" + File.separator + ".shareinfo" + File.separator;
    private static final Object f = new Object();
    private static final byte[] l = {104, 125, 115, 99, 73, 105, 119, 124, 115, Byte.MAX_VALUE, 68, 115, 124, 122, 96, 120, 83, 69, 106};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.e.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class C0021a {
        private int b = -1;
        private String c;
        private long d;
        private String e;
        private String f;
        private int g;
        private long h;
        private String i;

        C0021a() {
        }

        public String toString() {
            return "ShareProcessBean{idc=" + this.b + ", uuid='" + this.c + "', uid=" + this.d + ", pkgname='" + this.e + "', appkey='" + this.f + "', sdkVersion=" + this.g + ", uuidCreateTime=" + this.h + ", deviceId=" + this.i + '}';
        }
    }

    private a() {
        cn.jiguang.bt.b.a("share_process_executor");
        this.h = "ShareProcessManager";
    }

    private static ActivityInfo a(String str, Context context) {
        String str2;
        try {
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.DownloadActivity");
            intent.addCategory(str);
            intent.setPackage(str);
            ActivityInfo activityInfo = context.getPackageManager().resolveActivity(intent, 0).activityInfo;
            if ((activityInfo instanceof ActivityInfo) && ((ComponentInfo) activityInfo).exported && ((ComponentInfo) activityInfo).enabled) {
                ActivityInfo activityInfo2 = activityInfo;
                if ("jpush.custom".equals(activityInfo.taskAffinity)) {
                    ActivityInfo activityInfo3 = activityInfo;
                    if (activityInfo.theme == 16973840) {
                        ActivityInfo activityInfo4 = activityInfo;
                        return activityInfo;
                    }
                    str2 = "download activity theme must config as @android:style/Theme.Translucent.NoTitleBar";
                } else {
                    str2 = "download activity need config taskAffinity is jpush.custom";
                }
                d.c("ShareProcessManager", str2);
            }
        } catch (Throwable th) {
            d.i("ShareProcessManager", "check downloadActivity error:" + th.getMessage());
        }
        d.c("ShareProcessManager", "DownloadActivity is invalid in " + str);
        return null;
    }

    private C0021a a(String str) {
        Throwable th;
        C0021a c0021a;
        try {
        } catch (Throwable th2) {
            th = th2;
            c0021a = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        c0021a = new C0021a();
        try {
            long optLong = jSONObject.optLong("u");
            String optString = jSONObject.optString("ak");
            String optString2 = jSONObject.optString("pn");
            String optString3 = jSONObject.optString("ud");
            int optInt = jSONObject.optInt("idc", -1);
            int optInt2 = jSONObject.optInt(com.alipay.sdk.sys.a.h);
            long optLong2 = jSONObject.optLong("uct", -1L);
            String optString4 = jSONObject.optString("di");
            c0021a.d = optLong;
            c0021a.c = optString3;
            c0021a.f = optString;
            c0021a.b = optInt;
            c0021a.e = optString2;
            c0021a.g = optInt2;
            c0021a.h = optLong2;
            c0021a.i = optString4;
        } catch (Throwable th3) {
            th = th3;
            d.i("ShareProcessManager", "parse json to shareBean failed:" + th.getMessage());
            return c0021a;
        }
        return c0021a;
    }

    public static String a(Context context, Uri uri) {
        try {
        } catch (Throwable th) {
            d.i("ShareProcessManager", "parseUriFromProvider failed:" + th.getMessage());
        }
        if (uri == null) {
            return cn.jiguang.a.a.b;
        }
        String queryParameter = uri.getQueryParameter("kpgt");
        if (TextUtils.isEmpty(queryParameter)) {
            return cn.jiguang.a.a.b;
        }
        String b2 = g.b(queryParameter, cn.jiguang.a.a.i);
        if (TextUtils.isEmpty(b2)) {
            return "-6";
        }
        JSONObject jSONObject = new JSONObject(b2);
        String optString = jSONObject.optString("kta");
        d.c("ShareProcessManager", "action:" + optString);
        if (!TextUtils.isEmpty(optString)) {
            if (optString.equals("asai")) {
                return e(context);
            }
            if (optString.equals("asm")) {
                d.c("ShareProcessManager", "recv msg:" + jSONObject.toString());
                if (g(context) && ((Integer) cn.jiguang.g.b.a(context, cn.jiguang.g.a.v())).intValue() != 1) {
                    Bundle bundle = new Bundle();
                    bundle.putString("data", jSONObject.toString());
                    cn.jiguang.c.b.a(context, JConstants.SDK_TYPE, "asm", bundle);
                    return "0";
                }
                d.c("ShareProcessManager", "share process is closed!");
                return "-4";
            } else if (optString.equals("asmr")) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("data", jSONObject.toString());
                cn.jiguang.c.b.a(context, JConstants.SDK_TYPE, "asmr", bundle2);
            }
        }
        return cn.jiguang.a.a.b;
    }

    private String a(Context context, String str, String str2, HashMap<String, String> hashMap) {
        try {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            String str3 = str + ".DownloadProvider";
            if (!str3.startsWith("content://")) {
                str3 = "content://" + str3;
            }
            Uri parse = Uri.parse(str3);
            JSONObject jSONObject = new JSONObject();
            Uri.Builder buildUpon = parse.buildUpon();
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("kta", str2);
            }
            if (hashMap != null && !hashMap.isEmpty()) {
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            buildUpon.appendQueryParameter("kpgt", g.a(jSONObject.toString(), cn.jiguang.a.a.i));
            return contentResolver.getType(buildUpon.build());
        } catch (Throwable th) {
            d.i("ShareProcessManager", "callUriToDownloadProvider error:" + th.getMessage());
            return null;
        }
    }

    private static JSONObject a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (Throwable th) {
                d.i("ShareProcessManager", "mapToJSONObject error:" + th.getMessage());
            }
        }
        return jSONObject;
    }

    public static void a(Context context, String str) {
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            d.i("ShareProcessManager", "deletFileIfUninstall failed ,context is null or pkgname is empty");
            return;
        }
        try {
            if (cn.jiguang.f.a.c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                File d = d(context, str);
                if (d.exists()) {
                    d.delete();
                    return;
                }
                str2 = "not found file in sdcard,filepath:" + d.getAbsolutePath();
            } else {
                str2 = "no write sdcard permission when deletFileIfUninstall";
            }
            d.c("ShareProcessManager", str2);
        } catch (Throwable unused) {
        }
    }

    private boolean a(String str, ComponentInfo componentInfo) {
        if (componentInfo == null || !(componentInfo instanceof ProviderInfo)) {
            return false;
        }
        ProviderInfo providerInfo = (ProviderInfo) componentInfo;
        d.a("ShareProcessManager", "scan exported:" + providerInfo.exported + ",enable:" + providerInfo.enabled + ",authority:" + providerInfo.authority + ",process:" + providerInfo.processName);
        if (providerInfo.exported && providerInfo.enabled && !TextUtils.isEmpty(providerInfo.authority)) {
            if (TextUtils.equals(str + ".DownloadProvider", providerInfo.authority)) {
                return true;
            }
        }
        d.c("ShareProcessManager", "downloadprovider config error,exported:" + providerInfo.exported + ",enable:" + providerInfo.enabled + ",authority:" + providerInfo.authority + ",process:" + providerInfo.processName);
        return false;
    }

    private C0021a b(Context context, String str) {
        C0021a c;
        try {
            String a = a(context, str, "asai", null);
            d.c("ShareProcessManager", "get type from:" + str + ",info:" + a);
            if (a != null) {
                if (TextUtils.isEmpty(a) || a.length() <= 10) {
                    d.c("ShareProcessManager", "is not shareprocessbean info");
                    return null;
                }
                String b2 = g.b(a, cn.jiguang.a.a.i);
                if (TextUtils.isEmpty(b2)) {
                    d.c("ShareProcessManager", "decrypt error");
                    return null;
                }
                d.c("ShareProcessManager", "parse success:" + b2);
                c = a(b2);
            } else if (!f(context)) {
                return null;
            } else {
                c = c(context, str);
            }
            return c;
        } catch (Throwable th) {
            d.j("ShareProcessManager", "scanShareProcessBean error:" + th.getMessage());
            return null;
        }
    }

    public static a b() {
        if (k == null) {
            synchronized (f) {
                if (k == null) {
                    k = new a();
                }
            }
        }
        return k;
    }

    private C0021a c(Context context, String str) {
        String str2;
        StringBuilder sb;
        String str3;
        if (JConstants.isAndroidQ(context, false, "do not get share info from SD")) {
            return null;
        }
        if (cn.jiguang.f.a.c(context, "android.permission.READ_EXTERNAL_STORAGE")) {
            File d = d(context, str);
            String d2 = c.d(d);
            if (TextUtils.isEmpty(d2)) {
                d.c("ShareProcessManager", "read info is empty from :" + d.getAbsolutePath());
                return null;
            }
            C0021a a = a(g.b(d2, cn.jiguang.a.a.i));
            if (a == null) {
                sb = new StringBuilder();
                str3 = "parse share process bean with target app:";
            } else if (!cn.jiguang.f.a.f(context, a.e)) {
                d.c("ShareProcessManager", "found target app is uninsatll when scan sdcard,pkgname:" + a.e);
                a(context, a.e);
                return null;
            } else if (a(a.e, context) != null) {
                d.c("ShareProcessManager", "get share bean info from sdcard:" + a.toString());
                return a;
            } else {
                sb = new StringBuilder();
                str3 = "not config DownloadActivity in target app:";
            }
            sb.append(str3);
            sb.append(str);
            str2 = sb.toString();
        } else {
            str2 = "no read sdcard permission";
        }
        d.c("ShareProcessManager", str2);
        return null;
    }

    private static String c() {
        return "cn.jpush.android.intent.DaemonService";
    }

    private Set<C0021a> c(Context context) {
        int i2;
        List list;
        HashSet hashSet = new HashSet();
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction(c());
            list = (List) packageManager.getClass().getDeclaredMethod(cn.jiguang.cn.d.b(l), Intent.class, Integer.TYPE).invoke(packageManager, intent, 0);
        } catch (Throwable th) {
            d.i("ShareProcessManager", "scanOtherApp error:" + th.getMessage());
        }
        if (list != null && list.size() != 0) {
            List<String> arrayList = new ArrayList();
            for (i2 = 0; i2 < list.size(); i2++) {
                ServiceInfo serviceInfo = ((ResolveInfo) list.get(i2)).serviceInfo;
                String str = serviceInfo.name;
                String str2 = serviceInfo.packageName;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !context.getPackageName().equals(str2) && a(str2, cn.jiguang.f.a.b(context, str2, DownloadProvider.class))) {
                    arrayList.add(str2);
                }
            }
            d.c("ShareProcessManager", "valid size:" + arrayList.size());
            Object a = e.a(context, "filter_pkg_list", arrayList);
            if (a instanceof List) {
                arrayList = (List) a;
            }
            d.c("ShareProcessManager", "valid end size:" + arrayList.size());
            for (String str3 : arrayList) {
                C0021a b2 = b(context, str3);
                d.c("ShareProcessManager", "scan share bean from:" + str3);
                if (b2 != null) {
                    hashSet.add(b2);
                }
            }
            d.c("ShareProcessManager", "end share bean list size:" + hashSet.size());
            return hashSet;
        }
        d.c("ShareProcessManager", "query service size is empty");
        return hashSet;
    }

    private static File d(Context context, String str) {
        String d = cn.jiguang.f.g.d(str);
        if (!TextUtils.isEmpty(d)) {
            str = d;
        }
        String i2 = cn.jiguang.f.a.i(context);
        return new File(i2, b + str);
    }

    private void d(Context context) {
        try {
            if (JConstants.isAndroidQ(context, false, "do not save ShareInfo to SD")) {
                return;
            }
            if (cn.jiguang.f.a.c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                File d = d(context, context.getPackageName());
                if (f(context)) {
                    String e = e(context);
                    d.c("ShareProcessManager", "save info to sdcard:" + d.getAbsolutePath());
                    if (!TextUtils.isEmpty(e) && e.length() > 10) {
                        c.a(d);
                        c.c(d, e);
                    }
                } else {
                    c.a(d);
                }
            } else {
                d.c("ShareProcessManager", "no write sdcard permission");
            }
        } catch (Throwable th) {
            d.i("ShareProcessManager", "saveShareInfoToSdCard failed:" + th.getMessage());
        }
    }

    private static String e(Context context) {
        long j;
        String str;
        if (context == null) {
            return "-1";
        }
        if (!g(context) || cn.jiguang.d.a.m(context) != 0) {
            d.c("ShareProcessManager", "[getTypeJson]share process is close by action");
            return "-4";
        } else if (!cn.jiguang.bk.c.a().a(context)) {
            d.c("ShareProcessManager", "getAttachJson,is not support jpush or jmessage ");
            return "-7";
        } else {
            int k2 = cn.jiguang.d.a.k(context);
            if (k2 < 0) {
                d.c("ShareProcessManager", "[getTypeJson]idc<0,need login to get it");
                return "-3";
            }
            long f2 = cn.jiguang.d.a.f(context);
            if (f2 <= 0) {
                d.c("ShareProcessManager", "[getTypeJson]uid<=0,need login to get it");
                return "-2";
            }
            Map map = (Map) cn.jiguang.d.a.j(context);
            if (map != null) {
                str = (String) map.get(UserBox.TYPE);
                j = ((Long) map.get("ct")).longValue();
            } else {
                j = -1;
                str = "";
            }
            String e = cn.jiguang.d.a.e(context);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("u", f2);
                jSONObject.put("p", cn.jiguang.d.a.i(context));
                jSONObject.put("ud", str);
                jSONObject.put("ak", e);
                jSONObject.put("idc", k2);
                jSONObject.put("pn", context.getPackageName());
                jSONObject.put(com.alipay.sdk.sys.a.h, cn.jiguang.a.a.c);
                jSONObject.put("uct", j);
                jSONObject.put("di", cn.jiguang.cn.c.a(context));
                return g.a(jSONObject.toString(), cn.jiguang.a.a.i);
            } catch (JSONException unused) {
                d.c("ShareProcessManager", "[getTypeJson] to json error");
                return cn.jiguang.a.a.b;
            }
        }
    }

    private static boolean f(Context context) {
        Boolean bool = i;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            String p = cn.jiguang.f.a.p(context);
            String lowerCase = "Xiaomi".toLowerCase();
            if (!TextUtils.isEmpty(p) && TextUtils.equals(lowerCase, p.toLowerCase())) {
                d.c("ShareProcessManager", "xiaomi not use activity and sdcard");
                Boolean bool2 = false;
                i = bool2;
                return bool2.booleanValue();
            }
        } catch (Throwable th) {
            d.i("ShareProcessManager", "get MANUFACTURER failed - error:" + th.getMessage());
        }
        i = a(context.getPackageName(), context) != null;
        return i.booleanValue();
    }

    private static boolean g(Context context) {
        Boolean bool = g;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            d.i("ShareProcessManager", "context is null");
            return true;
        }
        try {
            ProviderInfo b2 = cn.jiguang.f.a.b(context, context.getPackageName(), DownloadProvider.class);
            if (b2 == null) {
                d.c("ShareProcessManager", "not found download provider in manifest");
                Boolean bool2 = false;
                g = bool2;
                return bool2.booleanValue();
            }
            if (((ComponentInfo) b2).enabled && ((ComponentInfo) b2).exported) {
                ProviderInfo providerInfo = b2;
                if (!TextUtils.isEmpty(b2.authority)) {
                    Intent intent = new Intent();
                    intent.setPackage(context.getPackageName());
                    intent.setAction("cn.jiguang.android.share.close");
                    Boolean valueOf = Boolean.valueOf(context.getPackageManager().resolveService(intent, 0) == null);
                    g = valueOf;
                    return valueOf.booleanValue();
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("download provider config error,enable");
            sb.append(((ComponentInfo) b2).enabled);
            sb.append(",exported:");
            sb.append(((ComponentInfo) b2).exported);
            sb.append(",authority:");
            ProviderInfo providerInfo2 = b2;
            sb.append(b2.authority);
            d.c("ShareProcessManager", sb.toString());
            Boolean bool3 = false;
            g = bool3;
            return bool3.booleanValue();
        } catch (Throwable th) {
            d.c("ShareProcessManager", "Get isShareProcessModeOpen error#:" + th.getMessage());
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ca A[Catch: all -> 0x02bd, TryCatch #1 {all -> 0x02bd, blocks: (B:3:0x0005, B:5:0x000d, B:7:0x0027, B:14:0x0091, B:16:0x0099, B:19:0x00a1, B:20:0x00c4, B:22:0x00ca, B:24:0x00d6, B:26:0x00de, B:29:0x00ef, B:30:0x00f3, B:32:0x00f9, B:36:0x0106, B:38:0x011a, B:57:0x0219, B:62:0x0231, B:63:0x0236, B:72:0x026f, B:66:0x0242, B:70:0x0267, B:67:0x0250, B:69:0x0258, B:71:0x026a, B:75:0x02b2, B:13:0x0057), top: B:87:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f9 A[Catch: all -> 0x02bd, TRY_LEAVE, TryCatch #1 {all -> 0x02bd, blocks: (B:3:0x0005, B:5:0x000d, B:7:0x0027, B:14:0x0091, B:16:0x0099, B:19:0x00a1, B:20:0x00c4, B:22:0x00ca, B:24:0x00d6, B:26:0x00de, B:29:0x00ef, B:30:0x00f3, B:32:0x00f9, B:36:0x0106, B:38:0x011a, B:57:0x0219, B:62:0x0231, B:63:0x0236, B:72:0x026f, B:66:0x0242, B:70:0x0267, B:67:0x0250, B:69:0x0258, B:71:0x026a, B:75:0x02b2, B:13:0x0057), top: B:87:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0106 A[Catch: all -> 0x02bd, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x02bd, blocks: (B:3:0x0005, B:5:0x000d, B:7:0x0027, B:14:0x0091, B:16:0x0099, B:19:0x00a1, B:20:0x00c4, B:22:0x00ca, B:24:0x00d6, B:26:0x00de, B:29:0x00ef, B:30:0x00f3, B:32:0x00f9, B:36:0x0106, B:38:0x011a, B:57:0x0219, B:62:0x0231, B:63:0x0236, B:72:0x026f, B:66:0x0242, B:70:0x0267, B:67:0x0250, B:69:0x0258, B:71:0x026a, B:75:0x02b2, B:13:0x0057), top: B:87:0x0005 }] */
    @Override // cn.jiguang.cm.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() {
        boolean z;
        long j;
        boolean z2;
        Set<C0021a> c;
        ArrayList arrayList;
        long j2;
        a aVar = this;
        try {
            Map b2 = cn.jiguang.bt.b.b(aVar.a);
            if (b2 != null) {
                aVar.e = (String) b2.get(UserBox.TYPE);
                j = ((Long) b2.get("ct")).longValue();
            } else {
                j = -1;
            }
            d.c("ShareProcessManager", "sp uuid:" + aVar.e + ",createTime:" + j);
        } catch (Throwable th) {
            th = th;
        }
        if (!TextUtils.isEmpty(aVar.e) && j >= 0) {
            z2 = false;
            c = aVar.c(aVar.a);
            if (c != null && !c.isEmpty()) {
                int k2 = cn.jiguang.d.a.k(aVar.a);
                d.c("ShareProcessManager", "mine idc:" + k2);
                arrayList = new ArrayList();
                for (C0021a c0021a : c) {
                    if (k2 == c0021a.b && c0021a.d > 0 && !aVar.a.getPackageName().equals(c0021a.e)) {
                        arrayList.add(c0021a);
                    }
                }
                if (arrayList.size() != 0) {
                    d.c("ShareProcessManager", "not found app by same idc");
                    aVar.j = false;
                    aVar.d(aVar.a);
                }
                ArrayList arrayList2 = new ArrayList();
                aVar.d = new long[arrayList.size()];
                String str = "";
                String str2 = str;
                long j3 = -1;
                int i2 = 0;
                while (i2 < arrayList.size()) {
                    try {
                        d.c("ShareProcessManager", "found same idc app :" + arrayList.get(i2));
                        aVar.d[i2] = ((C0021a) arrayList.get(i2)).d;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        boolean z3 = z2;
                        sb.append(((C0021a) arrayList.get(i2)).d);
                        sb.append(",");
                        str = sb.toString();
                        if (TextUtils.isEmpty(((C0021a) arrayList.get(i2)).c)) {
                            j2 = 0;
                        } else {
                            j2 = 0;
                            if (((C0021a) arrayList.get(i2)).h > 0 && (((C0021a) arrayList.get(i2)).h < j3 || j3 == -1)) {
                                d.c("ShareProcessManager", "found older uuid from:" + ((C0021a) arrayList.get(i2)).e);
                                str2 = ((C0021a) arrayList.get(i2)).c;
                                j3 = ((C0021a) arrayList.get(i2)).h;
                            }
                        }
                        if (((C0021a) arrayList.get(i2)).i != null) {
                            arrayList2.add(((C0021a) arrayList.get(i2)).i);
                        }
                        i2++;
                        aVar = this;
                        z2 = z3;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = this;
                        try {
                            d.l("ShareProcessManager", "#unception, execute ScanAppAction failed:" + th);
                            z = false;
                            aVar.j = z;
                            aVar.d(aVar.a);
                            return;
                        } catch (Throwable th3) {
                            aVar.j = false;
                            aVar.d(aVar.a);
                            throw th3;
                        }
                    }
                }
                boolean z4 = z2;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("oldestUUID:");
                sb2.append(str2);
                sb2.append(",oldestTime:");
                sb2.append(j3);
                sb2.append(",localTime:");
                sb2.append(j);
                sb2.append(",localUUID:");
                aVar = this;
                sb2.append(aVar.e);
                d.c("ShareProcessManager", sb2.toString());
                if (TextUtils.isEmpty(str2)) {
                    d.c("ShareProcessManager", "not found other app(contains uuid) ");
                } else if (z4) {
                    if (j3 > j) {
                        d.c("ShareProcessManager", "jump time");
                    }
                    aVar.e = str2;
                    cn.jiguang.bt.b.a(aVar.a, str2, j3);
                } else {
                    if (j != j3) {
                        d.c("ShareProcessManager", "the time exception");
                        cn.jiguang.bt.b.a(aVar.a, aVar.e, j);
                    } else if (!aVar.e.equals(str2)) {
                        d.c("ShareProcessManager", "same time but uuid is not same");
                        cn.jiguang.bt.b.a(aVar.a, "", System.currentTimeMillis());
                    }
                    aVar.e = str2;
                }
                d.c("ShareProcessManager", "use uuid:" + aVar.e + ",uids:" + str);
                cn.jiguang.bt.b.a(aVar.a, JConstants.SDK_TYPE, 30, 0, j.b(), 0L, cn.jiguang.bz.b.a(cn.jiguang.d.a.f(aVar.a), aVar.e, aVar.d));
                z = false;
                aVar.j = z;
                aVar.d(aVar.a);
                return;
            }
            d.c("ShareProcessManager", "scan app list is empty");
            aVar.j = false;
            aVar.d(aVar.a);
        }
        d.c("ShareProcessManager", "not found uuid,create uuid");
        aVar.e = UUID.randomUUID().toString();
        j = System.currentTimeMillis();
        d.c("ShareProcessManager", "save uuid and createtime to sp,uuid:" + aVar.e + ",createtime:" + j);
        cn.jiguang.bt.b.a(aVar.a, aVar.e, j);
        z2 = true;
        c = aVar.c(aVar.a);
        if (c != null) {
            int k22 = cn.jiguang.d.a.k(aVar.a);
            d.c("ShareProcessManager", "mine idc:" + k22);
            arrayList = new ArrayList();
            while (r10.hasNext()) {
            }
            if (arrayList.size() != 0) {
            }
        }
        d.c("ShareProcessManager", "scan app list is empty");
        aVar.j = false;
        aVar.d(aVar.a);
    }

    public synchronized void a(Context context) {
        if (g(context) && cn.jiguang.bt.b.c(context) == 0) {
            if (!cn.jiguang.bk.c.a().a(context)) {
                d.c("ShareProcessManager", "is not support jpush or jmessage ");
                return;
            }
            Object a = e.a(context, "getwakeenable", null);
            if ((a instanceof Boolean) && !((Boolean) a).booleanValue()) {
                d.c("ShareProcessManager", "wake disable,not scan share app");
                return;
            } else if (this.j) {
                d.c("ShareProcessManager", "isAttaching");
                return;
            } else {
                this.a = context;
                this.j = true;
                d.c("ShareProcessManager", "scanOtherApp...");
                this.c = 0;
                cn.jiguang.bt.b.b(this, new int[0]);
                return;
            }
        }
        d.c("ShareProcessManager", "share process is close by action");
        a(context, context.getPackageName());
    }

    public void a(Context context, int i2) {
        d.c("ShareProcessManager", "requestTimeOut,cmd:" + i2 + ",isAttaching:" + this.j);
        if (i2 != 30 || this.j) {
            return;
        }
        this.c++;
        d.c("ShareProcessManager", "attachTimeoutTimes:" + this.c + ",requestUIDS:" + this.d + ",shareProcessUUID:" + this.e);
        if (this.c > 2) {
            d.c("ShareProcessManager", "attach too many times by once scan");
            return;
        }
        long[] jArr = this.d;
        if (jArr == null || jArr.length <= 0 || TextUtils.isEmpty(this.e)) {
            return;
        }
        d.c("ShareProcessManager", "will retry attach");
        cn.jiguang.bt.b.a(context, JConstants.SDK_TYPE, 30, 0, j.b(), 0L, cn.jiguang.bz.b.a(cn.jiguang.d.a.f(context), this.e, this.d));
    }

    public void a(Context context, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append("request");
        sb.append(i2 == 0 ? "success" : com.alipay.sdk.util.e.a);
        sb.append(",cmd:");
        sb.append(i3);
        sb.append(",code:");
        sb.append(i2);
        d.c("ShareProcessManager", sb.toString());
        if (i3 == 30 && i2 == 0) {
            this.c = 0;
        }
    }

    public void a(Context context, long j) {
        try {
            if (TextUtils.isEmpty(this.e)) {
                d.c("ShareProcessManager", "dettachUid error,shareUUID is empty");
                return;
            }
            d.c("ShareProcessManager", "dettach uid:" + j);
            cn.jiguang.bt.b.a(context, JConstants.SDK_TYPE, 32, 0, j.b(), 0L, cn.jiguang.bz.b.a(this.e, new long[]{j}));
        } catch (Throwable th) {
            d.c("ShareProcessManager", "dettach uid error:" + th.getMessage());
        }
    }

    public void a(Context context, long j, byte[] bArr) {
        String str;
        long j2;
        if (j == 0 || bArr == null) {
            return;
        }
        try {
            Pair<cn.jiguang.bz.c, ByteBuffer> a = cn.jiguang.bz.a.a(context, bArr, "");
            if (a != null && ((cn.jiguang.bz.c) a.first).c == 3) {
                ByteBuffer byteBuffer = (ByteBuffer) a.second;
                byteBuffer.get();
                long j3 = byteBuffer.getLong();
                String a2 = cn.jiguang.bz.b.a(byteBuffer);
                if (TextUtils.isEmpty(a2)) {
                    d.i("ShareProcessManager", "msgContent is empty");
                    return;
                }
                LineNumberReader lineNumberReader = new LineNumberReader(new StringReader(a2));
                String readLine = lineNumberReader.readLine();
                if (TextUtils.isEmpty(readLine)) {
                    d.l("ShareProcessManager", "appid is empty");
                    return;
                }
                String readLine2 = lineNumberReader.readLine();
                if (TextUtils.isEmpty(readLine2)) {
                    d.l("ShareProcessManager", "senderId is empty");
                    return;
                }
                if (g(context) && cn.jiguang.bt.b.c(context) == 0) {
                    if (!cn.jiguang.f.a.f(context, readLine)) {
                        a(context, ((cn.jiguang.bz.c) a.first).g);
                        d.c("ShareProcessManager", "app not installed:" + readLine);
                        a(context, readLine);
                        return;
                    }
                    String encodeToString = Base64.encodeToString(bArr, 10);
                    Long valueOf = Long.valueOf(((cn.jiguang.bz.c) a.first).e);
                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("ktm", encodeToString);
                    hashMap.put("ktp", g.a(cn.jiguang.d.a.f(context)));
                    hashMap.put("ktma", readLine2);
                    hashMap.put("mtmmi", j3 + "");
                    hashMap.put("ktmfp", context.getPackageName());
                    hashMap.put("ktmr", valueOf + "");
                    d.c("ShareProcessManager", "dispatch share msg,appkey:" + readLine2 + ",msgid:" + j3 + ",rid:" + valueOf);
                    String a3 = a(context, readLine, "asm", hashMap);
                    StringBuilder sb = new StringBuilder();
                    sb.append("dispatch result:");
                    sb.append(a3);
                    d.c("ShareProcessManager", sb.toString());
                    if (TextUtils.isEmpty(a3)) {
                        if (!f(context)) {
                            d.c("ShareProcessManager", "app can not use downloadActivity dispatch msg");
                            j2 = ((cn.jiguang.bz.c) a.first).g;
                        } else if (!cn.jiguang.bt.b.a && JConstants.isAndroidQ(context, false, "do not startActivity in BackGround")) {
                            this.m = true;
                            a(context, cn.jiguang.d.a.f(context));
                            return;
                        } else {
                            ActivityInfo a4 = a(readLine, context);
                            if (a4 != null) {
                                d.c("ShareProcessManager", "will try use downloadActivity");
                                JSONObject a5 = a(hashMap);
                                Intent intent = new Intent("asm");
                                intent.setComponent(new ComponentName(a4.packageName, a4.name));
                                intent.setFlags(268435456);
                                intent.addCategory(readLine);
                                intent.putExtra("data", a5.toString());
                                context.startActivity(intent);
                            } else {
                                j2 = ((cn.jiguang.bz.c) a.first).g;
                            }
                        }
                        a(context, j2);
                    } else if (a3.equals("-4")) {
                        j2 = ((cn.jiguang.bz.c) a.first).g;
                        a(context, j2);
                    } else {
                        if (a3.equals("0")) {
                            str = "wait the msg reponse";
                        } else {
                            str = "provider is :" + a3 + ",app is less than jcore_v125";
                        }
                        d.c("ShareProcessManager", str);
                    }
                    lineNumberReader.close();
                    return;
                }
                a(context, cn.jiguang.d.a.f(context));
                d.c("ShareProcessManager", " share process is close,will not dispatch the msg and dettach mine uid");
                return;
            }
            d.c("ShareProcessManager", "share msg cmd is not 3");
        } catch (Throwable th) {
            d.i("ShareProcessManager", "dispatchMsg error:" + th.getMessage());
        }
    }

    public void a(Context context, Bundle bundle) {
        String str;
        try {
            d.c("ShareProcessManager", "doMsg");
            if (bundle != null) {
                String string = bundle.getString("data");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(string);
                d.c("ShareProcessManager", "doMsg json:" + jSONObject.toString());
                String optString = jSONObject.optString("ktm");
                String optString2 = jSONObject.optString("ktp");
                String optString3 = jSONObject.optString("mtmmi");
                String optString4 = jSONObject.optString("ktmfp");
                String optString5 = jSONObject.optString("ktma");
                String optString6 = jSONObject.optString("ktmr");
                if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString3) || TextUtils.isEmpty(optString4) || TextUtils.isEmpty(optString5)) {
                    return;
                }
                HashMap<String, String> hashMap = new HashMap<>();
                hashMap.put("mtmmi", optString3);
                hashMap.put("ktmfp", optString4);
                hashMap.put("ktma", optString5);
                hashMap.put("ktmr", optString6);
                Pair<cn.jiguang.bz.c, ByteBuffer> a = cn.jiguang.bz.a.a(context, Base64.decode(optString, 10), optString2);
                if (a != null) {
                    hashMap.put("ktmu", ((cn.jiguang.bz.c) a.first).g + "");
                    if (g(context) && cn.jiguang.bt.b.c(context) == 0) {
                        if (((cn.jiguang.bz.c) a.first).g != cn.jiguang.d.a.f(context)) {
                            d.c("ShareProcessManager", "this msg uid is :" + ((cn.jiguang.bz.c) a.first).g + ",is not this app msg");
                            str = "1";
                            hashMap.put("asmrc", str);
                        } else {
                            hashMap.put("asmrc", "0");
                            cn.jiguang.bx.b.a().a(context, (cn.jiguang.bz.c) a.first, (ByteBuffer) a.second);
                        }
                    }
                    d.c("ShareProcessManager", "share process is closed");
                    str = PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START;
                    hashMap.put("asmrc", str);
                }
                a(context, optString4, "asmr", hashMap);
            }
        } catch (Throwable th) {
            d.c("ShareProcessManager", "doMsg error:" + th.getMessage());
        }
    }

    public void b(Context context) {
        if (this.m) {
            this.m = false;
            if (h.a().d()) {
                d.c("ShareProcessManager", "attach mine while app in foreground from background");
                cn.jiguang.bt.b.a(context, JConstants.SDK_TYPE, 30, 0, j.b(), 0L, cn.jiguang.bz.b.a(cn.jiguang.d.a.f(context), this.e, new long[]{cn.jiguang.d.a.f(context)}));
            }
        }
    }

    public void b(Context context, Bundle bundle) {
        try {
            String string = bundle.getString("data");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                String optString = jSONObject.optString("mtmmi");
                String optString2 = jSONObject.optString("ktmfp");
                String optString3 = jSONObject.optString("ktma");
                String optString4 = jSONObject.optString("ktmr");
                String optString5 = jSONObject.optString("ktmu");
                String optString6 = jSONObject.optString("asmrc", "0");
                d.c("ShareProcessManager", "msg response,msgId:" + optString + ",fromPkg:" + optString2 + ",appKey:" + optString3 + ",rid:" + optString4 + ",uid:" + optString5 + ",responseCode:" + optString6);
                if (optString6.equals("0") && !TextUtils.isEmpty(optString5) && !TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString3) && !TextUtils.isEmpty(optString4)) {
                    d.c("ShareProcessManager", "response success,will send msg response to server");
                    cn.jiguang.bt.b.b(context, JConstants.SDK_TYPE, 4, 2, j.b(), Long.parseLong(optString5), cn.jiguang.bz.b.a(0, (byte) 0, Long.parseLong(optString), optString3));
                } else if (optString6.equals("1") && !TextUtils.isEmpty(optString5)) {
                    a(context, Long.parseLong(optString5));
                } else if (!optString6.equals(PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START) || TextUtils.isEmpty(optString5)) {
                    d.c("ShareProcessManager", "invalid msg response");
                } else {
                    a(context, Long.parseLong(optString5));
                    a(context, optString2);
                }
            }
        } catch (Throwable th) {
            d.i("ShareProcessManager", "doMsgResponse failed:" + th.getMessage());
        }
    }
}