package com.hyphenate.chat.adapter;

public class EMATranslateResult extends EMABase {
    public EMATranslateResult(String str) {
        nativeInit(str);
    }

    public String conversationId() {
        return nativeConversationId();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String msgId() {
        return nativeMsgId();
    }

    native String nativeConversationId();

    native void nativeFinalize();

    native void nativeInit(String str);

    native String nativeMsgId();

    native void nativeSetConversationId(String str);

    native void nativeSetShowTranslation(boolean z);

    native void nativeSetTranslateTime(int i);

    native void nativeSetTranslations(String str);

    native boolean nativeShowTranslation();

    native int nativeTranslateTime();

    native String nativeTranslations();

    public void setConversationId(String str) {
        nativeSetConversationId(str);
    }

    public void setShowTranslation(boolean z) {
        nativeSetShowTranslation(z);
    }

    public void setTranslateTime(int i) {
        nativeSetTranslateTime(i);
    }

    public void setTranslations(String str) {
        nativeSetTranslations(str);
    }

    public boolean showTranslation() {
        return nativeShowTranslation();
    }

    public int translateTime() {
        return nativeTranslateTime();
    }

    public String translations() {
        return nativeTranslations();
    }
}