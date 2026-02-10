package com.example.is.utils.net.http;

public interface ISHttpCallback {
    void onFailure(int i);

    void onFailure(String str);

    void onSuccess(String str);
}