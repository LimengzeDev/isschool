package com.hyphenate;

import com.hyphenate.chat.EMPresence;
import java.util.List;

public interface EMPresenceListener {
    void onPresenceUpdated(List<EMPresence> list);
}