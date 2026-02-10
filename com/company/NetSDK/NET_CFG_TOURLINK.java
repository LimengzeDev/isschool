package com.company.NetSDK;

import java.io.Serializable;

public class NET_CFG_TOURLINK implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int emSplitMode;
    public int nChannelCount;
    public int[] nChannels = new int[256];
}