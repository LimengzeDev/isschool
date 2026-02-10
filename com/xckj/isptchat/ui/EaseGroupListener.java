package com.xckj.isptchat.ui;

import com.hyphenate.EMGroupChangeListener;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMucSharedFile;
import java.util.List;

public abstract class EaseGroupListener implements EMGroupChangeListener {
    public void onAdminAdded(String str, String str2) {
    }

    public void onAdminRemoved(String str, String str2) {
    }

    public void onAllMemberMuteStateChanged(String str, boolean z) {
    }

    public void onAnnouncementChanged(String str, String str2) {
    }

    public void onAutoAcceptInvitationFromGroup(String str, String str2, String str3) {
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

    public void onSharedFileAdded(String str, EMMucSharedFile eMMucSharedFile) {
    }

    public void onSharedFileDeleted(String str, String str2) {
    }

    public /* synthetic */ void onSpecificationChanged(EMGroup eMGroup) {
        EMGroupChangeListener.-CC.$default$onSpecificationChanged(this, eMGroup);
    }

    public /* synthetic */ void onStateChanged(EMGroup eMGroup, boolean z) {
        EMGroupChangeListener.-CC.$default$onStateChanged(this, eMGroup, z);
    }

    public void onWhiteListAdded(String str, List<String> list) {
    }

    public void onWhiteListRemoved(String str, List<String> list) {
    }
}