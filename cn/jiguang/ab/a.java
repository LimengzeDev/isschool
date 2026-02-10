package cn.jiguang.ab;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.view.PointerIconCompat;
import cn.jiguang.ag.g;
import cn.jiguang.ag.h;
import cn.jiguang.ah.a;
import cn.jiguang.ah.d;
import cn.jiguang.ah.e;
import cn.jiguang.ao.c;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.BuildConfig;
import java.lang.reflect.Method;
import java.util.LinkedList;
import org.json.JSONObject;

public class a {
    public static String a = "";
    private static final Object b = "Android";
    private static final String c = c.b(new byte[]{88, 99, 23, 33, 91, 70, 122, 67, 18, 113, Byte.MAX_VALUE, 85, 75, 114, 108, 120});
    private static final String d = c.b(new byte[]{65, 8, 65, 72, 109, 123, 93, 64, 118, 122, 88, 68, 82, 67, 76, 43});
    private static final String e;
    private static final String f;
    private static final String g;
    private static final String h;
    private static final byte[] i;
    private static final byte[] j;
    private static final byte[] k;
    private static final byte[] l;
    private static final String m;
    private static Handler t;
    private static LinkedList<String> u;
    private String n;
    private String o;
    private Context p;
    private WebView q;
    private long r;
    private long s;
    private JSONObject v;

