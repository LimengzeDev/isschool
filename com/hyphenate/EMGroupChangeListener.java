package com.hyphenate;

import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMucSharedFile;
import java.util.List;

public interface EMGroupChangeListener {

    /* compiled from: D8$$SyntheticClass */
    /* renamed from: com.hyphenate.EMGroupChangeListener$-CC  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onSpecificationChanged(EMGroupChangeListener _this, EMGroup eMGroup) {
        }

        public static void $default$onStateChanged(EMGroupChangeListener _this, EMGroup eMGroup, boolean z) {
        }
    }

    void onAdminAdded(String str, String str2);

    void onAdminRemoved(String str, String str2);

    void onAllMemberMuteStateChanged(String str, boolean z);

    void onAnnouncementChanged(String str, String str2);

    void onAutoAcceptInvitationFromGroup(String str, String str2, String str3);

    void onGroupDestroyed(String str, String str2);

    void onInvitationAccepted(String str, String str2, String str3);

    void onInvitationDeclined(String str, String str2, String str3);

    void onInvitationReceived(String str, String str2, String str3, String str4);

    void onMemberExited(String str, String str2);

    void onMemberJoined(String str, String str2);

    void onMuteListAdded(String str, List<String> list, long j);

    void onMuteListRemoved(String str, List<String> list);

    void onOwnerChanged(String str, String str2, String str3);

    void onRequestToJoinAccepted(String str, String str2, String str3);

    void onRequestToJoinDeclined(String str, String str2, String str3, String str4);

    void onRequestToJoinReceived(String str, String str2, String str3, String str4);

    void onSharedFileAdded(String str, EMMucSharedFile eMMucSharedFile);

    void onSharedFileDeleted(String str, String str2);

    void onSpecificationChanged(EMGroup eMGroup);

    void onStateChanged(EMGroup eMGroup, boolean z);

    void onUserRemoved(String str, String str2);

    void onWhiteListAdded(String str, List<String> list);

    void onWhiteListRemoved(String str, List<String> list);
}