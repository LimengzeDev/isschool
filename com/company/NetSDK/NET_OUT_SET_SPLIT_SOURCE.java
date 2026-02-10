package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SET_SPLIT_SOURCE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxResultCount;
    public int nRetCount;
    public NET_SET_SPLIT_SOURCE_RESULT[] pstuResults;

    public NET_OUT_SET_SPLIT_SOURCE(int i) {
        this.nMaxResultCount = i;
        this.pstuResults = new NET_SET_SPLIT_SOURCE_RESULT[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuResults[i2] = new NET_SET_SPLIT_SOURCE_RESULT();
        }
    }
}