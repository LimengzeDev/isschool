package com.hyphenate.chat.adapter;

import java.util.List;

public interface EMAPresenceManagerListenerInterface {
    void onPresenceUpdated(List<EMAPresence> list);
}