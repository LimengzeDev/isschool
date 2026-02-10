package cn.jiguang.common.n;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.ag.h;
import cn.jiguang.ah.a;
import cn.jiguang.ao.g;
import cn.jiguang.ao.i;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ax.d;
import cn.jiguang.internal.JConstants;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

public class d {
    private static String a = "JAppHelper";
    private static Map<String, cn.jiguang.common.m.d> b;
    private static List<PackageInfo> f;
    private static final byte[] c = {102, 124, 16, 76, 112, 123, 98, 49, 64, 65, 122, 99, 119, 118, 85};
    private static final byte[] d = {111, 115, 101, 121, 78, 106, 124, 119, 125, 92, 69, 125, 88, 119, 114, 91, 65, 126, 109, 101};
    private static List<cn.jiguang.common.m.d> e = new ArrayList();
    private static final HashMap<String, Signature[]> g = new HashMap<>();
    private static final HashMap<String, String> h = new HashMap<>();

    public static int a(ApplicationInfo applicationInfo) {
        if (applicationInfo == null) {
            return -1;
        }
        try {
            if ((applicationInfo.flags & 1) != 0) {
                return (applicationInfo.flags & 128) != 0 ? 2 : 1;
            }
            String str = applicationInfo.sourceDir;
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return (str.startsWith("/system/") || !str.contains(applicationInfo.packageName)) ? 3 : 0;
        } catch (Throwable th) {
            String str2 = a;
            cn.jiguang.w.a.f(str2, "getAppInstalledType throwable:" + th.getMessage());
            return -1;
        }
    }

