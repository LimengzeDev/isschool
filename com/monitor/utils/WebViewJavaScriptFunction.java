package com.monitor.utils;

import android.webkit.JavascriptInterface;

public interface WebViewJavaScriptFunction {
    @JavascriptInterface
    void onJsFunctionCalled(String str);
}