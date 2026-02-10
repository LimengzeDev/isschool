package com.hyphenate.chat.adapter.message;

import java.util.List;
import java.util.Map;

public class EMATextMessageBody extends EMAMessageBody {
    private EMATextMessageBody() {
        nativeInit("");
    }

    public EMATextMessageBody(EMATextMessageBody eMATextMessageBody) {
        nativeInit(eMATextMessageBody);
    }

    public EMATextMessageBody(String str) {
        nativeInit(str);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public List<String> getTargetLanguages() {
        return nativeGetTargetLanguages();
    }

    public Map<String, String> getTranslations() {
        return nativeGetTranslations();
    }

    native void nativeFinalize();

    native List<String> nativeGetTargetLanguages();

    native Map<String, String> nativeGetTranslations();

    native void nativeInit(EMATextMessageBody eMATextMessageBody);

    native void nativeInit(String str);

    native void nativeSetTargetLanguages(List<String> list);

    native void nativeSetText(String str);

    native String nativeText();

    public void setTargetLanguages(List<String> list) {
        nativeSetTargetLanguages(list);
    }

    public void setText(String str) {
        nativeSetText(str);
    }

    public String text() {
        return nativeText();
    }
}