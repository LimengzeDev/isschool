package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_SPLIT_SOURCE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emCtrlType;
    public int nChannel;
    public int nSourceCount;
    public int nWindow;
    public SDK_SPLIT_SOURCE[] pstuSources;
    public String pszCompositeID;

    public NET_IN_SET_SPLIT_SOURCE(int i) {
        this.nSourceCount = i;
        this.pstuSources = new SDK_SPLIT_SOURCE[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuSources[i2] = new SDK_SPLIT_SOURCE();
        }
    }
}