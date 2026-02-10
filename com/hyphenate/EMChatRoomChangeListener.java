package com.hyphenate;

import com.hyphenate.chat.EMChatRoom;
import java.util.List;
import java.util.Map;

public interface EMChatRoomChangeListener {

    /* compiled from: D8$$SyntheticClass */
    /* renamed from: com.hyphenate.EMChatRoomChangeListener$-CC  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onAttributesRemoved(EMChatRoomChangeListener _this, String str, List list, String str2) {
        }

        public static void $default$onAttributesUpdate(EMChatRoomChangeListener _this, String str, Map map, String str2) {
        }

        public static void $default$onSpecificationChanged(EMChatRoomChangeListener _this, EMChatRoom eMChatRoom) {
        }
    }

    void onAdminAdded(String str, String str2);

    void onAdminRemoved(String str, String str2);

    void onAllMemberMuteStateChanged(String str, boolean z);

    void onAnnouncementChanged(String str, String str2);

    void onAttributesRemoved(String str, List<String> list, String str2);

    void onAttributesUpdate(String str, Map<String, String> map, String str2);

    void onChatRoomDestroyed(String str, String str2);

    void onMemberExited(String str, String str2, String str3);

    void onMemberJoined(String str, String str2);

    void onMuteListAdded(String str, List<String> list, long j);

    void onMuteListRemoved(String str, List<String> list);

    void onOwnerChanged(String str, String str2, String str3);

    void onRemovedFromChatRoom(int i, String str, String str2, String str3);

    void onSpecificationChanged(EMChatRoom eMChatRoom);

    void onWhiteListAdded(String str, List<String> list);

    void onWhiteListRemoved(String str, List<String> list);
}