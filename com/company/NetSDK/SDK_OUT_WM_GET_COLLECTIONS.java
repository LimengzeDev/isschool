package com.company.NetSDK;

import java.io.Serializable;

public class SDK_OUT_WM_GET_COLLECTIONS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCollectionsCount;
    public int nMaxCollectionsCount;
    public SDK_MONITORWALL_COLLECTION[] pCollections;

    public SDK_OUT_WM_GET_COLLECTIONS(int i) {
        this.nMaxCollectionsCount = i;
        this.pCollections = new SDK_MONITORWALL_COLLECTION[i];
        for (int i2 = 0; i2 < this.nMaxCollectionsCount; i2++) {
            this.pCollections[i2] = new SDK_MONITORWALL_COLLECTION();
        }
    }
}