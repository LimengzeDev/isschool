package com.hyphenate.chat.adapter;

import java.util.List;

public class EMAMultiDeviceListener extends EMABase implements EMAMultiDeviceListenerInterface {
    public EMAMultiDeviceListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    native void nativeFinalize();

    native void nativeInit();

    public void onContactEvent(int i, String str, String str2) {
    }

    public void onGroupEvent(int i, String str, List<String> list) {
    }

    public void onThreadEvent(int i, String str, List<String> list) {
    }
}