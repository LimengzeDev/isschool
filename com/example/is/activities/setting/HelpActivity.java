package com.example.is.activities.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.utils.ui.ISWebView;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.base.BaseActivitySimple;

public class HelpActivity extends BaseActivitySimple {
    private ISWebView mWebview;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.webview);
        StatusBarUtil.initSystemBar(this, (RelativeLayout) findViewById(R.id.web_title_layout));
        ((TextView) findViewById(2131362902)).setText(R.string.setting_help);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.setting.HelpActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HelpActivity.this.finish();
            }
        });
        ISWebView iSWebView = (ISWebView) findViewById(R.id.is_webview);
        this.mWebview = iSWebView;
        iSWebView.loadUrl("http://ispt.com.cn/APP/help.html");
    }

    protected void onPause() {
        this.mWebview.onPause();
        this.mWebview.pauseTimers();
        super.onPause();
    }

    protected void onResume() {
        this.mWebview.onResume();
        this.mWebview.resumeTimers();
        super.onResume();
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, HelpActivity.class));
    }
}