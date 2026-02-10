package com.hyphenate;

import com.hyphenate.chat.EMChatThreadEvent;

public interface EMChatThreadChangeListener {
    void onChatThreadCreated(EMChatThreadEvent eMChatThreadEvent);

    void onChatThreadDestroyed(EMChatThreadEvent eMChatThreadEvent);

    void onChatThreadUpdated(EMChatThreadEvent eMChatThreadEvent);

    void onChatThreadUserRemoved(EMChatThreadEvent eMChatThreadEvent);
}