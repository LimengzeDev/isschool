package com.company.NetSDK;

import java.io.Serializable;

public class SDK_SPLIT_SCENE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emSplitMode;
    public int nMaxWndCount;
    public int nRetWndCount;
    public SDK_SPLIT_WINDOW[] pstuWnds;
    public byte[] szCompositeID = new byte[128];
    public byte[] szControlID = new byte[128];

    public SDK_SPLIT_SCENE(int i, int i2) {
        this.nMaxWndCount = i;
        this.pstuWnds = new SDK_SPLIT_WINDOW[i];
        for (int i3 = 0; i3 < i; i3++) {
            this.pstuWnds[i3] = new SDK_SPLIT_WINDOW(i2);
        }
    }
}