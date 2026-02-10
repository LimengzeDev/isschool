package com.example.is.utils.net.http;

public interface DownloadCallBack<T> {
    void onFail();

    void onProgress(double d);

    void onSuccess(T t);
}