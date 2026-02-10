package com.company.NetSDK;

import java.io.Serializable;

public class SDK_OUT_ORGANIZATION_ADD_NODES implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxResultCount;
    public int nRetResultCount;
    public SDK_ORGANIZATION_ADD_NODE_RESULT[] pstuResults;

    public SDK_OUT_ORGANIZATION_ADD_NODES(int i) {
        this.nMaxResultCount = i;
        this.pstuResults = new SDK_ORGANIZATION_ADD_NODE_RESULT[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuResults[i2] = new SDK_ORGANIZATION_ADD_NODE_RESULT();
        }
    }
}