package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_START_BURN implements Serializable {
    private static final long serialVersionUID = 1;
    public int emExtMode;
    public int emMode;
    public int emPack;
    public int nChannelCount;
    public int nDevMask;
    public int[] szChannels = new int[32];
}