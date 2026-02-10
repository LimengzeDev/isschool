package com.xckj.httplibrary;

interface IDataCallBack {
    void onFailure(int i, String str);

    void onFailure(String str, String str2);

    void onRequestCancelled();

    void onRequestFinish();

    void onRequestProgress(double d);

    void onRequestSuccess(Object obj);
}