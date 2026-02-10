package cn.jiguang.bf;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import cn.jiguang.bj.d;
import cn.jiguang.bj.f;
import cn.jiguang.bj.h;
import cn.jiguang.bj.i;
import cn.jiguang.dy.b;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static final String a;
    private static final String b;
    private static final String c;
    private static final String d;
    private static c e;
    private static LinkedList<String> f;
    private static LinkedList<String> g;
    private boolean h = true;
    private String i = "I7MUZXCPZWRFZAJS";
    private String j = "CBDHJXMDDVXH8THW";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a implements Runnable {
        private int b;
        private String c;
        private Context d;
        private b.a e;

        public a(Context context, int i, String str, b.a aVar) {
            this.d = context;
            this.b = i;
            this.c = str;
            this.e = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                File a = c.this.a(this.d, this.b, this.c);
                if (a == null) {
                    cn.jiguang.bi.b.b("UPM", "pluginFile is null");
                }
                b.a aVar = this.e;
                if (aVar == null || aVar.a(a)) {
                    c.this.a(this.d, this.b, System.currentTimeMillis());
                }
            } catch (Throwable th) {
                cn.jiguang.bi.b.e("UPM", "UpdateAction failed:" + th.getMessage());
            }
        }
    }

    static {
        String b2 = cn.jiguang.bh.a.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 110, 97, 57, 114, 90, 67, 45, 123, 119});
        a = b2;
        String b3 = cn.jiguang.bh.a.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 37, Byte.MAX_VALUE, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120, 62, 71, 73, 54, 107, 124, 114, 4, 83, 120});
        b = b3;
        String b4 = cn.jiguang.bh.a.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 110, 97, 57, 117, 8, 78, 42, 96, 124});
        c = b4;
        String b5 = cn.jiguang.bh.a.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 37, Byte.MAX_VALUE, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120, 62, 71, 73, 54, 108, 46, Byte.MAX_VALUE, 3, 72, 115});
        d = b5;
        f = new LinkedList<>();
        g = new LinkedList<>();
        f.clear();
        g.clear();
        f.add(b2);
        f.add(b3);
        g.add(b4);
        g.add(b5);
    }

    private c() {
    }

    public static c a() {
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c();
                }
            }
        }
        return e;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File a(Context context, int i, int i2, String str) {
        JSONObject jSONObject;
        cn.jiguang.dy.c a2;
        cn.jiguang.bg.a aVar;
        int i3;
        String str2;
        File a3;
        String str3;
        JSONObject jSONObject2;
        int i4;
        File file = null;
        try {
            jSONObject2 = new JSONObject(str);
            i4 = jSONObject2.getInt(JThirdPlatFormInterface.KEY_CODE);
        } catch (Throwable th) {
            th = th;
            jSONObject = null;
        }
        if (i4 != 0) {
            cn.jiguang.bi.b.f("UPM", "dealUif ERR:" + i4);
            cn.jiguang.bi.b.f("UPM", "dealUif ERR:" + jSONObject2.getString("message"));
            cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.g, 2, jSONObject2.getString("message"));
            return null;
        }
        jSONObject = jSONObject2.getJSONArray("data").optJSONObject(0);
        if (jSONObject == null) {
            try {
                cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.g, 2, "reponseData is empty");
            } catch (Throwable th2) {
                th = th2;
                cn.jiguang.bi.b.f("UPM", "dealUif e:" + th);
                cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.g, 2, th.getMessage());
                if (jSONObject != null) {
                }
            }
        }
        if (jSONObject != null) {
            cn.jiguang.bi.b.f("UPM", "dealUif ERR");
            return null;
        }
        cn.jiguang.bg.c a4 = cn.jiguang.bg.c.a(jSONObject);
        if (a4 != null) {
            int i5 = a4.q;
            cn.jiguang.dy.c.a().a(context, a4.y);
            cn.jiguang.dy.c.a().b(context, a4.z);
            if (i5 == 2) {
                str3 = "l is newest.";
            } else if (i5 == 1) {
                str3 = "p not exist.";
            } else {
                if (i5 == 3) {
                    c(context, i);
                    cn.jiguang.bf.a.a(context, i, "", false);
                } else if (i5 != 0) {
                    cn.jiguang.bi.b.e("UPM", "p status is :" + i5);
                } else if (a(a4, context)) {
                    cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.f, 0, null);
                    cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.h, 0, null);
                    if (TextUtils.isEmpty(a4.r)) {
                        cn.jiguang.bi.b.b("UPM", "p:" + i + " du is empty");
                        cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.f, 2, "p:" + i + " du is empty");
                        cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.h, 2, "p:" + i + " du is empty");
                        return null;
                    }
                    a3 = a(context, a4);
                    if (a3 == null || !a3.exists()) {
                        cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.f, 2, "update plugin failed");
                    }
                    file = a3;
                }
                if (i5 <= 3 || i5 < 0) {
                    a2 = cn.jiguang.dy.c.a();
                    aVar = cn.jiguang.bg.a.g;
                    i3 = 2;
                    str2 = "unknown status " + i5;
                } else {
                    a2 = cn.jiguang.dy.c.a();
                    aVar = cn.jiguang.bg.a.g;
                    i3 = 1;
                    str2 = null;
                }
            }
            cn.jiguang.bi.b.b("UPM", str3);
            a3 = cn.jiguang.bf.a.a(context, a4, true);
            file = a3;
            if (i5 <= 3) {
            }
            a2 = cn.jiguang.dy.c.a();
            aVar = cn.jiguang.bg.a.g;
            i3 = 2;
            str2 = "unknown status " + i5;
        } else {
            cn.jiguang.bi.b.b("UPM", "dUif error:" + str);
            a2 = cn.jiguang.dy.c.a();
            aVar = cn.jiguang.bg.a.g;
            i3 = 2;
            str2 = "parsePluginInfo failed";
        }
        a2.a(context, i, i2, aVar, i3, str2);
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [cn.jiguang.bf.c] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v17, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public File a(Context context, int i, String str) {
        int i2;
        int i3;
        int i4;
        StringBuilder sb;
        int a2;
        int i5;
        JSONObject jSONObject;
        String a3;
        int i6;
        StringBuilder sb2;
        Object obj;
        Object obj2;
        String jSONObject2;
        String a4;
        int i7 = context;
        try {
            cn.jiguang.bi.b.b("UPM", "u p:" + i + ",url:" + str);
            a2 = a(context, i);
            try {
                jSONObject = new JSONObject();
                jSONObject.put(cn.jiguang.dy.a.h, i);
                jSONObject.put(cn.jiguang.dy.a.i, a2);
                a3 = cn.jiguang.bf.a.a(i, 4);
                try {
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                i5 = a2;
            }
        } catch (Throwable th3) {
            th = th3;
            i2 = i;
            i3 = -1;
        }
        if (!TextUtils.isEmpty(a3)) {
            jSONObject.put(cn.jiguang.dy.a.j, Integer.parseInt(a3));
            cn.jiguang.dy.c.a().a(context, i, a2, cn.jiguang.bg.a.g, 0, null);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            long a5 = f.a(context);
            Object a6 = h.a(context);
            Object b2 = h.b(context);
            PackageInfo a7 = f.a(i7, 0);
            String str2 = "";
            if (a7 != null) {
                try {
                    obj = a7.versionName;
                } catch (Throwable th4) {
                    th = th4;
                    i3 = a2;
                    i2 = i;
                    try {
                        cn.jiguang.bi.b.f("UPM", "sU error:" + th.getMessage());
                        cn.jiguang.dy.c.a().a(context, i, i3, cn.jiguang.bg.a.g, 2, th.getMessage());
                        sb = new StringBuilder();
                        i4 = i2;
                        sb.append("pI:");
                        sb.append(i4);
                        sb.append(" u finish");
                        cn.jiguang.bi.b.b("UPM", sb.toString());
                        return null;
                    } finally {
                        cn.jiguang.bi.b.b("UPM", "pI:" + i2 + " u finish");
                    }
                }
            } else {
                obj = "";
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo != null) {
                obj2 = "";
                str2 = context.getPackageManager().getApplicationLabel(applicationInfo).toString();
            } else {
                obj2 = "";
            }
            Object a8 = cn.jiguang.bj.a.a(context);
            if (a8 == null) {
                a8 = null;
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(cn.jiguang.dy.a.k, jSONArray);
                    try {
                        jSONObject3.put(cn.jiguang.dy.a.a, System.currentTimeMillis());
                        String str3 = cn.jiguang.dy.a.b;
                        if (a6 == null) {
                            a6 = obj2;
                        }
                        jSONObject3.put(str3, a6);
                        jSONObject3.put(cn.jiguang.dy.a.c, a5);
                        String str4 = cn.jiguang.dy.a.d;
                        if (b2 == null) {
                            b2 = obj2;
                        }
                        jSONObject3.put(str4, b2);
                        String str5 = cn.jiguang.dy.a.e;
                        if (obj == null) {
                            obj = obj2;
                        }
                        jSONObject3.put(str5, obj);
                        jSONObject3.put(cn.jiguang.dy.a.f, str2);
                        jSONObject3.put(cn.jiguang.dy.a.g, context.getPackageName());
                        jSONObject3.put(cn.jiguang.dy.a.l, a8 == null ? obj2 : a8);
                        cn.jiguang.bi.b.b("UPM", "u:" + str);
                        jSONObject2 = jSONObject3.toString();
                        cn.jiguang.bi.b.b("UPM", "request p :" + jSONObject2);
                        if (this.h) {
                            try {
                                jSONObject2 = i.a(jSONObject3.toString().getBytes(), this.i, this.j);
                                cn.jiguang.bi.b.b("UPM", "request p after :" + jSONObject2);
                                if (TextUtils.isEmpty(jSONObject2)) {
                                    sb2 = new StringBuilder();
                                    sb2.append("pI:");
                                    i6 = i;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i7 = i;
                                i3 = a2;
                                i2 = i7;
                                cn.jiguang.bi.b.f("UPM", "sU error:" + th.getMessage());
                                cn.jiguang.dy.c.a().a(context, i, i3, cn.jiguang.bg.a.g, 2, th.getMessage());
                                sb = new StringBuilder();
                                i4 = i2;
                                sb.append("pI:");
                                sb.append(i4);
                                sb.append(" u finish");
                                cn.jiguang.bi.b.b("UPM", sb.toString());
                                return null;
                            }
                        }
                        i7 = i;
                    } catch (Throwable th6) {
                        th = th6;
                        i7 = i;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    i7 = i;
                    i5 = a2;
                }
                try {
                    a4 = a(context, str, jSONObject2);
                    cn.jiguang.bi.b.b("UPM", "request http response:" + a4);
                    if (this.h) {
                        try {
                            if (!TextUtils.isEmpty(a4)) {
                                String str6 = new String(i.a(a4, this.i, this.j));
                                cn.jiguang.bi.b.b("UPM", "request http response after:" + str6);
                                a4 = str6;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            i3 = a2;
                            i2 = i7;
                            cn.jiguang.bi.b.f("UPM", "sU error:" + th.getMessage());
                            cn.jiguang.dy.c.a().a(context, i, i3, cn.jiguang.bg.a.g, 2, th.getMessage());
                            sb = new StringBuilder();
                            i4 = i2;
                            sb.append("pI:");
                            sb.append(i4);
                            sb.append(" u finish");
                            cn.jiguang.bi.b.b("UPM", sb.toString());
                            return null;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    i5 = a2;
                    i3 = i5;
                    i2 = i7;
                    cn.jiguang.bi.b.f("UPM", "sU error:" + th.getMessage());
                    cn.jiguang.dy.c.a().a(context, i, i3, cn.jiguang.bg.a.g, 2, th.getMessage());
                    sb = new StringBuilder();
                    i4 = i2;
                    sb.append("pI:");
                    sb.append(i4);
                    sb.append(" u finish");
                    cn.jiguang.bi.b.b("UPM", sb.toString());
                    return null;
                }
            } catch (Throwable th10) {
                th = th10;
                i5 = a2;
                i7 = i;
                i3 = i5;
                i2 = i7;
                cn.jiguang.bi.b.f("UPM", "sU error:" + th.getMessage());
                cn.jiguang.dy.c.a().a(context, i, i3, cn.jiguang.bg.a.g, 2, th.getMessage());
                sb = new StringBuilder();
                i4 = i2;
                sb.append("pI:");
                sb.append(i4);
                sb.append(" u finish");
                cn.jiguang.bi.b.b("UPM", sb.toString());
                return null;
            }
            if (TextUtils.isEmpty(a4)) {
                cn.jiguang.dy.c.a().a(context, i, a2, cn.jiguang.bg.a.g, 2, "config response is empty");
                sb = new StringBuilder();
                i4 = i7;
                sb.append("pI:");
                sb.append(i4);
                sb.append(" u finish");
                cn.jiguang.bi.b.b("UPM", sb.toString());
                return null;
            }
            return a(context, i7, a2, a4);
        }
        i6 = i;
        cn.jiguang.bi.b.b("UPM", "get l_version is null");
        sb2 = new StringBuilder();
        sb2.append("pI:");
        sb2.append(i6);
        sb2.append(" u finish");
        cn.jiguang.bi.b.b("UPM", sb2.toString());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0113 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File a(Context context, cn.jiguang.bg.c cVar) {
        cn.jiguang.dy.c a2;
        int i;
        cn.jiguang.bg.a aVar;
        int i2;
        String str;
        int a3 = a(context, cVar.m);
        File a4 = b.a(context, cVar.s, cVar.m, cVar.o);
        if (d.b(cVar.r, 10000, a4.getAbsolutePath()) != null) {
            cn.jiguang.bi.b.b("UPM", "d p :" + cVar.r + " p:" + a4);
            cn.jiguang.dy.c.a().a(context, cVar.m, a3, cn.jiguang.bg.a.h, 1, null);
            cn.jiguang.dy.c.a().a(context, cVar.m, a3, cn.jiguang.bg.a.i, 0, null);
            String a5 = cn.jiguang.bj.c.a(a4.getAbsolutePath());
            if (TextUtils.isEmpty(a5) || !a5.equalsIgnoreCase(cVar.s)) {
                cn.jiguang.bi.b.b("UPM", "d p m not m, will d: file m:" + a5 + ",config m:" + cVar.s);
                cn.jiguang.dy.c.a().a(context, cVar.m, a3, cn.jiguang.bg.a.i, 2, "check plugin file md5 failed");
                a4.delete();
                if (a4.exists()) {
                    return null;
                }
                return a4;
            }
            File a6 = cn.jiguang.bf.a.a(context, cVar.m);
            cn.jiguang.bf.a.a(context, cVar.m, cVar.x, true);
            if (a6 != null && a6.exists()) {
                cn.jiguang.bi.b.b("UPM", "delete old file:" + a6.getAbsolutePath());
                a6.delete();
            }
            cn.jiguang.bi.b.b("UPM", "d p val succ");
            a2 = cn.jiguang.dy.c.a();
            i = cVar.m;
            aVar = cn.jiguang.bg.a.i;
            i2 = 1;
            str = null;
        } else {
            cn.jiguang.bi.b.e("UPM", "d p :" + cVar.r + " fail.");
            a2 = cn.jiguang.dy.c.a();
            i = cVar.m;
            aVar = cn.jiguang.bg.a.h;
            i2 = 2;
            str = "down load plugin fail.";
        }
        a2.a(context, i, a3, aVar, i2, str);
        if (a4.exists()) {
        }
    }

    private String a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            LinkedList<String> linkedList = this.h ? g : f;
            if (f.d() && f.e() != null && f.e().size() > 0) {
                linkedList = f.e();
            }
            a(context, linkedList);
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                String a2 = a(it.next(), str2);
                if (!TextUtils.isEmpty(a2)) {
                    return a2;
                }
            }
        }
        return a(str, str2);
    }

    private String a(String str, String str2) {
        return d.a(str, 10000, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, int i, long j) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences("cn.jiguang.prefs", 0).edit();
            edit.putLong("plugin_update_time_" + i, j).apply();
        } catch (Throwable unused) {
        }
    }

    private static void a(Context context, List<String> list) {
        if (!f.b(context) || list == null || list.size() < 2 || list.get(0).contains("ipv6")) {
            return;
        }
        Collections.swap(list, 0, 1);
    }

    private void a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    private boolean a(cn.jiguang.bg.c cVar, Context context) {
        cn.jiguang.bi.b.b("UPM", "c nU l p...");
        File a2 = cn.jiguang.bf.a.a(context, cVar, true);
        cn.jiguang.bi.b.b("UPM", "pII:" + a2);
        if (a2 != null) {
            cn.jiguang.bf.a.a(context, cVar.m, cVar.x, false);
            cn.jiguang.bi.b.b("UPM", "p has exist, p is:" + a2.getAbsolutePath());
            return false;
        }
        return true;
    }

    private boolean b(Context context, int i) {
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.prefs", 0);
        long j = sharedPreferences.getLong("plugin_update_time_" + i, 0L);
        StringBuilder sb = new StringBuilder();
        sb.append("plugin_update_interval_");
        sb.append(i);
        z = (j <= 0 || System.currentTimeMillis() > sharedPreferences.getLong(sb.toString(), JConstants.DAY) + j) ? true : true;
        if (!z) {
            cn.jiguang.bi.b.b("UPM", "no need update, last is " + cn.jiguang.bj.b.a(j));
        }
        return z;
    }

    private void c(Context context, int i) {
        a(cn.jiguang.bf.a.a(context, i));
    }

    public int a(Context context, int i) {
        cn.jiguang.bg.c b2 = cn.jiguang.bf.a.b(context, i);
        if (cn.jiguang.bf.a.a(context, i) == null) {
            try {
                return Integer.parseInt(cn.jiguang.bf.a.a(i, 4));
            } catch (Throwable unused) {
                return -1;
            }
        }
        return b2.o;
    }

    public void a(Context context, int i, String str, b.a aVar) {
        if (b(context, i)) {
            f.a(context, JConstants.SDK_TYPE, 76, null, null, new a(context, i, str, aVar));
        }
    }
}