package com.hyphenate.cloud;

public interface CloudOperationCallback {
    void onError(String str);

    void onProgress(int i);

    void onSuccess(String str);
}