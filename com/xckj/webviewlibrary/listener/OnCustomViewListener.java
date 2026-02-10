package com.xckj.webviewlibrary.listener;

import android.view.View;
import android.webkit.WebChromeClient;

public interface OnCustomViewListener {
    void onHideCustomView();

    void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback);
}