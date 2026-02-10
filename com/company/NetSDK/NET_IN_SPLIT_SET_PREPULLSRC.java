package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SPLIT_SET_PREPULLSRC implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public int nSrcCount;
    public int nWindow;
    public SDK_SPLIT_SOURCE[] pSources;

    public NET_IN_SPLIT_SET_PREPULLSRC(int i) {
        this.nSrcCount = i;
        this.pSources = new SDK_SPLIT_SOURCE[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pSources[i2] = new SDK_SPLIT_SOURCE();
        }
    }
}