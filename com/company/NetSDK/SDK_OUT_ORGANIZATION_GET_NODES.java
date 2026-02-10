package com.company.NetSDK;

import java.io.Serializable;

public class SDK_OUT_ORGANIZATION_GET_NODES implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxNodeCount;
    public int nRetNodeCount;
    public SDK_ORGANIZATION_NODE[] pstuNodes;

    public SDK_OUT_ORGANIZATION_GET_NODES(int i) {
        this.nMaxNodeCount = i;
        this.pstuNodes = new SDK_ORGANIZATION_NODE[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuNodes[i2] = new SDK_ORGANIZATION_NODE();
        }
    }
}