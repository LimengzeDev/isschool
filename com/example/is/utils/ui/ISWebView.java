package com.example.is.utils.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.example.is.R;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;

public class ISWebView extends WebView {
    private String cookieStr;

    public ISWebView(Context context) {
        super(context);
        initWebView(context, null);
    }

    public ISWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initWebView(context, attributeSet);
    }

    public ISWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initWebView(context, attributeSet);
    }

    public ISWebView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        initWebView(context, attributeSet);
    }

    private void initWebView(final Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes;
        int resourceId;
        WebSettings settings = getSettings();
        settings.setSavePassword(false);
        settings.setTextZoom(100);
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAppCacheEnabled(false);
        settings.setCacheMode(2);
        settings.setGeolocationEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(false);
        settings.setMixedContentMode(0);
        setVerticalScrollBarEnabled(false);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        if ((context instanceof Activity) && (obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ISWebView)) != null && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
            addJavascriptInterface(new WebviewInterfaceUtil((Activity) context, this, resourceId), "isphone");
        }
        setDownloadListener(new DownloadListener() { // from class: com.example.is.utils.ui.ISWebView.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                if (!IsStringUtil.isEmpty(str)) {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return;
                }
                ToastUtil.showToast(context, (int) R.string.download_file_with_error);
            }
        });
    }

    public String getCookieStr() {
        return this.cookieStr;
    }

    public void setCookieStr(String str) {
        this.cookieStr = str;
    }
}