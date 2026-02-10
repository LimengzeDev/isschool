package com.example.is.activities.myis;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.WebViewTokenJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.google.gson.Gson;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.base.BaseActivitySimple;
import java.util.HashMap;
import java.util.Map;

public class ISNormalWebviewActivity extends BaseActivitySimple {
    private static final String INTENT_KEY_URL = "url";
    private LoginResultInfoBean loginInfo;
    private ISWebView newsWeb;
    private ProgressBar progressBar;
    private SlowlyProgressBarUtil slowlyProgressBar;
    private TextView titleView;
    private String url;
    public Map<String, String> webViewHead = new HashMap();
    private boolean fullScreenPlayFlag = false;
    private View myView = null;
    private LinearLayout linweb = null;
    private WebChromeClient.CustomViewCallback myCallBack = null;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.webview_share);
        if (bundle != null) {
            this.url = bundle.getString("url");
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.url = intent.getStringExtra("url");
            }
        }
        this.loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.linweb = (LinearLayout) findViewById(R.id.layouts);
        this.titleView = (TextView) findViewById(2131362902);
        StatusBarUtil.initSystemBar(this, (RelativeLayout) findViewById(2131362912));
        this.newsWeb = (ISWebView) findViewById(R.id.is_webview);
        this.progressBar = (ProgressBar) findViewById(R.id.pb_progress1);
        this.slowlyProgressBar = new SlowlyProgressBarUtil(this.progressBar, getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.ISNormalWebviewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ISNormalWebviewActivity.this.fullScreenPlayFlag) {
                    ISNormalWebviewActivity.this.fullScreenPlayFlag = false;
                    ISNormalWebviewActivity.this.setRequestedOrientation(1);
                    if (ISNormalWebviewActivity.this.myView == null) {
                        return;
                    }
                    ISNormalWebviewActivity.this.linweb.removeView(ISNormalWebviewActivity.this.myView);
                    ISNormalWebviewActivity.this.myView = null;
                    ISNormalWebviewActivity.this.linweb.addView(ISNormalWebviewActivity.this.newsWeb);
                    ISNormalWebviewActivity.this.myCallBack.onCustomViewHidden();
                    return;
                }
                ISNormalWebviewActivity.this.webviewback();
            }
        });
        this.newsWeb.getSettings().setBuiltInZoomControls(true);
        setHeadData();
        this.newsWeb.loadUrl(BaseStringUtil.getUnNullString(this.url), this.webViewHead);
        this.newsWeb.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.activities.myis.ISNormalWebviewActivity.2
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (ISNormalWebviewActivity.this.slowlyProgressBar != null) {
                    ISNormalWebviewActivity.this.slowlyProgressBar.destroy();
                    ISNormalWebviewActivity.this.slowlyProgressBar = null;
                    ISNormalWebviewActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(ISNormalWebviewActivity.this.progressBar, ISNormalWebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                ISNormalWebviewActivity.this.titleView.setText(webView.getTitle());
                super.onPageFinished(webView, str);
            }
        });
        this.newsWeb.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.activities.myis.ISNormalWebviewActivity.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (i >= 100) {
                    ISNormalWebviewActivity.this.progressBar.setVisibility(8);
                    super.onProgressChanged(webView, i);
                    return;
                }
                if (ISNormalWebviewActivity.this.slowlyProgressBar == null) {
                    ISNormalWebviewActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(ISNormalWebviewActivity.this.progressBar, ISNormalWebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                ISNormalWebviewActivity.this.slowlyProgressBar.setProgress(i);
                super.onProgressChanged(webView, i);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView webView2 = new WebView(webView.getContext());
                webView2.setWebViewClient(new WebViewClient() { // from class: com.example.is.activities.myis.ISNormalWebviewActivity.3.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView3, String str) {
                        ISFirstWebviewActivity.startActivityWithUrl(ISNormalWebviewActivity.this, str, "", "");
                        return true;
                    }
                });
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                ISNormalWebviewActivity.this.fullScreenPlayFlag = true;
                ISNormalWebviewActivity.this.setRequestedOrientation(0);
                if (ISNormalWebviewActivity.this.myView == null) {
                    ISNormalWebviewActivity.this.linweb.removeView(ISNormalWebviewActivity.this.newsWeb);
                    ISNormalWebviewActivity.this.linweb.addView(view);
                    ISNormalWebviewActivity.this.myView = view;
                    ISNormalWebviewActivity.this.myCallBack = customViewCallback;
                    return;
                }
                customViewCallback.onCustomViewHidden();
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                ISNormalWebviewActivity.this.fullScreenPlayFlag = false;
                ISNormalWebviewActivity.this.setRequestedOrientation(1);
                if (ISNormalWebviewActivity.this.myView == null) {
                    return;
                }
                ISNormalWebviewActivity.this.linweb.removeView(ISNormalWebviewActivity.this.myView);
                ISNormalWebviewActivity.this.myView = null;
                ISNormalWebviewActivity.this.linweb.addView(ISNormalWebviewActivity.this.newsWeb);
                ISNormalWebviewActivity.this.myCallBack.onCustomViewHidden();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setHeadData() {
        try {
            this.webViewHead.clear();
            String valueOf = String.valueOf(System.currentTimeMillis());
            String json = new Gson().toJson(new WebViewTokenJsonBean(this.loginInfo.getSchoolID(), this.loginInfo.getUserID(), "isapp", AppInfoUtil.getVersionName(this)));
            String encryptToAES128 = AESCodingUtils.encryptToAES128(json, MDCodingUtil.md5Coding("isphone" + valueOf).substring(0, 16));
            if (IsStringUtil.isEmpty(encryptToAES128)) {
                return;
            }
            this.webViewHead.put("isapp-token", encryptToAES128);
            this.webViewHead.put("isapp-timestamp", valueOf);
            this.webViewHead.put("isapp-proversion", "1");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        String str = this.url;
        if (str != null) {
            bundle.putString("url", str);
        }
        super.onSaveInstanceState(bundle);
    }

    public void webviewback() {
        if (this.newsWeb.canGoBack()) {
            Button button = (Button) findViewById(R.id.shareBtn);
            if (button != null) {
                button.setVisibility(4);
            }
            this.newsWeb.goBack();
            return;
        }
        finish();
    }

    protected void onResume() {
        this.newsWeb.onResume();
        this.newsWeb.resumeTimers();
        super.onResume();
    }

    protected void onPause() {
        if (this.fullScreenPlayFlag) {
            this.fullScreenPlayFlag = false;
            setRequestedOrientation(1);
            View view = this.myView;
            if (view == null) {
                return;
            }
            this.linweb.removeView(view);
            this.myView = null;
            this.linweb.addView(this.newsWeb);
            this.myCallBack.onCustomViewHidden();
        }
        this.newsWeb.onPause();
        this.newsWeb.pauseTimers();
        super.onPause();
    }

    protected void onDestroy() {
        SlowlyProgressBarUtil slowlyProgressBarUtil = this.slowlyProgressBar;
        if (slowlyProgressBarUtil != null) {
            slowlyProgressBarUtil.destroy();
            this.slowlyProgressBar = null;
        }
        super.onDestroy();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.newsWeb.canGoBack()) {
            webviewback();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}