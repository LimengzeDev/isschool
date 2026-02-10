package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SPLIT_CLOSE_WINDOWS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public int nWindowCount;
    public int[] pnWindows;
    public String pszCompositeID;

    public NET_IN_SPLIT_CLOSE_WINDOWS(int i) {
        this.nWindowCount = i;
        this.pnWindows = new int[i];
    }
}