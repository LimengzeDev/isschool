package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_REMOTELOWRATEWPAN_CAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRetChannelCount;
    public int nRetCodeCount;
    public NET_REMOTE_LOW_RATE_WPAN_CAPS[] stCaps = new NET_REMOTE_LOW_RATE_WPAN_CAPS[128];
    public int[] stReturnCode = new int[128];

    public NET_OUT_GET_REMOTELOWRATEWPAN_CAPS() {
        for (int i = 0; i < 128; i++) {
            this.stCaps[i] = new NET_REMOTE_LOW_RATE_WPAN_CAPS();
        }
    }
}