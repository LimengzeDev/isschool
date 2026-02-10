package com.company.NetSDK;

import java.io.Serializable;

public class CFG_TRAFFICSNAPSHOT_NEW_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCount;
    public CFG_TRAFFICSNAPSHOT_INFO[] stInfo = new CFG_TRAFFICSNAPSHOT_INFO[8];

    public CFG_TRAFFICSNAPSHOT_NEW_INFO() {
        for (int i = 0; i < 8; i++) {
            this.stInfo[i] = new CFG_TRAFFICSNAPSHOT_INFO();
        }
    }
}