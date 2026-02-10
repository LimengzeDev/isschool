package cn.jpush.android.u;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import cn.jpush.android.ad.k;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.webview.bridge.HostJsScope;

public class f extends b {
    private WebView f;
    private cn.jpush.android.webview.bridge.d g;

    public f(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i) {
        super(context, aVar, dVar, i);
    }

    private void a() {
        try {
            k.a(this.f, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{this.g, "JPushWeb"});
        } catch (Throwable th) {
            Logger.e("BaseInAppWrapper", "addJavascriptInterface failed:" + th.toString());
        }
    }

    @Override // cn.jpush.android.u.b
    public void c() {
        try {
            WebView webView = this.f;
            if (webView != null) {
                ViewParent parent = webView.getParent();
                if (parent != null) {
                    Logger.d("BaseInAppWrapper", "wb parent view " + parent);
                    ((ViewGroup) parent).removeView(this.f);
                }
                this.f.getSettings().setJavaScriptEnabled(false);
                this.f.clearCache(true);
                this.f.clearHistory();
                this.f.clearView();
                this.f.removeAllViews();
                this.f.clearSslPreferences();
                this.f.destroy();
                this.f = null;
            }
            i();
            Logger.d("BaseInAppWrapper", "wb release completed.");
        } catch (Throwable th) {
            Logger.w("BaseInAppWrapper", "wb destroy failed. error: " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.u.b
    public void d() {
    }

    @Override // cn.jpush.android.u.b
    public View e() {
        return this.f;
    }

    @Override // cn.jpush.android.u.b
    public boolean f() {
        String str;
        if (this.d == null || this.b == null) {
            str = "unexpected error param is null";
        } else {
            try {
                String str2 = this.b.bd;
                if (TextUtils.isEmpty(str2)) {
                    Logger.w("BaseInAppWrapper", "url is empty, wb inflate failed.");
                    return false;
                }
                if (this.f == null) {
                    WebView webView = new WebView(this.d);
                    this.f = webView;
                    webView.setBackgroundColor(this.d.getResources().getColor(17170445));
                }
                this.f.setHorizontalScrollBarEnabled(false);
                this.f.setVerticalScrollBarEnabled(false);
                this.f.setScrollbarFadingEnabled(true);
                this.f.setScrollBarStyle(33554432);
                WebSettings settings = this.f.getSettings();
                cn.jpush.android.ad.a.c(settings);
                cn.jpush.android.ad.a.a(this.f);
                cn.jpush.android.ad.a.a(settings);
                cn.jpush.android.webview.bridge.d dVar = new cn.jpush.android.webview.bridge.d(cn.jpush.android.s.a.a(this.d), this.b);
                this.g = dVar;
                HostJsScope.setWebViewHelper(dVar);
                if (Build.VERSION.SDK_INT >= 17) {
                    Logger.d("BaseInAppWrapper", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
                    a();
                }
                this.f.setWebViewClient(new WebViewClient());
                this.f.setWebChromeClient(new cn.jpush.android.webview.bridge.a("JPushWeb", HostJsScope.class, null, null));
                this.f.loadUrl(str2);
                Logger.d("BaseInAppWrapper", "wb inflate completed, url: " + str2);
                return true;
            } catch (Throwable th) {
                str = "wb inflate failed, " + th.getMessage();
            }
        }
        Logger.w("BaseInAppWrapper", str);
        return false;
    }

    @Override // cn.jpush.android.u.b
    public void g() {
    }
}