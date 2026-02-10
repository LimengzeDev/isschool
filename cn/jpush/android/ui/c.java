package cn.jpush.android.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.jpush.android.ad.f;
import cn.jpush.android.ad.k;
import cn.jpush.android.ad.m;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.webview.bridge.HostJsScope;
import cn.jpush.android.webview.bridge.d;
import java.io.File;

public class c extends ProxyActivityAction {
    public static d a;
    private cn.jpush.android.d.d c;
    private String e;
    private WebView g;
    private RelativeLayout h;
    private TextView i;
    private ImageButton j;
    private ProgressBar k;
    private a l;
    private int b = 0;
    private boolean d = false;
    private boolean f = false;
    private View.OnClickListener m = new View.OnClickListener() { // from class: cn.jpush.android.ui.c.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view != null) {
                try {
                    if (view.getContext() == null || !(view.getContext() instanceof Activity)) {
                        return;
                    }
                    ((Activity) view.getContext()).onBackPressed();
                } catch (Throwable unused) {
                }
            }
        }
    };

    private cn.jpush.android.d.d a(Activity activity, Intent intent) {
        cn.jpush.android.d.d b = cn.jpush.android.x.b.b(activity, activity.getIntent());
        if (b != null) {
            return b;
        }
        Logger.dd("PushActivityImpl", "parse entity form plugin plateform");
        String uri = intent.getData() != null ? intent.getData().toString() : null;
        if (TextUtils.isEmpty(uri) && intent.getExtras() != null) {
            uri = intent.getExtras().getString("JMessageExtra");
        }
        Logger.d("PushActivityImpl", "content:" + uri);
        return cn.jpush.android.ac.b.a(activity, uri, "");
    }

    private void a(Activity activity, cn.jpush.android.d.d dVar) {
        if (dVar == null) {
            Logger.ww("PushActivityImpl", "Null message entity! Close PushActivity!");
        } else if (dVar.r == 0) {
            activity.setRequestedOrientation(1);
            b(activity, dVar);
            return;
        } else {
            Logger.w("PushActivityImpl", "Invalid msg type to show - " + dVar.r);
            cn.jpush.android.x.b.c(activity, dVar);
        }
        activity.finish();
    }

    private void b() {
        try {
            k.a(this.g, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{a, "JPushWeb"});
        } catch (Throwable th) {
            Logger.e("PushActivityImpl", "addJavascriptInterface failed:" + th.toString());
        }
    }

    private void b(Activity activity) {
        if (activity.getIntent() != null) {
            try {
                if (cn.jpush.android.x.b.a(activity, activity.getIntent())) {
                    this.d = activity.getIntent().getBooleanExtra(PushActivity.FROM_OTHER_WAY, false);
                    cn.jpush.android.d.d a2 = a(activity, activity.getIntent());
                    this.c = a2;
                    if (a2 != null) {
                        this.e = a2.d;
                        this.f = TextUtils.isEmpty(this.c.bg) ? false : true;
                        a(activity, this.c);
                        cn.jpush.android.k.a.a(activity, this.c);
                    } else {
                        Logger.ww("PushActivityImpl", "Warning，null message entity! Close PushActivity!");
                        activity.finish();
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                Logger.ee("PushActivityImpl", "Extra data is not serializable!" + th);
            }
        } else {
            Logger.ww("PushActivityImpl", "PushActivity get NULL intent!");
        }
        activity.finish();
    }

    private void b(Activity activity, cn.jpush.android.d.d dVar) {
        String str;
        Logger.i("PushActivityImpl", "Action: processShow");
        if (dVar == null) {
            Logger.ww("PushActivityImpl", "Null message entity! Close PushActivity!");
        } else if (dVar.ad != 0) {
            return;
        } else {
            this.b = dVar.ab;
            int identifier = activity.getResources().getIdentifier("jpush_webview_layout", "layout", activity.getPackageName());
            if (identifier == 0) {
                str = "Please add layout resource jpush_webview_layout.xml to res/layout !";
            } else {
                activity.setContentView(identifier);
                String str2 = dVar.Y;
                if (cn.jpush.android.ad.a.c(str2)) {
                    String str3 = dVar.aa;
                    if (dVar.s) {
                        int identifier2 = activity.getResources().getIdentifier("actionbarLayoutId", "id", activity.getPackageName());
                        if (identifier2 == 0) {
                            str = "Please use default code in jpush_webview_layout.xml!";
                        } else {
                            View findViewById = activity.findViewById(identifier2);
                            if (findViewById != null) {
                                a(activity, findViewById, dVar);
                                if (TextUtils.isEmpty(str3) || !new File(str3.replace("file://", "")).exists() || this.d) {
                                    this.g.loadUrl(str2);
                                } else {
                                    this.g.loadUrl(str3);
                                }
                            }
                        }
                    }
                    if (!this.d && !this.f) {
                        if (dVar.ah == 0) {
                            cn.jpush.android.helper.c.a(this.e, 1000L, activity);
                        } else {
                            cn.jpush.android.helper.c.a(dVar.d, "", dVar.ah, 1000L, activity);
                        }
                    }
                    int i = dVar.ac;
                    return;
                }
                cn.jpush.android.x.b.c(activity, dVar);
            }
            Logger.ee("PushActivityImpl", str);
        }
        activity.finish();
    }

    private void c(Activity activity) {
        try {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.flags &= -1025;
            activity.getWindow().setAttributes(attributes);
            activity.getWindow().clearFlags(512);
        } catch (Throwable unused) {
            Logger.w("PushActivityImpl", "quitFullScreen errno");
        }
    }

    public void a() {
        try {
            RelativeLayout relativeLayout = this.h;
            if (relativeLayout == null || relativeLayout.getVisibility() != 8) {
                return;
            }
            this.h.setVisibility(0);
            c((Activity) this.h.getContext());
            this.j.setOnClickListener(this.m);
            WebView webView = this.g;
            if (webView != null) {
                webView.postDelayed(new f("PushActivityImpl#showTitleBar") { // from class: cn.jpush.android.ui.c.3
                    @Override // cn.jpush.android.ad.f
                    public void a() {
                        try {
                            if (c.this.g != null) {
                                c.this.g.clearHistory();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }, 1000L);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Activity activity) {
        activity.finish();
        if (1 == this.b) {
            try {
                ActivityManager activityManager = (ActivityManager) activity.getSystemService("activity");
                ComponentName componentName = activityManager.getRunningTasks(1).get(0).baseActivity;
                ComponentName componentName2 = activityManager.getRunningTasks(1).get(0).topActivity;
                Logger.d("PushActivityImpl", "baseActivity  = " + componentName.toString());
                Logger.d("PushActivityImpl", "topActivity  = " + componentName2.toString());
                if (componentName == null || componentName2 == null || !componentName2.toString().equals(componentName.toString())) {
                    return;
                }
                cn.jpush.android.ad.a.e(activity);
            } catch (Throwable unused) {
                Logger.ww("PushActivityImpl", "Get running tasks failed.");
                cn.jpush.android.ad.a.e(activity);
            }
        }
    }

    public void a(Activity activity, View view, cn.jpush.android.d.d dVar) {
        try {
            String str = dVar.Z;
            view.setFocusable(true);
            int identifier = activity.getResources().getIdentifier("fullWebView", "id", activity.getPackageName());
            if (identifier > 0) {
                ((LinearLayout) view).removeView(activity.findViewById(identifier));
            }
            WebView webView = new WebView(activity.getApplicationContext());
            this.g = webView;
            webView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            this.g.setBackgroundColor(Color.parseColor("#000000"));
            ((LinearLayout) view).addView(this.g);
            this.h = (RelativeLayout) activity.findViewById(activity.getResources().getIdentifier("rlRichpushTitleBar", "id", activity.getPackageName()));
            this.i = (TextView) activity.findViewById(activity.getResources().getIdentifier("tvRichpushTitle", "id", activity.getPackageName()));
            this.j = (ImageButton) activity.findViewById(activity.getResources().getIdentifier("imgRichpushBtnBack", "id", activity.getPackageName()));
            this.k = (ProgressBar) activity.findViewById(activity.getResources().getIdentifier("pushPrograssBar", "id", activity.getPackageName()));
            if (this.g == null || this.h == null || this.i == null || this.j == null) {
                Logger.ee("PushActivityImpl", "Please use default code in jpush_webview_layout.xml!");
                activity.finish();
            }
            if (1 == dVar.ac) {
                this.h.setVisibility(8);
                activity.getWindow().setFlags(1024, 1024);
            } else {
                this.i.setText(str);
                this.j.setOnClickListener(this.m);
                m.a(activity.getApplicationContext(), this.j, true, 10, 6, 10, 6);
            }
            this.g.setScrollbarFadingEnabled(true);
            this.g.setScrollBarStyle(33554432);
            WebSettings settings = this.g.getSettings();
            cn.jpush.android.ad.a.c(settings);
            cn.jpush.android.ad.a.a(this.g);
            cn.jpush.android.ad.a.a(settings);
            settings.setSavePassword(false);
            a = new d(activity, dVar);
            if (Build.VERSION.SDK_INT >= 17) {
                Logger.dd("PushActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
                Logger.d("PushActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
                b();
            }
            this.g.setWebChromeClient(new cn.jpush.android.webview.bridge.a("JPushWeb", HostJsScope.class, this.k, this.i));
            a aVar = new a(dVar, activity);
            this.l = aVar;
            aVar.a(this.f);
            this.g.setWebViewClient(this.l);
            HostJsScope.setWebViewHelper(a);
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onBackPressed(Activity activity) {
        WebView webView = this.g;
        if (webView != null && webView.canGoBack()) {
            this.g.goBack();
            return;
        }
        cn.jpush.android.d.d dVar = this.c;
        if (dVar == null || dVar.ah == 0) {
            cn.jpush.android.helper.c.a(this.e, 1006L, activity);
        } else {
            cn.jpush.android.helper.c.a(this.e, "", this.c.ah, 1006L, activity);
        }
        a(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onConfigurationChanged(Activity activity, Configuration configuration) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onCreate(Activity activity, Bundle bundle) {
        cn.jpush.android.ad.a.d(activity);
        b(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onCreateOptionsMenu(Activity activity, Menu menu) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onDestroy(Activity activity) {
        WebView webView = this.g;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                Logger.d("PushActivityImpl", "webview parent view " + parent.toString());
                ((ViewGroup) parent).removeView(this.g);
            }
            this.g.getSettings().setJavaScriptEnabled(false);
            this.g.clearCache(true);
            this.g.clearHistory();
            this.g.clearView();
            this.g.removeAllViews();
            this.g.clearSslPreferences();
            this.g.destroy();
            this.g = null;
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onEvent(Activity activity, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str) || !str.equals("push_show_titlebar")) {
            return;
        }
        activity.runOnUiThread(new f("PushActivityImpl#onEvent") { // from class: cn.jpush.android.ui.c.1
            @Override // cn.jpush.android.ad.f
            public void a() {
                c.this.a();
            }
        });
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onKeyDown(Activity activity, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onNewIntent(Activity activity, Intent intent) {
        activity.setIntent(intent);
        b(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onPause(Activity activity) {
        if (this.g == null || Build.VERSION.SDK_INT < 11) {
            return;
        }
        this.g.onPause();
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onRestart(Activity activity) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onResume(Activity activity) {
        if (this.g != null) {
            if (Build.VERSION.SDK_INT >= 11) {
                this.g.onResume();
            }
            HostJsScope.setWebViewHelper(a);
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStart(Activity activity, Intent intent) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStop(Activity activity) {
    }
}