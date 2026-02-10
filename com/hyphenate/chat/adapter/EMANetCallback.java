package com.hyphenate.chat.adapter;

public abstract class EMANetCallback extends EMABase {
    public EMANetCallback() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public abstract int getNetState();

    native void nativeFinalize();

    native void nativeInit();
}