package com.hihonor.push.sdk;

public interface HonorPushCallback<T> {
    void onFailure(int i, String str);

    void onSuccess(T t);
}