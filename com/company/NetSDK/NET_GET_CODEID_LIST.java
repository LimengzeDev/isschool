package com.company.NetSDK;

import java.io.Serializable;

public class NET_GET_CODEID_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nQueryNum;
    public int nRetCodeIDNum;
    public int nStartIndex;
    public NET_CODEID_INFO[] pstuCodeIDInfo;

    public NET_GET_CODEID_LIST(int i) {
        this.nQueryNum = i;
        this.pstuCodeIDInfo = new NET_CODEID_INFO[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuCodeIDInfo[i2] = new NET_CODEID_INFO();
        }
    }
}