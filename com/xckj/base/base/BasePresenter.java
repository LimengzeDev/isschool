package com.xckj.base.base;

import java.lang.ref.WeakReference;

public class BasePresenter<V> {
    private WeakReference<V> weakReference;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void attachView(V v) {
        this.weakReference = new WeakReference<>(v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void detachView() {
        WeakReference<V> weakReference = this.weakReference;
        if (weakReference != null) {
            weakReference.clear();
            this.weakReference = null;
        }
    }

    protected V getView() {
        WeakReference<V> weakReference = this.weakReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    protected boolean isViewAttached() {
        WeakReference<V> weakReference = this.weakReference;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }
}