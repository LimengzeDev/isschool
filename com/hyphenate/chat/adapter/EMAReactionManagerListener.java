package com.hyphenate.chat.adapter;

import java.util.List;

public abstract class EMAReactionManagerListener extends EMABase implements EMAReactionManagerListenerInterface {
    public EMAReactionManagerListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    native void nativeFinalize();

    native void nativeInit();

    public void onMessageReactionDidChange(List<EMAMessageReactionChange> list) {
    }
}