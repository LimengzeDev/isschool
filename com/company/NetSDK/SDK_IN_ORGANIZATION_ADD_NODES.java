package com.company.NetSDK;

import java.io.Serializable;

public class SDK_IN_ORGANIZATION_ADD_NODES implements Serializable {
    private static final long serialVersionUID = 1;
    public int nNodeCount;
    public SDK_ORGANIZATION_ADD_NODE_PARAM[] pstuNodes;
    public String pszPath;

    public SDK_IN_ORGANIZATION_ADD_NODES(int i) {
        this.nNodeCount = i;
        this.pstuNodes = new SDK_ORGANIZATION_ADD_NODE_PARAM[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuNodes[i2] = new SDK_ORGANIZATION_ADD_NODE_PARAM();
        }
    }
}