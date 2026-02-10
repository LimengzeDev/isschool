package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAGroup;
import com.hyphenate.chat.adapter.EMAGroupSetting;
import com.hyphenate.chat.adapter.EMAMucShareFile;
import java.util.ArrayList;
import java.util.List;

public class EMGroup extends EMBase<EMAGroup> {
    private List<EMMucSharedFile> shareFileList;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum EMGroupPermissionType {
        member(0),
        admin(1),
        owner(2),
        none(-1);
        
        private int permissionType;

        EMGroupPermissionType(int i) {
            this.permissionType = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMGroup(EMAGroup eMAGroup) {
        this.emaObject = eMAGroup;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public List<String> getAdminList() {
        return ((EMAGroup) this.emaObject).getAdminList();
    }

    public String getAnnouncement() {
        return ((EMAGroup) this.emaObject).getAnnouncement();
    }

    public List<String> getBlackList() {
        return ((EMAGroup) this.emaObject).getGroupBans();
    }

    public String getDescription() {
        return ((EMAGroup) this.emaObject).getDescription();
    }

    public String getExtension() {
        EMAGroupSetting groupSetting = ((EMAGroup) this.emaObject).groupSetting();
        return groupSetting == null ? "" : groupSetting.extension();
    }

    public String getGroupId() {
        return ((EMAGroup) this.emaObject).groupId();
    }

    public String getGroupName() {
        return ((EMAGroup) this.emaObject).groupSubject();
    }

    public EMGroupPermissionType getGroupPermissionType() {
        int permissionType = ((EMAGroup) this.emaObject).permissionType();
        return permissionType == EMGroupPermissionType.member.permissionType ? EMGroupPermissionType.member : permissionType == EMGroupPermissionType.admin.permissionType ? EMGroupPermissionType.admin : permissionType == EMGroupPermissionType.owner.permissionType ? EMGroupPermissionType.owner : EMGroupPermissionType.none;
    }

    public int getMaxUserCount() {
        EMAGroupSetting groupSetting = ((EMAGroup) this.emaObject).groupSetting();
        if (groupSetting == null) {
            return 0;
        }
        return groupSetting.maxUserCount();
    }

    public int getMemberCount() {
        return ((EMAGroup) this.emaObject).getMemberCount();
    }

    public List<String> getMembers() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(((EMAGroup) this.emaObject).getMembers());
        return arrayList;
    }

    public List<String> getMuteList() {
        return ((EMAGroup) this.emaObject).getGroupMuteList();
    }

    public String getOwner() {
        return ((EMAGroup) this.emaObject).getOwner();
    }

    public List<EMMucSharedFile> getShareFileList() {
        List<EMMucSharedFile> list = this.shareFileList;
        if (list == null) {
            this.shareFileList = new ArrayList();
        } else {
            list.clear();
        }
        for (EMAMucShareFile eMAMucShareFile : ((EMAGroup) this.emaObject).getShareFiles()) {
            this.shareFileList.add(new EMMucSharedFile(eMAMucShareFile));
        }
        return this.shareFileList;
    }

    public List<String> getWhiteList() {
        return ((EMAGroup) this.emaObject).getWhiteList();
    }

    public String groupSubject() {
        return ((EMAGroup) this.emaObject).groupSubject();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isAllMemberMuted() {
        return ((EMAGroup) this.emaObject).isAllMemberMuted();
    }

    public boolean isDisabled() {
        return ((EMAGroup) this.emaObject).isDisabled();
    }

    public boolean isMemberAllowToInvite() {
        EMAGroupSetting groupSetting = ((EMAGroup) this.emaObject).groupSetting();
        return groupSetting == null || groupSetting.style() == 1;
    }

    public boolean isMemberOnly() {
        EMAGroupSetting groupSetting = ((EMAGroup) this.emaObject).groupSetting();
        return groupSetting == null || groupSetting.style() == 0 || groupSetting.style() == 1 || groupSetting.style() == 2;
    }

    public boolean isMsgBlocked() {
        return ((EMAGroup) this.emaObject).isMsgBlocked();
    }

    public boolean isPublic() {
        EMAGroupSetting groupSetting = ((EMAGroup) this.emaObject).groupSetting();
        if (groupSetting == null) {
            return true;
        }
        int style = groupSetting.style();
        return (style == 0 || style == 1) ? false : true;
    }

    public String toString() {
        String groupName = getGroupName();
        return groupName != null ? groupName : getGroupId();
    }
}