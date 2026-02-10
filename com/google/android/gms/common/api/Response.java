package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;

public class Response<T extends Result> {
    private T zzfhq;

    public Response() {
    }

    protected Response(T t) {
        this.zzfhq = t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T getResult() {
        return this.zzfhq;
    }

    public void setResult(T t) {
        this.zzfhq = t;
    }
}