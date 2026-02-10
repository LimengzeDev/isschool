package com.company.NetSDK;

import java.io.Serializable;

public class SDK_IN_ORGANIZATION_DELETE_NODES implements Serializable {
    private static final long serialVersionUID = 1;
    public int nPathCount;
    public SDK_ORGANIZATION_NODE_PATH[] pstuPath;

    public SDK_IN_ORGANIZATION_DELETE_NODES(int i) {
        this.nPathCount = i;
        this.pstuPath = new SDK_ORGANIZATION_NODE_PATH[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuPath[i2] = new SDK_ORGANIZATION_NODE_PATH();
        }
    }
}