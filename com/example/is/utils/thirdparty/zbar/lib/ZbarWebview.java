package com.example.is.utils.thirdparty.zbar.lib;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.ui.ISWebView;
import com.xckj.base.Utils.ui.NaviBarUtil;
import com.xckj.base.base.BaseActivitySimple;

public class ZbarWebview extends BaseActivitySimple {
    private static final String INTENT_KEY_URL = "zbar_url";
    private ISApplication app;
    private SharedPreferences.Editor editor;
    private LinearLayout linearLayout;
    private String navicolor;
    private SharedPreferences sharedPre;
    private ImageButton titleback;
    private TextView titles;
    private String zbar_url;
    private ISWebView zbar_webview;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.fg_psd_layout);
        NaviBarUtil.initSystemBar(this);
        init();
        SharedPreferences sharedPreferences = getSharedPreferences("config", 0);
        this.sharedPre = sharedPreferences;
        this.editor = sharedPreferences.edit();
        ISApplication iSApplication = (ISApplication) getApplication();
        this.app = iSApplication;
        String navicolor = iSApplication.getLoginInfo().getNavicolor();
        this.navicolor = navicolor;
        if (navicolor != null && navicolor.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        if (bundle != null) {
            this.zbar_url = bundle.getString(INTENT_KEY_URL);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.zbar_url = intent.getStringExtra(INTENT_KEY_URL);
            } else {
                showToastMsg(R.string.toast_no_data);
                finish();
            }
        }
        this.zbar_webview.getSettings().setCacheMode(2);
        this.zbar_webview.setScrollBarStyle(0);
        this.zbar_webview.loadUrl(this.zbar_url);
        this.zbar_webview.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.utils.thirdparty.zbar.lib.ZbarWebview.1
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (str == null || str.contains("view?") || webView.getUrl().contains(str)) {
                    return;
                }
                ZbarWebview.this.titles.setText(str);
            }
        });
        this.zbar_webview.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.utils.thirdparty.zbar.lib.ZbarWebview.2
        });
        this.titleback.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ZbarWebview.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ZbarWebview.this.zbar_webview.canGoBack()) {
                    ZbarWebview.this.zbar_webview.goBack();
                } else {
                    TabActivity.startTabActivity(ZbarWebview.this);
                }
            }
        });
    }

    private void init() {
        this.zbar_webview = (ISWebView) findViewById(R.id.fg_psd_web);
        this.titles = (TextView) findViewById(2131362902);
        this.titleback = (ImageButton) findViewById(2131362903);
        this.linearLayout = (LinearLayout) findViewById(2131362912);
    }

    public void onResume() {
        this.zbar_webview.onResume();
        this.zbar_webview.resumeTimers();
        super.onResume();
    }

    public void onPause() {
        this.zbar_webview.onPause();
        this.zbar_webview.pauseTimers();
        super.onPause();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(INTENT_KEY_URL, this.zbar_url);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (this.zbar_webview.canGoBack()) {
                this.zbar_webview.goBack();
                return true;
            }
            TabActivity.startTabActivity(this);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public static void startZbarWebview(Context context, String str) {
        Intent intent = new Intent(context, ZbarWebview.class);
        intent.putExtra(INTENT_KEY_URL, str);
        context.startActivity(intent);
    }
}