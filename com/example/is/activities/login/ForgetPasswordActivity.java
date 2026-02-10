package com.example.is.activities.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.ui.ISWebView;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseActivitySimple;

public class ForgetPasswordActivity extends BaseActivitySimple {
    private LinearLayout linearLayout;
    private ISWebView mWebView;
    private ImageButton titleback;
    private TextView titles;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.fg_psd_layout);
        findViews();
        setListener();
        initViews();
    }

    private void findViews() {
        this.linearLayout = (LinearLayout) findViewById(2131362912);
        this.mWebView = (ISWebView) findViewById(R.id.fg_psd_web);
        this.titles = (TextView) findViewById(2131362902);
        this.titleback = (ImageButton) findViewById(2131362903);
    }

    private void setListener() {
        this.titleback.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.ForgetPasswordActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityController.finishSingleActivity(ForgetPasswordActivity.this);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        String valueOf = String.valueOf(SPUtils.get(this, "navicolor", ""));
        StatusBarUtil.initSystemBar(this, this.linearLayout);
        if (!"".equals(valueOf) && "0x".contains(valueOf)) {
            valueOf.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.mWebView.loadUrl("http://app.ispt.com.cn/findPassOnPhone.view");
        this.mWebView.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.activities.login.ForgetPasswordActivity.2
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (str == null || str.contains("view?") || webView.getUrl().contains(str)) {
                    return;
                }
                ForgetPasswordActivity.this.titles.setText(str);
            }
        });
        this.mWebView.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.activities.login.ForgetPasswordActivity.3
        });
    }

    protected void onPause() {
        this.mWebView.onPause();
        this.mWebView.pauseTimers();
        super.onPause();
    }

    protected void onResume() {
        this.mWebView.onResume();
        this.mWebView.resumeTimers();
        super.onResume();
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ForgetPasswordActivity.class));
    }
}