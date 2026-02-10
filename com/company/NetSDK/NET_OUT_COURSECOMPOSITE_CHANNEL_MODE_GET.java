package com.company.NetSDK;

import java.io.Serializable;

public final class NET_OUT_COURSECOMPOSITE_CHANNEL_MODE_GET implements Serializable {
    private static final long serialVersionUID = 1;
    public int nReturnNum = 0;
    public int[] nMode = new int[64];
    public NET_COMPOSITECHANNELMODE_INFO[] stModeInfo = new NET_COMPOSITECHANNELMODE_INFO[64];

    public NET_OUT_COURSECOMPOSITE_CHANNEL_MODE_GET() {
        for (int i = 0; i < 64; i++) {
            this.stModeInfo[i] = new NET_COMPOSITECHANNELMODE_INFO();
        }
    }
}