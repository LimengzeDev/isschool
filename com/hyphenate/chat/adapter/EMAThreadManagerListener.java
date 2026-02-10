package com.hyphenate.chat.adapter;

public abstract class EMAThreadManagerListener extends EMABase implements EMAThreadManagerListenerInterface {
    public EMAThreadManagerListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    native void nativeFinalize();

    native void nativeInit();

    public void onLeaveThread(EMAThreadInfo eMAThreadInfo, int i) {
    }

    public void onMemberExited(EMAThreadInfo eMAThreadInfo) {
    }

    public void onMemberJoined(EMAThreadInfo eMAThreadInfo) {
    }

    public void onThreadNameUpdated(EMAThreadInfo eMAThreadInfo) {
    }

    public void onThreadNotifyChange(EMAThreadInfo eMAThreadInfo) {
    }
}