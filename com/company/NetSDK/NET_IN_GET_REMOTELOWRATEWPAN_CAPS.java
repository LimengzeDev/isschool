package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_GET_REMOTELOWRATEWPAN_CAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelCount;
    public int[] stChannels = new int[128];
}