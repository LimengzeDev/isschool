package com.company.NetSDK;

import java.io.Serializable;

public class SDK_SNIFFER_FRAME_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_SNIFFER_FRAMEID snifferFrameId = new SDK_SNIFFER_FRAMEID();
    public SDK_SNIFFER_CONTENT[] snifferContent = new SDK_SNIFFER_CONTENT[8];

    public SDK_SNIFFER_FRAME_EX() {
        for (int i = 0; i < 8; i++) {
            this.snifferContent[i] = new SDK_SNIFFER_CONTENT();
        }
    }
}