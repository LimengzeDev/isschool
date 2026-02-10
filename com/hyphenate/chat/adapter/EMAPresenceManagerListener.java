package com.hyphenate.chat.adapter;

import java.util.List;

public abstract class EMAPresenceManagerListener extends EMABase implements EMAPresenceManagerListenerInterface {
    public EMAPresenceManagerListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    native void nativeFinalize();

    native void nativeInit();

    public void onPresenceUpdated(List<EMAPresence> list) {
    }
}