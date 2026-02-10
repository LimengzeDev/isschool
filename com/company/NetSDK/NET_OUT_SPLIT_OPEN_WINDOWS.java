package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SPLIT_OPEN_WINDOWS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxWindowCount;
    public int nRetWindowCount;
    public NET_SPLIT_WINDOW_INFO[] pstuWindows;

    public NET_OUT_SPLIT_OPEN_WINDOWS(int i) {
        this.nMaxWindowCount = i;
        this.pstuWindows = new NET_SPLIT_WINDOW_INFO[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuWindows[i2] = new NET_SPLIT_WINDOW_INFO();
        }
    }
}