    /* renamed from: cn.jiguang.ab.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class C0006a extends e {
        private C0006a() {
        }

        @Override // cn.jiguang.ah.e
        public void a() {
            JSONObject optJSONObject;
            try {
                if (!d.m(a.this.p)) {
                    cn.jiguang.w.a.b("JUaidManager", "current is not mobile net or net not connected, so return");
                } else if (d.u(a.this.p)) {
                    cn.jiguang.w.a.b("JUaidManager", "device is root, no need request config");
                } else if (d.t(a.this.p)) {
                    cn.jiguang.w.a.b("JUaidManager", "sdk is banned, no need request config");
                } else if (!a.this.e()) {
                    cn.jiguang.w.a.b("JUaidManager", "the next request time is not reached");
                } else {
                    JSONObject f = a.this.f();
                    if (f == null || (optJSONObject = f.optJSONObject("data")) == null) {
                        return;
                    }
                    boolean optBoolean = optJSONObject.optBoolean("token_switch");
                    long optLong = optJSONObject.optLong("next_time") * 1000;
                    cn.jiguang.w.a.b("JUaidManager", "mSwitch=" + optBoolean + " internalTime=" + optLong);
                    boolean a = cn.jiguang.ar.c.a().a(2201);
                    boolean b = cn.jiguang.ar.c.a().b(2201);
                    a.this.a(optLong);
                    if (!(optBoolean && a) && (!optBoolean || b)) {
                        return;
                    }
                    a.this.b();
                }
            } catch (Throwable th) {
                cn.jiguang.w.a.b("JUaidManager", "Throwable e=" + th.getMessage());
            }
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static final class b {
        private static final a a = new a();
    }

    static {
        String b2 = c.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 110, 97, 57});
        e = b2;
        String b3 = c.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 37, Byte.MAX_VALUE, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120, 62, 71, 73, 54});
        f = b3;
        g = c.b(new byte[]{96, 98, 101, 64, 26, 54, 39, 121, 97, 85, 78, 52, 124, 115, 98, 68, 14, 115, 120, 99, 98, 88, 79, 120, 38, 117, 126, 93, 15, 110, 97, 57});
        h = c.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 89, 77, 126, 38, 124, 120, 87, 85, 120, 102, 113, 63, 83, 78, 54, 123, 98, 112, 68, 73, 122, 39, 101, 117, 91, 15, 108, 105, Byte.MAX_VALUE, 117, 31, 74, 112, 111, 99, 112, 94, 71, 55, 96, 98, 124, 92});
        i = new byte[]{105, 120, 117, 66, 79, 112, 108, 56, 102, 85, 66, 114, 97, 98, 63, 103, 69, 123, 91, 115, 101, 68, 73, 119, 111, 101};
        j = new byte[]{83, 124, 124, 87, 125, 92, 79, 110, 78, Byte.MAX_VALUE, 125, 85, 97, 122, 107, 115, 98, 67};
        k = new byte[]{123, 115, 101, 122, 65, 111, 105, 69, 114, 66, 73, 105, 124, 83, Byte.MAX_VALUE, 81, 66, 117, 109, 114};
        l = new byte[]{112, 84, 68, 83, 105, 96, 112, 67, 67, 107, 97, 102, 101, 121, 78, 109, 109, 100, 119, 81, 67, 124};
        m = b2;
        t = new Handler(Looper.getMainLooper());
        LinkedList<String> linkedList = new LinkedList<>();
        u = linkedList;
        linkedList.clear();
        u.add(b2);
        u.add(b3);
    }

    private a() {
        this.n = g() + c.b(new byte[]{83, 110, 109, 122, 115, 70});
        this.o = g() + c.b(new byte[]{89, 106, 108, Byte.MAX_VALUE, 126, 72});
        this.r = 0L;
        this.s = 604800000L;
    }

    public static a a() {
        return b.a;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(cn.jiguang.ap.b.a(Base64.decode(str, 2), d, c, false));
        } catch (Throwable unused) {
            return "";
        }
    }

    private JSONObject a(String str, JSONObject jSONObject) {
        String optString;
        String upperCase;
        try {
            optString = jSONObject.optString("uid");
            String upperCase2 = h.d(d.g(this.p)).toUpperCase();
            upperCase = h.d(optString + upperCase2).toUpperCase();
        } catch (Throwable th) {
            cn.jiguang.w.a.b("JUaidManager", "Throwable E=" + th);
        }
        if (TextUtils.isEmpty(upperCase)) {
            return null;
        }
        String encodeToString = Base64.encodeToString((optString + ":" + upperCase).getBytes(), 10);
        if (TextUtils.isEmpty(encodeToString)) {
            return null;
        }
        h.a(this.p, u);
        int i2 = 0;
        String str2 = str;
        boolean z = false;
        while (i2 < u.size()) {
            if (!cn.jiguang.h.a.b(this.p) || z) {
                str2 = (z || i2 != u.size() - 1) ? str : str.replace(e, f);
            } else {
                str2 = str2.replace(e, f);
                z = true;
            }
            cn.jiguang.w.a.b("JUaidManager", "url:" + str2 + ", param json:" + jSONObject.toString());
            cn.jiguang.ak.a aVar = new cn.jiguang.ak.a(str2);
            aVar.a("Content-Type", "application/json");
            aVar.a("Accept", "application/json");
            aVar.a("X-Http-Platform", BuildConfig.DEVICE_TYPE);
            aVar.a("X-Http-Appkey", jSONObject.optString(com.alipay.sdk.sys.a.f));
            aVar.a("Authorization", "Basic " + encodeToString);
            aVar.a("Charset", "UTF-8");
            aVar.a(b(jSONObject.toString()));
            cn.jiguang.ak.b a2 = cn.jiguang.ak.c.a(this.p, aVar);
            int b2 = a2.b();
            cn.jiguang.w.a.b("JUaidManager", "responseCode:" + b2);
            String a3 = a2.a();
            cn.jiguang.w.a.b("JUaidManager", "response:" + a3);
            if (200 == b2 && !TextUtils.isEmpty(a3)) {
                String a4 = a(a3);
                cn.jiguang.w.a.b("JUaidManager", "request success,response body:" + a4);
                JSONObject jSONObject2 = new JSONObject(a4);
                if (2000 == jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE)) {
                    return jSONObject2;
                }
            }
            i2++;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2) {
        this.r = System.currentTimeMillis();
        if (j2 <= 0) {
            j2 = 604800000;
        }
        SharedPreferences sharedPreferences = this.p.getSharedPreferences("cn.jiguang.common", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("uaid_last_time", this.r).putLong("uaid_internal_time", j2).apply();
        }
        this.s = j2;
        cn.jiguang.w.a.b("JUaidManager", "save reqTime requestTime=" + this.r + " next_time=" + this.s);
    }

    public static void a(WebSettings webSettings) {
        try {
            Class.forName(c.b(i)).getMethod(c.b(k), Boolean.TYPE).invoke(webSettings, true);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JUaidManager", "j something is wrong:" + th.getMessage());
        }
    }

    private void a(WebView webView) {
        try {
            g.a(webView, c.b(l), new Object[]{this, b}, new Class[]{Object.class, String.class});
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JUaidManager", "add j interface failed:" + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                cn.jiguang.w.a.b("JUaidManager", "reportToken paramJson is null ");
            } catch (Throwable unused) {
                return;
            }
        }
        if (b(jSONObject)) {
            cn.jiguang.w.a.b("JUaidManager", "start to reportToken paramJson=" + jSONObject);
            cn.jiguang.w.a.b("JUaidManager", a(this.o, jSONObject).optJSONObject("data").optBoolean("verify") ? "reportToken success" : "reportToken fail ");
        }
    }

    private String b(String str) {
        try {
            return Base64.encodeToString(cn.jiguang.ap.b.a(str.getBytes("UTF-8"), d, c, true), 2);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void b(WebSettings webSettings) {
        try {
            Class.forName(c.b(i)).getMethod(c.b(j), Boolean.TYPE).invoke(webSettings, true);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JUaidManager", "something is wrong:" + th.getMessage());
        }
    }

    private void b(final WebView webView) {
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
            }
            if (Build.VERSION.SDK_INT >= 21) {
                webView.getSettings().setMixedContentMode(0);
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.h("JUaidManager", "fixSecure failed, error:" + th);
            if (Build.VERSION.SDK_INT >= 12) {
                webView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: cn.jiguang.ab.a.3
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                        WebSettings settings = webView.getSettings();
                        if (settings != null) {
                            try {
                                Method declaredMethod = settings.getClass().getDeclaredMethod("removeJavascriptInterface", String.class);
                                if (declaredMethod != null) {
                                    declaredMethod.invoke(webView, "searchBoxJavaBridge_");
                                    declaredMethod.invoke(webView, "accessibility");
                                    declaredMethod.invoke(webView, "accessibilityTraversal");
                                }
                            } catch (Throwable th2) {
                                cn.jiguang.w.a.h("JUaidManager", "removeJavascriptInterface failed, error:" + th2);
                            }
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                    }
                });
            }
        }
    }

    private boolean b(JSONObject jSONObject) {
        try {
            String b2 = d.b(this.p);
            if (TextUtils.isEmpty(b2)) {
                cn.jiguang.w.a.f("JUaidManager", "appKey is null, no need req");
                return false;
            }
            long c2 = d.c(this.p);
            if (0 == c2) {
                cn.jiguang.w.a.f("JUaidManager", "uid is 0,no need req");
                return false;
            }
            jSONObject.put(com.alipay.sdk.sys.a.f, b2);
            jSONObject.put("uid", c2);
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    private void c(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            String a2 = cn.jiguang.ag.a.a(context);
            if (context.getPackageName().equals(a2)) {
                return;
            }
            WebView.setDataDirectorySuffix(a2);
        }
    }

    private void c(JSONObject jSONObject) {
        if (cn.jiguang.ar.a.a().e(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW)) {
            jSONObject.put("os_ver", cn.jiguang.ag.a.w(this.p));
        }
        jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        SharedPreferences sharedPreferences;
        if (0 == this.r && (sharedPreferences = this.p.getSharedPreferences("cn.jiguang.common", 0)) != null) {
            this.r = sharedPreferences.getLong("uaid_last_time", 0L);
            this.s = sharedPreferences.getLong("uaid_internal_time", 604800000L);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long abs = Math.abs(currentTimeMillis - this.r);
        cn.jiguang.w.a.b("JUaidManager", "mLastRequestTime=" + this.r + " next_time=" + this.s + " currentTimeMillis=" + currentTimeMillis + " diffTime=" + abs);
        return abs >= this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject f() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (b(jSONObject)) {
                c(jSONObject);
                jSONObject.put("core_sdk_ver", d.a());
                cn.jiguang.w.a.b("JUaidManager", "start to reqTokenSwitch paramJson=" + jSONObject);
                return a(this.n, jSONObject);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String g() {
        String str = m;
        if (!a.C0008a.a || TextUtils.isEmpty(a)) {
            return str;
        }
        cn.jiguang.w.a.b("JUaidManager", "use folder data config url :" + a);
        return a;
    }

    public void a(Context context) {
        this.p = context;
        c(context);
    }

    public void b() {
        t.post(new Runnable() { // from class: cn.jiguang.ab.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    cn.jiguang.w.a.b("JUaidManager", "start web to reqToken");
                    if (a.this.q == null) {
                        a aVar = a.this;
                        aVar.q = aVar.c();
                    }
                    if (a.this.q == null) {
                        cn.jiguang.w.a.b("JUaidManager", "mFixWebView is null=" + a.this.q);
                        return;
                    }
                    cn.jiguang.w.a.b("JUaidManager", "start web loadUrl mFixWebView=" + a.this.q);
                    a.this.q.loadUrl(a.h);
                } catch (Throwable th) {
                    cn.jiguang.w.a.b("JUaidManager", "start web loadUrl Throwable=" + th.getMessage());
                }
            }
        });
    }

    public void b(Context context) {
        if (this.p == null) {
            this.p = context;
        }
        cn.jiguang.w.a.b("JUaidManager", "getUaidAsyn");
        d.b(new C0006a());
    }

    public WebView c() {
        try {
            WebView webView = new WebView(this.p);
            WebSettings settings = webView.getSettings();
            settings.setAllowFileAccess(false);
            settings.setJavaScriptEnabled(false);
            settings.setCacheMode(2);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            if (Build.VERSION.SDK_INT >= 11) {
                settings.setDisplayZoomControls(false);
            }
            a(webView);
            settings.setCacheMode(2);
            settings.setSaveFormData(false);
            settings.setSavePassword(false);
            a(settings);
            b(settings);
            b(webView);
            return webView;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JUaidManager", "something is wrong:" + th.getMessage());
            return null;
        }
    }

    @JavascriptInterface
    public void showToast(String str) {
        try {
            cn.jiguang.w.a.b("JUaidManager", "received data from webview=" + str);
            JSONObject jSONObject = new JSONObject(str);
            this.v = jSONObject;
            int optInt = jSONObject.optInt("resultCode");
            String optString = this.v.optString(JThirdPlatFormInterface.KEY_TOKEN);
            String optString2 = this.v.optString("operatorType");
            String optString3 = this.v.optString("userInformation");
            if (optInt == 0) {
                final JSONObject jSONObject2 = new JSONObject();
                c(jSONObject2);
                jSONObject2.put(JThirdPlatFormInterface.KEY_TOKEN, optString);
                jSONObject2.put("operatorType", optString2);
                jSONObject2.put("userInformation", optString3);
                d.b(new Runnable() { // from class: cn.jiguang.ab.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.a(jSONObject2);
                    }
                });
            }
        } finally {
        }
    }
}