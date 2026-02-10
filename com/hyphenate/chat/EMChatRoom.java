package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAChatRoom;
import java.util.List;
import java.util.Map;

public class EMChatRoom extends EMBase<EMAChatRoom> {

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum EMChatRoomPermissionType {
        member(0),
        admin(1),
        owner(2),
        none(-1);
        
        private int permissionType;

        EMChatRoomPermissionType(int i) {
            this.permissionType = i;
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    enum EMChatRoomStyle {
        EMChatRoomStylePrivateOnlyOwnerInvite,
        EMChatRoomStylePrivateMemberCanInvite,
        EMChatRoomStylePublicJoinNeedApproval,
        EMChatRoomStylePublicOpenJoin
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.EMAChatRoom] */
    public EMChatRoom() {
        this.emaObject = new EMAChatRoom();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.EMAChatRoom] */
    public EMChatRoom(EMAChatRoom eMAChatRoom) {
        this.emaObject = new EMAChatRoom(eMAChatRoom);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.EMAChatRoom] */
    public EMChatRoom(String str) {
        this.emaObject = new EMAChatRoom(str);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.hyphenate.chat.adapter.EMAChatRoom] */
    public EMChatRoom(String str, String str2) {
        this.emaObject = new EMAChatRoom(str);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public List<String> getAdminList() {
        return ((EMAChatRoom) this.emaObject).getAdministratorList();
    }

    public String getAnnouncement() {
        return ((EMAChatRoom) this.emaObject).getAnnouncement();
    }

    @Deprecated
    public List<String> getBlackList() {
        return getBlacklist();
    }

    public List<String> getBlacklist() {
        return ((EMAChatRoom) this.emaObject).getBlockList();
    }

    public EMChatRoomPermissionType getChatRoomPermissionType() {
        int permissionType = ((EMAChatRoom) this.emaObject).permissionType();
        return permissionType == EMChatRoomPermissionType.member.permissionType ? EMChatRoomPermissionType.member : permissionType == EMChatRoomPermissionType.admin.permissionType ? EMChatRoomPermissionType.admin : permissionType == EMChatRoomPermissionType.owner.permissionType ? EMChatRoomPermissionType.owner : EMChatRoomPermissionType.none;
    }

    public String getDescription() {
        return ((EMAChatRoom) this.emaObject).getDescription();
    }

    public String getId() {
        return ((EMAChatRoom) this.emaObject).getId();
    }

    public int getMaxUsers() {
        return ((EMAChatRoom) this.emaObject).getMaxUserCount();
    }

    public int getMemberCount() {
        return ((EMAChatRoom) this.emaObject).getAffiliationsCount();
    }

    public List<String> getMemberList() {
        return ((EMAChatRoom) this.emaObject).getMemberList();
    }

    public Map<String, Long> getMuteList() {
        return ((EMAChatRoom) this.emaObject).getMuteList();
    }

    public String getName() {
        return ((EMAChatRoom) this.emaObject).getName();
    }

    public String getOwner() {
        return ((EMAChatRoom) this.emaObject).getOwner();
    }

    @Deprecated
    public List<String> getWhiteList() {
        return getWhitelist();
    }

    public List<String> getWhitelist() {
        return ((EMAChatRoom) this.emaObject).getWhiteList();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isAllMemberMuted() {
        return ((EMAChatRoom) this.emaObject).isAllMemberMuted();
    }
}