package com.company.NetSDK;

import java.io.Serializable;

public class CFG_RECORDTOSTORAGEPOINT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nStoragePointNum;
    public CFG_STORAGEPOINT_INFO[] stStoragePoints = new CFG_STORAGEPOINT_INFO[32];

    public CFG_RECORDTOSTORAGEPOINT_INFO() {
        for (int i = 0; i < 32; i++) {
            this.stStoragePoints[i] = new CFG_STORAGEPOINT_INFO();
        }
    }
}