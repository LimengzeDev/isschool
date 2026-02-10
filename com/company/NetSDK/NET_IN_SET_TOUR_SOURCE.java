package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_TOUR_SOURCE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public int nSrcCount;
    public int nWindow;
    public SDK_SPLIT_SOURCE[] pstuSrcs;

    public NET_IN_SET_TOUR_SOURCE(int i) {
        this.nSrcCount = i;
        this.pstuSrcs = new SDK_SPLIT_SOURCE[i];
        int i2 = 0;
        while (true) {
            SDK_SPLIT_SOURCE[] sdk_split_sourceArr = this.pstuSrcs;
            if (i2 >= sdk_split_sourceArr.length) {
                return;
            }
            sdk_split_sourceArr[i2] = new SDK_SPLIT_SOURCE();
            i2++;
        }
    }
}