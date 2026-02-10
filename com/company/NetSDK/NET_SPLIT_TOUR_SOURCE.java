package com.company.NetSDK;

import java.io.Serializable;

public class NET_SPLIT_TOUR_SOURCE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxSrcCount;
    public int nRetSrcCount;
    public SDK_SPLIT_SOURCE[] pstuSrcs;

    public NET_SPLIT_TOUR_SOURCE(int i) {
        this.nMaxSrcCount = i;
        this.pstuSrcs = new SDK_SPLIT_SOURCE[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuSrcs[i2] = new SDK_SPLIT_SOURCE();
        }
    }
}