package com.company.NetSDK;

import java.io.Serializable;

public class NET_CTRL_MULTIPLAYBACK_CHANNALES implements Serializable {
    private static final long serialVersionUID = 1;
    public long lPlayBackHandle;
    public int nChannelNum;
    public int[] nChannels = new int[64];
}