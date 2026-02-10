package com.hyphenate.chat.adapter;

public interface EMAThreadManagerListenerInterface {
    void onLeaveThread(EMAThreadInfo eMAThreadInfo, int i);

    void onMemberExited(EMAThreadInfo eMAThreadInfo);

    void onMemberJoined(EMAThreadInfo eMAThreadInfo);

    void onThreadNameUpdated(EMAThreadInfo eMAThreadInfo);

    void onThreadNotifyChange(EMAThreadInfo eMAThreadInfo);
}