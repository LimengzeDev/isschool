package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_LIGHTCONTROL_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bControlerNum;
    public SDK_CONFIG_CONTROLER[] struControlers = new SDK_CONFIG_CONTROLER[64];

    public SDKDEV_LIGHTCONTROL_CFG() {
        for (int i = 0; i < 64; i++) {
            this.struControlers[i] = new SDK_CONFIG_CONTROLER();
        }
    }
}