package com.company.NetSDK;

import java.io.Serializable;

public final class NET_COMPOSITECHANNELMODE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szName = new byte[128];
    public int nWindowNum = 0;
    public NET_COMPOSITECHANNELMODE_WINDOWS[] stWindows = new NET_COMPOSITECHANNELMODE_WINDOWS[64];

    public NET_COMPOSITECHANNELMODE_INFO() {
        for (int i = 0; i < 128; i++) {
            if (i >= 64) {
                this.szName[i] = 0;
            } else {
                this.stWindows[i] = new NET_COMPOSITECHANNELMODE_WINDOWS();
            }
        }
    }
}