package com.hyphenate.chat.adapter.message;

import java.util.Map;

public class EMACustomMessageBody extends EMAMessageBody {
    private EMACustomMessageBody() {
        nativeInit("");
    }

    public EMACustomMessageBody(EMACustomMessageBody eMACustomMessageBody) {
        nativeInit(eMACustomMessageBody);
    }

    public EMACustomMessageBody(String str) {
        nativeInit(str);
    }

    public String event() {
        return nativeEvent();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    native String nativeEvent();

    native void nativeFinalize();

    native void nativeInit(EMACustomMessageBody eMACustomMessageBody);

    native void nativeInit(String str);

    native Map<String, String> nativeParams();

    native void nativeSetEvent(String str);

    native void nativeSetParams(Map<String, String> map);

    public Map<String, String> params() {
        return nativeParams();
    }

    public void setEvent(String str) {
        nativeSetEvent(str);
    }

    public void setParams(Map<String, String> map) {
        nativeSetParams(map);
    }
}