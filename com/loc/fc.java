package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.loc.bl;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AMapDnsManager.java */
public final class fc {
    public static int a = 1;
    public static int b = 2;
    private static fc e;
    private Context j;
    private String k;
    private long c = 0;
    private boolean d = false;
    private ArrayList<String> f = new ArrayList<>();
    private el g = new el();
    private el h = new el();
    private long i = 120000;
    private boolean l = false;

    private fc(Context context) {
        this.j = context;
    }

    public static synchronized fc a(Context context) {
        fc fcVar;
        synchronized (fc.class) {
            if (e == null) {
                e = new fc(context);
            }
            fcVar = e;
        }
        return fcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public el b(int i) {
        return i == b ? this.h : this.g;
    }

    private synchronized void b(boolean z, final int i) {
        if (!z) {
            if (!fi.o() && this.l) {
                return;
            }
        }
        if (this.c != 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.c;
            if (currentTimeMillis - j < this.i) {
                return;
            }
            if (currentTimeMillis - j < 60000) {
                return;
            }
        }
        this.c = System.currentTimeMillis();
        this.l = true;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuffer stringBuffer = new StringBuffer();
        for (StackTraceElement stackTraceElement : stackTrace) {
            stringBuffer.append(stackTraceElement.getClassName() + "(" + stackTraceElement.getMethodName() + ":" + stackTraceElement.getLineNumber() + "),");
        }
        cj.a().b(new ck() { // from class: com.loc.fc.1
            @Override // com.loc.ck
            public final void a() {
                int i2;
                StringBuilder sb = new StringBuilder("http://");
                sb.append(fi.q());
                sb.append("?host=dualstack-a.apilocate.amap.com&query=");
                sb.append(i == fc.b ? 6 : 4);
                String sb2 = sb.toString();
                fd fdVar = new fd();
                fdVar.b(sb2);
                fdVar.c(sb2);
                fdVar.a(bl.a.SINGLE);
                fdVar.a(bl.c.HTTP);
                try {
                    bg.a();
                    JSONObject jSONObject = new JSONObject(new String(bg.a(fdVar).a));
                    String[] b2 = fc.b(jSONObject.optJSONArray("ips"), fc.a);
                    if (b2 != null && b2.length > 0 && !fc.b(b2, fc.this.b(fc.a).a())) {
                        fc.this.b(fc.a).a(b2);
                        fc.this.f(fc.a);
                    }
                    String[] b3 = fc.b(jSONObject.optJSONArray("ipsv6"), fc.b);
                    if (b3 != null && b3.length > 0 && !fc.b(b3, fc.this.b(fc.b).a())) {
                        fc.this.b(fc.b).a(b3);
                        fc.this.f(fc.b);
                    }
                    if ((jSONObject.has("ips") || jSONObject.has("ipsv6")) && jSONObject.has(RemoteMessageConst.TTL) && (i2 = jSONObject.getInt(RemoteMessageConst.TTL)) > 30) {
                        fc.this.i = i2 * 1000;
                    }
                } catch (Throwable th) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("key", "dnsError");
                        jSONObject2.put("reason", th.getMessage());
                    } catch (Throwable unused) {
                    }
                    fo.a(fc.this.j, "O018", jSONObject2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0 || strArr.length != strArr2.length) {
            return false;
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (!strArr[i].equals(strArr2[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String[] b(JSONArray jSONArray, int i) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new String[0];
        }
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String string = jSONArray.getString(i2);
            if (!TextUtils.isEmpty(string)) {
                if (i == b) {
                    string = "[" + string + "]";
                }
                strArr[i2] = string;
            }
        }
        return strArr;
    }

    private static String c(int i) {
        return i == b ? "last_ip_6" : "last_ip_4";
    }

    private void d(int i) {
        if (b(i).d()) {
            SharedPreferences.Editor a2 = fp.a(this.j, "cbG9jaXA");
            fp.a(a2, c(i));
            fp.a(a2);
            b(i).a(false);
        }
    }

    private String e(int i) {
        String str;
        int i2 = 0;
        b(false, i);
        String[] a2 = b(i).a();
        if (a2 == null || a2.length <= 0) {
            g(i);
            return b(i).b();
        }
        int length = a2.length;
        while (true) {
            if (i2 >= length) {
                str = null;
                break;
            }
            str = a2[i2];
            if (!this.f.contains(str)) {
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        b(i).a(str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i) {
        if (b(i).a() == null || b(i).a().length <= 0) {
            return;
        }
        String str = b(i).a()[0];
        if (str.equals(this.k) || this.f.contains(str)) {
            return;
        }
        this.k = str;
        SharedPreferences.Editor a2 = fp.a(this.j, "cbG9jaXA");
        fp.a(a2, c(i), str);
        fp.a(a2);
    }

    private void g(int i) {
        String a2 = fp.a(this.j, "cbG9jaXA", c(i), (String) null);
        if (TextUtils.isEmpty(a2) || this.f.contains(a2)) {
            return;
        }
        b(i).a(a2);
        b(i).b(a2);
        b(i).a(true);
    }

    public final String a(ff ffVar, int i) {
        try {
            if (fi.p() && ffVar != null) {
                String b2 = ffVar.b();
                String host = new URL(b2).getHost();
                if (!"http://abroad.apilocate.amap.com/mobile/binary".equals(b2) && !"abroad.apilocate.amap.com".equals(host)) {
                    String str = "apilocate.amap.com".equalsIgnoreCase(host) ? "httpdns.apilocate.amap.com" : host;
                    if (!m.d(str)) {
                        return null;
                    }
                    String e2 = e(i);
                    if (!TextUtils.isEmpty(e2)) {
                        ffVar.d(b2.replace(host, e2));
                        ffVar.a().put("host", str);
                        ffVar.e(str);
                        ffVar.a(i == b);
                        return e2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final void a(int i) {
        if (b(i).e()) {
            d(i);
            return;
        }
        this.f.add(b(i).b());
        d(i);
        b(true, i);
    }

    public final void a(boolean z, int i) {
        b(i).b(z);
        if (z) {
            String c = b(i).c();
            String b2 = b(i).b();
            if (TextUtils.isEmpty(b2) || b2.equals(c)) {
                return;
            }
            SharedPreferences.Editor a2 = fp.a(this.j, "cbG9jaXA");
            fp.a(a2, c(i), b2);
            fp.a(a2);
        }
    }
}