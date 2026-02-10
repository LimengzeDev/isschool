package com.xckj.httplibrary.examples;

import com.xckj.httplibrary.Cancelable;
import org.xutils.common.Callback;

public class XutilsCancelable implements Cancelable {
    private Callback.Cancelable cancelable;

    public XutilsCancelable(Callback.Cancelable cancelable) {
        this.cancelable = cancelable;
    }

    @Override // com.xckj.httplibrary.Cancelable
    public void cancel() {
        this.cancelable.cancel();
    }

    @Override // com.xckj.httplibrary.Cancelable
    public boolean isCancelled() {
        return this.cancelable.isCancelled();
    }
}