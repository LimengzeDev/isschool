package com.company.NetSDK;

import java.io.Serializable;

public class SDK_SNIFFER_FRAME implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_SNIFFER_FRAMEID snifferFrameId = new SDK_SNIFFER_FRAMEID();
    public SDK_SNIFFER_CONTENT[] snifferContent = new SDK_SNIFFER_CONTENT[4];

    public SDK_SNIFFER_FRAME() {
        for (int i = 0; i < 4; i++) {
            this.snifferContent[i] = new SDK_SNIFFER_CONTENT();
        }
    }
}