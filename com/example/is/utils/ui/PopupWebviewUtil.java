package com.example.is.utils.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.ui.customView.CornersWebView;

public class PopupWebviewUtil {
    private static PopupWebviewUtil popupWebviewUtil = new PopupWebviewUtil();
    private Dialog popupWebviewDialog;

    private PopupWebviewUtil() {
    }

    public static PopupWebviewUtil getInstance() {
        return popupWebviewUtil;
    }

    public void showPop(final Activity activity, String str) {
        if (activity == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, 2131886361);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.popup_webview_util, (ViewGroup) null);
        final CornersWebView findViewById = inflate.findViewById(R.id.pop_webview);
        TextView textView = (TextView) inflate.findViewById(R.id.iv_close_btn);
        int height = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getHeight();
        int width = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getWidth();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) findViewById.getLayoutParams();
        layoutParams.height = (int) (height * 0.55d);
        layoutParams.width = (int) (width * 0.7d);
        findViewById.setLayoutParams(layoutParams);
        Dialog dialog = this.popupWebviewDialog;
        if (dialog != null && dialog.isShowing()) {
            this.popupWebviewDialog.dismiss();
        }
        AlertDialog show = builder.show();
        this.popupWebviewDialog = show;
        show.setContentView(inflate);
        WebSettings settings = findViewById.getSettings();
        settings.setSavePassword(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowContentAccess(false);
        settings.setGeolocationEnabled(false);
        settings.setDefaultTextEncodingName("utf-8");
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        findViewById.setHorizontalScrollBarEnabled(false);
        findViewById.setVerticalScrollBarEnabled(false);
        findViewById.addJavascriptInterface(new WebviewInterfaceUtil(activity, (WebView) findViewById, 0), "isphone");
        findViewById.setScrollBarStyle(0);
        findViewById.loadUrl(str);
        findViewById.requestFocusFromTouch();
        findViewById.setWebViewClient(new WebViewClient() { // from class: com.example.is.utils.ui.PopupWebviewUtil.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                try {
                    if (str2.startsWith("http:") || str2.startsWith("https:")) {
                        webView.loadUrl(str2);
                        return true;
                    }
                    return true;
                } catch (Exception unused) {
                    return super.shouldOverrideUrlLoading(webView, str2);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                webView.requestFocusFromTouch();
                super.onPageFinished(webView, str2);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                webView.loadUrl("file:///android_asset/error.html");
            }
        });
        findViewById.setDownloadListener(new DownloadListener() { // from class: com.example.is.utils.ui.PopupWebviewUtil.2
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                if (str2 == null || str2.equals("")) {
                    return;
                }
                AppInfoUtil.getBrowserApp(activity, str2);
            }
        });
        findViewById.setWebChromeClient(new ISWebChromeClient());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.PopupWebviewUtil.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PopupWebviewUtil.this.popupWebviewDialog == null || !PopupWebviewUtil.this.popupWebviewDialog.isShowing()) {
                    return;
                }
                PopupWebviewUtil.this.popupWebviewDialog.dismiss();
                findViewById.pauseTimers();
            }
        });
        this.popupWebviewDialog.setCanceledOnTouchOutside(false);
        if (this.popupWebviewDialog.isShowing()) {
            return;
        }
        findViewById.resumeTimers();
        this.popupWebviewDialog.show();
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        Dialog dialog = this.popupWebviewDialog;
        if (dialog != null) {
            dialog.setOnDismissListener(onDismissListener);
        }
    }

    public void hidePop() {
        Dialog dialog = this.popupWebviewDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.popupWebviewDialog.dismiss();
    }
}