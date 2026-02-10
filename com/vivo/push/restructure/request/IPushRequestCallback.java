package com.vivo.push.restructure.request;

public interface IPushRequestCallback<T> {
    void onError(int i);

    void onSuccess(T t);
}