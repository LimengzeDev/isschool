package com.hyphenate.chat.adapter;

public class EMASilentModeParam extends EMABase {
    public EMASilentModeParam() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    native void nativeFinalize();

    native void nativeInit();

    native void nativeSetEndTime(EMASilentModeTime eMASilentModeTime);

    native void nativeSetParamType(int i);

    native void nativeSetRemindType(int i);

    native void nativeSetSilentDuration(int i);

    native void nativeSetStartTime(EMASilentModeTime eMASilentModeTime);

    public void setEndTime(EMASilentModeTime eMASilentModeTime) {
        nativeSetEndTime(eMASilentModeTime);
    }

    public void setParamType(int i) {
        nativeSetParamType(i);
    }

    public void setRemindType(int i) {
        nativeSetRemindType(i);
    }

    public void setSilentDuration(int i) {
        nativeSetSilentDuration(i);
    }

    public void setStartTime(EMASilentModeTime eMASilentModeTime) {
        nativeSetStartTime(eMASilentModeTime);
    }
}