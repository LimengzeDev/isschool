package com.hyphenate.chat;

import com.hyphenate.chat.EMGroupManager;

public class EMGroupOptions {
    public String extField;
    public int maxUsers = 200;
    public EMGroupManager.EMGroupStyle style = EMGroupManager.EMGroupStyle.EMGroupStylePrivateOnlyOwnerInvite;
    public boolean inviteNeedConfirm = false;
}