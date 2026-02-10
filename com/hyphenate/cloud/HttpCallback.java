package com.hyphenate.cloud;

public interface HttpCallback {
    void onError(int i, String str);

    void onProgress(long j, long j2);

    void onSuccess(String str);
}