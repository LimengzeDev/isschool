package com.hyphenate.chat.adapter;

import java.util.List;

public class EMAPresenceManager extends EMABase {
    public void addListener(EMAPresenceManagerListener eMAPresenceManagerListener) {
        nativeAddListener(eMAPresenceManagerListener);
    }

    public List<EMAPresence> fetchPresenceStatus(List<String> list, EMAError eMAError) {
        return nativeFetchPresenceStatus(list, eMAError);
    }

    public List<String> fetchSubscribedMembers(int i, int i2, EMAError eMAError) {
        return nativeFetchSubscribedMembers(i, i2, eMAError);
    }

    native void nativeAddListener(EMAPresenceManagerListener eMAPresenceManagerListener);

    native void nativeClearListener();

    native List<EMAPresence> nativeFetchPresenceStatus(List<String> list, EMAError eMAError);

    native List<String> nativeFetchSubscribedMembers(int i, int i2, EMAError eMAError);

    native void nativePublishPresence(int i, String str, EMAError eMAError);

    native void nativeRemoveListener(EMAPresenceManagerListener eMAPresenceManagerListener);

    native List<EMAPresence> nativeSubscribePresences(List<String> list, long j, EMAError eMAError);

    native void nativeUnsubscribePresences(List<String> list, EMAError eMAError);

    public void publishPresence(String str, EMAError eMAError) {
        nativePublishPresence(1, str, eMAError);
    }

    public List<EMAPresence> subscribePresences(List<String> list, long j, EMAError eMAError) {
        return nativeSubscribePresences(list, j, eMAError);
    }

    public void unsubscribePresences(List<String> list, EMAError eMAError) {
        nativeUnsubscribePresences(list, eMAError);
    }
}