    public static ApplicationInfo a(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 0);
        } catch (Throwable th) {
            String str2 = a;
            cn.jiguang.w.a.f(str2, "getApplicationInfo throwable:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    public static Object a(Context context, boolean z, Object obj) {
        int i;
        if (cn.jiguang.ar.a.a().g(1100)) {
            cn.jiguang.w.a.b(a, "not allowed to get applist");
            i = -3;
        } else if (c(context)) {
            List<cn.jiguang.common.m.d> a2 = a(context, true, false);
            if (a2 != null && a2.size() > 0) {
                ArrayList<cn.jiguang.common.m.d> arrayList = new ArrayList();
                if (z) {
                    arrayList.addAll(a2);
                } else {
                    for (cn.jiguang.common.m.d dVar : a2) {
                        if (dVar != null && (dVar.e == 0 || dVar.e == 3)) {
                            arrayList.add(dVar);
                        }
                    }
                }
                if (obj instanceof List) {
                    obj = (List) obj;
                    for (cn.jiguang.common.m.d dVar2 : arrayList) {
                        if (dVar2 != null && !TextUtils.isEmpty(dVar2.b)) {
                            obj.add(dVar2.b);
                        }
                    }
                }
                return obj;
            }
            cn.jiguang.w.a.b(a, "get third applist failed");
            i = -1;
        } else {
            cn.jiguang.w.a.f(a, "no QUERY_ALL_PACKAGES permission, can not get third applist");
            i = -2;
        }
        return Integer.valueOf(i);
    }

    public static String a(Context context, PackageInfo packageInfo, String str) {
        Signature[] signatureArr;
        try {
            String str2 = packageInfo.packageName;
            HashMap<String, Signature[]> hashMap = g;
            if (hashMap.containsKey(str2)) {
                signatureArr = hashMap.get(str2);
            } else {
                signatureArr = a(context, packageInfo);
                if (signatureArr != null && signatureArr.length > 0) {
                    hashMap.put(str2, signatureArr);
                }
            }
            if (signatureArr != null && signatureArr.length != 0) {
                byte[] digest = MessageDigest.getInstance(str).digest(signatureArr[0].toByteArray());
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < digest.length; i++) {
                    String upperCase = Integer.toHexString(digest[i] & 255).toUpperCase(Locale.US);
                    if (upperCase.length() == 1) {
                        sb.append("0");
                    }
                    sb.append(upperCase);
                    if (i < digest.length - 1) {
                        sb.append(":");
                    }
                }
                return sb.toString();
            }
            return "";
        } catch (Throwable th) {
            String str3 = a;
            cn.jiguang.w.a.f(str3, "getSign fail, error is " + th.getMessage());
            return "";
        }
    }

    public static String a(List<cn.jiguang.common.m.d> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).b);
            if (i != list.size() - 1) {
                sb.append("&&");
            }
        }
        return sb.toString();
    }

    public static String a(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        for (String str : set) {
            sb.append(str);
            sb.append("&&");
        }
        return sb.toString();
    }

    public static ArrayList<JSONArray> a(JSONArray jSONArray) {
        String str;
        StringBuilder sb;
        String message;
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList<JSONArray> arrayList = new ArrayList<>();
                int i = 0;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject != null && optJSONObject.length() != 0) {
                        int length = optJSONObject.toString().getBytes("UTF-8").length;
                        i += length;
                        if (i > 102400) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            jSONArray2 = new JSONArray();
                            jSONArray2.put(optJSONObject);
                            i = length;
                        } else {
                            jSONArray2.put(optJSONObject);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    arrayList.add(jSONArray2);
                }
                return arrayList;
            } catch (UnsupportedEncodingException e2) {
                str = a;
                sb = new StringBuilder();
                sb.append("partition exception:");
                message = e2.getMessage();
                sb.append(message);
                cn.jiguang.w.a.f(str, sb.toString());
                return null;
            } catch (Throwable th) {
                str = a;
                sb = new StringBuilder();
                sb.append("partition throwable:");
                message = th.getMessage();
                sb.append(message);
                cn.jiguang.w.a.f(str, sb.toString());
                return null;
            }
        }
        return null;
    }

    public static List<PackageInfo> a() {
        List<PackageInfo> list = f;
        return list == null ? new ArrayList() : list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (cn.jiguang.ar.a.a().e(1109) != false) goto L3;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[Catch: all -> 0x0097, TryCatch #0 {all -> 0x0097, blocks: (B:4:0x0003, B:6:0x000f, B:8:0x0029, B:11:0x0030, B:12:0x0035, B:14:0x003b, B:16:0x0047, B:19:0x0051, B:23:0x0060, B:25:0x006c, B:31:0x0081, B:32:0x0088, B:29:0x007b, B:33:0x008b, B:35:0x008f), top: B:40:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<PackageInfo> a(Context context, int i, boolean z) {
        PackageInfo a2;
        if (!z) {
            try {
            } catch (Throwable th) {
                cn.jiguang.w.a.f(a, "getInstalledPackagesByShell throwable:" + th.getMessage());
            }
        }
        cn.jiguang.w.a.b(a, "start to getInstalledApps by shell ");
        List<String> a3 = g.a(new String[]{cn.jiguang.ao.c.b(c)}, 1);
        if (a3 != null && !a3.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < a3.size(); i2++) {
                String str = a3.get(i2);
                if (!TextUtils.isEmpty(str) && str.startsWith("package:")) {
                    String substring = str.substring(8);
                    if (!TextUtils.isEmpty(substring)) {
                        if (!z && (cn.jiguang.ar.a.a().g(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_AUDIO_INFO) || cn.jiguang.ar.a.a().g(1100))) {
                            a2 = null;
                            if (a2 == null) {
                                a2 = new PackageInfo();
                                a2.packageName = substring;
                            }
                            arrayList.add(a2);
                        }
                        a2 = cn.jiguang.ag.a.a(context, substring, i);
                        if (a2 == null) {
                        }
                        arrayList.add(a2);
                    }
                }
            }
            return arrayList;
        }
        cn.jiguang.w.a.f(a, "execute command pm list package failed");
        return null;
        return null;
    }

    private static List<cn.jiguang.common.m.d> a(Context context, PackageManager packageManager, List<PackageInfo> list, boolean z) {
        cn.jiguang.common.m.d dVar;
        a(context);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            try {
                PackageInfo packageInfo = list.get(i);
                int a2 = a(packageInfo.applicationInfo);
                if (z || a2 == 0 || a2 == 3) {
                    cn.jiguang.common.m.d dVar2 = new cn.jiguang.common.m.d();
                    dVar2.b = packageInfo.packageName;
                    dVar2.c = packageInfo.versionName;
                    dVar2.d = packageInfo.versionCode;
                    dVar2.e = a2;
                    dVar2.f = b(context, packageInfo.packageName);
                    dVar2.j = packageInfo.firstInstallTime;
                    dVar2.k = packageInfo.lastUpdateTime;
                    Map<String, cn.jiguang.common.m.d> map = b;
                    if (map != null && map.containsKey(dVar2.b) && (dVar = b.get(dVar2.b)) != null && dVar.equals(dVar2)) {
                        dVar2.a = dVar.a;
                    }
                    dVar2.g = a(context, packageInfo, cn.jiguang.ap.b.a);
                    dVar2.h = a(context, packageInfo, cn.jiguang.ap.b.b);
                    dVar2.i = a(context, packageInfo, cn.jiguang.ap.b.c);
                    if (dVar2.a == null) {
                        if (packageInfo.applicationInfo != null) {
                            dVar2.a = packageInfo.applicationInfo.loadLabel(packageManager).toString();
                        }
                        Map<String, cn.jiguang.common.m.d> map2 = b;
                        if (map2 != null) {
                            map2.put(dVar2.b, dVar2);
                        }
                    }
                    arrayList.add(dVar2);
                }
            } catch (Throwable unused) {
            }
        }
        System.gc();
        String c2 = c(arrayList);
        if (!h.a(c2)) {
            cn.jiguang.ao.e.d(context, "ban.catch");
            String b2 = i.b(c2);
            cn.jiguang.ah.c.b(context, 1100, System.currentTimeMillis());
            cn.jiguang.ao.e.a(context, "ban.catch", b2);
        }
        String str = a;
        cn.jiguang.w.a.b(str, "fillAppInfo app list size is " + arrayList.size());
        return arrayList;
    }

    public static synchronized List<cn.jiguang.common.m.d> a(Context context, boolean z, boolean z2) {
        List<cn.jiguang.common.m.d> a2;
        synchronized (d.class) {
            a2 = a(context, z, z2, false);
        }
        return a2;
    }

    public static synchronized List<cn.jiguang.common.m.d> a(final Context context, final boolean z, boolean z2, boolean z3) {
        synchronized (d.class) {
            List<cn.jiguang.common.m.d> arrayList = new ArrayList<>();
            if (z3) {
                return b(context, z, z3);
            }
            if (cn.jiguang.ar.a.a().e(1100)) {
                Object b2 = cn.jiguang.ax.d.b(context, 1100, 1800000L, JConstants.DAY, z3, new d.b() { // from class: cn.jiguang.common.n.d.1
                    @Override // cn.jiguang.ax.d.b
                    public Object a() {
                        return d.e;
                    }

                    @Override // cn.jiguang.ax.d.b
                    public void a(Object obj) {
                        if (obj instanceof List) {
                            List unused = d.e = (List) obj;
                        }
                    }

                    @Override // cn.jiguang.ax.d.b
                    public Object b() {
                        return d.b(context, z);
                    }

                    @Override // cn.jiguang.ax.d.b
                    public void b(Object obj) {
                    }

                    @Override // cn.jiguang.ax.d.b
                    public Object c() {
                        ArrayList arrayList2 = new ArrayList();
                        Map<String, cn.jiguang.common.m.d> a2 = d.a(context);
                        if (a2 != null && a2.size() > 0) {
                            for (String str : a2.keySet()) {
                                cn.jiguang.common.m.d dVar = a2.get(str);
                                if (dVar != null) {
                                    arrayList2.add(dVar);
                                }
                            }
                        }
                        return arrayList2;
                    }
                });
                if (b2 instanceof List) {
                    arrayList = (List) b2;
                }
            }
            return arrayList;
        }
    }

    public static Map<String, cn.jiguang.common.m.d> a(Context context) {
        if (b == null) {
            synchronized (d.class) {
                if (b == null) {
                    String c2 = cn.jiguang.ao.e.c(context, "ban.catch");
                    if (!h.a(c2)) {
                        b = c(i.a(c2));
                    }
                }
            }
        }
        return b;
    }

    public static Set<String> a(String str) {
        String[] split = str.split("&&");
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, split);
        return hashSet;
    }

    private static void a(Context context, int i) {
        if (f(context)) {
            cn.jiguang.ah.c.e(context, a);
            String str = a;
            cn.jiguang.w.a.b(str, "reportEvent :" + i);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.alipay.sdk.packet.e.p, "app_list_fail");
                jSONObject.put("eventcode", i);
                jSONObject.put("itime", System.currentTimeMillis());
                cn.jiguang.ah.d.a(context, (Object) jSONObject);
            } catch (Throwable th) {
                String str2 = a;
                cn.jiguang.w.a.f(str2, "report error:" + th);
            }
        }
    }

    public static Signature[] a(Context context, PackageInfo packageInfo) {
        Signature[] signatureArr = null;
        if (Build.VERSION.SDK_INT > 28) {
            if (packageInfo.signingInfo == null) {
                if (cn.jiguang.ar.a.a().g(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_AUDIO_INFO) || cn.jiguang.ar.a.a().g(1100)) {
                    return null;
                }
                packageInfo = cn.jiguang.ag.a.a(context, packageInfo.packageName, 134217728);
            }
            if (packageInfo != null && packageInfo.signingInfo != null) {
                signatureArr = packageInfo.signingInfo.hasMultipleSigners() ? packageInfo.signingInfo.getApkContentsSigners() : packageInfo.signingInfo.getSigningCertificateHistory();
            }
        } else {
            if (packageInfo.signatures == null) {
                if (cn.jiguang.ar.a.a().g(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_AUDIO_INFO) || cn.jiguang.ar.a.a().g(1100)) {
                    return null;
                }
                packageInfo = cn.jiguang.ag.a.a(context, packageInfo.packageName, 64);
            }
            if (packageInfo != null) {
                signatureArr = packageInfo.signatures;
            }
        }
        if (packageInfo != null) {
            HashMap<String, String> hashMap = h;
            if (!hashMap.containsKey(packageInfo.packageName)) {
                String str = packageInfo.packageName;
                hashMap.put(str, packageInfo.firstInstallTime + com.alipay.sdk.sys.a.b + packageInfo.lastUpdateTime);
            }
        }
        return signatureArr;
    }

    public static int b(Context context, String str) {
        PackageManager packageManager;
        int i;
        int i2 = 0;
        try {
            packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setClassName(str, a.C0008a.e);
            i = packageManager.resolveService(intent, 0) != null ? 2 : 0;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Intent intent2 = new Intent();
            intent2.setClassName(str, a.C0008a.g);
            if (packageManager.resolveService(intent2, 0) != null) {
                i++;
            }
            Intent intent3 = new Intent();
            intent3.setClassName(str, a.C0008a.h);
            return packageManager.resolveService(intent3, 0) != null ? i + 4 : i;
        } catch (Throwable th2) {
            th = th2;
            i2 = i;
            String str2 = a;
            cn.jiguang.w.a.f(str2, "filterThirdSdk throwable:" + th.getMessage());
            return i2;
        }
    }

    public static String b(String str) {
        try {
            return h.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static List<cn.jiguang.common.m.d> b(Context context) {
        return e(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<cn.jiguang.common.m.d> b(Context context, boolean z) {
        return b(context, z, false);
    }

    private static List<cn.jiguang.common.m.d> b(Context context, boolean z, boolean z2) {
        if (!c(context)) {
            a(context, 1);
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            List<PackageInfo> c2 = c(context, z2);
            if (c2 != null && !c2.isEmpty()) {
                return a(context, packageManager, c2, z);
            }
            a(context, 2);
            return null;
        } finally {
            System.gc();
        }
    }

    private static int c() {
        return (Build.VERSION.SDK_INT >= 28 ? 134217792 : 64) | 4;
    }

    public static cn.jiguang.common.m.d c(Context context, String str) {
        cn.jiguang.common.m.d dVar;
        PackageInfo d2 = d(context, str);
        if (d2 == null) {
            return null;
        }
        try {
            a(context);
            cn.jiguang.common.m.d dVar2 = new cn.jiguang.common.m.d();
            dVar2.b = d2.packageName;
            dVar2.d = d2.versionCode;
            dVar2.c = d2.versionName;
            dVar2.e = a(d2.applicationInfo);
            dVar2.f = b(context, str);
            dVar2.j = d2.firstInstallTime;
            dVar2.k = d2.lastUpdateTime;
            Map<String, cn.jiguang.common.m.d> map = b;
            if (map != null && map.containsKey(dVar2.b) && (dVar = b.get(dVar2.b)) != null && dVar.equals(dVar2)) {
                dVar2.a = dVar.a;
            }
            dVar2.g = a(context, d2, cn.jiguang.ap.b.a);
            dVar2.h = a(context, d2, cn.jiguang.ap.b.b);
            dVar2.i = a(context, d2, cn.jiguang.ap.b.c);
            if (dVar2.a == null) {
                dVar2.a = d(d2.applicationInfo.loadLabel(context.getPackageManager()).toString());
                Map<String, cn.jiguang.common.m.d> map2 = b;
                if (map2 != null) {
                    map2.put(dVar2.b, dVar2);
                }
            }
            return dVar2;
        } catch (Throwable th) {
            try {
                String str2 = a;
                cn.jiguang.w.a.f(str2, "getAppInfoFromPackage throwable:" + th.getMessage());
                return null;
            } finally {
                System.gc();
            }
        }
    }

    private static String c(List<cn.jiguang.common.m.d> list) {
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            for (cn.jiguang.common.m.d dVar : list) {
                sb.append(dVar.b);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.a);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.d);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.c);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.e);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.f);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.g);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.h);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.i);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.j);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(dVar.k);
                sb.append("&&");
            }
            return sb.toString();
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088 A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #0 {all -> 0x008f, blocks: (B:3:0x0004, B:5:0x001f, B:7:0x0029, B:9:0x0032, B:11:0x003b, B:12:0x003f, B:15:0x0049, B:21:0x0088, B:19:0x0058, B:13:0x0042), top: B:27:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<PackageInfo> c(Context context, boolean z) {
        List<PackageInfo> list;
        PackageManager packageManager;
        String u;
        List<PackageInfo> list2;
        String str;
        String str2;
        int c2 = c();
        try {
            JCoreManager.onEvent(context, JConstants.SDK_TYPE, 112, null, null, new Object[0]);
            packageManager = context.getPackageManager();
            u = cn.jiguang.ag.a.u(context);
        } catch (Throwable unused) {
            cn.jiguang.w.a.b(a, "getInstalledApps by shell throwable");
            list = a((Context) context, c2, z);
        }
        if (!TextUtils.isEmpty(u)) {
            String lowerCase = u.toLowerCase();
            if (Build.VERSION.SDK_INT <= 30 || !(lowerCase.contains("oppo") || lowerCase.contains("realme"))) {
                if (!z && !cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_CHANNELTITLE)) {
                    list2 = null;
                    if (list2 == null) {
                        list = list2;
                        f = list;
                        return list;
                    }
                    str = a;
                    str2 = "getInstalledApps by shell api pkgs is null";
                }
                cn.jiguang.w.a.b(a, "getInstalledApps by api");
                list2 = (List) packageManager.getClass().getDeclaredMethod(cn.jiguang.ao.c.b(d), Integer.TYPE).invoke(packageManager, Integer.valueOf(c()));
                if (list2 == null) {
                }
            } else {
                str = a;
                str2 = "getInstalledApps by shell oppo or realme";
            }
            cn.jiguang.w.a.b(str, str2);
        }
        context = a((Context) context, c2, z);
        list = context;
        f = list;
        return list;
    }

    private static Map<String, cn.jiguang.common.m.d> c(String str) {
        String[] split;
        cn.jiguang.common.m.d dVar;
        String str2;
        if (h.a(str)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str3 : str.split("&&")) {
            if (str3 != null) {
                try {
                    String[] split2 = str3.split(com.alipay.sdk.sys.a.b);
                    if (split2.length == 9) {
                        dVar = new cn.jiguang.common.m.d();
                        dVar.b = split2[0];
                        dVar.a = split2[1];
                        dVar.d = Integer.parseInt(split2[2]);
                        dVar.c = split2[3];
                        dVar.e = Integer.parseInt(split2[4]);
                        dVar.f = Integer.parseInt(split2[5]);
                        dVar.g = split2[6];
                        dVar.h = split2[7];
                        dVar.i = split2[8];
                        str2 = dVar.b;
                    } else if (split2.length == 6) {
                        cn.jiguang.common.m.d dVar2 = new cn.jiguang.common.m.d();
                        dVar2.b = split2[0];
                        dVar2.a = split2[1];
                        dVar2.d = Integer.parseInt(split2[2]);
                        dVar2.c = split2[3];
                        dVar2.e = Integer.parseInt(split2[4]);
                        dVar2.f = Integer.parseInt(split2[5]);
                    } else if (split2.length == 11) {
                        dVar = new cn.jiguang.common.m.d();
                        dVar.b = split2[0];
                        dVar.a = split2[1];
                        dVar.d = Integer.parseInt(split2[2]);
                        dVar.c = split2[3];
                        dVar.e = Integer.parseInt(split2[4]);
                        dVar.f = Integer.parseInt(split2[5]);
                        dVar.g = split2[6];
                        dVar.h = split2[7];
                        dVar.i = split2[8];
                        dVar.j = Long.parseLong(split2[9]);
                        dVar.k = Long.parseLong(split2[10]);
                        str2 = dVar.b;
                    }
                    hashMap.put(str2, dVar);
                } catch (Throwable th) {
                    cn.jiguang.w.a.f(a, "parse appinfo error:" + th);
                }
            }
        }
        return hashMap;
    }

    public static boolean c(Context context) {
        if (context == null) {
            cn.jiguang.w.a.f(a, "[hasQueryAllPackagesPermission] context is null");
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30 || cn.jiguang.ah.d.b(context, "android.permission.QUERY_ALL_PACKAGES")) {
                return true;
            }
            String str = a;
            cn.jiguang.w.a.b(str, "current sdk code: " + Build.VERSION.SDK_INT + ", no permission: QUERY_ALL_PACKAGES");
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static PackageInfo d(Context context, String str) {
        int i = Build.VERSION.SDK_INT >= 28 ? 134217792 : 64;
        PackageInfo a2 = cn.jiguang.ag.a.a(context, str, i);
        if (a2 == null) {
            int indexOf = str.indexOf(":");
            if (indexOf <= 0) {
                return null;
            }
            return cn.jiguang.ag.a.a(context, str.substring(0, indexOf), i);
        }
        return a2;
    }

    private static String d(String str) {
        String str2;
        StringBuilder sb;
        String message;
        if (!TextUtils.isEmpty(str)) {
            String e2 = e(str);
            try {
                byte[] bytes = str.getBytes();
                if (bytes.length > 30) {
                    return e2.substring(0, new String(bytes, 0, 30, "UTF-8").length());
                }
            } catch (UnsupportedEncodingException e3) {
                str2 = a;
                sb = new StringBuilder();
                sb.append("getAppName exception:");
                message = e3.getMessage();
                sb.append(message);
                cn.jiguang.w.a.f(str2, sb.toString());
                return str;
            } catch (Throwable th) {
                str2 = a;
                sb = new StringBuilder();
                sb.append("getAppName throwable:");
                message = th.getMessage();
                sb.append(message);
                cn.jiguang.w.a.f(str2, sb.toString());
                return str;
            }
        }
        return str;
    }

    public static Set<String> d(Context context) {
        String c2 = cn.jiguang.ao.e.c(context, "bal.catch");
        if (TextUtils.isEmpty(c2) || c2 == null || TextUtils.isEmpty(c2)) {
            return null;
        }
        return a(c2);
    }

    private static String e(String str) {
        return Pattern.compile("\n|\r|\r\n|\n\r|\t").matcher(str).replaceAll("");
    }

    private static List<cn.jiguang.common.m.d> e(Context context) {
        HashMap hashMap = new HashMap();
        List<cn.jiguang.common.m.f> a2 = e.a(context, 1);
        if (a2 == null) {
            return new ArrayList(hashMap.values());
        }
        Map<String, cn.jiguang.common.m.d> a3 = a(context);
        for (cn.jiguang.common.m.f fVar : a2) {
            cn.jiguang.common.m.d dVar = null;
            if (a3 != null) {
                String str = fVar.d;
                int indexOf = str.indexOf(":");
                if (indexOf > 0) {
                    str = str.substring(0, indexOf);
                }
                dVar = a3.get(str);
            }
            if (dVar == null || TextUtils.isEmpty(dVar.b)) {
                dVar = c(context, fVar.d);
            }
            if (dVar != null) {
                hashMap.put(dVar.b, dVar);
            }
        }
        return new ArrayList(hashMap.values());
    }

    private static boolean f(Context context) {
        return System.currentTimeMillis() - cn.jiguang.ah.c.f(context, a) >= cn.jiguang.ar.a.a().d(a);
    }
}