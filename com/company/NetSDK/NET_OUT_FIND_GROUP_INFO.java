package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_FIND_GROUP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxGroupNum;
    public int nRetGroupNum;
    public NET_FACERECONGNITION_GROUP_INFO[] pGroupInfos;

    public NET_OUT_FIND_GROUP_INFO(int i) {
        this.nMaxGroupNum = i;
        this.pGroupInfos = new NET_FACERECONGNITION_GROUP_INFO[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pGroupInfos[i2] = new NET_FACERECONGNITION_GROUP_INFO();
        }
    }
}