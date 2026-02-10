package com.xckj.isptchat.ui;

import com.hyphenate.EMChatRoomChangeListener;
import com.hyphenate.chat.EMChatRoom;
import java.util.List;
import java.util.Map;

public abstract class EaseChatRoomListener implements EMChatRoomChangeListener {
    public void onAdminAdded(String str, String str2) {
    }

    public void onAdminRemoved(String str, String str2) {
    }

    public void onAllMemberMuteStateChanged(String str, boolean z) {
    }

    public void onAnnouncementChanged(String str, String str2) {
    }

    public /* synthetic */ void onAttributesRemoved(String str, List list, String str2) {
        EMChatRoomChangeListener.-CC.$default$onAttributesRemoved(this, str, list, str2);
    }

    public /* synthetic */ void onAttributesUpdate(String str, Map map, String str2) {
        EMChatRoomChangeListener.-CC.$default$onAttributesUpdate(this, str, map, str2);
    }

    public void onChatRoomDestroyed(String str, String str2) {
    }

    public void onMemberExited(String str, String str2, String str3) {
    }

    public void onMemberJoined(String str, String str2) {
    }

    public void onMuteListAdded(String str, List<String> list, long j) {
    }

    public void onMuteListRemoved(String str, List<String> list) {
    }

    public void onOwnerChanged(String str, String str2, String str3) {
    }

    public void onRemovedFromChatRoom(int i, String str, String str2, String str3) {
    }

    public /* synthetic */ void onSpecificationChanged(EMChatRoom eMChatRoom) {
        EMChatRoomChangeListener.-CC.$default$onSpecificationChanged(this, eMChatRoom);
    }

    public void onWhiteListAdded(String str, List<String> list) {
    }

    public void onWhiteListRemoved(String str, List<String> list) {
    }
}