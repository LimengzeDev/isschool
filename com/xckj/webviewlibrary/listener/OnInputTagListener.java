package com.xckj.webviewlibrary.listener;

import android.net.Uri;
import android.webkit.ValueCallback;

public interface OnInputTagListener {
    void gotoCamera(ValueCallback<Uri[]> valueCallback);

    void gotoChooseFile(ValueCallback<Uri[]> valueCallback);

    void gotoChooseImage(ValueCallback<Uri[]> valueCallback);
}