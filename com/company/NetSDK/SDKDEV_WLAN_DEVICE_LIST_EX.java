package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_WLAN_DEVICE_LIST_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bWlanDevCount;
    public SDKDEV_WLAN_DEVICE_EX[] lstWlanDev = new SDKDEV_WLAN_DEVICE_EX[32];

    public SDKDEV_WLAN_DEVICE_LIST_EX() {
        for (int i = 0; i < 32; i++) {
            this.lstWlanDev[i] = new SDKDEV_WLAN_DEVICE_EX();
        }
    }
}