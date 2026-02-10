package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_REMOTE_SPEAK_CAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelNum;
    public int[] nChannels = new int[128];
}