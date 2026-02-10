package com.company.NetSDK;

import java.io.Serializable;

public class SDK_OUT_SPLIT_SET_TOP_WINDOW implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxWndCount;
    public int nWndCount;
    public SDK_WND_ZORDER[] pZOders;

    public SDK_OUT_SPLIT_SET_TOP_WINDOW(int i) {
        this.nMaxWndCount = i;
        this.pZOders = new SDK_WND_ZORDER[i];
        for (int i2 = 0; i2 < this.nMaxWndCount; i2++) {
            this.pZOders[i2] = new SDK_WND_ZORDER();
        }
    }
}