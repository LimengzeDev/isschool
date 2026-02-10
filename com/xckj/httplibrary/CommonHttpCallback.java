package com.xckj.httplibrary;

import com.google.gson.Gson;
import java.io.File;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public abstract class CommonHttpCallback<T> implements IDataCallBack {
    public abstract void onCancelled();

    public abstract void onFail(int i, String str);

    public abstract void onFail(String str, String str2);

    public abstract void onFinish();

    public abstract void onProgress(double d);

    public abstract void onSuccess(T t);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.httplibrary.IDataCallBack
    public void onRequestSuccess(Object obj) {
        try {
            Type type = getType(this);
            if (((Class) type).getName().equals(String.class.getName())) {
                onSuccess(obj);
            } else if (((Class) type).getName().equals(File.class.getName())) {
                onSuccess(obj);
            } else {
                onSuccess(new Gson().fromJson(String.valueOf(obj), type));
            }
        } catch (Exception e) {
            e.printStackTrace();
            onFail(R.string.network_error, ErrorCodeUtil.ERROR_DECIPHER_DATA_ERROR);
        }
    }

    @Override // com.xckj.httplibrary.IDataCallBack
    public void onFailure(String str, String str2) {
        onFail(str, str2);
    }

    @Override // com.xckj.httplibrary.IDataCallBack
    public void onFailure(int i, String str) {
        onFail(i, str);
    }

    @Override // com.xckj.httplibrary.IDataCallBack
    public void onRequestProgress(double d) {
        onProgress(d);
    }

    @Override // com.xckj.httplibrary.IDataCallBack
    public void onRequestFinish() {
        onFinish();
    }

    @Override // com.xckj.httplibrary.IDataCallBack
    public void onRequestCancelled() {
        onCancelled();
    }

    private Type getType(Object obj) {
        return ((ParameterizedType) obj.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }
}