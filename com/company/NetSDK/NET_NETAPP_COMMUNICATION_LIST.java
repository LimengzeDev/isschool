package com.company.NetSDK;

import java.io.Serializable;

public class NET_NETAPP_COMMUNICATION_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMembersNum;
    public byte[] szGroupName = new byte[16];
    public NET_MEMBERS_INFO[] arrMembers = new NET_MEMBERS_INFO[32];
    public NET_NOTIFY_INFO stuNotifyInfo = new NET_NOTIFY_INFO();

    public NET_NETAPP_COMMUNICATION_LIST() {
        for (int i = 0; i < 32; i++) {
            this.arrMembers[i] = new NET_MEMBERS_INFO();
        }
    }
}