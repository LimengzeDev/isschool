package com.hyphenate.chat.adapter;

import java.util.List;

public interface EMAConnectionListenerInterface {
    void onConnected();

    void onDisconnected(int i);

    void onReceiveToken(String str, long j);

    void onTokenNotification(int i);

    boolean verifyServerCert(List<String> list, String str);
}