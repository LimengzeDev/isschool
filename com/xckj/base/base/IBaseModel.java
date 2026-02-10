package com.xckj.base.base;

import java.util.ArrayList;
import java.util.Map;

public interface IBaseModel {
    public static final int STATUS_FAIL = -1;
    public static final int STATUS_NORMAL = 0;
    public static final int STATUS_SUCCESS = 2;
    public static final int STATUS_SUCCESS_MANY_PERSON = 3;
    public static final int STATUS_VERIFY_ING = 1;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IBaseCallBack {
        void onFail();

        void onProgress();

        void onSuccess();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IBaseCallBackToastMsg {
        void onFail(int i);

        void onFail(String str);

        void onSuccess();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IBaseCallBackWithListResult<T> {
        void onFail();

        void onSuccess(ArrayList<T> arrayList);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IBaseCallBackWithListResultAndToastMsg<T> {
        void onFail(int i);

        void onFail(String str);

        void onSuccess(ArrayList<T> arrayList);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IBaseCallBackWithMapResult {
        void onFail();

        void onSuccess(Map<String, Object> map);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IBaseCallBackWithMapResultAndToastMsg {
        void onFail(int i);

        void onFail(String str);

        void onSuccess(Map<String, Object> map);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IBaseCallBackWithStringResult {
        void onFail();

        void onSuccess(String str);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IBaseCallBackWithStringResultAndToastMsg {
        void onFail(int i);

        void onFail(String str);

        void onSuccess(String str);
    }
}