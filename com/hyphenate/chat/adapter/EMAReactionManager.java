package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMCursorResult;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EMAReactionManager extends EMABase {
    private final Set<EMAReactionManagerListener> mListeners = new HashSet();

    public void addListener(EMAReactionManagerListener eMAReactionManagerListener) {
        this.mListeners.add(eMAReactionManagerListener);
        nativeAddListener(eMAReactionManagerListener);
    }

    public void addReaction(String str, String str2, EMAError eMAError) {
        nativeAddReaction(str, str2, eMAError);
    }

    public void clearListeners() {
        this.mListeners.clear();
        nativeClearListeners();
    }

    public EMCursorResult<EMAMessageReaction> getReactionDetail(String str, String str2, String str3, int i, EMAError eMAError) {
        return nativeGetReactionDetail(str, str2, str3, i, eMAError);
    }

    public Map<String, List<EMAMessageReaction>> getReactionList(List<String> list, String str, String str2, EMAError eMAError) {
        return nativeGetReactionList(list, str, str2, eMAError);
    }

    native void nativeAddListener(EMAReactionManagerListener eMAReactionManagerListener);

    native void nativeAddReaction(String str, String str2, EMAError eMAError);

    native void nativeClearListeners();

    native EMCursorResult<EMAMessageReaction> nativeGetReactionDetail(String str, String str2, String str3, int i, EMAError eMAError);

    native Map<String, List<EMAMessageReaction>> nativeGetReactionList(List<String> list, String str, String str2, EMAError eMAError);

    native void nativeRemoveListener(EMAReactionManagerListener eMAReactionManagerListener);

    native void nativeRemoveReaction(String str, String str2, EMAError eMAError);

    public void removeListener(EMAReactionManagerListener eMAReactionManagerListener) {
        this.mListeners.remove(eMAReactionManagerListener);
        nativeRemoveListener(eMAReactionManagerListener);
    }

    public void removeReaction(String str, String str2, EMAError eMAError) {
        nativeRemoveReaction(str, str2, eMAError);
    }
}