package com.example.is.utils.tool;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.example.is.bean.utils.DebugUrlBean;
import com.example.is.utils.ui.ISWebView;
import java.util.Date;

public class ISWebViewClient extends WebViewClient {
    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        if (i != -1) {
            webView.loadUrl("file:///android_asset/error.html?url_new=" + str2);
        }
        Log.e("cjqlog", "onReceivedError errorCode: " + i + "--------description:" + str + "--------failingUrl:" + str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.proceed();
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setHead(null);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(1);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (webView instanceof ISWebView) {
            ((ISWebView) webView).setCookieStr(CookieManager.getInstance().getCookie(str));
        }
        if (str.contains("autoPlay=1")) {
            webView.loadUrl("javascript:(function() {window.setTimeout(function(){var videos = document.getElementsByTagName('video');for(var i=0;i<videos.length;i++){videos[i].play();}},500)})()");
        }
    }
}