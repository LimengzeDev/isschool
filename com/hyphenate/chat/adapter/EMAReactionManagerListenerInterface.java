package com.hyphenate.chat.adapter;

import java.util.List;

public interface EMAReactionManagerListenerInterface {
    void onMessageReactionDidChange(List<EMAMessageReactionChange> list);
}