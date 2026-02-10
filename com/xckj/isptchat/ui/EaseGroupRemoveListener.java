package com.xckj.isptchat.ui;

import com.hyphenate.EMGroupChangeListener;
import com.hyphenate.chat.EMGroup;
import java.util.List;

public abstract class EaseGroupRemoveListener implements EMGroupChangeListener {
    public void onAdminAdded(String str, String str2) {
    }

    public void onAdminRemoved(String str, String str2) {
    }

    public void onAutoAcceptInvitationFromGroup(String str, String str2, String str3) {
    }

    public void onGroupDestroyed(String str, String str2) {
    }

    public void onInvitationAccepted(String str, String str2, String str3) {
    }

    public void onInvitationDeclined(String str, String str2, String str3) {
    }

    public void onInvitationReceived(String str, String str2, String str3, String str4) {
    }

    public void onMemberExited(String str, String str2) {
    }

    public void onMemberJoined(String str, String str2) {
    }

    public void onMuteListAdded(String str, List<String> list, long j) {
    }

    public void onMuteListRemoved(String str, List<String> list) {
    }

    public void onOwnerChanged(String str, String str2, String str3) {
    }

    public void onRequestToJoinAccepted(String str, String str2, String str3) {
    }

    public void onRequestToJoinDeclined(String str, String str2, String str3, String str4) {
    }

    public void onRequestToJoinReceived(String str, String str2, String str3, String str4) {
    }

    public /* synthetic */ void onSpecificationChanged(EMGroup eMGroup) {
        EMGroupChangeListener.-CC.$default$onSpecificationChanged(this, eMGroup);
    }

    public /* synthetic */ void onStateChanged(EMGroup eMGroup, boolean z) {
        EMGroupChangeListener.-CC.$default$onStateChanged(this, eMGroup, z);
    }

    public void onUserRemoved(String str, String str2) {
    }
}