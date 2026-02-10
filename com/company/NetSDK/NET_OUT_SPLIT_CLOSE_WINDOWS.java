package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SPLIT_CLOSE_WINDOWS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxResultCount;
    public int nRetResultCount;
    public NET_SPLIT_CLOSE_WINDOW_RESULT[] pstuResults;

    public NET_OUT_SPLIT_CLOSE_WINDOWS(int i) {
        this.nMaxResultCount = i;
        this.pstuResults = new NET_SPLIT_CLOSE_WINDOW_RESULT[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuResults[i2] = new NET_SPLIT_CLOSE_WINDOW_RESULT();
        }
    }
}